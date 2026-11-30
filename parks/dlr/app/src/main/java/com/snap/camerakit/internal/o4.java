package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o4 extends ec2 implements hc {
    public static final o4 b = new o4();

    public o4() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return "Expected to be called on the main thread but was " + Thread.currentThread().getName();
    }
}
