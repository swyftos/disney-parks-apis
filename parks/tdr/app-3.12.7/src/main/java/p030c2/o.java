package p030c2;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.c f23130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.C0267b f23131b;

    /* JADX INFO: compiled from: Operation.java */
    public static abstract class b {

        /* JADX INFO: compiled from: Operation.java */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f23132a;

            public a(Throwable th) {
                this.f23132a = th;
            }

            public Throwable a() {
                return this.f23132a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f23132a.getMessage());
            }
        }

        /* JADX INFO: renamed from: c2.o$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Operation.java */
        public static final class C0267b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0267b() {
            }
        }

        /* JADX INFO: compiled from: Operation.java */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f23130a = new b.c();
        f23131b = new b.C0267b();
    }
}
