package p030c2;

import android.util.Log;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f23120a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f23121b = 20;

    /* JADX INFO: compiled from: Logger.java */
    public static class a extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23122c;

        public a(int i10) {
            super(i10);
            this.f23122c = i10;
        }

        @Override // p030c2.l
        public void a(String str, String str2, Throwable... thArr) {
            if (this.f23122c <= 3) {
                if (thArr == null || thArr.length < 1) {
                    Log.d(str, str2);
                } else {
                    Log.d(str, str2, thArr[0]);
                }
            }
        }

        @Override // p030c2.l
        public void b(String str, String str2, Throwable... thArr) {
            if (this.f23122c <= 6) {
                if (thArr == null || thArr.length < 1) {
                    Log.e(str, str2);
                } else {
                    Log.e(str, str2, thArr[0]);
                }
            }
        }

        @Override // p030c2.l
        public void d(String str, String str2, Throwable... thArr) {
            if (this.f23122c <= 4) {
                if (thArr == null || thArr.length < 1) {
                    Log.i(str, str2);
                } else {
                    Log.i(str, str2, thArr[0]);
                }
            }
        }

        @Override // p030c2.l
        public void g(String str, String str2, Throwable... thArr) {
            if (this.f23122c <= 2) {
                if (thArr == null || thArr.length < 1) {
                    Log.v(str, str2);
                } else {
                    Log.v(str, str2, thArr[0]);
                }
            }
        }

        @Override // p030c2.l
        public void h(String str, String str2, Throwable... thArr) {
            if (this.f23122c <= 5) {
                if (thArr == null || thArr.length < 1) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, thArr[0]);
                }
            }
        }
    }

    public l(int i10) {
    }

    public static synchronized l c() {
        try {
            if (f23120a == null) {
                f23120a = new a(3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f23120a;
    }

    public static synchronized void e(l lVar) {
        f23120a = lVar;
    }

    public static String f(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f23121b;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void g(String str, String str2, Throwable... thArr);

    public abstract void h(String str, String str2, Throwable... thArr);
}
