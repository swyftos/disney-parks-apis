package com.snap.camerakit.internal;

import java.util.EnumSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j12 implements y95 {
    public final String a;
    public final zf4 b;
    public final EnumSet c = zz4.READ_WRITE;

    public j12(String str, zf4 zf4Var) {
        this.a = str;
        this.b = zf4Var;
    }

    @Override // com.snap.camerakit.internal.y95
    public final EnumSet a() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.y95
    public final zf4 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!j12.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.config.DynamicConfigurationKey");
        j12 j12Var = (j12) obj;
        return vc0.f(this.a, j12Var.a) && vc0.f(this.b, j12Var.b);
    }

    @Override // com.snap.camerakit.internal.y95
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
