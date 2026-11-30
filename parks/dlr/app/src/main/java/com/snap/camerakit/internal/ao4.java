package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ao4 implements com.snap.camerakit.a.a.a {
    public byte[] a = x84.a;
    public int b;

    public final int a() {
        return this.b;
    }

    public final void c() {
        gg2.a.a(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ao4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.MutableAudioInputFrame");
        ao4 ao4Var = (ao4) obj;
        return Arrays.equals(this.a, ao4Var.a) && this.b == ao4Var.b;
    }

    public final byte[] getBuffer() {
        return this.a;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + this.b;
    }
}
