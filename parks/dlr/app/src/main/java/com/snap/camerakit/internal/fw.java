package com.snap.camerakit.internal;

import com.looksery.sdk.exception.LookserySdkException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fw extends RuntimeException {
    public final nu5 a;

    public fw(LookserySdkException lookserySdkException, nu5 nu5Var) {
        super((Throwable) lookserySdkException);
        this.a = nu5Var;
    }
}
