package p019d2;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f16908a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f16909b = 20;

    /* JADX INFO: compiled from: Logger.java */
    public static class a extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16910c;

        public a(int i5) {
            super(i5);
            this.f16910c = i5;
        }

        @Override // p019d2.l
        public void a(String str, String str2, Throwable... thArr) {
            if (this.f16910c <= 3) {
                if (thArr == null || thArr.length < 1) {
                    Log.d(str, str2);
                } else {
                    Log.d(str, str2, thArr[0]);
                }
            }
        }

        @Override // p019d2.l
        public void b(String str, String str2, Throwable... thArr) {
            if (this.f16910c <= 6) {
                if (thArr == null || thArr.length < 1) {
                    Log.e(str, str2);
                } else {
                    Log.e(str, str2, thArr[0]);
                }
            }
        }

        @Override // p019d2.l
        public void d(String str, String str2, Throwable... thArr) {
            if (this.f16910c <= 4) {
                if (thArr == null || thArr.length < 1) {
                    Log.i(str, str2);
                } else {
                    Log.i(str, str2, thArr[0]);
                }
            }
        }

        @Override // p019d2.l
        public void g(String str, String str2, Throwable... thArr) {
            if (this.f16910c <= 2) {
                if (thArr == null || thArr.length < 1) {
                    Log.v(str, str2);
                } else {
                    Log.v(str, str2, thArr[0]);
                }
            }
        }

        @Override // p019d2.l
        public void h(String str, String str2, Throwable... thArr) {
            if (this.f16910c <= 5) {
                if (thArr == null || thArr.length < 1) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, thArr[0]);
                }
            }
        }
    }

    public l(int i5) {
    }

    public static synchronized l c() {
        try {
            if (f16908a == null) {
                f16908a = new a(3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16908a;
    }

    public static synchronized void e(l lVar) {
        f16908a = lVar;
    }

    public static String f(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i5 = f16909b;
        if (length >= i5) {
            sb.append(str.substring(0, i5));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void g(String str, String str2, Throwable... thArr);

    public abstract void h(String str, String str2, Throwable... thArr);
}
