package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1176z2 extends AbstractC1171y2 {
    C1176z2() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0080, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC1171y2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int a(int i, byte[] bArr, int i2, int i3) {
        int i4;
        int i9;
        if (i != 0) {
            if (i2 >= i3) {
                return i;
            }
            byte b = (byte) i;
            if (b < -32) {
                if (b >= -62) {
                    i9 = i2 + 1;
                }
                return -1;
            }
            int i10 = ~(i >> 8);
            if (b < -16) {
                byte b2 = (byte) i10;
                if (b2 == 0) {
                    int i11 = i2 + 1;
                    byte b3 = bArr[i2];
                    if (i11 >= i3) {
                        return B2.h(b, b3);
                    }
                    i2 = i11;
                    b2 = b3;
                }
                if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                    i9 = i2 + 1;
                }
                return -1;
            }
            byte b4 = (byte) i10;
            if (b4 == 0) {
                int i12 = i2 + 1;
                b4 = bArr[i2];
                if (i12 >= i3) {
                    return B2.h(b, b4);
                }
                i2 = i12;
                i4 = 0;
            } else {
                i4 = i >> 16;
            }
            if (i4 == 0) {
                int i13 = i2 + 1;
                byte b9 = bArr[i2];
                if (i13 >= i3) {
                    return B2.i(b, b4, b9);
                }
                i2 = i13;
                i4 = b9;
            }
            if (b4 <= -65 && (((b << 28) + (b4 + 112)) >> 30) == 0 && i4 <= -65) {
                i9 = i2 + 1;
            }
            return -1;
            i2 = i9;
        }
        while (i2 < i3 && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i3) {
            return 0;
        }
        while (i2 < i3) {
            int i14 = i2 + 1;
            byte b10 = bArr[i2];
            if (b10 >= 0) {
                i2 = i14;
            } else {
                if (b10 < -32) {
                    if (i14 >= i3) {
                        return b10;
                    }
                    if (b10 >= -62) {
                        i2 += 2;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                if (b10 >= -16) {
                    if (i14 >= i3 - 2) {
                        return B2.c(bArr, i14, i3);
                    }
                    int i15 = i2 + 2;
                    byte b11 = bArr[i14];
                    if (b11 <= -65 && (((b10 << 28) + (b11 + 112)) >> 30) == 0) {
                        int i16 = i2 + 3;
                        if (bArr[i15] <= -65) {
                            i2 += 4;
                            if (bArr[i16] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i14 >= i3 - 1) {
                    return B2.c(bArr, i14, i3);
                }
                int i17 = i2 + 2;
                byte b12 = bArr[i14];
                if (b12 > -65 || (b10 == -32 && b12 < -96)) {
                    return -1;
                }
                if (b10 == -19 && b12 >= -96) {
                    return -1;
                }
                i2 += 3;
                if (bArr[i17] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
