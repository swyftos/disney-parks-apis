package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R4 extends P4 {
    R4() {
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ int a(Object obj) {
        return ((Q4) obj).a();
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ int b(Object obj) {
        return ((Q4) obj).b();
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ Object c(Object obj) {
        return ((J3) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2) {
        Q4 q10 = (Q4) obj2;
        return q10.equals(Q4.c()) ? obj : Q4.d((Q4) obj, q10);
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ Object e() {
        return Q4.e();
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* bridge */ /* synthetic */ void f(Object obj, int i10, long j10) {
        ((Q4) obj).h(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final void g(Object obj) {
        ((J3) obj).zzc.f();
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ void h(Object obj, Object obj2) {
        ((J3) obj).zzc = (Q4) obj2;
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ void i(Object obj, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        ((Q4) obj).i(interfaceC2715i5);
    }
}
