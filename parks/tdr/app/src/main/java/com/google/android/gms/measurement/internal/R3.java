package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class R3 implements Runnable {
    final long a;
    final long b;
    final /* synthetic */ S3 c;

    R3(S3 s3, long j, long j2) {
        this.c = s3;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.b.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.Q3
            @Override // java.lang.Runnable
            public final void run() {
                R3 r3 = this.a;
                S3 s3 = r3.c;
                long j = r3.a;
                long j2 = r3.b;
                s3.b.h();
                s3.b.a.b().q().a("Application going to the background");
                s3.b.a.F().q.a(true);
                Bundle bundle = new Bundle();
                if (!s3.b.a.z().D()) {
                    s3.b.e.b(j2);
                    s3.b.e.d(false, false, j2);
                }
                s3.b.a.I().v("auto", "_ab", j, bundle);
            }
        });
    }
}
