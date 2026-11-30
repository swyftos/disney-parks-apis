package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tn0 implements b31 {
    public final /* synthetic */ Class a;

    public tn0(Class cls) {
        this.a = cls;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        Class cls = (Class) obj;
        vc0.j(cls, "it");
        return cls.equals(this.a);
    }
}
