package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d extends p {
    private static final d c;

    static {
        d dVar = new d();
        c = dVar;
        dVar.setStackTrace(p.b);
    }

    private d() {
    }

    public static d a() {
        return p.a ? new d() : c;
    }
}
