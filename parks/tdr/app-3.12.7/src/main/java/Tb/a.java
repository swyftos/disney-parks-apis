package Tb;

import rx.exceptions.MissingBackpressureException;

/* JADX INFO: compiled from: BackpressureOverflow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f11424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f11425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f11426d;

    /* JADX INFO: renamed from: Tb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackpressureOverflow.java */
    static class C0128a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0128a f11427a = new C0128a();

        private C0128a() {
        }

        @Override // Tb.a.d
        public boolean a() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BackpressureOverflow.java */
    static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f11428a = new b();

        private b() {
        }

        @Override // Tb.a.d
        public boolean a() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BackpressureOverflow.java */
    static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f11429a = new c();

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
        c cVar = c.f11429a;
        f11423a = cVar;
        f11424b = cVar;
        f11425c = b.f11428a;
        f11426d = C0128a.f11427a;
    }
}
