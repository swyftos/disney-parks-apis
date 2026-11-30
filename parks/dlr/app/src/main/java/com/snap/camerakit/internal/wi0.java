package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wi0 {
    public final String a;
    public final boolean b;
    public dd1 c;
    public long d;

    public wi0(String str, boolean z) {
        vc0.j(str, "name");
        this.a = str;
        this.b = z;
        this.d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.a;
    }
}
