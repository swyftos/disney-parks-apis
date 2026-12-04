package p098u;

import androidx.camera.core.impl.h;
import p112x.o0;
import p112x.x0;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z f19968a = new Z() { // from class: u.Y
        @Override // p098u.Z
        public final Z.c e(Z.b bVar) {
            return Z.c.f19973d;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z f19969b = new h.b(d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z f19970c = new h(d());

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z f19971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f19972b;

        public a(Z z4) {
            this.f19971a = z4;
            this.f19972b = z4.a();
        }

        public Z a() {
            Z z4 = this.f19971a;
            return z4 instanceof o0 ? ((o0) z4).c(this.f19972b) : new x0(this.f19972b, this.f19971a);
        }
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public interface b {
        int a();

        Throwable b();

        long c();
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f19973d = new c(false, 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f19974e = new c(true);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f19975f = new c(true, 100);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static c f19976g = new c(false, 0, true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f19977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f19978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f19979c;

        private c(boolean z4) {
            this(z4, a());
        }

        public static long a() {
            return 500L;
        }

        public long b() {
            return this.f19977a;
        }

        public boolean c() {
            return this.f19979c;
        }

        public boolean d() {
            return this.f19978b;
        }

        private c(boolean z4, long j5) {
            this(z4, j5, false);
        }

        private c(boolean z4, long j5, boolean z5) {
            this.f19978b = z4;
            this.f19977a = j5;
            if (z5) {
                p062m0.h.b(!z4, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f19979c = z5;
        }
    }

    static long d() {
        return 6000L;
    }

    default long a() {
        return 0L;
    }

    c e(b bVar);
}
