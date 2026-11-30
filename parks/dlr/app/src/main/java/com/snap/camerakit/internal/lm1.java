package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lm1 implements b31 {
    public final Class a;

    public lm1(Class cls) {
        this.a = cls;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        return this.a.isInstance(obj);
    }
}
