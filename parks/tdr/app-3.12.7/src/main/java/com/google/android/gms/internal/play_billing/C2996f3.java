package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2996f3 implements G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final G1 f29112a = new C2996f3();

    private C2996f3() {
    }

    @Override // com.google.android.gms.internal.play_billing.G1
    public final boolean l(int i10) {
        EnumC3001g3 enumC3001g3;
        if (i10 == 0) {
            enumC3001g3 = EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i10 == 1) {
            enumC3001g3 = EnumC3001g3.PURCHASES_UPDATED_ACTION;
        } else if (i10 != 2) {
            enumC3001g3 = i10 != 3 ? null : EnumC3001g3.ALTERNATIVE_BILLING_ACTION;
        } else {
            enumC3001g3 = EnumC3001g3.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return enumC3001g3 != null;
    }
}
