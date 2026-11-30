package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zf4 {
    public final Class a;
    public final Object b;
    public String c;

    public zf4(Class cls, Object obj) {
        this.a = cls;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!zf4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.config.ConfigurationKey.Delegate<*>");
        zf4 zf4Var = (zf4) obj;
        return vc0.f(this.b, zf4Var.b) && vc0.f(this.a, zf4Var.a) && vc0.f(this.c, zf4Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Class cls = this.a;
        int iHashCode2 = (iHashCode + (cls != null ? cls.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
