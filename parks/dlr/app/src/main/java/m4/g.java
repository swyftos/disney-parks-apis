package m4;

import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class g {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f19372b;

        a() {
        }
    }

    private static void a(ArrayList<b> arrayList, char c6, float[] fArr) {
        arrayList.add(new b(c6, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            if (bVarArr[i6].f19373a != bVarArr2[i6].f19373a || bVarArr[i6].f19374b.length != bVarArr2[i6].f19374b.length) {
                return false;
            }
        }
        return true;
    }

    static float[] c(float[] fArr, int i6, int i7) {
        if (i6 > i7) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i6 < 0 || i6 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i8 = i7 - i6;
        int iMin = Math.min(i8, length - i6);
        float[] fArr2 = new float[i8];
        System.arraycopy(fArr, i6, fArr2, 0, iMin);
        return fArr2;
    }

    public static b[] d(String str) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        int i7 = 1;
        while (i7 < str.length()) {
            int i8 = i(str, i7);
            String strTrim = str.substring(i6, i8).trim();
            if (!strTrim.isEmpty()) {
                a(arrayList, strTrim.charAt(0), h(strTrim));
            }
            i6 = i8;
            i7 = i8 + 1;
        }
        if (i7 - i6 == 1 && i6 < str.length()) {
            a(arrayList, str.charAt(i6), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    public static Path e(String str) {
        Path path = new Path();
        try {
            b.h(d(str), path);
            return path;
        } catch (RuntimeException e6) {
            throw new RuntimeException("Error in parsing " + str, e6);
        }
    }

    public static b[] f(b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            bVarArr2[i6] = new b(bVarArr[i6]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    private static void g(String str, int i6, a aVar) {
        aVar.f19372b = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        for (int i7 = i6; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == ' ') {
                z5 = false;
                z7 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z5 = false;
                        z7 = true;
                        break;
                    case '-':
                        if (i7 == i6 || z5) {
                            z5 = false;
                        } else {
                            aVar.f19372b = true;
                            z5 = false;
                            z7 = true;
                        }
                        break;
                    case '.':
                        if (z6) {
                            aVar.f19372b = true;
                            z5 = false;
                            z7 = true;
                        } else {
                            z5 = false;
                            z6 = true;
                        }
                        break;
                    default:
                        z5 = false;
                        break;
                }
            } else {
                z5 = true;
            }
            if (z7) {
                aVar.f19371a = i7;
            }
        }
        aVar.f19371a = i7;
    }

    private static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i6 = 1;
            int i7 = 0;
            while (i6 < length) {
                g(str, i6, aVar);
                int i8 = aVar.f19371a;
                if (i6 < i8) {
                    fArr[i7] = Float.parseFloat(str.substring(i6, i8));
                    i7++;
                }
                i6 = aVar.f19372b ? i8 : i8 + 1;
            }
            return c(fArr, 0, i7);
        } catch (NumberFormatException e6) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e6);
        }
    }

    private static int i(String str, int i6) {
        while (i6 < str.length()) {
            char cCharAt = str.charAt(i6);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i6++;
        }
        return i6;
    }

    public static void j(b[] bVarArr, Path path) {
        float[] fArr = new float[6];
        char c6 = 'm';
        for (b bVar : bVarArr) {
            b.e(path, fArr, c6, bVar.f19373a, bVar.f19374b);
            c6 = bVar.f19373a;
        }
    }

    public static void k(b[] bVarArr, b[] bVarArr2) {
        for (int i6 = 0; i6 < bVarArr2.length; i6++) {
            bVarArr[i6].f19373a = bVarArr2[i6].f19373a;
            for (int i7 = 0; i7 < bVarArr2[i6].f19374b.length; i7++) {
                bVarArr[i6].f19374b[i7] = bVarArr2[i6].f19374b[i7];
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f19373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f19374b;

        b(char c6, float[] fArr) {
            this.f19373a = c6;
            this.f19374b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void e(Path path, float[] fArr, char c6, char c7, float[] fArr2) {
            int i6;
            int i7;
            boolean z5;
            boolean z6;
            char c8;
            char c9;
            int i8;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            Path path2 = path;
            boolean z7 = false;
            float f19 = fArr[0];
            boolean z8 = true;
            float f20 = fArr[1];
            char c10 = 2;
            float f21 = fArr[2];
            char c11 = 3;
            float f22 = fArr[3];
            float f23 = fArr[4];
            float f24 = fArr[5];
            switch (c7) {
                case 'A':
                case 'a':
                    i6 = 7;
                    i7 = i6;
                    break;
                case 'C':
                case 'c':
                    i6 = 6;
                    i7 = i6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i7 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i7 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i7 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f23, f24);
                    f19 = f23;
                    f21 = f19;
                    f20 = f24;
                    f22 = f20;
                    i7 = 2;
                    break;
            }
            float f25 = f19;
            float f26 = f20;
            float f27 = f23;
            float f28 = f24;
            int i9 = 0;
            char c12 = c6;
            while (i9 < fArr2.length) {
                if (c7 == 'A') {
                    z5 = z7;
                    z6 = z8;
                    c8 = c10;
                    c9 = c11;
                    i8 = i9;
                    int i10 = i8 + 5;
                    int i11 = i8 + 6;
                    g(path, f25, f26, fArr2[i10], fArr2[i11], fArr2[i8], fArr2[i8 + 1], fArr2[i8 + 2], fArr2[i8 + 3] != 0.0f ? z6 : z5, fArr2[i8 + 4] != 0 ? z6 : z5);
                    f21 = fArr2[i10];
                    f25 = f21;
                    f22 = fArr2[i11];
                    f26 = f22;
                } else if (c7 == 'C') {
                    z5 = z7;
                    z6 = z8;
                    c8 = c10;
                    c9 = c11;
                    i8 = i9;
                    int i12 = i8 + 2;
                    int i13 = i8 + 3;
                    int i14 = i8 + 4;
                    int i15 = i8 + 5;
                    path2.cubicTo(fArr2[i8], fArr2[i8 + 1], fArr2[i12], fArr2[i13], fArr2[i14], fArr2[i15]);
                    float f29 = fArr2[i14];
                    float f30 = fArr2[i15];
                    float f31 = fArr2[i12];
                    float f32 = fArr2[i13];
                    f25 = f29;
                    f26 = f30;
                    f22 = f32;
                    f21 = f31;
                } else if (c7 != 'H') {
                    if (c7 != 'Q') {
                        z5 = z7;
                        if (c7 == 'V') {
                            z6 = z8;
                            c8 = c10;
                            c9 = c11;
                            i8 = i9;
                            path2.lineTo(f25, fArr2[i8]);
                            f8 = fArr2[i8];
                        } else if (c7 != 'a') {
                            if (c7 != 'c') {
                                z6 = z8;
                                if (c7 != 'h') {
                                    if (c7 != 'q') {
                                        c8 = c10;
                                        if (c7 != 'v') {
                                            if (c7 != 'L') {
                                                if (c7 != 'M') {
                                                    c9 = c11;
                                                    if (c7 == 'S') {
                                                        if (c12 == 'c' || c12 == 's' || c12 == 'C' || c12 == 'S') {
                                                            f25 = (f25 * 2.0f) - f21;
                                                            f26 = (f26 * 2.0f) - f22;
                                                        }
                                                        float f33 = f25;
                                                        float f34 = f26;
                                                        int i16 = i9 + 1;
                                                        int i17 = i9 + 2;
                                                        int i18 = i9 + 3;
                                                        path2.cubicTo(f33, f34, fArr2[i9], fArr2[i16], fArr2[i17], fArr2[i18]);
                                                        f6 = fArr2[i9];
                                                        f7 = fArr2[i16];
                                                        f25 = fArr2[i17];
                                                        f26 = fArr2[i18];
                                                        i8 = i9;
                                                    } else if (c7 == 'T') {
                                                        if (c12 == 'q' || c12 == 't' || c12 == 'Q' || c12 == 'T') {
                                                            f25 = (f25 * 2.0f) - f21;
                                                            f26 = (f26 * 2.0f) - f22;
                                                        }
                                                        int i19 = i9 + 1;
                                                        path2.quadTo(f25, f26, fArr2[i9], fArr2[i19]);
                                                        float f35 = fArr2[i9];
                                                        f8 = fArr2[i19];
                                                        f21 = f25;
                                                        f22 = f26;
                                                        i8 = i9;
                                                        f25 = f35;
                                                    } else if (c7 == 'l') {
                                                        int i20 = i9 + 1;
                                                        path2.rLineTo(fArr2[i9], fArr2[i20]);
                                                        f25 += fArr2[i9];
                                                        f12 = fArr2[i20];
                                                    } else if (c7 == 'm') {
                                                        float f36 = fArr2[i9];
                                                        f25 += f36;
                                                        float f37 = fArr2[i9 + 1];
                                                        f26 += f37;
                                                        if (i9 > 0) {
                                                            path2.rLineTo(f36, f37);
                                                        } else {
                                                            path2.rMoveTo(f36, f37);
                                                            f27 = f25;
                                                        }
                                                    } else if (c7 == 's') {
                                                        if (c12 == 'c' || c12 == 's' || c12 == 'C' || c12 == 'S') {
                                                            f15 = f26 - f22;
                                                            f16 = f25 - f21;
                                                        } else {
                                                            f16 = 0.0f;
                                                            f15 = 0.0f;
                                                        }
                                                        int i21 = i9 + 1;
                                                        int i22 = i9 + 2;
                                                        int i23 = i9 + 3;
                                                        path2.rCubicTo(f16, f15, fArr2[i9], fArr2[i21], fArr2[i22], fArr2[i23]);
                                                        f9 = fArr2[i9] + f25;
                                                        f10 = fArr2[i21] + f26;
                                                        f25 += fArr2[i22];
                                                        f11 = fArr2[i23];
                                                    } else if (c7 == 't') {
                                                        if (c12 == 'q' || c12 == 't' || c12 == 'Q' || c12 == 'T') {
                                                            f17 = f25 - f21;
                                                            f18 = f26 - f22;
                                                        } else {
                                                            f18 = 0.0f;
                                                            f17 = 0.0f;
                                                        }
                                                        int i24 = i9 + 1;
                                                        path2.rQuadTo(f17, f18, fArr2[i9], fArr2[i24]);
                                                        float f38 = f17 + f25;
                                                        float f39 = f18 + f26;
                                                        f25 += fArr2[i9];
                                                        f26 += fArr2[i24];
                                                        f22 = f39;
                                                        f21 = f38;
                                                    }
                                                } else {
                                                    c9 = c11;
                                                    f13 = fArr2[i9];
                                                    f14 = fArr2[i9 + 1];
                                                    if (i9 > 0) {
                                                        path2.lineTo(f13, f14);
                                                    } else {
                                                        path2.moveTo(f13, f14);
                                                        f25 = f13;
                                                        f27 = f25;
                                                        f26 = f14;
                                                    }
                                                }
                                                f28 = f26;
                                            } else {
                                                c9 = c11;
                                                int i25 = i9 + 1;
                                                path2.lineTo(fArr2[i9], fArr2[i25]);
                                                f13 = fArr2[i9];
                                                f14 = fArr2[i25];
                                            }
                                            f25 = f13;
                                            f26 = f14;
                                        } else {
                                            c9 = c11;
                                            path2.rLineTo(0.0f, fArr2[i9]);
                                            f12 = fArr2[i9];
                                        }
                                        f26 += f12;
                                    } else {
                                        c8 = c10;
                                        c9 = c11;
                                        int i26 = i9 + 1;
                                        int i27 = i9 + 2;
                                        int i28 = i9 + 3;
                                        path2.rQuadTo(fArr2[i9], fArr2[i26], fArr2[i27], fArr2[i28]);
                                        f9 = fArr2[i9] + f25;
                                        f10 = fArr2[i26] + f26;
                                        f25 += fArr2[i27];
                                        f11 = fArr2[i28];
                                    }
                                    f26 += f11;
                                    f21 = f9;
                                    f22 = f10;
                                } else {
                                    c8 = c10;
                                    c9 = c11;
                                    path2.rLineTo(fArr2[i9], 0.0f);
                                    f25 += fArr2[i9];
                                }
                            } else {
                                z6 = z8;
                                c8 = c10;
                                c9 = c11;
                                int i29 = i9 + 2;
                                int i30 = i9 + 3;
                                int i31 = i9 + 4;
                                int i32 = i9 + 5;
                                path2.rCubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i29], fArr2[i30], fArr2[i31], fArr2[i32]);
                                float f40 = fArr2[i29] + f25;
                                float f41 = fArr2[i30] + f26;
                                f25 += fArr2[i31];
                                f26 += fArr2[i32];
                                f21 = f40;
                                f22 = f41;
                            }
                            i8 = i9;
                        } else {
                            z6 = z8;
                            c8 = c10;
                            c9 = c11;
                            int i33 = i9 + 5;
                            int i34 = i9 + 6;
                            i8 = i9;
                            float f42 = f25;
                            g(path, f42, f26, fArr2[i33] + f25, fArr2[i34] + f26, fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f ? z6 : z5, fArr2[i9 + 4] != 0 ? z6 : z5);
                            f25 = f42 + fArr2[i33];
                            f26 += fArr2[i34];
                            f21 = f25;
                            f22 = f26;
                        }
                        f26 = f8;
                    } else {
                        z5 = z7;
                        z6 = z8;
                        c8 = c10;
                        c9 = c11;
                        i8 = i9;
                        int i35 = i8 + 1;
                        int i36 = i8 + 2;
                        int i37 = i8 + 3;
                        path2.quadTo(fArr2[i8], fArr2[i35], fArr2[i36], fArr2[i37]);
                        f6 = fArr2[i8];
                        f7 = fArr2[i35];
                        f25 = fArr2[i36];
                        f26 = fArr2[i37];
                    }
                    f21 = f6;
                    f22 = f7;
                } else {
                    z5 = z7;
                    z6 = z8;
                    c8 = c10;
                    c9 = c11;
                    i8 = i9;
                    path2.lineTo(fArr2[i8], f26);
                    f25 = fArr2[i8];
                }
                i9 = i8 + i7;
                path2 = path;
                c12 = c7;
                z7 = z5;
                z8 = z6;
                c10 = c8;
                c11 = c9;
            }
            fArr[z7 ? 1 : 0] = f25;
            fArr[z8 ? 1 : 0] = f26;
            fArr[c10] = f21;
            fArr[c11] = f22;
            fArr[4] = f27;
            fArr[5] = f28;
        }

        private static void f(Path path, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
            double d15 = d8;
            int iCeil = (int) Math.ceil(Math.abs((d14 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d12);
            double dSin = Math.sin(d12);
            double dCos2 = Math.cos(d13);
            double dSin2 = Math.sin(d13);
            double d16 = -d15;
            double d17 = d16 * dCos;
            double d18 = d9 * dSin;
            double d19 = (d17 * dSin2) - (d18 * dCos2);
            double d20 = d16 * dSin;
            double d21 = d9 * dCos;
            double d22 = (dSin2 * d20) + (dCos2 * d21);
            double d23 = d14 / ((double) iCeil);
            double d24 = d22;
            double d25 = d19;
            int i6 = 0;
            double d26 = d10;
            double d27 = d11;
            double d28 = d13;
            while (i6 < iCeil) {
                double d29 = d28 + d23;
                double dSin3 = Math.sin(d29);
                double dCos3 = Math.cos(d29);
                double d30 = (d6 + ((d15 * dCos) * dCos3)) - (d18 * dSin3);
                int i7 = i6;
                double d31 = d7 + (d8 * dSin * dCos3) + (d21 * dSin3);
                double d32 = (d17 * dSin3) - (d18 * dCos3);
                double d33 = (dSin3 * d20) + (dCos3 * d21);
                double d34 = d29 - d28;
                double dTan = Math.tan(d34 / 2.0d);
                double dSin4 = (Math.sin(d34) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d35 = d26 + (d25 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d35, (float) (d27 + (d24 * dSin4)), (float) (d30 - (dSin4 * d32)), (float) (d31 - (dSin4 * d33)), (float) d30, (float) d31);
                dSin = dSin;
                d23 = d23;
                d26 = d30;
                d20 = d20;
                d28 = d29;
                d24 = d33;
                dCos = dCos;
                d15 = d8;
                d27 = d31;
                i6 = i7 + 1;
                iCeil = iCeil;
                d25 = d32;
            }
        }

        private static void g(Path path, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z5, boolean z6) {
            double d6;
            double d7;
            double radians = Math.toRadians(f12);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d8 = f6;
            double d9 = f7;
            double d10 = f10;
            double d11 = ((d8 * dCos) + (d9 * dSin)) / d10;
            double d12 = f11;
            double d13 = ((((double) (-f6)) * dSin) + (d9 * dCos)) / d12;
            double d14 = f9;
            double d15 = ((((double) f8) * dCos) + (d14 * dSin)) / d10;
            double d16 = ((((double) (-f8)) * dSin) + (d14 * dCos)) / d12;
            double d17 = d11 - d15;
            double d18 = d13 - d16;
            double d19 = (d11 + d15) / 2.0d;
            double d20 = (d13 + d16) / 2.0d;
            double d21 = (d17 * d17) + (d18 * d18);
            if (d21 == 0.0d) {
                return;
            }
            double d22 = (1.0d / d21) - 0.25d;
            if (d22 < 0.0d) {
                float fSqrt = (float) (Math.sqrt(d21) / 1.99999d);
                g(path, f6, f7, f8, f9, f10 * fSqrt, fSqrt * f11, f12, z5, z6);
                return;
            }
            double dSqrt = Math.sqrt(d22);
            double d23 = d17 * dSqrt;
            double d24 = dSqrt * d18;
            if (z5 == z6) {
                d6 = d19 - d24;
                d7 = d20 + d23;
            } else {
                d6 = d19 + d24;
                d7 = d20 - d23;
            }
            double dAtan2 = Math.atan2(d13 - d7, d11 - d6);
            double dAtan3 = Math.atan2(d16 - d7, d15 - d6) - dAtan2;
            if (z6 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d25 = d6 * d10;
            double d26 = d7 * d12;
            f(path, (d25 * dCos) - (d26 * dSin), (d25 * dSin) + (d26 * dCos), d10, d12, d8, d9, radians, dAtan2, dAtan3);
        }

        @Deprecated
        public static void h(b[] bVarArr, Path path) {
            g.j(bVarArr, path);
        }

        b(b bVar) {
            this.f19373a = bVar.f19373a;
            float[] fArr = bVar.f19374b;
            this.f19374b = g.c(fArr, 0, fArr.length);
        }
    }
}
