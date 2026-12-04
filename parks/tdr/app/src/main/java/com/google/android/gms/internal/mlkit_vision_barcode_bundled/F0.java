package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class F0 extends H0 {
    private int b;
    private int c;
    private int d;

    /* synthetic */ F0(byte[] bArr, int i, int i2, boolean z, E0 e0) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int c(int i) throws zzer {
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
