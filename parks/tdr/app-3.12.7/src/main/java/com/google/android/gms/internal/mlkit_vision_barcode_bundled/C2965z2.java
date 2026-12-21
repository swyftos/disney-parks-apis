package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2965z2 extends AbstractC2960y2 {
    C2965z2() {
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
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2960y2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int a(int i10, byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        if (i10 != 0) {
            if (i11 >= i12) {
                return i10;
            }
            byte b10 = (byte) i10;
            if (b10 < -32) {
                if (b10 >= -62) {
                    i14 = i11 + 1;
                }
                return -1;
            }
            int i15 = ~(i10 >> 8);
            if (b10 < -16) {
                byte b11 = (byte) i15;
                if (b11 == 0) {
                    int i16 = i11 + 1;
                    byte b12 = bArr[i11];
                    if (i16 >= i12) {
                        return B2.h(b10, b12);
                    }
                    i11 = i16;
                    b11 = b12;
                }
                if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                    i14 = i11 + 1;
                }
                return -1;
            }
            byte b13 = (byte) i15;
            if (b13 == 0) {
                int i17 = i11 + 1;
                b13 = bArr[i11];
                if (i17 >= i12) {
                    return B2.h(b10, b13);
                }
                i11 = i17;
                i13 = 0;
            } else {
                i13 = i10 >> 16;
            }
            if (i13 == 0) {
                int i18 = i11 + 1;
                byte b14 = bArr[i11];
                if (i18 >= i12) {
                    return B2.i(b10, b13, b14);
                }
                i11 = i18;
                i13 = b14;
            }
            if (b13 <= -65 && (((b10 << 28) + (b13 + 112)) >> 30) == 0 && i13 <= -65) {
                i14 = i11 + 1;
            }
            return -1;
            i11 = i14;
        }
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        while (i11 < i12) {
            int i19 = i11 + 1;
            byte b15 = bArr[i11];
            if (b15 >= 0) {
                i11 = i19;
            } else {
                if (b15 < -32) {
                    if (i19 >= i12) {
                        return b15;
                    }
                    if (b15 >= -62) {
                        i11 += 2;
                        if (bArr[i19] > -65) {
                        }
                    }
                    return -1;
                }
                if (b15 >= -16) {
                    if (i19 >= i12 - 2) {
                        return B2.c(bArr, i19, i12);
                    }
                    int i20 = i11 + 2;
                    byte b16 = bArr[i19];
                    if (b16 <= -65 && (((b15 << 28) + (b16 + 112)) >> 30) == 0) {
                        int i21 = i11 + 3;
                        if (bArr[i20] <= -65) {
                            i11 += 4;
                            if (bArr[i21] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i19 >= i12 - 1) {
                    return B2.c(bArr, i19, i12);
                }
                int i22 = i11 + 2;
                byte b17 = bArr[i19];
                if (b17 > -65 || (b15 == -32 && b17 < -96)) {
                    return -1;
                }
                if (b15 == -19 && b17 >= -96) {
                    return -1;
                }
                i11 += 3;
                if (bArr[i22] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
