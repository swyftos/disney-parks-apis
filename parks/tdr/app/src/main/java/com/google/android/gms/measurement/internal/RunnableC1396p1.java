package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1396p1 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ Object c;
    final /* synthetic */ Object d;
    final /* synthetic */ Object e;
    final /* synthetic */ C1410s1 f;

    RunnableC1396p1(C1410s1 c1410s1, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f = c1410s1;
        this.a = i;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G1 g1F = this.f.a.F();
        if (!g1F.n()) {
            Log.println(6, this.f.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        C1410s1 c1410s1 = this.f;
        if (c1410s1.c == 0) {
            if (c1410s1.a.z().H()) {
                C1410s1 c1410s2 = this.f;
                c1410s2.a.d();
                c1410s2.c = 'C';
            } else {
                C1410s1 c1410s3 = this.f;
                c1410s3.a.d();
                c1410s3.c = 'c';
            }
        }
        C1410s1 c1410s4 = this.f;
        if (c1410s4.d < 0) {
            c1410s4.a.z().q();
            c1410s4.d = 68000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.a);
        C1410s1 c1410s5 = this.f;
        String strSubstring = "2" + cCharAt + c1410s5.c + c1410s5.d + ":" + C1410s1.A(true, this.b, this.c, this.d, this.e);
        if (strSubstring.length() > 1024) {
            strSubstring = this.b.substring(0, 1024);
        }
        E1 e1 = g1F.d;
        if (e1 != null) {
            e1.b(strSubstring, 1L);
        }
    }
}
