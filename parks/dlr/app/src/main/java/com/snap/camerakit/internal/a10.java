package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a10 extends fl0 {
    public final tb0 a;
    public final List b;

    public a10(tb0 tb0Var, List list) {
        vc0.j(tb0Var, "lensId");
        vc0.j(list, "presetImages");
        this.a = tb0Var;
        this.b = list;
    }

    @Override // com.snap.camerakit.internal.fl0
    public final tb0 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.fl0
    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a10)) {
            return false;
        }
        a10 a10Var = (a10) obj;
        return vc0.f(this.a, a10Var.a) && vc0.f(this.b, a10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "ImagesWithMultipleFaces(lensId=" + this.a + ", presetImages=" + this.b + ')';
    }
}
