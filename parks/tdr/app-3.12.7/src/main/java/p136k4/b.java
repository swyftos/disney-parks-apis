package p136k4;

import W5.d;

/* JADX INFO: compiled from: GlobalMetrics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f47124b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f47125a;

    /* JADX INFO: compiled from: GlobalMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f47126a = null;

        a() {
        }

        public b a() {
            return new b(this.f47126a);
        }

        public a b(e eVar) {
            this.f47126a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f47125a = eVar;
    }

    public static a b() {
        return new a();
    }

    @d(tag = 1)
    public e a() {
        return this.f47125a;
    }
}
