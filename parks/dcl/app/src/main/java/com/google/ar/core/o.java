package com.google.ar.core;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: FaceCache.java */
/* JADX INFO: loaded from: classes6.dex */
final class o extends LinkedHashMap {
    o() {
        super(1, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        return size() > 10;
    }
}
