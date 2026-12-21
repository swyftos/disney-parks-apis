package p261u;

import androidx.camera.core.impl.h;
import p300x.o0;
import p300x.x0;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z f54649a = new Z() { // from class: u.Y
        @Override // p261u.Z
        public final Z.c e(Z.b bVar) {
            return Z.c.f54654d;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z f54650b = new h.b(d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z f54651c = new h(d());

    /* JADX INFO: compiled from: RetryPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z f54652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f54653b;

        public a(Z z10) {
            this.f54652a = z10;
            this.f54653b = z10.a();
        }

        public Z a() {
            Z z10 = this.f54652a;
            return z10 instanceof o0 ? ((o0) z10).c(this.f54653b) : new x0(this.f54653b, this.f54652a);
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
        public static final c f54654d = new c(false, 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f54655e = new c(true);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f54656f = new c(true, 100);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static c f54657g = new c(false, 0, true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f54658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f54659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f54660c;

        private c(boolean z10) {
            this(z10, a());
        }

        public static long a() {
            return 500L;
        }

        public long b() {
            return this.f54658a;
        }

        public boolean c() {
            return this.f54660c;
        }

        public boolean d() {
            return this.f54659b;
        }

        private c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        private c(boolean z10, long j10, boolean z11) {
            this.f54659b = z10;
            this.f54658a = j10;
            if (z11) {
                p146l0.h.b(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f54660c = z11;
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
