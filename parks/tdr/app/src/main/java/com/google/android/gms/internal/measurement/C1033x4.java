package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1033x4 implements InterfaceC0941k4 {
    private final InterfaceC0964n4 a;
    private final String b;
    private final Object[] c;
    private final int d;

    C1033x4(InterfaceC0964n4 interfaceC0964n4, String str, Object[] objArr) {
        this.a = interfaceC0964n4;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    final String a() {
        return this.b;
    }

    final Object[] b() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0941k4
    public final int c() {
        return (this.d & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0941k4
    public final InterfaceC0964n4 zza() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0941k4
    public final boolean zzb() {
        return (this.d & 2) == 2;
    }
}
