package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sq5 {
    public static final void a(y95 y95Var) {
        if (y95Var.a().contains(zz4.READ)) {
            return;
        }
        throw new IllegalArgumentException("Configuration key [" + y95Var + "] is not readable");
    }
}
