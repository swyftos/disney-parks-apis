package p019d2;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.c f16918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.C0166b f16919b;

    /* JADX INFO: compiled from: Operation.java */
    public static abstract class b {

        /* JADX INFO: compiled from: Operation.java */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f16920a;

            public a(Throwable th) {
                this.f16920a = th;
            }

            public Throwable a() {
                return this.f16920a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f16920a.getMessage());
            }
        }

        /* JADX INFO: renamed from: d2.o$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Operation.java */
        public static final class C0166b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0166b() {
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
        f16918a = new b.c();
        f16919b = new b.C0166b();
    }
}
