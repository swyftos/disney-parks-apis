package com.squareup.picasso;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public enum r {
    NO_CACHE(1),
    NO_STORE(2);

    final int index;

    r(int i) {
        this.index = i;
    }

    static boolean shouldReadFromMemoryCache(int i) {
        return (i & NO_CACHE.index) == 0;
    }

    static boolean shouldWriteToMemoryCache(int i) {
        return (i & NO_STORE.index) == 0;
    }
}
