package com.bumptech.glide.load;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class HttpException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25101a;

    public HttpException(int i10) {
        this("Http request failed", i10);
    }

    public HttpException(String str, int i10) {
        this(str, i10, null);
    }

    public HttpException(String str, int i10, Throwable th) {
        super(str + ", status code: " + i10, th);
        this.f25101a = i10;
    }
}
