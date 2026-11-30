package com.snap.camerakit.internal;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u20 extends ec2 implements hc {
    public static final u20 b = new u20();

    public u20() {
        super(0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Object obj = ne.a;
        return Boolean.valueOf(!vc0.f(Looper.myLooper(), (Looper) ne.a.getValue()));
    }
}
