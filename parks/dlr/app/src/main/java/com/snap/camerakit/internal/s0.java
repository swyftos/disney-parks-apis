package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class s0 {
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb A[LOOP:0: B:63:0x00c9->B:64:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00db A[RETURN] */
    public static boolean a(t70 t70Var, bq0 bq0Var, int i, x36 x36Var) {
        int i2;
        int i3;
        int i4;
        int iP;
        int iP2;
        byte[] bArr;
        int i5;
        int i6;
        long jQ = t70Var.q();
        long j = jQ >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i7 = (int) ((jQ >> 12) & 15);
        int i8 = (int) ((jQ >> 8) & 15);
        int i9 = (int) ((jQ >> 4) & 15);
        int i10 = (int) ((jQ >> 1) & 7);
        boolean z2 = (jQ & 1) == 1;
        if (i9 > 7 ? !(i9 > 10 || bq0Var.g != 2) : i9 == bq0Var.g - 1) {
            if ((i10 == 0 || i10 == bq0Var.i) && !z2) {
                try {
                    long jV = t70Var.v();
                    if (!z) {
                        jV *= (long) bq0Var.b;
                    }
                    x36Var.a = jV;
                    switch (i7) {
                        case 1:
                            i2 = n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER;
                            break;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            i3 = i7 - 2;
                            i4 = n36.COUNTDOWN_CREATE_COMPLETE_EVENT_SERVER_FIELD_NUMBER;
                            i2 = i4 << i3;
                            break;
                        case 6:
                            iP = t70Var.p();
                            i2 = iP + 1;
                            break;
                        case 7:
                            iP = t70Var.u();
                            i2 = iP + 1;
                            break;
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                            i3 = i7 - 8;
                            i4 = n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                            i2 = i4 << i3;
                            break;
                        default:
                            i2 = -1;
                            break;
                    }
                    if (i2 != -1 && i2 <= bq0Var.b) {
                        int i11 = bq0Var.e;
                        if (i8 == 0) {
                            iP2 = t70Var.p();
                            int i12 = t70Var.b;
                            bArr = t70Var.a;
                            i5 = i12 - 1;
                            i6 = 0;
                            for (int i13 = t70Var.b; i13 < i5; i13++) {
                                i6 = up3.j[i6 ^ (bArr[i13] & UByte.MAX_VALUE)];
                            }
                            int i14 = up3.a;
                            if (iP2 == i6) {
                                return true;
                            }
                        } else if (i8 <= 11) {
                            if (i8 == bq0Var.f) {
                                iP2 = t70Var.p();
                                int i15 = t70Var.b;
                                bArr = t70Var.a;
                                i5 = i15 - 1;
                                i6 = 0;
                                while (i13 < i5) {
                                    i6 = up3.j[i6 ^ (bArr[i13] & UByte.MAX_VALUE)];
                                }
                                int i16 = up3.a;
                                if (iP2 == i6) {
                                    return true;
                                }
                            }
                        } else if (i8 == 12) {
                            if (t70Var.p() * 1000 == i11) {
                                iP2 = t70Var.p();
                                int i17 = t70Var.b;
                                bArr = t70Var.a;
                                i5 = i17 - 1;
                                i6 = 0;
                                while (i13 < i5) {
                                    i6 = up3.j[i6 ^ (bArr[i13] & UByte.MAX_VALUE)];
                                }
                                int i18 = up3.a;
                                if (iP2 == i6) {
                                    return true;
                                }
                            }
                        } else if (i8 <= 14) {
                            int iU = t70Var.u();
                            if (i8 == 14) {
                                iU *= 10;
                            }
                            if (iU == i11) {
                                iP2 = t70Var.p();
                                int i19 = t70Var.b;
                                bArr = t70Var.a;
                                i5 = i19 - 1;
                                i6 = 0;
                                while (i13 < i5) {
                                    i6 = up3.j[i6 ^ (bArr[i13] & UByte.MAX_VALUE)];
                                }
                                int i110 = up3.a;
                                if (iP2 == i6) {
                                    return true;
                                }
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return false;
    }
}
