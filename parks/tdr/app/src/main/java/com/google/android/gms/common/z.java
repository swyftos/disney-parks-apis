package com.google.android.gms.common;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class z {
    private static final z e = new z(true, 3, 1, null, null);
    final boolean a;
    final String b;
    final Throwable c;
    final int d;

    private z(boolean z, int i, int i2, String str, Throwable th) {
        this.a = z;
        this.d = i;
        this.b = str;
        this.c = th;
    }

    @Deprecated
    static z b() {
        return e;
    }

    static z c(String str) {
        return new z(false, 1, 5, str, null);
    }

    static z d(String str, Throwable th) {
        return new z(false, 1, 5, str, th);
    }

    static z f(int i) {
        return new z(true, i, 1, null, null);
    }

    static z g(int i, int i2, String str, Throwable th) {
        return new z(false, i, i2, str, th);
    }

    String a() {
        return this.b;
    }

    final void e() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
