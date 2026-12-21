package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Y3 extends AbstractC2650a4 {
    /* synthetic */ Y3(X3 x10) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2650a4
    final void a(Object obj, long j10) {
        ((P3) Z4.k(obj, j10)).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2650a4
    final void b(Object obj, Object obj2, long j10) {
        P3 p3F = (P3) Z4.k(obj, j10);
        P3 p10 = (P3) Z4.k(obj2, j10);
        int size = p3F.size();
        int size2 = p10.size();
        if (size > 0 && size2 > 0) {
            if (!p3F.c()) {
                p3F = p3F.f(size2 + size);
            }
            p3F.addAll(p10);
        }
        if (size > 0) {
            p10 = p3F;
        }
        Z4.x(obj, j10, p10);
    }
}
