package com.snap.camerakit.internal;

import java.security.KeyStore;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h12 extends ec2 implements hc {
    public static final h12 b = new h12();

    public h12() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Object value = zr5.a.getValue();
        vc0.i(value, "<get-TRUSTED_CERTS_KEY_STORE>(...)");
        return (KeyStore) value;
    }
}
