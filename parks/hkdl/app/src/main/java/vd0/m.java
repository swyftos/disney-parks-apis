package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class m extends p {
    private static final m c;

    static {
        m mVar = new m();
        c = mVar;
        mVar.setStackTrace(p.b);
    }

    private m() {
    }

    public static m a() {
        return p.a ? new m() : c;
    }
}
