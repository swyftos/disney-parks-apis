package kr0;

/* JADX INFO: loaded from: classes10.dex */
public class f implements b {
    private static final b.a b = new b.a(13, "The JWT ID (jti) claim is not present.");
    private boolean a;

    public f(boolean z) {
        this.a = z;
    }

    @Override // kr0.b
    public b.a a(k kVar) throws jr0.c {
        if (kVar.c().j() == null && this.a) {
            return b;
        }
        return null;
    }
}
