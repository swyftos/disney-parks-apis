package androidx.p000work;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface e0 {
    public static final b.c a;
    public static final b.C0056b b;

    public static abstract class b {

        public static final class a extends b {
            private final Throwable a;

            public a(Throwable th2) {
                this.a = th2;
            }

            public String toString() {
                return "FAILURE (" + this.a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: androidx.work.e0$b$b, reason: collision with other inner class name */
        public static final class C0056b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0056b() {
            }
        }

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
        a = new b.c();
        b = new b.C0056b();
    }
}
