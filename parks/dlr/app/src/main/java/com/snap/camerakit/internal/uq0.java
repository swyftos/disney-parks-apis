package com.snap.camerakit.internal;

import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uq0 implements ss1 {
    public final ss1 a;
    public final AtomicLong b;

    public uq0(ss1 ss1Var, AtomicLong atomicLong) {
        vc0.j(ss1Var, "converter");
        this.a = ss1Var;
        this.b = atomicLong;
    }

    @Override // com.snap.camerakit.internal.ss1
    public final void a(Object obj, OutputStream outputStream) {
        this.a.a(obj, outputStream);
    }

    @Override // com.snap.camerakit.internal.ss1
    public final Object a(byte[] bArr) {
        vc0.j(bArr, "source");
        Object objA = this.a.a(bArr);
        this.b.addAndGet(bArr.length);
        return objA;
    }
}
