package i4;

import android.graphics.Path;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class g {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f17358b;

        a() {
        }
    }

    private static void a(ArrayList<b> arrayList, char c7, float[] fArr) {
        arrayList.add(new b(c7, fArr));
    }

    public static boolean b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < bVarArr.length; i6++) {
            if (bVarArr[i6].f17359a != bVarArr2[i6].f17359a || bVarArr[i6].f17360b.length != bVarArr2[i6].f17360b.length) {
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
        } catch (RuntimeException e7) {
            throw new RuntimeException("Error in parsing " + str, e7);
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
        aVar.f17358b = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i7 = i6; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == ' ') {
                z6 = false;
                z8 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z6 = false;
                        z8 = true;
                        break;
                    case '-':
                        if (i7 == i6 || z6) {
                            z6 = false;
                        } else {
                            aVar.f17358b = true;
                            z6 = false;
                            z8 = true;
                        }
                        break;
                    case '.':
                        if (z7) {
                            aVar.f17358b = true;
                            z6 = false;
                            z8 = true;
                        } else {
                            z6 = false;
                            z7 = true;
                        }
                        break;
                    default:
                        z6 = false;
                        break;
                }
            } else {
                z6 = true;
            }
            if (z8) {
                aVar.f17357a = i7;
            }
        }
        aVar.f17357a = i7;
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
                int i8 = aVar.f17357a;
                if (i6 < i8) {
                    fArr[i7] = Float.parseFloat(str.substring(i6, i8));
                    i7++;
                }
                i6 = aVar.f17358b ? i8 : i8 + 1;
            }
            return c(fArr, 0, i7);
        } catch (NumberFormatException e7) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e7);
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
        char c7 = 'm';
        for (b bVar : bVarArr) {
            b.e(path, fArr, c7, bVar.f17359a, bVar.f17360b);
            c7 = bVar.f17359a;
        }
    }

    public static void k(b[] bVarArr, b[] bVarArr2) {
        for (int i6 = 0; i6 < bVarArr2.length; i6++) {
            bVarArr[i6].f17359a = bVarArr2[i6].f17359a;
            for (int i7 = 0; i7 < bVarArr2[i6].f17360b.length; i7++) {
                bVarArr[i6].f17360b[i7] = bVarArr2[i6].f17360b[i7];
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f17359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f17360b;

        b(char c7, float[] fArr) {
            this.f17359a = c7;
            this.f17360b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void e(Path path, float[] fArr, char c7, char c8, float[] fArr2) {
            int i6;
            int i7;
            boolean z6;
            boolean z7;
            char c9;
            char c10;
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
            boolean z8 = false;
            float f19 = fArr[0];
            boolean z9 = true;
            float f20 = fArr[1];
            char c11 = 2;
            float f21 = fArr[2];
            char c12 = 3;
            float f22 = fArr[3];
            float f23 = fArr[4];
            float f24 = fArr[5];
            switch (c8) {
                case BDLocation.TypeCacheLocation /* 65 */:
                case 'a':
                    i6 = 7;
                    i7 = i6;
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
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
                case LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED /* 113 */:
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
            char c13 = c7;
            while (i9 < fArr2.length) {
                if (c8 == 'A') {
                    z6 = z8;
                    z7 = z9;
                    c9 = c11;
                    c10 = c12;
                    i8 = i9;
                    int i10 = i8 + 5;
                    int i11 = i8 + 6;
                    g(path, f25, f26, fArr2[i10], fArr2[i11], fArr2[i8], fArr2[i8 + 1], fArr2[i8 + 2], fArr2[i8 + 3] != 0.0f ? z7 : z6, fArr2[i8 + 4] != 0 ? z7 : z6);
                    f21 = fArr2[i10];
                    f25 = f21;
                    f22 = fArr2[i11];
                    f26 = f22;
                } else if (c8 == 'C') {
                    z6 = z8;
                    z7 = z9;
                    c9 = c11;
                    c10 = c12;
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
                } else if (c8 != 'H') {
                    if (c8 != 'Q') {
                        z6 = z8;
                        if (c8 == 'V') {
                            z7 = z9;
                            c9 = c11;
                            c10 = c12;
                            i8 = i9;
                            path2.lineTo(f25, fArr2[i8]);
                            f8 = fArr2[i8];
                        } else if (c8 != 'a') {
                            if (c8 != 'c') {
                                z7 = z9;
                                if (c8 != 'h') {
                                    if (c8 != 'q') {
                                        c9 = c11;
                                        if (c8 != 'v') {
                                            if (c8 != 'L') {
                                                if (c8 != 'M') {
                                                    c10 = c12;
                                                    if (c8 == 'S') {
                                                        if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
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
                                                    } else if (c8 == 'T') {
                                                        if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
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
                                                    } else if (c8 == 'l') {
                                                        int i20 = i9 + 1;
                                                        path2.rLineTo(fArr2[i9], fArr2[i20]);
                                                        f25 += fArr2[i9];
                                                        f12 = fArr2[i20];
                                                    } else if (c8 == 'm') {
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
                                                    } else if (c8 == 's') {
                                                        if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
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
                                                    } else if (c8 == 't') {
                                                        if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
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
                                                    c10 = c12;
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
                                                c10 = c12;
                                                int i25 = i9 + 1;
                                                path2.lineTo(fArr2[i9], fArr2[i25]);
                                                f13 = fArr2[i9];
                                                f14 = fArr2[i25];
                                            }
                                            f25 = f13;
                                            f26 = f14;
                                        } else {
                                            c10 = c12;
                                            path2.rLineTo(0.0f, fArr2[i9]);
                                            f12 = fArr2[i9];
                                        }
                                        f26 += f12;
                                    } else {
                                        c9 = c11;
                                        c10 = c12;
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
                                    c9 = c11;
                                    c10 = c12;
                                    path2.rLineTo(fArr2[i9], 0.0f);
                                    f25 += fArr2[i9];
                                }
                            } else {
                                z7 = z9;
                                c9 = c11;
                                c10 = c12;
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
                            z7 = z9;
                            c9 = c11;
                            c10 = c12;
                            int i33 = i9 + 5;
                            int i34 = i9 + 6;
                            i8 = i9;
                            float f42 = f25;
                            g(path, f42, f26, fArr2[i33] + f25, fArr2[i34] + f26, fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f ? z7 : z6, fArr2[i9 + 4] != 0 ? z7 : z6);
                            f25 = f42 + fArr2[i33];
                            f26 += fArr2[i34];
                            f21 = f25;
                            f22 = f26;
                        }
                        f26 = f8;
                    } else {
                        z6 = z8;
                        z7 = z9;
                        c9 = c11;
                        c10 = c12;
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
                    z6 = z8;
                    z7 = z9;
                    c9 = c11;
                    c10 = c12;
                    i8 = i9;
                    path2.lineTo(fArr2[i8], f26);
                    f25 = fArr2[i8];
                }
                i9 = i8 + i7;
                path2 = path;
                c13 = c8;
                z8 = z6;
                z9 = z7;
                c11 = c9;
                c12 = c10;
            }
            fArr[z8 ? 1 : 0] = f25;
            fArr[z9 ? 1 : 0] = f26;
            fArr[c11] = f21;
            fArr[c12] = f22;
            fArr[4] = f27;
            fArr[5] = f28;
        }

        private static void f(Path path, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
            double d16 = d9;
            int iCeil = (int) Math.ceil(Math.abs((d15 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d13);
            double dSin = Math.sin(d13);
            double dCos2 = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            double d17 = -d16;
            double d18 = d17 * dCos;
            double d19 = d10 * dSin;
            double d20 = (d18 * dSin2) - (d19 * dCos2);
            double d21 = d17 * dSin;
            double d22 = d10 * dCos;
            double d23 = (dSin2 * d21) + (dCos2 * d22);
            double d24 = d15 / ((double) iCeil);
            double d25 = d23;
            double d26 = d20;
            int i6 = 0;
            double d27 = d11;
            double d28 = d12;
            double d29 = d14;
            while (i6 < iCeil) {
                double d30 = d29 + d24;
                double dSin3 = Math.sin(d30);
                double dCos3 = Math.cos(d30);
                double d31 = (d7 + ((d16 * dCos) * dCos3)) - (d19 * dSin3);
                int i7 = i6;
                double d32 = d8 + (d9 * dSin * dCos3) + (d22 * dSin3);
                double d33 = (d18 * dSin3) - (d19 * dCos3);
                double d34 = (dSin3 * d21) + (dCos3 * d22);
                double d35 = d30 - d29;
                double dTan = Math.tan(d35 / 2.0d);
                double dSin4 = (Math.sin(d35) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d36 = d27 + (d26 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d36, (float) (d28 + (d25 * dSin4)), (float) (d31 - (dSin4 * d33)), (float) (d32 - (dSin4 * d34)), (float) d31, (float) d32);
                dSin = dSin;
                d24 = d24;
                d27 = d31;
                d21 = d21;
                d29 = d30;
                d25 = d34;
                dCos = dCos;
                d16 = d9;
                d28 = d32;
                i6 = i7 + 1;
                iCeil = iCeil;
                d26 = d33;
            }
        }

        private static void g(Path path, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z6, boolean z7) {
            double d7;
            double d8;
            double radians = Math.toRadians(f12);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d9 = f6;
            double d10 = f7;
            double d11 = f10;
            double d12 = ((d9 * dCos) + (d10 * dSin)) / d11;
            double d13 = f11;
            double d14 = ((((double) (-f6)) * dSin) + (d10 * dCos)) / d13;
            double d15 = f9;
            double d16 = ((((double) f8) * dCos) + (d15 * dSin)) / d11;
            double d17 = ((((double) (-f8)) * dSin) + (d15 * dCos)) / d13;
            double d18 = d12 - d16;
            double d19 = d14 - d17;
            double d20 = (d12 + d16) / 2.0d;
            double d21 = (d14 + d17) / 2.0d;
            double d22 = (d18 * d18) + (d19 * d19);
            if (d22 == 0.0d) {
                return;
            }
            double d23 = (1.0d / d22) - 0.25d;
            if (d23 < 0.0d) {
                float fSqrt = (float) (Math.sqrt(d22) / 1.99999d);
                g(path, f6, f7, f8, f9, f10 * fSqrt, fSqrt * f11, f12, z6, z7);
                return;
            }
            double dSqrt = Math.sqrt(d23);
            double d24 = d18 * dSqrt;
            double d25 = dSqrt * d19;
            if (z6 == z7) {
                d7 = d20 - d25;
                d8 = d21 + d24;
            } else {
                d7 = d20 + d25;
                d8 = d21 - d24;
            }
            double dAtan2 = Math.atan2(d14 - d8, d12 - d7);
            double dAtan3 = Math.atan2(d17 - d8, d16 - d7) - dAtan2;
            if (z7 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d26 = d7 * d11;
            double d27 = d8 * d13;
            f(path, (d26 * dCos) - (d27 * dSin), (d26 * dSin) + (d27 * dCos), d11, d13, d9, d10, radians, dAtan2, dAtan3);
        }

        @Deprecated
        public static void h(b[] bVarArr, Path path) {
            g.j(bVarArr, path);
        }

        b(b bVar) {
            this.f17359a = bVar.f17359a;
            float[] fArr = bVar.f17360b;
            this.f17360b = g.c(fArr, 0, fArr.length);
        }
    }
}
