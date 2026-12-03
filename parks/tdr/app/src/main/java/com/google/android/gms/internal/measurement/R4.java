package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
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
        Q4 q4 = (Q4) obj2;
        return q4.equals(Q4.c()) ? obj : Q4.d((Q4) obj, q4);
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* synthetic */ Object e() {
        return Q4.e();
    }

    @Override // com.google.android.gms.internal.measurement.P4
    final /* bridge */ /* synthetic */ void f(Object obj, int i, long j) {
        ((Q4) obj).h(i << 3, Long.valueOf(j));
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
    final /* synthetic */ void i(Object obj, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        ((Q4) obj).i(interfaceC0926i5);
    }
}
