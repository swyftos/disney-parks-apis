package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1292x extends AbstractC1272t {
    private final AbstractC1302z c;

    C1292x(AbstractC1302z abstractC1302z, int i) {
        super(abstractC1302z.size(), i);
        this.c = abstractC1302z;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1272t
    protected final Object a(int i) {
        return this.c.get(i);
    }
}
