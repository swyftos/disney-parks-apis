package com.snap.camerakit.internal;

import java.security.SecureRandom;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bp0 extends ec2 implements hc {
    public static final bp0 b = new bp0();

    public bp0() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new SecureRandom();
    }
}
