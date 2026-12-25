package com.laert.qrscanner;

import android.graphics.Bitmap;
import android.graphics.Rect;

import androidx.annotation.Nullable;
import androidx.camera.core.ImageProxy;

import java.util.Collections;
import java.util.List;

import zxingcpp.BarcodeReader;

/**
 * Reads Micro QR codes, which the Java ZXing library does not support.
 * Uses zxing-cpp for this one format only; every other format still goes through ZXing.
 */
final class MicroQrReader {

    /** Format name stored in history and batch lists, in the style of ZXing's BarcodeFormat. */
    static final String FORMAT = "MICRO_QR_CODE";

    private final BarcodeReader reader;

    MicroQrReader() {
        BarcodeReader.Options options = new BarcodeReader.Options();
        options.setFormats(Collections.singleton(BarcodeReader.Format.MICRO_QR_CODE));
        options.setTryRotate(true);
        options.setTryDownscale(true);
        options.setMaxNumberOfSymbols(1);
        reader = new BarcodeReader(options);
    }

    /** Returns the text of a Micro QR code in the camera frame, or null if there is none. */
    @Nullable
    String read(ImageProxy frame) {
        return firstText(reader.read(frame));
    }

    /** Returns the text of a Micro QR code in the picture, or null if there is none. */
    @Nullable
    String read(Bitmap picture) {
        // The native reader only accepts 8-bit RGBA pixels.
        Bitmap rgba = picture.getConfig() == Bitmap.Config.ARGB_8888
                ? picture : picture.copy(Bitmap.Config.ARGB_8888, false);
        return rgba == null ? null : firstText(reader.read(rgba, new Rect(), 0));
    }

    @Nullable
    private static String firstText(List<BarcodeReader.Result> results) {
        for (BarcodeReader.Result result : results) {
            String text = result.getText();
            if (text != null && !text.isEmpty()) return text;
        }
        return null;
    }
}
