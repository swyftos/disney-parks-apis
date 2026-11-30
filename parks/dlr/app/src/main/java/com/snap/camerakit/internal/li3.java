package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class li3 extends ThreadLocal {
    public final /* synthetic */ ds3 a;

    public li3(ds3 ds3Var) {
        this.a = ds3Var;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        z85 z85Var = new z85(this.a.a.a());
        this.a.c.put(Long.valueOf(Thread.currentThread().getId()), z85Var);
        return z85Var;
    }
}
