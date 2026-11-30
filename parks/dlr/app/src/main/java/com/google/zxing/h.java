package com.google.zxing;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class h extends q {
    private static final h c;

    static {
        h hVar = new h();
        c = hVar;
        hVar.setStackTrace(q.b);
    }

    private h() {
    }

    public static h a() {
        return q.a ? new h() : c;
    }

    public static h b(Throwable th) {
        return q.a ? new h(th) : c;
    }

    private h(Throwable th) {
        super(th);
    }
}
