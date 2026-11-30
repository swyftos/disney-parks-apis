package com.google.ar.core;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class e0 extends LinkedHashMap {
    e0() {
        super(1, 0.75f, true);
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        return size() > 10;
    }
}
