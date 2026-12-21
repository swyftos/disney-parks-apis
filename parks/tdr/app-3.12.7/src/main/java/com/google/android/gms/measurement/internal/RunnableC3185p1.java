package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3185p1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f30202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f30203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f30204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Object f30205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Object f30206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C3199s1 f30207f;

    RunnableC3185p1(C3199s1 c3199s1, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f30207f = c3199s1;
        this.f30202a = i10;
        this.f30203b = str;
        this.f30204c = obj;
        this.f30205d = obj2;
        this.f30206e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G1 g1F = this.f30207f.f30193a.F();
        if (!g1F.n()) {
            Log.println(6, this.f30207f.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        C3199s1 c3199s1 = this.f30207f;
        if (c3199s1.f30287c == 0) {
            if (c3199s1.f30193a.z().H()) {
                C3199s1 c3199s2 = this.f30207f;
                c3199s2.f30193a.d();
                c3199s2.f30287c = 'C';
            } else {
                C3199s1 c3199s3 = this.f30207f;
                c3199s3.f30193a.d();
                c3199s3.f30287c = 'c';
            }
        }
        C3199s1 c3199s4 = this.f30207f;
        if (c3199s4.f30288d < 0) {
            c3199s4.f30193a.z().q();
            c3199s4.f30288d = 68000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f30202a);
        C3199s1 c3199s5 = this.f30207f;
        String strSubstring = "2" + cCharAt + c3199s5.f30287c + c3199s5.f30288d + ":" + C3199s1.A(true, this.f30203b, this.f30204c, this.f30205d, this.f30206e);
        if (strSubstring.length() > 1024) {
            strSubstring = this.f30203b.substring(0, 1024);
        }
        E1 e10 = g1F.f29579d;
        if (e10 != null) {
            e10.b(strSubstring, 1L);
        }
    }
}
