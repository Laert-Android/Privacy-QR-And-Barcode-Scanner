package com.laert.qrscanner;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

final class ScanDebouncer {

    private final long gapMs;
    private final Map<String, Long> lastSeen = new HashMap<>();

    ScanDebouncer(long gapMs) {
        this.gapMs = gapMs;
    }

    synchronized boolean shouldAccept(String content, long nowMillis) {
        Iterator<Map.Entry<String, Long>> it = lastSeen.entrySet().iterator();
        while (it.hasNext()) {
            if (nowMillis - it.next().getValue() >= gapMs) it.remove();
        }
        boolean recentlySeen = lastSeen.containsKey(content);
        lastSeen.put(content, nowMillis);
        return !recentlySeen;
    }

    synchronized void reset() {
        lastSeen.clear();
    }
}
