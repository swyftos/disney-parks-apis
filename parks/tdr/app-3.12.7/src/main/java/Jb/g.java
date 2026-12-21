package Jb;

import android.util.Log;

/* JADX INFO: compiled from: VerboseAndroidLogger.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
final class g extends a {
    g() {
    }

    @Override // Jb.e
    public void a(String str, String str2, Object... objArr) {
        Log.w(str, g(str2, objArr));
    }

    @Override // Jb.e
    public void b(String str, String str2, Object... objArr) {
        Log.i(str, g(str2, objArr));
    }

    @Override // Jb.e
    public void c(Throwable th, String str, String str2, Object... objArr) {
        Log.e(str, g(str2, objArr), th);
    }

    @Override // Jb.e
    public void d(Throwable th, String str, String str2, Object... objArr) {
        Log.w(str, g(str2, objArr), th);
    }

    @Override // Jb.e
    public void e(String str, String str2, Object... objArr) {
        Log.d(str, g(str2, objArr));
    }

    @Override // Jb.e
    public void f(String str, String str2, Object... objArr) {
        Log.e(str, g(str2, objArr));
    }
}
