package rp0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class l implements b {
    private static final b.a g = new b.a(2, "No Expiration Time (exp) claim present.");
    private static final b.a h = new b.a(3, "No Issued At (iat) claim present.");
    private static final b.a i = new b.a(4, "No Not Before (nbf) claim present.");
    private boolean a;
    private boolean b;
    private boolean c;
    private qp0.d d;
    private int e = 0;
    private int f = 0;

    private String c() {
        if (this.e <= 0) {
            return ".";
        }
        return " (even when providing " + this.e + " seconds of leeway to account for clock skew).";
    }

    @Override // rp0.b
    public b.a a(k kVar) throws qp0.c {
        qp0.b bVarC = kVar.c();
        qp0.d dVarG = bVarC.g();
        qp0.d dVarH = bVarC.h();
        qp0.d dVarK = bVarC.k();
        if (this.a && dVarG == null) {
            return g;
        }
        if (this.b && dVarH == null) {
            return h;
        }
        if (this.c && dVarK == null) {
            return i;
        }
        qp0.d dVarF = this.d;
        if (dVarF == null) {
            dVarF = qp0.d.f();
        }
        if (dVarG != null) {
            if (dVarF.c() - ((long) this.e) >= dVarG.c()) {
                return new b.a(1, "The JWT is no longer valid - the evaluation time " + dVarF + " is on or after the Expiration Time (exp=" + dVarG + ") claim value" + c());
            }
            if (dVarH != null && dVarG.e(dVarH)) {
                return new b.a(17, "The Expiration Time (exp=" + dVarG + ") claim value cannot be before the Issued At (iat=" + dVarH + ") claim value.");
            }
            if (dVarK != null && dVarG.e(dVarK)) {
                return new b.a(17, "The Expiration Time (exp=" + dVarG + ") claim value cannot be before the Not Before (nbf=" + dVarK + ") claim value.");
            }
            if (this.f > 0 && (dVarG.c() - ((long) this.e)) - dVarF.c() > this.f * 60) {
                return new b.a(5, "The Expiration Time (exp=" + dVarG + ") claim value cannot be more than " + this.f + " minutes in the future relative to the evaluation time " + dVarF + c());
            }
        }
        if (dVarK == null || dVarF.c() + ((long) this.e) >= dVarK.c()) {
            return null;
        }
        return new b.a(6, "The JWT is not yet valid as the evaluation time " + dVarF + " is before the Not Before (nbf=" + dVarK + ") claim time" + c());
    }

    public void b(int i2) {
        this.e = i2;
    }
}
