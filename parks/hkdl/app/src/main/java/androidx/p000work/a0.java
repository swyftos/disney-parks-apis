package androidx.p000work;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a0 {
    private static final Object a = new Object();
    private static volatile a0 b = null;
    private static final int c = 20;

    public static class a extends a0 {
        private final int d;

        public a(int i) {
            super(i);
            this.d = i;
        }

        @Override // androidx.p000work.a0
        public void a(String str, String str2) {
        }

        @Override // androidx.p000work.a0
        public void b(String str, String str2, Throwable th2) {
        }

        @Override // androidx.p000work.a0
        public void c(String str, String str2) {
        }

        @Override // androidx.p000work.a0
        public void d(String str, String str2, Throwable th2) {
        }

        @Override // androidx.p000work.a0
        public void f(String str, String str2) {
        }

        @Override // androidx.p000work.a0
        public void g(String str, String str2, Throwable th2) {
        }

        @Override // androidx.p000work.a0
        public void j(String str, String str2) {
        }

        @Override // androidx.p000work.a0
        public void k(String str, String str2) {
        }

        @Override // androidx.p000work.a0
        public void l(String str, String str2, Throwable th2) {
        }
    }

    public a0(int i) {
    }

    public static a0 e() {
        a0 a0Var;
        synchronized (a) {
            try {
                if (b == null) {
                    b = new a(3);
                }
                a0Var = b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return a0Var;
    }

    public static void h(a0 a0Var) {
        synchronized (a) {
            try {
                if (b == null) {
                    b = a0Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i = c;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2);

    public abstract void b(String str, String str2, Throwable th2);

    public abstract void c(String str, String str2);

    public abstract void d(String str, String str2, Throwable th2);

    public abstract void f(String str, String str2);

    public abstract void g(String str, String str2, Throwable th2);

    public abstract void j(String str, String str2);

    public abstract void k(String str, String str2);

    public abstract void l(String str, String str2, Throwable th2);
}
