package com.google.common.escape;

import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
abstract class Platform {
    private static final ThreadLocal DEST_TL = new ThreadLocal() { // from class: com.google.common.escape.Platform.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public char[] initialValue() {
            return new char[1024];
        }
    };

    static char[] charBufferFromThreadLocal() {
        char[] cArr = (char[]) DEST_TL.get();
        Objects.requireNonNull(cArr);
        return cArr;
    }
}
