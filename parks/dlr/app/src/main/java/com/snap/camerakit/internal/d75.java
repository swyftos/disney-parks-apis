package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d75 extends b16 {
    public final tb0 a;
    public final tg b;
    public final ju c;
    public final gz4 d;
    public final String e;
    public final fr0 f;

    public d75(tb0 tb0Var, tg tgVar, ju juVar, gz4 gz4Var, String str, fr0 fr0Var) {
        vc0.j(tb0Var, "lensId");
        vc0.j(juVar, "resourceFormat");
        vc0.j(fr0Var, "lensSource");
        this.a = tb0Var;
        this.b = tgVar;
        this.c = juVar;
        this.d = gz4Var;
        this.e = str;
        this.f = fr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d75)) {
            return false;
        }
        d75 d75Var = (d75) obj;
        return vc0.f(this.a, d75Var.a) && vc0.f(this.b, d75Var.b) && vc0.f(this.c, d75Var.c) && vc0.f(this.d, d75Var.d) && vc0.f(this.e, d75Var.e) && vc0.f(this.f, d75Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31;
        gz4 gz4Var = this.d;
        int iHashCode2 = (iHashCode + (gz4Var == null ? 0 : gz4Var.hashCode())) * 31;
        String str = this.e;
        return this.f.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Content(lensId=" + this.a + ", uri=" + this.b + ", resourceFormat=" + this.c + ", validation=" + this.d + ", checksum=" + this.e + ", lensSource=" + this.f + ')';
    }
}
