package rp0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class n implements b {
    private static final b.a c = new b.a(14, "No Subject (sub) claim is present.");
    private boolean a;
    private String b;

    public n(boolean z) {
        this.a = z;
    }

    @Override // rp0.b
    public b.a a(k kVar) throws qp0.c {
        String strN = kVar.c().n();
        if (strN == null && this.a) {
            return c;
        }
        String str = this.b;
        if (str == null || str.equals(strN)) {
            return null;
        }
        return new b.a(15, "Subject (sub) claim value (" + strN + ") doesn't match expected value of " + this.b);
    }

    public n(String str) {
        this(true);
        this.b = str;
    }
}
