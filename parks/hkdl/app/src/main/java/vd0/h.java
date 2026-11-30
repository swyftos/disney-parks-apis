package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class h extends p {
    private static final h c;

    static {
        h hVar = new h();
        c = hVar;
        hVar.setStackTrace(p.b);
    }

    private h() {
    }

    public static h a() {
        return p.a ? new h() : c;
    }

    public static h b(Throwable th) {
        return p.a ? new h(th) : c;
    }

    private h(Throwable th) {
        super(th);
    }
}
