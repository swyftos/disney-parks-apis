package com.couchbase.lite.internal.utils;

import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class MathUtils {
    public static final ThreadLocal<Random> RANDOM = new ThreadLocal<Random>() { // from class: com.couchbase.lite.internal.utils.MathUtils.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public synchronized Random initialValue() {
            return new Random();
        }
    };

    private MathUtils() {
    }
}
