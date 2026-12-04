package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D2 extends B2 {
    D2() {
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        D1 d1 = (D1) obj;
        C2 c2 = d1.zzc;
        if (c2 != C2.c()) {
            return c2;
        }
        C2 c2F = C2.f();
        d1.zzc = c2F;
        return c2F;
    }

    @Override // com.google.android.gms.internal.play_billing.B2
    final void b(Object obj) {
        ((D1) obj).zzc.h();
    }
}
