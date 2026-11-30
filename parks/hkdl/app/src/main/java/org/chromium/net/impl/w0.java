package org.chromium.net.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class w0 {
    public static long a(Collection<Map.Entry<String, String>> collection) {
        long length = 0;
        if (collection == null) {
            return 0L;
        }
        for (Map.Entry<String, String> entry : collection) {
            String key = entry.getKey();
            if (key != null) {
                length += (long) key.length();
            }
            if (entry.getValue() != null) {
                length += (long) entry.getValue().length();
            }
        }
        return length;
    }

    public static long b(Map<String, List<String>> map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                length += (long) key.length();
            }
            if (entry.getValue() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    length += (long) it.next().length();
                }
            }
        }
        return length;
    }

    public static t0.e.b c(int i) {
        if (i == 0) {
            return t0.e.b.SUCCEEDED;
        }
        if (i == 1) {
            return t0.e.b.ERROR;
        }
        if (i == 2) {
            return t0.e.b.CANCELLED;
        }
        throw new IllegalArgumentException("Invalid finished reason while producing request terminal state: " + i);
    }
}
