package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1251o2 implements InterfaceC1191c2 {
    private final InterfaceC1206f2 a;
    private final String b;
    private final Object[] c;
    private final int d;

    C1251o2(InterfaceC1206f2 interfaceC1206f2, String str, Object[] objArr) {
        this.a = interfaceC1206f2;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    final String a() {
        return this.b;
    }

    final Object[] b() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1191c2
    public final int c() {
        int i = this.d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1191c2
    public final InterfaceC1206f2 zza() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1191c2
    public final boolean zzb() {
        return (this.d & 2) == 2;
    }
}
