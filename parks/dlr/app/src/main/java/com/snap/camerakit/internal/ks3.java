package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ks3 extends y22 {
    public static final ks3 c = new ks3();

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        throw new UnsupportedOperationException("This scheduler does not support creating new workers intentionally, installed to detect usage of global Rx Schedulers, please use QualifiedSchedulers instead.");
    }
}
