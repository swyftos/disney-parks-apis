package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1207f3 implements G1 {
    static final G1 a = new C1207f3();

    private C1207f3() {
    }

    @Override // com.google.android.gms.internal.play_billing.G1
    public final boolean l(int i) {
        EnumC1212g3 enumC1212g3;
        if (i == 0) {
            enumC1212g3 = EnumC1212g3.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i == 1) {
            enumC1212g3 = EnumC1212g3.PURCHASES_UPDATED_ACTION;
        } else if (i != 2) {
            enumC1212g3 = i != 3 ? null : EnumC1212g3.ALTERNATIVE_BILLING_ACTION;
        } else {
            enumC1212g3 = EnumC1212g3.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return enumC1212g3 != null;
    }
}
