package com.facebook.soloader;

import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@ThreadSafe
public class NoBaseApkException extends RuntimeException {
    public NoBaseApkException(Throwable th) {
        super(th);
    }

    public NoBaseApkException(String str, Throwable th) {
        super(str, th);
    }
}
