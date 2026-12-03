package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1200e1 extends C1210g1 {
    private int b;
    private int c;
    private int d;

    /* synthetic */ C1200e1(byte[] bArr, int i, int i2, boolean z, C1205f1 c1205f1) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int c(int i) throws zzfq {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.b + this.c;
        this.b = i3;
        if (i3 <= 0) {
            this.c = 0;
            return i2;
        }
        this.c = i3;
        this.b = 0;
        return i2;
    }
}
