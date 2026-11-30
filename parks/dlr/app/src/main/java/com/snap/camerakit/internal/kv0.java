package com.snap.camerakit.internal;

import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kv0 implements Runnable {
    public final /* synthetic */ InputStream a;
    public final /* synthetic */ rd3 b;

    public kv0(rd3 rd3Var, InputStream inputStream) {
        this.b = rd3Var;
        this.a = inputStream;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.e(this.a);
    }
}
