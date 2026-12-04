package Tb;

import rx.exceptions.MissingBackpressureException;

/* JADX INFO: compiled from: BackpressureOverflow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a {
    public static final d a;
    public static final d b;
    public static final d c;
    public static final d d;

    /* JADX INFO: renamed from: Tb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackpressureOverflow.java */
    static class C0046a implements d {
        static final C0046a a = new C0046a();

        private C0046a() {
        }

        @Override // Tb.a.d
        public boolean a() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BackpressureOverflow.java */
    static class b implements d {
        static final b a = new b();

        private b() {
        }

        @Override // Tb.a.d
        public boolean a() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BackpressureOverflow.java */
    static class c implements d {
        static final c a = new c();

        private c() {
        }

        @Override // Tb.a.d
        public boolean a() throws MissingBackpressureException {
            throw new MissingBackpressureException("Overflowed buffer");
        }
    }

    /* JADX INFO: compiled from: BackpressureOverflow.java */
    public interface d {
        boolean a() throws MissingBackpressureException;
    }

    static {
        c cVar = c.a;
        a = cVar;
        b = cVar;
        c = b.a;
        d = C0046a.a;
    }
}
