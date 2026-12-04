package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S3 {
    private R3 a;
    final /* synthetic */ W3 b;

    S3(W3 w3) {
        this.b = w3;
    }

    final void a(long j) {
        this.a = new R3(this, this.b.a.c().a(), j);
        this.b.c.postDelayed(this.a, 2000L);
    }

    final void b() {
        this.b.h();
        R3 r3 = this.a;
        if (r3 != null) {
            this.b.c.removeCallbacks(r3);
        }
        this.b.a.F().q.a(false);
    }
}
