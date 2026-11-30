package org.mozilla.javascript;

import java.math.BigInteger;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class DToA {
    private static final int Bias = 1023;
    private static final int Bletch = 16;
    private static final int Bndry_mask = 1048575;
    static final int DTOSTR_EXPONENTIAL = 3;
    static final int DTOSTR_FIXED = 2;
    static final int DTOSTR_PRECISION = 4;
    static final int DTOSTR_STANDARD = 0;
    static final int DTOSTR_STANDARD_EXPONENTIAL = 1;
    private static final int Exp_11 = 1072693248;
    private static final int Exp_mask = 2146435072;
    private static final int Exp_mask_shifted = 2047;
    private static final int Exp_msk1 = 1048576;
    private static final long Exp_msk1L = 4503599627370496L;
    private static final int Exp_shift = 20;
    private static final int Exp_shift1 = 20;
    private static final int Exp_shiftL = 52;
    private static final int Frac_mask = 1048575;
    private static final int Frac_mask1 = 1048575;
    private static final long Frac_maskL = 4503599627370495L;
    private static final int Int_max = 14;
    private static final int Log2P = 1;
    private static final int P = 53;
    private static final int Quick_max = 14;
    private static final int Sign_bit = Integer.MIN_VALUE;
    private static final int Ten_pmax = 22;
    private static final int n_bigtens = 5;
    private static final double[] tens = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
    private static final double[] bigtens = {1.0E16d, 1.0E32d, 1.0E64d, 1.0E128d, 1.0E256d};
    private static final int[] dtoaModes = {0, 0, 3, 2, 2};

    private static char BASEDIGIT(int i) {
        return (char) (i >= 10 ? i + 87 : i + 48);
    }

    private static int hi0bits(int i) {
        int i2;
        if (((-65536) & i) == 0) {
            i <<= 16;
            i2 = 16;
        } else {
            i2 = 0;
        }
        if (((-16777216) & i) == 0) {
            i2 += 8;
            i <<= 8;
        }
        if (((-268435456) & i) == 0) {
            i2 += 4;
            i <<= 4;
        }
        if (((-1073741824) & i) == 0) {
            i2 += 2;
            i <<= 2;
        }
        if ((Integer.MIN_VALUE & i) == 0) {
            i2++;
            if ((i & 1073741824) == 0) {
                return 32;
            }
        }
        return i2;
    }

    private static int lo0bits(int i) {
        int i2 = 0;
        if ((i & 7) != 0) {
            if ((i & 1) != 0) {
                return 0;
            }
            return (i & 2) != 0 ? 1 : 2;
        }
        if ((65535 & i) == 0) {
            i >>>= 16;
            i2 = 16;
        }
        if ((i & 255) == 0) {
            i2 += 8;
            i >>>= 8;
        }
        if ((i & 15) == 0) {
            i2 += 4;
            i >>>= 4;
        }
        if ((i & 3) == 0) {
            i2 += 2;
            i >>>= 2;
        }
        if ((i & 1) == 0) {
            i2++;
            if (((i >>> 1) & 1) == 0) {
                return 32;
            }
        }
        return i2;
    }

    DToA() {
    }

    private static void stuffBits(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private static BigInteger d2b(double d, int[] iArr, int[] iArr2) {
        byte[] bArr;
        int iLo0bits;
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        int i = (int) (jDoubleToLongBits >>> 32);
        int i2 = (int) jDoubleToLongBits;
        int i3 = 1048575 & i;
        int i4 = (i & Integer.MAX_VALUE) >>> 20;
        if (i4 != 0) {
            i3 |= 1048576;
        }
        int i5 = 1;
        if (i2 != 0) {
            bArr = new byte[8];
            iLo0bits = lo0bits(i2);
            int i6 = i2 >>> iLo0bits;
            if (iLo0bits != 0) {
                stuffBits(bArr, 4, i6 | (i3 << (32 - iLo0bits)));
                i3 >>= iLo0bits;
            } else {
                stuffBits(bArr, 4, i6);
            }
            stuffBits(bArr, 0, i3);
            if (i3 != 0) {
                i5 = 2;
            }
        } else {
            bArr = new byte[4];
            int iLo0bits2 = lo0bits(i3);
            i3 >>>= iLo0bits2;
            stuffBits(bArr, 0, i3);
            iLo0bits = iLo0bits2 + 32;
        }
        if (i4 != 0) {
            iArr[0] = (i4 - 1075) + iLo0bits;
            iArr2[0] = 53 - iLo0bits;
        } else {
            iArr[0] = (i4 - 1074) + iLo0bits;
            iArr2[0] = (i5 * 32) - hi0bits(i3);
        }
        return new BigInteger(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0122, code lost:
    
        if (r8 > 0) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static String JS_dtobasestr(int i, double d) {
        boolean z;
        String string;
        BigInteger bigIntegerMultiply;
        if (2 > i || i > 36) {
            throw new IllegalArgumentException("Bad base: " + i);
        }
        if (Double.isNaN(d)) {
            return "NaN";
        }
        if (Double.isInfinite(d)) {
            return d > 0.0d ? "Infinity" : "-Infinity";
        }
        if (d == 0.0d) {
            return "0";
        }
        if (d >= 0.0d) {
            z = false;
        } else {
            d = -d;
            z = true;
        }
        double dFloor = Math.floor(d);
        long j = (long) dFloor;
        if (j == dFloor) {
            if (z) {
                j = -j;
            }
            string = Long.toString(j, i);
        } else {
            long jDoubleToLongBits = Double.doubleToLongBits(dFloor);
            int i2 = ((int) (jDoubleToLongBits >> 52)) & Exp_mask_shifted;
            long j2 = i2 == 0 ? (jDoubleToLongBits & Frac_maskL) << 1 : (jDoubleToLongBits & Frac_maskL) | Exp_msk1L;
            if (z) {
                j2 = -j2;
            }
            int i3 = i2 - 1075;
            BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
            if (i3 > 0) {
                bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i3);
            } else if (i3 < 0) {
                bigIntegerValueOf = bigIntegerValueOf.shiftRight(-i3);
            }
            string = bigIntegerValueOf.toString(i);
        }
        if (d == dFloor) {
            return string;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(string).append('.');
        double d2 = d - dFloor;
        long jDoubleToLongBits2 = Double.doubleToLongBits(d);
        int i4 = (int) (jDoubleToLongBits2 >> 32);
        int i5 = (int) jDoubleToLongBits2;
        int[] iArr = new int[1];
        BigInteger bigIntegerD2b = d2b(d2, iArr, new int[1]);
        int i6 = -((i4 >>> 20) & Exp_mask_shifted);
        if (i6 == 0) {
            i6 = -1;
        }
        int i7 = i6 + 1076;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(1L);
        if (i5 == 0 && (1048575 & i4) == 0 && (i4 & 2145386496) != 0) {
            i7 = i6 + 1077;
            bigIntegerMultiply = BigInteger.valueOf(2L);
        } else {
            bigIntegerMultiply = bigIntegerValueOf2;
        }
        BigInteger bigIntegerShiftLeft = bigIntegerD2b.shiftLeft(iArr[0] + i7);
        BigInteger bigIntegerShiftLeft2 = BigInteger.valueOf(1L).shiftLeft(i7);
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(i);
        boolean z2 = false;
        while (true) {
            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerShiftLeft.multiply(bigIntegerValueOf3).divideAndRemainder(bigIntegerShiftLeft2);
            BigInteger bigIntegerShiftLeft3 = bigIntegerArrDivideAndRemainder[1];
            int iIntValue = (char) bigIntegerArrDivideAndRemainder[0].intValue();
            if (bigIntegerValueOf2 == bigIntegerMultiply) {
                bigIntegerMultiply = bigIntegerValueOf2.multiply(bigIntegerValueOf3);
                bigIntegerValueOf2 = bigIntegerMultiply;
            } else {
                BigInteger bigIntegerMultiply2 = bigIntegerValueOf2.multiply(bigIntegerValueOf3);
                bigIntegerMultiply = bigIntegerMultiply.multiply(bigIntegerValueOf3);
                bigIntegerValueOf2 = bigIntegerMultiply2;
            }
            int iCompareTo = bigIntegerShiftLeft3.compareTo(bigIntegerValueOf2);
            BigInteger bigIntegerSubtract = bigIntegerShiftLeft2.subtract(bigIntegerMultiply);
            int iCompareTo2 = bigIntegerSubtract.signum() <= 0 ? 1 : bigIntegerShiftLeft3.compareTo(bigIntegerSubtract);
            if (iCompareTo2 == 0 && (i5 & 1) == 0) {
                if (iCompareTo > 0) {
                    iIntValue++;
                }
                z2 = true;
            } else {
                if (iCompareTo < 0 || (iCompareTo == 0 && (i5 & 1) == 0)) {
                    if (iCompareTo2 > 0) {
                        bigIntegerShiftLeft3 = bigIntegerShiftLeft3.shiftLeft(1);
                        if (bigIntegerShiftLeft3.compareTo(bigIntegerShiftLeft2) > 0) {
                        }
                    }
                    z2 = true;
                }
                iIntValue++;
                z2 = true;
            }
            sb.append(BASEDIGIT(iIntValue));
            if (z2) {
                return sb.toString();
            }
            bigIntegerShiftLeft = bigIntegerShiftLeft3;
        }
    }

    static int word0(double d) {
        return (int) (Double.doubleToLongBits(d) >> 32);
    }

    static double setWord0(double d, int i) {
        return Double.longBitsToDouble((Double.doubleToLongBits(d) & BodyPartID.bodyIdMax) | (((long) i) << 32));
    }

    static int word1(double d) {
        return (int) Double.doubleToLongBits(d);
    }

    static BigInteger pow5mult(BigInteger bigInteger, int i) {
        return bigInteger.multiply(BigInteger.valueOf(5L).pow(i));
    }

    static boolean roundOff(StringBuilder sb) {
        int length = sb.length();
        while (length != 0) {
            int i = length - 1;
            char cCharAt = sb.charAt(i);
            if (cCharAt != '9') {
                sb.setCharAt(i, (char) (cCharAt + 1));
                sb.setLength(length);
                return false;
            }
            length = i;
        }
        sb.setLength(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x022b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0233  */
    /* JADX WARN: Code duplicated, block: B:116:0x023b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0243  */
    /* JADX WARN: Code duplicated, block: B:120:0x024d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0250  */
    /* JADX WARN: Code duplicated, block: B:124:0x0257  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:131:0x027e  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:144:0x02bb A[LOOP:1: B:127:0x026a->B:144:0x02bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ed A[LOOP:9: B:150:0x02ed->B:419:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:153:0x0308  */
    /* JADX WARN: Code duplicated, block: B:158:0x031b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0321  */
    /* JADX WARN: Code duplicated, block: B:163:0x032a A[LOOP:8: B:146:0x02d8->B:163:0x032a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x032f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0334  */
    /* JADX WARN: Code duplicated, block: B:168:0x0338  */
    /* JADX WARN: Code duplicated, block: B:173:0x034f  */
    /* JADX WARN: Code duplicated, block: B:211:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:217:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:219:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:220:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:222:0x0402  */
    /* JADX WARN: Code duplicated, block: B:223:0x0409  */
    /* JADX WARN: Code duplicated, block: B:225:0x041a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0424 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x0428  */
    /* JADX WARN: Code duplicated, block: B:230:0x042b  */
    /* JADX WARN: Code duplicated, block: B:233:0x0435 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0437 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x0439  */
    /* JADX WARN: Code duplicated, block: B:238:0x0444  */
    /* JADX WARN: Code duplicated, block: B:239:0x0449  */
    /* JADX WARN: Code duplicated, block: B:242:0x0453  */
    /* JADX WARN: Code duplicated, block: B:245:0x045a  */
    /* JADX WARN: Code duplicated, block: B:252:0x0478  */
    /* JADX WARN: Code duplicated, block: B:255:0x0484  */
    /* JADX WARN: Code duplicated, block: B:257:0x048b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0493  */
    /* JADX WARN: Code duplicated, block: B:262:0x049f  */
    /* JADX WARN: Code duplicated, block: B:263:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:266:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:269:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:271:0x04ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:272:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:273:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:275:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:277:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:280:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:284:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:287:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:300:0x051f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x0521  */
    /* JADX WARN: Code duplicated, block: B:304:0x0529  */
    /* JADX WARN: Code duplicated, block: B:305:0x052e  */
    /* JADX WARN: Code duplicated, block: B:309:0x054f  */
    /* JADX WARN: Code duplicated, block: B:310:0x0551  */
    /* JADX WARN: Code duplicated, block: B:312:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:326:0x0585  */
    /* JADX WARN: Code duplicated, block: B:328:0x0589 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:352:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:354:0x05fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:355:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:357:0x0601 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:359:0x0604  */
    /* JADX WARN: Code duplicated, block: B:360:0x0606  */
    /* JADX WARN: Code duplicated, block: B:362:0x060d  */
    /* JADX WARN: Code duplicated, block: B:364:0x0616  */
    /* JADX WARN: Code duplicated, block: B:367:0x0620  */
    /* JADX WARN: Code duplicated, block: B:368:0x0623  */
    /* JADX WARN: Code duplicated, block: B:371:0x0629  */
    /* JADX WARN: Code duplicated, block: B:377:0x064d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:383:0x065a  */
    /* JADX WARN: Code duplicated, block: B:385:0x0660  */
    /* JADX WARN: Code duplicated, block: B:389:0x066f A[LOOP:6: B:372:0x062c->B:389:0x066f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:393:0x027b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x05ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0642 A[EDGE_INSN: B:412:0x0642->B:374:0x0642 BREAK  A[LOOP:6: B:372:0x062c->B:389:0x066f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:413:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x02e7 A[EDGE_INSN: B:416:0x02e7->B:148:0x02e7 BREAK  A[LOOP:8: B:146:0x02d8->B:163:0x032a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0304 A[SYNTHETIC] */
    static int JS_dtoa(double d, int i, boolean z, int i2, boolean[] zArr, StringBuilder sb) {
        double word0;
        double word1;
        int i3;
        boolean z2;
        int i4;
        double d2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        int i14;
        char c;
        int i15;
        int i16;
        int i17;
        BigInteger bigIntegerMultiply;
        int i18;
        int i19;
        int i20;
        int i21;
        BigInteger bigIntegerValueOf;
        int i22;
        byte[] byteArray;
        int i23;
        int i24;
        int i25;
        int i26;
        int iHi0bits;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        BigInteger bigInteger;
        char cIntValue;
        char cIntValue2;
        int iCompareTo;
        int i32;
        BigInteger bigIntegerMultiply2;
        int i33;
        int iCompareTo2;
        BigInteger bigIntegerSubtract;
        int iCompareTo3;
        int i34;
        int iCompareTo4;
        char c2;
        int iCompareTo5;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        char c3;
        int i42;
        double d3;
        int i43;
        int i44;
        int i45;
        int i46;
        double word2;
        double d4;
        int i47;
        double d5;
        char cCharAt;
        char c4;
        int i48;
        double d6;
        double d7;
        int i49;
        double d8;
        double d9;
        char cCharAt2;
        char c5;
        int i50;
        int i51;
        double d10;
        boolean z4;
        boolean z5;
        int i52 = i;
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        if ((word0(d) & Integer.MIN_VALUE) != 0) {
            zArr[0] = true;
            word0 = setWord0(d, word0(d) & Integer.MAX_VALUE);
        } else {
            word0 = d;
            zArr[0] = false;
        }
        if ((word0(word0) & Exp_mask) == Exp_mask) {
            sb.append((word1(word0) == 0 && (word0(word0) & 1048575) == 0) ? "Infinity" : "NaN");
            return 9999;
        }
        if (word0 == 0.0d) {
            sb.setLength(0);
            sb.append('0');
            return 1;
        }
        BigInteger bigIntegerD2b = d2b(word0, iArr, iArr2);
        int iWord0 = (word0(word0) >>> 20) & Exp_mask_shifted;
        if (iWord0 != 0) {
            i3 = iWord0 - 1023;
            word1 = setWord0(word0, (word0(word0) & 1048575) | Exp_11);
            z2 = false;
        } else {
            int i53 = iArr2[0] + iArr[0];
            int i54 = i53 + 1074;
            double dWord0 = i54 > 32 ? (((long) word0(word0)) << (64 - i54)) | ((long) (word1(word0) >>> (i53 + 1042))) : ((long) word1(word0)) << (32 - i54);
            word1 = setWord0(dWord0, word0(dWord0) - 32505856);
            i3 = i53 - 1;
            z2 = true;
        }
        boolean z6 = z2;
        double d11 = ((word1 - 1.5d) * 0.289529654602168d) + 0.1760912590558d + (((double) i3) * 0.301029995663981d);
        int i55 = (int) d11;
        if (d11 < r11) {
            i4 = 0;
            d2 = word0;
            if (d11 != i55) {
                i55--;
            }
        } else {
            i4 = 0;
            d2 = word0;
        }
        if (i55 < 0 || i55 > 22) {
            i5 = 1;
        } else {
            if (d2 < tens[i55]) {
                i55--;
            }
            i5 = i4;
        }
        int i56 = (iArr2[i4] - i3) - 1;
        if (i56 >= 0) {
            i7 = i56;
            i6 = i4;
        } else {
            i6 = -i56;
            i7 = i4;
        }
        if (i55 >= 0) {
            i7 += i55;
            i9 = i55;
            i8 = i4;
        } else {
            i6 -= i55;
            i8 = -i55;
            i9 = i4;
        }
        if (i52 < 0 || i52 > 9) {
            i52 = i4;
        }
        if (i52 > 5) {
            i52 -= 4;
            i10 = i4;
        } else {
            i10 = 1;
        }
        if (i52 == 0 || i52 == 1) {
            z3 = true;
            i11 = 1;
            i12 = -1;
            i13 = 0;
            i14 = -1;
        } else {
            if (i52 != 2) {
                if (i52 == 3) {
                    z5 = false;
                } else if (i52 == 4) {
                    z4 = true;
                } else if (i52 != 5) {
                    i13 = i2;
                    z3 = true;
                    i11 = 1;
                    i12 = 0;
                    i14 = 0;
                } else {
                    z5 = true;
                }
                int i57 = i2 + i55;
                z3 = z5;
                i12 = i57 + 1;
                i11 = 1;
                i14 = i57;
                i13 = i2;
            } else {
                z4 = false;
            }
            i13 = i2 <= 0 ? 1 : i2;
            i11 = 1;
            z3 = z4;
            i12 = i13;
            i14 = i12;
        }
        if (i12 >= 0 && i12 <= 14 && i10 != 0) {
            if (i55 > 0) {
                double d12 = tens[i55 & 15];
                int i58 = i55 >> 4;
                if ((i58 & 16) != 0) {
                    i58 &= 15;
                    d10 = d2 / bigtens[4];
                    i43 = 3;
                } else {
                    d10 = d2;
                    i43 = 2;
                }
                double d13 = d12;
                int i59 = i58;
                int i60 = 0;
                while (i59 != 0) {
                    if ((i59 & 1) != 0) {
                        i43++;
                        d13 *= bigtens[i60];
                    }
                    i59 >>= 1;
                    i60++;
                }
                d3 = d10 / d13;
            } else {
                int i61 = -i55;
                if (i61 != 0) {
                    double d14 = tens[i61 & 15] * d2;
                    int i62 = i61 >> 4;
                    i43 = 2;
                    d3 = d14;
                    int i63 = 0;
                    while (i62 != 0) {
                        if ((i62 & 1) != 0) {
                            i43++;
                            d3 *= bigtens[i63];
                        }
                        i62 >>= 1;
                        i63++;
                    }
                } else {
                    d3 = d2;
                    i43 = 2;
                }
            }
            if (i5 != 0 && d3 < 1.0d && i12 > 0) {
                if (i14 <= 0) {
                    iArr = iArr;
                    i44 = i55;
                    i15 = i12;
                    i45 = i43;
                    i46 = i11;
                } else {
                    d3 *= 10.0d;
                    i44 = i55 - 1;
                    i45 = i43 + 1;
                    i15 = i14;
                }
                double d15 = (((double) i45) * d3) + 7.0d;
                word2 = setWord0(d15, word0(d15) - 54525952);
                if (i15 == 0) {
                    d3 -= 5.0d;
                    if (d3 > word2) {
                        sb.append('1');
                        return i44 + 2;
                    }
                    if (d3 < (-word2)) {
                        sb.setLength(0);
                        sb.append('0');
                        return i11;
                    }
                    i46 = i11;
                }
                if (i46 == 0) {
                    if (z3) {
                        d6 = (0.5d / tens[i15 - 1]) - word2;
                        d7 = d3;
                        i49 = 0;
                        while (true) {
                            long j = (long) d7;
                            d8 = d6;
                            d9 = d7 - j;
                            sb.append((char) (j + 48));
                            if (d9 < d8) {
                                return i44 + 1;
                            }
                            if (1.0d - d9 < d8) {
                                do {
                                    cCharAt2 = sb.charAt(sb.length() - 1);
                                    sb.setLength(sb.length() - 1);
                                    if (cCharAt2 != '9') {
                                        c5 = cCharAt2;
                                        i50 = i44;
                                    }
                                    sb.append((char) (c5 + 1));
                                    return i50 + 1;
                                } while (sb.length() != 0);
                                i50 = i44 + 1;
                                c5 = '0';
                                sb.append((char) (c5 + 1));
                                return i50 + 1;
                            }
                            i51 = i49 + 1;
                            if (i51 >= i15) {
                                d3 = d9;
                                break;
                            }
                            d7 = d9 * 10.0d;
                            d6 = d8 * 10.0d;
                            i49 = i51;
                        }
                    } else {
                        d4 = word2 * tens[i15 - 1];
                        i47 = i11;
                        d5 = d3;
                        while (true) {
                            long j2 = (long) d5;
                            d3 = d5 - j2;
                            sb.append((char) (j2 + 48));
                            if (i47 == i15) {
                                break;
                            }
                            i47++;
                            d5 = d3 * 10.0d;
                        }
                        if (d3 > d4 + 0.5d) {
                            do {
                                cCharAt = sb.charAt(sb.length() - 1);
                                sb.setLength(sb.length() - 1);
                                if (cCharAt != '9') {
                                    c4 = cCharAt;
                                    i48 = i44;
                                }
                                sb.append((char) (c4 + 1));
                                return i48 + 1;
                            } while (sb.length() != 0);
                            i48 = i44 + 1;
                            c4 = '0';
                            sb.append((char) (c4 + 1));
                            return i48 + 1;
                        }
                        if (d3 < 0.5d - d4) {
                            stripTrailingZeroes(sb);
                            return i44 + 1;
                        }
                    }
                    i46 = i11;
                } else {
                    i8 = i8;
                }
                c = 0;
                if (i46 != 0) {
                    sb.setLength(0);
                } else {
                    i55 = i44;
                    d2 = d3;
                }
                i16 = iArr[c];
                if (i16 < 0 && i55 <= 14) {
                    double d16 = tens[i55];
                    if (i13 < 0 && i15 <= 0) {
                        if (i15 >= 0) {
                            double d17 = d16 * 5.0d;
                            if (d2 >= d17 && (z || d2 != d17)) {
                                sb.append('1');
                                return i55 + 2;
                            }
                        }
                        sb.setLength(0);
                        sb.append('0');
                        return i11;
                    }
                    int i64 = i11;
                    while (true) {
                        long j3 = (long) (d2 / d16);
                        double d18 = d2 - (j3 * d16);
                        sb.append((char) (j3 + 48));
                        if (i64 == i15) {
                            double d19 = d18 + d18;
                            if (d19 <= d16 && (d19 != d16 || ((j3 & 1) == 0 && !z))) {
                                break;
                                break;
                            }
                            while (true) {
                                char cCharAt3 = sb.charAt(sb.length() - 1);
                                sb.setLength(sb.length() - 1);
                                if (cCharAt3 != '9') {
                                    int i65 = i55;
                                    c3 = cCharAt3;
                                    i42 = i65;
                                    break;
                                }
                                if (sb.length() == 0) {
                                    i42 = i55 + 1;
                                    c3 = '0';
                                    break;
                                }
                            }
                            sb.append((char) (c3 + 1));
                            i55 = i42;
                            break;
                        }
                        d2 = d18 * 10.0d;
                        if (d2 == 0) {
                            break;
                        }
                        i64++;
                    }
                    return i55 + 1;
                }
                if (z3) {
                    if (i52 < 2) {
                        if (z6) {
                            i41 = i16 + 1075;
                        } else {
                            i41 = 54 - iArr2[0];
                        }
                        i19 = i6;
                        i17 = i8;
                    } else {
                        i38 = i15 - 1;
                        i39 = i8;
                        if (i39 >= i38) {
                            i40 = i39 - i38;
                        } else {
                            int i66 = i38 - i39;
                            i9 += i66;
                            i39 += i66;
                            i40 = 0;
                        }
                        if (i15 < 0) {
                            i19 = i6 - i15;
                            i8 = i39;
                            i17 = i40;
                            i41 = 0;
                        } else {
                            i8 = i39;
                            i19 = i6;
                            i17 = i40;
                            i41 = i15;
                        }
                    }
                    i20 = i6 + i41;
                    i7 += i41;
                    bigIntegerMultiply = BigInteger.valueOf(1L);
                    i18 = i9;
                    i21 = i8;
                } else {
                    i17 = i8;
                    bigIntegerMultiply = null;
                    i18 = i9;
                    i19 = i6;
                    i20 = i19;
                    i21 = i17;
                }
                if (i19 > 0 && i7 > 0) {
                    if (i19 < i7) {
                        i37 = i19;
                    } else {
                        i37 = i7;
                    }
                    i20 -= i37;
                    i19 -= i37;
                    i7 -= i37;
                }
                if (i21 > 0) {
                    if (z3) {
                        if (i17 > 0) {
                            bigIntegerMultiply = pow5mult(bigIntegerMultiply, i17);
                            bigIntegerD2b = bigIntegerMultiply.multiply(bigIntegerD2b);
                        }
                        i36 = i21 - i17;
                        if (i36 != 0) {
                            bigIntegerD2b = pow5mult(bigIntegerD2b, i36);
                        }
                    } else {
                        bigIntegerD2b = pow5mult(bigIntegerD2b, i21);
                    }
                }
                bigIntegerValueOf = BigInteger.valueOf(1L);
                if (i18 > 0) {
                    bigIntegerValueOf = pow5mult(bigIntegerValueOf, i18);
                }
                if (i52 < 2 || word1(d2) != 0 || (word0(d2) & 1048575) != 0 || (word0(d2) & 2145386496) == 0) {
                    i22 = 0;
                } else {
                    i20++;
                    i7++;
                    i22 = i11;
                }
                byteArray = bigIntegerValueOf.toByteArray();
                i23 = 4;
                i24 = 0;
                i25 = 0;
                while (i24 < i23) {
                    i35 = i25 << 8;
                    int i67 = i19;
                    if (i24 < byteArray.length) {
                        i25 = (byteArray[i24] & 255) | i35;
                    } else {
                        i25 = i35;
                    }
                    i24++;
                    i23 = 4;
                    i19 = i67;
                }
                i26 = i19;
                if (i18 != 0) {
                    iHi0bits = 32 - hi0bits(i25);
                } else {
                    iHi0bits = i11;
                }
                i27 = (iHi0bits + i7) & 31;
                if (i27 != 0) {
                    i27 = 32 - i27;
                }
                if (i27 <= 4) {
                    if (i27 < 4) {
                        i29 = i27 + 28;
                    } else {
                        i28 = i26;
                    }
                    if (i20 > 0) {
                        bigIntegerD2b = bigIntegerD2b.shiftLeft(i20);
                    }
                    if (i7 > 0) {
                        bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i7);
                    }
                    if (i5 != 0 && bigIntegerD2b.compareTo(bigIntegerValueOf) < 0) {
                        i55--;
                        bigIntegerD2b = bigIntegerD2b.multiply(BigInteger.valueOf(10L));
                        if (z3) {
                            bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
                        }
                        i15 = i14;
                    }
                    if (i15 > 0 && i52 > 2) {
                        if (i15 < 0 || (iCompareTo5 = bigIntegerD2b.compareTo(bigIntegerValueOf.multiply(BigInteger.valueOf(5L)))) < 0 || (iCompareTo5 == 0 && !z)) {
                            sb.setLength(0);
                            sb.append('0');
                            return i11;
                        }
                        sb.append('1');
                        return i55 + 2;
                    }
                    if (z3) {
                        if (i28 > 0) {
                            bigIntegerMultiply = bigIntegerMultiply.shiftLeft(i28);
                        }
                        i32 = i11;
                        if (i22 != 0) {
                            bigIntegerMultiply2 = bigIntegerMultiply.shiftLeft(i32);
                        } else {
                            bigIntegerMultiply2 = bigIntegerMultiply;
                        }
                        i33 = i32;
                        while (true) {
                            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                            bigInteger = bigIntegerArrDivideAndRemainder[i32];
                            cIntValue2 = (char) (bigIntegerArrDivideAndRemainder[0].intValue() + 48);
                            iCompareTo2 = bigInteger.compareTo(bigIntegerMultiply);
                            bigIntegerSubtract = bigIntegerValueOf.subtract(bigIntegerMultiply2);
                            if (bigIntegerSubtract.signum() <= 0) {
                                iCompareTo3 = 1;
                            } else {
                                iCompareTo3 = bigInteger.compareTo(bigIntegerSubtract);
                            }
                            if (iCompareTo3 != 0 && i52 == 0) {
                                if ((word1(d2) & 1) == 0) {
                                    if (cIntValue2 == '9') {
                                        sb.append('9');
                                        if (roundOff(sb)) {
                                            i55++;
                                            sb.append('1');
                                        }
                                        return i55 + 1;
                                    }
                                    if (iCompareTo2 > 0) {
                                        cIntValue2 = (char) (cIntValue2 + 1);
                                    }
                                    sb.append(cIntValue2);
                                    return i55 + 1;
                                }
                            }
                            if (iCompareTo2 >= 0 || (iCompareTo2 == 0 && i52 == 0 && (word1(d2) & 1) == 0)) {
                                if (iCompareTo3 <= 0) {
                                    i34 = 1;
                                } else {
                                    iCompareTo4 = bigInteger.shiftLeft(1).compareTo(bigIntegerValueOf);
                                    if (iCompareTo4 > 0) {
                                        c2 = (char) (cIntValue2 + 1);
                                        if (cIntValue2 == '9') {
                                            sb.append('9');
                                            if (roundOff(sb)) {
                                                i55++;
                                                sb.append('1');
                                            }
                                            return i55 + 1;
                                        }
                                        i34 = 1;
                                        cIntValue2 = c2;
                                    } else if (iCompareTo4 != 0) {
                                        i34 = 1;
                                    } else if ((cIntValue2 & 1) != 1 || z) {
                                        c2 = (char) (cIntValue2 + 1);
                                        if (cIntValue2 == '9') {
                                            sb.append('9');
                                            if (roundOff(sb)) {
                                                i55++;
                                                sb.append('1');
                                            }
                                            return i55 + 1;
                                        }
                                        i34 = 1;
                                        cIntValue2 = c2;
                                    } else {
                                        i34 = 1;
                                    }
                                }
                                sb.append(cIntValue2);
                                return i55 + i34;
                            }
                            if (iCompareTo3 > 0) {
                                if (cIntValue2 == '9') {
                                    sb.append('9');
                                    if (roundOff(sb)) {
                                        i55++;
                                        sb.append('1');
                                    }
                                    return i55 + 1;
                                }
                                sb.append((char) (cIntValue2 + 1));
                                return i55 + 1;
                            }
                            sb.append(cIntValue2);
                            if (i33 == i15) {
                                i30 = 1;
                                break;
                            }
                            bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
                            if (bigIntegerMultiply == bigIntegerMultiply2) {
                                bigIntegerMultiply = bigIntegerMultiply2.multiply(BigInteger.valueOf(10L));
                                bigIntegerMultiply2 = bigIntegerMultiply;
                            } else {
                                bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
                                bigIntegerMultiply2 = bigIntegerMultiply2.multiply(BigInteger.valueOf(10L));
                            }
                            i33++;
                            i32 = 1;
                        }
                    } else {
                        i30 = i11;
                        i31 = i30;
                        while (true) {
                            BigInteger[] bigIntegerArrDivideAndRemainder2 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                            bigInteger = bigIntegerArrDivideAndRemainder2[i30];
                            cIntValue = (char) (bigIntegerArrDivideAndRemainder2[0].intValue() + 48);
                            sb.append(cIntValue);
                            if (i31 >= i15) {
                                break;
                            }
                            i31++;
                            bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
                        }
                        cIntValue2 = cIntValue;
                    }
                    iCompareTo = bigInteger.shiftLeft(i30).compareTo(bigIntegerValueOf);
                    if (iCompareTo <= 0 || (iCompareTo == 0 && ((cIntValue2 & 1) == i30 || z))) {
                        if (roundOff(sb)) {
                            sb.append('1');
                            return i55 + 2;
                        }
                    } else {
                        stripTrailingZeroes(sb);
                    }
                    return i55 + 1;
                }
                i29 = i27 - 4;
                i20 += i29;
                i7 += i29;
                i28 = i26 + i29;
                if (i20 > 0) {
                    bigIntegerD2b = bigIntegerD2b.shiftLeft(i20);
                }
                if (i7 > 0) {
                    bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i7);
                }
                if (i5 != 0) {
                    i55--;
                    bigIntegerD2b = bigIntegerD2b.multiply(BigInteger.valueOf(10L));
                    if (z3) {
                        bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
                    }
                    i15 = i14;
                }
                if (i15 > 0) {
                }
                if (z3) {
                    if (i28 > 0) {
                        bigIntegerMultiply = bigIntegerMultiply.shiftLeft(i28);
                    }
                    i32 = i11;
                    if (i22 != 0) {
                        bigIntegerMultiply2 = bigIntegerMultiply.shiftLeft(i32);
                    } else {
                        bigIntegerMultiply2 = bigIntegerMultiply;
                    }
                    i33 = i32;
                    while (true) {
                        BigInteger[] bigIntegerArrDivideAndRemainder3 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                        bigInteger = bigIntegerArrDivideAndRemainder3[i32];
                        cIntValue2 = (char) (bigIntegerArrDivideAndRemainder3[0].intValue() + 48);
                        iCompareTo2 = bigInteger.compareTo(bigIntegerMultiply);
                        bigIntegerSubtract = bigIntegerValueOf.subtract(bigIntegerMultiply2);
                        if (bigIntegerSubtract.signum() <= 0) {
                            iCompareTo3 = 1;
                        } else {
                            iCompareTo3 = bigInteger.compareTo(bigIntegerSubtract);
                        }
                        if (iCompareTo3 != 0) {
                        }
                        if (iCompareTo2 >= 0) {
                        }
                        if (iCompareTo3 <= 0) {
                            i34 = 1;
                        } else {
                            iCompareTo4 = bigInteger.shiftLeft(1).compareTo(bigIntegerValueOf);
                            if (iCompareTo4 > 0) {
                                c2 = (char) (cIntValue2 + 1);
                                if (cIntValue2 == '9') {
                                    sb.append('9');
                                    if (roundOff(sb)) {
                                        i55++;
                                        sb.append('1');
                                    }
                                    return i55 + 1;
                                }
                                i34 = 1;
                                cIntValue2 = c2;
                            } else if (iCompareTo4 != 0) {
                                if ((cIntValue2 & 1) != 1) {
                                }
                                c2 = (char) (cIntValue2 + 1);
                                if (cIntValue2 == '9') {
                                    sb.append('9');
                                    if (roundOff(sb)) {
                                        i55++;
                                        sb.append('1');
                                    }
                                    return i55 + 1;
                                }
                                i34 = 1;
                                cIntValue2 = c2;
                            } else {
                                i34 = 1;
                            }
                        }
                        sb.append(cIntValue2);
                        return i55 + i34;
                        i33++;
                        i32 = 1;
                    }
                } else {
                    i30 = i11;
                    i31 = i30;
                    while (true) {
                        BigInteger[] bigIntegerArrDivideAndRemainder4 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                        bigInteger = bigIntegerArrDivideAndRemainder4[i30];
                        cIntValue = (char) (bigIntegerArrDivideAndRemainder4[0].intValue() + 48);
                        sb.append(cIntValue);
                        if (i31 >= i15) {
                            break;
                            break;
                        }
                        i31++;
                        bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
                    }
                    cIntValue2 = cIntValue;
                }
                iCompareTo = bigInteger.shiftLeft(i30).compareTo(bigIntegerValueOf);
                if (iCompareTo <= 0) {
                    if (roundOff(sb)) {
                        sb.append('1');
                        return i55 + 2;
                    }
                } else if (roundOff(sb)) {
                    sb.append('1');
                    return i55 + 2;
                }
                return i55 + 1;
            }
            i44 = i55;
            i15 = i12;
            i45 = i43;
            i46 = 0;
            double d110 = (((double) i45) * d3) + 7.0d;
            word2 = setWord0(d110, word0(d110) - 54525952);
            if (i15 == 0) {
                d3 -= 5.0d;
                if (d3 > word2) {
                    sb.append('1');
                    return i44 + 2;
                }
                if (d3 < (-word2)) {
                    sb.setLength(0);
                    sb.append('0');
                    return i11;
                }
                i46 = i11;
            }
            if (i46 == 0) {
                if (z3) {
                    d6 = (0.5d / tens[i15 - 1]) - word2;
                    d7 = d3;
                    i49 = 0;
                    while (true) {
                        long j4 = (long) d7;
                        d8 = d6;
                        d9 = d7 - j4;
                        sb.append((char) (j4 + 48));
                        if (d9 < d8) {
                            return i44 + 1;
                        }
                        if (1.0d - d9 < d8) {
                            do {
                                cCharAt2 = sb.charAt(sb.length() - 1);
                                sb.setLength(sb.length() - 1);
                                if (cCharAt2 != '9') {
                                    c5 = cCharAt2;
                                    i50 = i44;
                                }
                                sb.append((char) (c5 + 1));
                                return i50 + 1;
                            } while (sb.length() != 0);
                            i50 = i44 + 1;
                            c5 = '0';
                            sb.append((char) (c5 + 1));
                            return i50 + 1;
                        }
                        i51 = i49 + 1;
                        if (i51 >= i15) {
                            d3 = d9;
                            break;
                        }
                        d7 = d9 * 10.0d;
                        d6 = d8 * 10.0d;
                        i49 = i51;
                    }
                } else {
                    d4 = word2 * tens[i15 - 1];
                    i47 = i11;
                    d5 = d3;
                    while (true) {
                        long j5 = (long) d5;
                        d3 = d5 - j5;
                        sb.append((char) (j5 + 48));
                        if (i47 == i15) {
                            break;
                            break;
                        }
                        i47++;
                        d5 = d3 * 10.0d;
                    }
                    if (d3 > d4 + 0.5d) {
                        do {
                            cCharAt = sb.charAt(sb.length() - 1);
                            sb.setLength(sb.length() - 1);
                            if (cCharAt != '9') {
                                c4 = cCharAt;
                                i48 = i44;
                            }
                            sb.append((char) (c4 + 1));
                            return i48 + 1;
                        } while (sb.length() != 0);
                        i48 = i44 + 1;
                        c4 = '0';
                        sb.append((char) (c4 + 1));
                        return i48 + 1;
                    }
                    if (d3 < 0.5d - d4) {
                        stripTrailingZeroes(sb);
                        return i44 + 1;
                    }
                }
                i46 = i11;
            } else {
                i8 = i8;
            }
            c = 0;
            if (i46 != 0) {
                sb.setLength(0);
            } else {
                i55 = i44;
                d2 = d3;
            }
            i16 = iArr[c];
            if (i16 < 0) {
            }
            if (z3) {
                if (i52 < 2) {
                    if (z6) {
                        i41 = i16 + 1075;
                    } else {
                        i41 = 54 - iArr2[0];
                    }
                    i19 = i6;
                    i17 = i8;
                } else {
                    i38 = i15 - 1;
                    i39 = i8;
                    if (i39 >= i38) {
                        i40 = i39 - i38;
                    } else {
                        int i68 = i38 - i39;
                        i9 += i68;
                        i39 += i68;
                        i40 = 0;
                    }
                    if (i15 < 0) {
                        i19 = i6 - i15;
                        i8 = i39;
                        i17 = i40;
                        i41 = 0;
                    } else {
                        i8 = i39;
                        i19 = i6;
                        i17 = i40;
                        i41 = i15;
                    }
                }
                i20 = i6 + i41;
                i7 += i41;
                bigIntegerMultiply = BigInteger.valueOf(1L);
                i18 = i9;
                i21 = i8;
            } else {
                i17 = i8;
                bigIntegerMultiply = null;
                i18 = i9;
                i19 = i6;
                i20 = i19;
                i21 = i17;
            }
            if (i19 > 0) {
                if (i19 < i7) {
                    i37 = i19;
                } else {
                    i37 = i7;
                }
                i20 -= i37;
                i19 -= i37;
                i7 -= i37;
            }
            if (i21 > 0) {
                if (z3) {
                    if (i17 > 0) {
                        bigIntegerMultiply = pow5mult(bigIntegerMultiply, i17);
                        bigIntegerD2b = bigIntegerMultiply.multiply(bigIntegerD2b);
                    }
                    i36 = i21 - i17;
                    if (i36 != 0) {
                        bigIntegerD2b = pow5mult(bigIntegerD2b, i36);
                    }
                } else {
                    bigIntegerD2b = pow5mult(bigIntegerD2b, i21);
                }
            }
            bigIntegerValueOf = BigInteger.valueOf(1L);
            if (i18 > 0) {
                bigIntegerValueOf = pow5mult(bigIntegerValueOf, i18);
            }
            if (i52 < 2) {
                i22 = 0;
            } else {
                i22 = 0;
            }
            byteArray = bigIntegerValueOf.toByteArray();
            i23 = 4;
            i24 = 0;
            i25 = 0;
            while (i24 < i23) {
                i35 = i25 << 8;
                int i69 = i19;
                if (i24 < byteArray.length) {
                    i25 = (byteArray[i24] & 255) | i35;
                } else {
                    i25 = i35;
                }
                i24++;
                i23 = 4;
                i19 = i69;
            }
            i26 = i19;
            if (i18 != 0) {
                iHi0bits = 32 - hi0bits(i25);
            } else {
                iHi0bits = i11;
            }
            i27 = (iHi0bits + i7) & 31;
            if (i27 != 0) {
                i27 = 32 - i27;
            }
            if (i27 <= 4) {
                if (i27 < 4) {
                    i29 = i27 + 28;
                } else {
                    i28 = i26;
                }
                if (i20 > 0) {
                    bigIntegerD2b = bigIntegerD2b.shiftLeft(i20);
                }
                if (i7 > 0) {
                    bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i7);
                }
                if (i5 != 0) {
                    i55--;
                    bigIntegerD2b = bigIntegerD2b.multiply(BigInteger.valueOf(10L));
                    if (z3) {
                        bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
                    }
                    i15 = i14;
                }
                if (i15 > 0) {
                }
                if (z3) {
                    if (i28 > 0) {
                        bigIntegerMultiply = bigIntegerMultiply.shiftLeft(i28);
                    }
                    i32 = i11;
                    if (i22 != 0) {
                        bigIntegerMultiply2 = bigIntegerMultiply.shiftLeft(i32);
                    } else {
                        bigIntegerMultiply2 = bigIntegerMultiply;
                    }
                    i33 = i32;
                    while (true) {
                        BigInteger[] bigIntegerArrDivideAndRemainder5 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                        bigInteger = bigIntegerArrDivideAndRemainder5[i32];
                        cIntValue2 = (char) (bigIntegerArrDivideAndRemainder5[0].intValue() + 48);
                        iCompareTo2 = bigInteger.compareTo(bigIntegerMultiply);
                        bigIntegerSubtract = bigIntegerValueOf.subtract(bigIntegerMultiply2);
                        if (bigIntegerSubtract.signum() <= 0) {
                            iCompareTo3 = 1;
                        } else {
                            iCompareTo3 = bigInteger.compareTo(bigIntegerSubtract);
                        }
                        if (iCompareTo3 != 0) {
                        }
                        if (iCompareTo2 >= 0) {
                        }
                        if (iCompareTo3 <= 0) {
                            i34 = 1;
                        } else {
                            iCompareTo4 = bigInteger.shiftLeft(1).compareTo(bigIntegerValueOf);
                            if (iCompareTo4 > 0) {
                                c2 = (char) (cIntValue2 + 1);
                                if (cIntValue2 == '9') {
                                    sb.append('9');
                                    if (roundOff(sb)) {
                                        i55++;
                                        sb.append('1');
                                    }
                                    return i55 + 1;
                                }
                                i34 = 1;
                                cIntValue2 = c2;
                            } else if (iCompareTo4 != 0) {
                                if ((cIntValue2 & 1) != 1) {
                                }
                                c2 = (char) (cIntValue2 + 1);
                                if (cIntValue2 == '9') {
                                    sb.append('9');
                                    if (roundOff(sb)) {
                                        i55++;
                                        sb.append('1');
                                    }
                                    return i55 + 1;
                                }
                                i34 = 1;
                                cIntValue2 = c2;
                            } else {
                                i34 = 1;
                            }
                        }
                        sb.append(cIntValue2);
                        return i55 + i34;
                        i33++;
                        i32 = 1;
                    }
                } else {
                    i30 = i11;
                    i31 = i30;
                    while (true) {
                        BigInteger[] bigIntegerArrDivideAndRemainder6 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                        bigInteger = bigIntegerArrDivideAndRemainder6[i30];
                        cIntValue = (char) (bigIntegerArrDivideAndRemainder6[0].intValue() + 48);
                        sb.append(cIntValue);
                        if (i31 >= i15) {
                            break;
                            break;
                        }
                        i31++;
                        bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
                    }
                    cIntValue2 = cIntValue;
                }
                iCompareTo = bigInteger.shiftLeft(i30).compareTo(bigIntegerValueOf);
                if (iCompareTo <= 0) {
                    if (roundOff(sb)) {
                        sb.append('1');
                        return i55 + 2;
                    }
                } else if (roundOff(sb)) {
                    sb.append('1');
                    return i55 + 2;
                }
                return i55 + 1;
            }
            i29 = i27 - 4;
            i20 += i29;
            i7 += i29;
            i28 = i26 + i29;
            if (i20 > 0) {
                bigIntegerD2b = bigIntegerD2b.shiftLeft(i20);
            }
            if (i7 > 0) {
                bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i7);
            }
            if (i5 != 0) {
                i55--;
                bigIntegerD2b = bigIntegerD2b.multiply(BigInteger.valueOf(10L));
                if (z3) {
                    bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
                }
                i15 = i14;
            }
            if (i15 > 0) {
            }
            if (z3) {
                if (i28 > 0) {
                    bigIntegerMultiply = bigIntegerMultiply.shiftLeft(i28);
                }
                i32 = i11;
                if (i22 != 0) {
                    bigIntegerMultiply2 = bigIntegerMultiply.shiftLeft(i32);
                } else {
                    bigIntegerMultiply2 = bigIntegerMultiply;
                }
                i33 = i32;
                while (true) {
                    BigInteger[] bigIntegerArrDivideAndRemainder7 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                    bigInteger = bigIntegerArrDivideAndRemainder7[i32];
                    cIntValue2 = (char) (bigIntegerArrDivideAndRemainder7[0].intValue() + 48);
                    iCompareTo2 = bigInteger.compareTo(bigIntegerMultiply);
                    bigIntegerSubtract = bigIntegerValueOf.subtract(bigIntegerMultiply2);
                    if (bigIntegerSubtract.signum() <= 0) {
                        iCompareTo3 = 1;
                    } else {
                        iCompareTo3 = bigInteger.compareTo(bigIntegerSubtract);
                    }
                    if (iCompareTo3 != 0) {
                    }
                    if (iCompareTo2 >= 0) {
                    }
                    if (iCompareTo3 <= 0) {
                        i34 = 1;
                    } else {
                        iCompareTo4 = bigInteger.shiftLeft(1).compareTo(bigIntegerValueOf);
                        if (iCompareTo4 > 0) {
                            c2 = (char) (cIntValue2 + 1);
                            if (cIntValue2 == '9') {
                                sb.append('9');
                                if (roundOff(sb)) {
                                    i55++;
                                    sb.append('1');
                                }
                                return i55 + 1;
                            }
                            i34 = 1;
                            cIntValue2 = c2;
                        } else if (iCompareTo4 != 0) {
                            if ((cIntValue2 & 1) != 1) {
                            }
                            c2 = (char) (cIntValue2 + 1);
                            if (cIntValue2 == '9') {
                                sb.append('9');
                                if (roundOff(sb)) {
                                    i55++;
                                    sb.append('1');
                                }
                                return i55 + 1;
                            }
                            i34 = 1;
                            cIntValue2 = c2;
                        } else {
                            i34 = 1;
                        }
                    }
                    sb.append(cIntValue2);
                    return i55 + i34;
                    i33++;
                    i32 = 1;
                }
            } else {
                i30 = i11;
                i31 = i30;
                while (true) {
                    BigInteger[] bigIntegerArrDivideAndRemainder8 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                    bigInteger = bigIntegerArrDivideAndRemainder8[i30];
                    cIntValue = (char) (bigIntegerArrDivideAndRemainder8[0].intValue() + 48);
                    sb.append(cIntValue);
                    if (i31 >= i15) {
                        break;
                        break;
                    }
                    i31++;
                    bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
                }
                cIntValue2 = cIntValue;
            }
            iCompareTo = bigInteger.shiftLeft(i30).compareTo(bigIntegerValueOf);
            if (iCompareTo <= 0) {
                if (roundOff(sb)) {
                    sb.append('1');
                    return i55 + 2;
                }
            } else if (roundOff(sb)) {
                sb.append('1');
                return i55 + 2;
            }
            return i55 + 1;
        }
        iArr = iArr;
        i5 = i5;
        i6 = i6;
        i8 = i8;
        c = 0;
        i15 = i12;
        i16 = iArr[c];
        if (i16 < 0) {
        }
        if (z3) {
            if (i52 < 2) {
                if (z6) {
                    i41 = i16 + 1075;
                } else {
                    i41 = 54 - iArr2[0];
                }
                i19 = i6;
                i17 = i8;
            } else {
                i38 = i15 - 1;
                i39 = i8;
                if (i39 >= i38) {
                    i40 = i39 - i38;
                } else {
                    int i610 = i38 - i39;
                    i9 += i610;
                    i39 += i610;
                    i40 = 0;
                }
                if (i15 < 0) {
                    i19 = i6 - i15;
                    i8 = i39;
                    i17 = i40;
                    i41 = 0;
                } else {
                    i8 = i39;
                    i19 = i6;
                    i17 = i40;
                    i41 = i15;
                }
            }
            i20 = i6 + i41;
            i7 += i41;
            bigIntegerMultiply = BigInteger.valueOf(1L);
            i18 = i9;
            i21 = i8;
        } else {
            i17 = i8;
            bigIntegerMultiply = null;
            i18 = i9;
            i19 = i6;
            i20 = i19;
            i21 = i17;
        }
        if (i19 > 0) {
            if (i19 < i7) {
                i37 = i19;
            } else {
                i37 = i7;
            }
            i20 -= i37;
            i19 -= i37;
            i7 -= i37;
        }
        if (i21 > 0) {
            if (z3) {
                if (i17 > 0) {
                    bigIntegerMultiply = pow5mult(bigIntegerMultiply, i17);
                    bigIntegerD2b = bigIntegerMultiply.multiply(bigIntegerD2b);
                }
                i36 = i21 - i17;
                if (i36 != 0) {
                    bigIntegerD2b = pow5mult(bigIntegerD2b, i36);
                }
            } else {
                bigIntegerD2b = pow5mult(bigIntegerD2b, i21);
            }
        }
        bigIntegerValueOf = BigInteger.valueOf(1L);
        if (i18 > 0) {
            bigIntegerValueOf = pow5mult(bigIntegerValueOf, i18);
        }
        if (i52 < 2) {
            i22 = 0;
        } else {
            i22 = 0;
        }
        byteArray = bigIntegerValueOf.toByteArray();
        i23 = 4;
        i24 = 0;
        i25 = 0;
        while (i24 < i23) {
            i35 = i25 << 8;
            int i611 = i19;
            if (i24 < byteArray.length) {
                i25 = (byteArray[i24] & 255) | i35;
            } else {
                i25 = i35;
            }
            i24++;
            i23 = 4;
            i19 = i611;
        }
        i26 = i19;
        if (i18 != 0) {
            iHi0bits = 32 - hi0bits(i25);
        } else {
            iHi0bits = i11;
        }
        i27 = (iHi0bits + i7) & 31;
        if (i27 != 0) {
            i27 = 32 - i27;
        }
        if (i27 <= 4) {
            if (i27 < 4) {
                i29 = i27 + 28;
            } else {
                i28 = i26;
            }
            if (i20 > 0) {
                bigIntegerD2b = bigIntegerD2b.shiftLeft(i20);
            }
            if (i7 > 0) {
                bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i7);
            }
            if (i5 != 0) {
                i55--;
                bigIntegerD2b = bigIntegerD2b.multiply(BigInteger.valueOf(10L));
                if (z3) {
                    bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
                }
                i15 = i14;
            }
            if (i15 > 0) {
            }
            if (z3) {
                if (i28 > 0) {
                    bigIntegerMultiply = bigIntegerMultiply.shiftLeft(i28);
                }
                i32 = i11;
                if (i22 != 0) {
                    bigIntegerMultiply2 = bigIntegerMultiply.shiftLeft(i32);
                } else {
                    bigIntegerMultiply2 = bigIntegerMultiply;
                }
                i33 = i32;
                while (true) {
                    BigInteger[] bigIntegerArrDivideAndRemainder9 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                    bigInteger = bigIntegerArrDivideAndRemainder9[i32];
                    cIntValue2 = (char) (bigIntegerArrDivideAndRemainder9[0].intValue() + 48);
                    iCompareTo2 = bigInteger.compareTo(bigIntegerMultiply);
                    bigIntegerSubtract = bigIntegerValueOf.subtract(bigIntegerMultiply2);
                    if (bigIntegerSubtract.signum() <= 0) {
                        iCompareTo3 = 1;
                    } else {
                        iCompareTo3 = bigInteger.compareTo(bigIntegerSubtract);
                    }
                    if (iCompareTo3 != 0) {
                    }
                    if (iCompareTo2 >= 0) {
                    }
                    if (iCompareTo3 <= 0) {
                        i34 = 1;
                    } else {
                        iCompareTo4 = bigInteger.shiftLeft(1).compareTo(bigIntegerValueOf);
                        if (iCompareTo4 > 0) {
                            c2 = (char) (cIntValue2 + 1);
                            if (cIntValue2 == '9') {
                                sb.append('9');
                                if (roundOff(sb)) {
                                    i55++;
                                    sb.append('1');
                                }
                                return i55 + 1;
                            }
                            i34 = 1;
                            cIntValue2 = c2;
                        } else if (iCompareTo4 != 0) {
                            if ((cIntValue2 & 1) != 1) {
                            }
                            c2 = (char) (cIntValue2 + 1);
                            if (cIntValue2 == '9') {
                                sb.append('9');
                                if (roundOff(sb)) {
                                    i55++;
                                    sb.append('1');
                                }
                                return i55 + 1;
                            }
                            i34 = 1;
                            cIntValue2 = c2;
                        } else {
                            i34 = 1;
                        }
                    }
                    sb.append(cIntValue2);
                    return i55 + i34;
                    i33++;
                    i32 = 1;
                }
            } else {
                i30 = i11;
                i31 = i30;
                while (true) {
                    BigInteger[] bigIntegerArrDivideAndRemainder10 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                    bigInteger = bigIntegerArrDivideAndRemainder10[i30];
                    cIntValue = (char) (bigIntegerArrDivideAndRemainder10[0].intValue() + 48);
                    sb.append(cIntValue);
                    if (i31 >= i15) {
                        break;
                        break;
                    }
                    i31++;
                    bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
                }
                cIntValue2 = cIntValue;
            }
            iCompareTo = bigInteger.shiftLeft(i30).compareTo(bigIntegerValueOf);
            if (iCompareTo <= 0) {
                if (roundOff(sb)) {
                    sb.append('1');
                    return i55 + 2;
                }
            } else if (roundOff(sb)) {
                sb.append('1');
                return i55 + 2;
            }
            return i55 + 1;
        }
        i29 = i27 - 4;
        i20 += i29;
        i7 += i29;
        i28 = i26 + i29;
        if (i20 > 0) {
            bigIntegerD2b = bigIntegerD2b.shiftLeft(i20);
        }
        if (i7 > 0) {
            bigIntegerValueOf = bigIntegerValueOf.shiftLeft(i7);
        }
        if (i5 != 0) {
            i55--;
            bigIntegerD2b = bigIntegerD2b.multiply(BigInteger.valueOf(10L));
            if (z3) {
                bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.valueOf(10L));
            }
            i15 = i14;
        }
        if (i15 > 0) {
        }
        if (z3) {
            if (i28 > 0) {
                bigIntegerMultiply = bigIntegerMultiply.shiftLeft(i28);
            }
            i32 = i11;
            if (i22 != 0) {
                bigIntegerMultiply2 = bigIntegerMultiply.shiftLeft(i32);
            } else {
                bigIntegerMultiply2 = bigIntegerMultiply;
            }
            i33 = i32;
            while (true) {
                BigInteger[] bigIntegerArrDivideAndRemainder11 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                bigInteger = bigIntegerArrDivideAndRemainder11[i32];
                cIntValue2 = (char) (bigIntegerArrDivideAndRemainder11[0].intValue() + 48);
                iCompareTo2 = bigInteger.compareTo(bigIntegerMultiply);
                bigIntegerSubtract = bigIntegerValueOf.subtract(bigIntegerMultiply2);
                if (bigIntegerSubtract.signum() <= 0) {
                    iCompareTo3 = 1;
                } else {
                    iCompareTo3 = bigInteger.compareTo(bigIntegerSubtract);
                }
                if (iCompareTo3 != 0) {
                }
                if (iCompareTo2 >= 0) {
                }
                if (iCompareTo3 <= 0) {
                    i34 = 1;
                } else {
                    iCompareTo4 = bigInteger.shiftLeft(1).compareTo(bigIntegerValueOf);
                    if (iCompareTo4 > 0) {
                        c2 = (char) (cIntValue2 + 1);
                        if (cIntValue2 == '9') {
                            sb.append('9');
                            if (roundOff(sb)) {
                                i55++;
                                sb.append('1');
                            }
                            return i55 + 1;
                        }
                        i34 = 1;
                        cIntValue2 = c2;
                    } else if (iCompareTo4 != 0) {
                        if ((cIntValue2 & 1) != 1) {
                        }
                        c2 = (char) (cIntValue2 + 1);
                        if (cIntValue2 == '9') {
                            sb.append('9');
                            if (roundOff(sb)) {
                                i55++;
                                sb.append('1');
                            }
                            return i55 + 1;
                        }
                        i34 = 1;
                        cIntValue2 = c2;
                    } else {
                        i34 = 1;
                    }
                }
                sb.append(cIntValue2);
                return i55 + i34;
                i33++;
                i32 = 1;
            }
        } else {
            i30 = i11;
            i31 = i30;
            while (true) {
                BigInteger[] bigIntegerArrDivideAndRemainder12 = bigIntegerD2b.divideAndRemainder(bigIntegerValueOf);
                bigInteger = bigIntegerArrDivideAndRemainder12[i30];
                cIntValue = (char) (bigIntegerArrDivideAndRemainder12[0].intValue() + 48);
                sb.append(cIntValue);
                if (i31 >= i15) {
                    break;
                    break;
                }
                i31++;
                bigIntegerD2b = bigInteger.multiply(BigInteger.valueOf(10L));
            }
            cIntValue2 = cIntValue;
        }
        iCompareTo = bigInteger.shiftLeft(i30).compareTo(bigIntegerValueOf);
        if (iCompareTo <= 0) {
            if (roundOff(sb)) {
                sb.append('1');
                return i55 + 2;
            }
        } else if (roundOff(sb)) {
            sb.append('1');
            return i55 + 2;
        }
        return i55 + 1;
    }

    private static void stripTrailingZeroes(StringBuilder sb) {
        int length = sb.length();
        while (true) {
            int i = length - 1;
            if (length <= 0 || sb.charAt(i) != '0') {
                break;
            } else {
                length = i;
            }
        }
        sb.setLength(length);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0057  */
    static void JS_dtostr(StringBuilder sb, int i, int i2, double d) {
        boolean z;
        boolean[] zArr = new boolean[1];
        if (i == 2 && (d >= 1.0E21d || d <= -1.0E21d)) {
            i = 0;
        }
        int i3 = i2;
        int iJS_dtoa = JS_dtoa(d, dtoaModes[i], i >= 2, i3, zArr, sb);
        int length = sb.length();
        if (iJS_dtoa != 9999) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                z = false;
                                i3 = 0;
                            } else if (iJS_dtoa < -5 || iJS_dtoa > i3) {
                            }
                        }
                    } else if (i3 >= 0) {
                        i3 = iJS_dtoa + i3;
                    } else {
                        i3 = iJS_dtoa;
                    }
                    z = false;
                } else {
                    i3 = 0;
                }
                z = true;
            } else if (iJS_dtoa < -5 || iJS_dtoa > 21) {
                z = true;
                i3 = 0;
            } else {
                i3 = iJS_dtoa;
                z = false;
            }
            if (length < i3) {
                do {
                    sb.append('0');
                } while (sb.length() != i3);
                length = i3;
            }
            if (z) {
                if (length != 1) {
                    sb.insert(1, '.');
                }
                sb.append('e');
                int i4 = iJS_dtoa - 1;
                if (i4 >= 0) {
                    sb.append('+');
                }
                sb.append(i4);
            } else if (iJS_dtoa != length) {
                if (iJS_dtoa > 0) {
                    sb.insert(iJS_dtoa, '.');
                } else {
                    for (int i5 = 0; i5 < 1 - iJS_dtoa; i5++) {
                        sb.insert(0, '0');
                    }
                    sb.insert(1, '.');
                }
            }
        }
        if (zArr[0]) {
            if (word0(d) == Integer.MIN_VALUE && word1(d) == 0) {
                return;
            }
            if ((word0(d) & Exp_mask) != Exp_mask || (word1(d) == 0 && (word0(d) & 1048575) == 0)) {
                sb.insert(0, '-');
            }
        }
    }
}
