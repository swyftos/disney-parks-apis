package com.bumptech.glide.load;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class HttpException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15623a;

    public HttpException(int i5) {
        this("Http request failed", i5);
    }

    public HttpException(String str, int i5) {
        this(str, i5, null);
    }

    public HttpException(String str, int i5, Throwable th) {
        super(str + ", status code: " + i5, th);
        this.f15623a = i5;
    }
}
