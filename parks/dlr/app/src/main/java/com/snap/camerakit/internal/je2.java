package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class je2 implements pq2 {
    public final /* synthetic */ AtomicLong a;
    public final /* synthetic */ String b;
    public final /* synthetic */ r83 c;

    public je2(AtomicLong atomicLong, String str, r83 r83Var) {
        this.a = atomicLong;
        this.b = str;
        this.c = r83Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j(obj, "it");
        long jPow = (long) Math.pow(2.0d, this.a.getAndIncrement());
        fu0.a.a("LensDeviceDependentRemoteAssetHttpResourceFactory", "Re-trying to get non-default value for [" + this.b + "] in [" + jPow + "] seconds", new Object[0]);
        return bd4.Y(jPow, TimeUnit.SECONDS, this.c.d.g);
    }
}
