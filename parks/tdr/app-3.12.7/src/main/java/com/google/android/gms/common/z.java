package com.google.android.gms.common;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z f26842e = new z(true, 3, 1, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f26843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f26844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Throwable f26845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f26846d;

    private z(boolean z10, int i10, int i11, String str, Throwable th) {
        this.f26843a = z10;
        this.f26846d = i10;
        this.f26844b = str;
        this.f26845c = th;
    }

    @Deprecated
    static z b() {
        return f26842e;
    }

    static z c(String str) {
        return new z(false, 1, 5, str, null);
    }

    static z d(String str, Throwable th) {
        return new z(false, 1, 5, str, th);
    }

    static z f(int i10) {
        return new z(true, i10, 1, null, null);
    }

    static z g(int i10, int i11, String str, Throwable th) {
        return new z(false, i10, i11, str, th);
    }

    String a() {
        return this.f26844b;
    }

    final void e() {
        if (this.f26843a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f26845c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.f26845c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
