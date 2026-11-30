package com.snap.camerakit.internal;

import java.security.SecureRandom;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hk5 extends ec2 implements hc {
    public static final hk5 b = new hk5();

    public hk5() {
        super(0);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return (SecureRandom) cz0.a.getValue();
    }
}
