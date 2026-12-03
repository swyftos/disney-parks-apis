package p012c0;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: compiled from: PathParser.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f13604b;

        a() {
        }
    }

    /* JADX INFO: compiled from: PathParser.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private char f13605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f13606b;

        b(char c5, float[] fArr) {
            this.f13605a = c5;
            this.f13606b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void d(Path path, float[] fArr, char c5, char c6, float[] fArr2) {
            int i5;
            int i6;
            boolean z4;
            boolean z5;
            char c7;
            char c8;
            int i7;
            float f5;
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
            Path path2 = path;
            boolean z6 = false;
            float f18 = fArr[0];
            boolean z7 = true;
            float f19 = fArr[1];
            char c9 = 2;
            float f20 = fArr[2];
            char c10 = 3;
            float f21 = fArr[3];
            float f22 = fArr[4];
            float f23 = fArr[5];
            switch (c6) {
                case 'A':
                case 'a':
                    i5 = 7;
                    i6 = i5;
                    break;
                case 'C':
                case 'c':
                    i5 = 6;
                    i6 = i5;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i6 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i6 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i6 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f22, f23);
                    f18 = f22;
                    f20 = f18;
                    f19 = f23;
                    f21 = f19;
                    i6 = 2;
                    break;
            }
            float f24 = f18;
            float f25 = f19;
            float f26 = f22;
            float f27 = f23;
            int i8 = 0;
            char c11 = c5;
            while (i8 < fArr2.length) {
                if (c6 == 'A') {
                    z4 = z6;
                    z5 = z7;
                    c7 = c9;
                    c8 = c10;
                    i7 = i8;
                    int i9 = i7 + 5;
                    int i10 = i7 + 6;
                    f(path, f24, f25, fArr2[i9], fArr2[i10], fArr2[i7], fArr2[i7 + 1], fArr2[i7 + 2], fArr2[i7 + 3] != 0.0f ? z5 : z4, fArr2[i7 + 4] != 0 ? z5 : z4);
                    f20 = fArr2[i9];
                    f24 = f20;
                    f21 = fArr2[i10];
                    f25 = f21;
                } else if (c6 == 'C') {
                    z4 = z6;
                    z5 = z7;
                    c7 = c9;
                    c8 = c10;
                    i7 = i8;
                    int i11 = i7 + 2;
                    int i12 = i7 + 3;
                    int i13 = i7 + 4;
                    int i14 = i7 + 5;
                    path2.cubicTo(fArr2[i7], fArr2[i7 + 1], fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14]);
                    float f28 = fArr2[i13];
                    float f29 = fArr2[i14];
                    float f30 = fArr2[i11];
                    float f31 = fArr2[i12];
                    f24 = f28;
                    f25 = f29;
                    f21 = f31;
                    f20 = f30;
                } else if (c6 != 'H') {
                    if (c6 != 'Q') {
                        z4 = z6;
                        if (c6 == 'V') {
                            z5 = z7;
                            c7 = c9;
                            c8 = c10;
                            i7 = i8;
                            path2.lineTo(f24, fArr2[i7]);
                            f7 = fArr2[i7];
                        } else if (c6 != 'a') {
                            if (c6 != 'c') {
                                z5 = z7;
                                if (c6 != 'h') {
                                    if (c6 != 'q') {
                                        c7 = c9;
                                        if (c6 != 'v') {
                                            if (c6 != 'L') {
                                                if (c6 != 'M') {
                                                    c8 = c10;
                                                    if (c6 == 'S') {
                                                        if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                            f24 = (f24 * 2.0f) - f20;
                                                            f25 = (f25 * 2.0f) - f21;
                                                        }
                                                        float f32 = f24;
                                                        float f33 = f25;
                                                        int i15 = i8 + 1;
                                                        int i16 = i8 + 2;
                                                        int i17 = i8 + 3;
                                                        path2.cubicTo(f32, f33, fArr2[i8], fArr2[i15], fArr2[i16], fArr2[i17]);
                                                        f5 = fArr2[i8];
                                                        f6 = fArr2[i15];
                                                        f24 = fArr2[i16];
                                                        f25 = fArr2[i17];
                                                        i7 = i8;
                                                    } else if (c6 == 'T') {
                                                        if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                            f24 = (f24 * 2.0f) - f20;
                                                            f25 = (f25 * 2.0f) - f21;
                                                        }
                                                        int i18 = i8 + 1;
                                                        path2.quadTo(f24, f25, fArr2[i8], fArr2[i18]);
                                                        float f34 = fArr2[i8];
                                                        f7 = fArr2[i18];
                                                        f20 = f24;
                                                        f21 = f25;
                                                        i7 = i8;
                                                        f24 = f34;
                                                    } else if (c6 == 'l') {
                                                        int i19 = i8 + 1;
                                                        path2.rLineTo(fArr2[i8], fArr2[i19]);
                                                        f24 += fArr2[i8];
                                                        f11 = fArr2[i19];
                                                    } else if (c6 == 'm') {
                                                        float f35 = fArr2[i8];
                                                        f24 += f35;
                                                        float f36 = fArr2[i8 + 1];
                                                        f25 += f36;
                                                        if (i8 > 0) {
                                                            path2.rLineTo(f35, f36);
                                                        } else {
                                                            path2.rMoveTo(f35, f36);
                                                            f26 = f24;
                                                        }
                                                    } else if (c6 == 's') {
                                                        if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                            f14 = f25 - f21;
                                                            f15 = f24 - f20;
                                                        } else {
                                                            f15 = 0.0f;
                                                            f14 = 0.0f;
                                                        }
                                                        int i20 = i8 + 1;
                                                        int i21 = i8 + 2;
                                                        int i22 = i8 + 3;
                                                        path2.rCubicTo(f15, f14, fArr2[i8], fArr2[i20], fArr2[i21], fArr2[i22]);
                                                        f8 = fArr2[i8] + f24;
                                                        f9 = fArr2[i20] + f25;
                                                        f24 += fArr2[i21];
                                                        f10 = fArr2[i22];
                                                    } else if (c6 == 't') {
                                                        if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                            f16 = f24 - f20;
                                                            f17 = f25 - f21;
                                                        } else {
                                                            f17 = 0.0f;
                                                            f16 = 0.0f;
                                                        }
                                                        int i23 = i8 + 1;
                                                        path2.rQuadTo(f16, f17, fArr2[i8], fArr2[i23]);
                                                        float f37 = f16 + f24;
                                                        float f38 = f17 + f25;
                                                        f24 += fArr2[i8];
                                                        f25 += fArr2[i23];
                                                        f21 = f38;
                                                        f20 = f37;
                                                    }
                                                } else {
                                                    c8 = c10;
                                                    f12 = fArr2[i8];
                                                    f13 = fArr2[i8 + 1];
                                                    if (i8 > 0) {
                                                        path2.lineTo(f12, f13);
                                                    } else {
                                                        path2.moveTo(f12, f13);
                                                        f24 = f12;
                                                        f26 = f24;
                                                        f25 = f13;
                                                    }
                                                }
                                                f27 = f25;
                                            } else {
                                                c8 = c10;
                                                int i24 = i8 + 1;
                                                path2.lineTo(fArr2[i8], fArr2[i24]);
                                                f12 = fArr2[i8];
                                                f13 = fArr2[i24];
                                            }
                                            f24 = f12;
                                            f25 = f13;
                                        } else {
                                            c8 = c10;
                                            path2.rLineTo(0.0f, fArr2[i8]);
                                            f11 = fArr2[i8];
                                        }
                                        f25 += f11;
                                    } else {
                                        c7 = c9;
                                        c8 = c10;
                                        int i25 = i8 + 1;
                                        int i26 = i8 + 2;
                                        int i27 = i8 + 3;
                                        path2.rQuadTo(fArr2[i8], fArr2[i25], fArr2[i26], fArr2[i27]);
                                        f8 = fArr2[i8] + f24;
                                        f9 = fArr2[i25] + f25;
                                        f24 += fArr2[i26];
                                        f10 = fArr2[i27];
                                    }
                                    f25 += f10;
                                    f20 = f8;
                                    f21 = f9;
                                } else {
                                    c7 = c9;
                                    c8 = c10;
                                    path2.rLineTo(fArr2[i8], 0.0f);
                                    f24 += fArr2[i8];
                                }
                            } else {
                                z5 = z7;
                                c7 = c9;
                                c8 = c10;
                                int i28 = i8 + 2;
                                int i29 = i8 + 3;
                                int i30 = i8 + 4;
                                int i31 = i8 + 5;
                                path2.rCubicTo(fArr2[i8], fArr2[i8 + 1], fArr2[i28], fArr2[i29], fArr2[i30], fArr2[i31]);
                                float f39 = fArr2[i28] + f24;
                                float f40 = fArr2[i29] + f25;
                                f24 += fArr2[i30];
                                f25 += fArr2[i31];
                                f20 = f39;
                                f21 = f40;
                            }
                            i7 = i8;
                        } else {
                            z5 = z7;
                            c7 = c9;
                            c8 = c10;
                            int i32 = i8 + 5;
                            int i33 = i8 + 6;
                            i7 = i8;
                            float f41 = f24;
                            f(path, f41, f25, fArr2[i32] + f24, fArr2[i33] + f25, fArr2[i8], fArr2[i8 + 1], fArr2[i8 + 2], fArr2[i8 + 3] != 0.0f ? z5 : z4, fArr2[i8 + 4] != 0 ? z5 : z4);
                            f24 = f41 + fArr2[i32];
                            f25 += fArr2[i33];
                            f20 = f24;
                            f21 = f25;
                        }
                        f25 = f7;
                    } else {
                        z4 = z6;
                        z5 = z7;
                        c7 = c9;
                        c8 = c10;
                        i7 = i8;
                        int i34 = i7 + 1;
                        int i35 = i7 + 2;
                        int i36 = i7 + 3;
                        path2.quadTo(fArr2[i7], fArr2[i34], fArr2[i35], fArr2[i36]);
                        f5 = fArr2[i7];
                        f6 = fArr2[i34];
                        f24 = fArr2[i35];
                        f25 = fArr2[i36];
                    }
                    f20 = f5;
                    f21 = f6;
                } else {
                    z4 = z6;
                    z5 = z7;
                    c7 = c9;
                    c8 = c10;
                    i7 = i8;
                    path2.lineTo(fArr2[i7], f25);
                    f24 = fArr2[i7];
                }
                i8 = i7 + i6;
                path2 = path;
                c11 = c6;
                z6 = z4;
                z7 = z5;
                c9 = c7;
                c10 = c8;
            }
            fArr[z6 ? 1 : 0] = f24;
            fArr[z7 ? 1 : 0] = f25;
            fArr[c9] = f20;
            fArr[c10] = f21;
            fArr[4] = f26;
            fArr[5] = f27;
        }

        private static void e(Path path, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13) {
            double d14 = d7;
            int iCeil = (int) Math.ceil(Math.abs((d13 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d11);
            double dSin = Math.sin(d11);
            double dCos2 = Math.cos(d12);
            double dSin2 = Math.sin(d12);
            double d15 = -d14;
            double d16 = d15 * dCos;
            double d17 = d8 * dSin;
            double d18 = (d16 * dSin2) - (d17 * dCos2);
            double d19 = d15 * dSin;
            double d20 = d8 * dCos;
            double d21 = (dSin2 * d19) + (dCos2 * d20);
            double d22 = d13 / ((double) iCeil);
            double d23 = d21;
            double d24 = d18;
            int i5 = 0;
            double d25 = d9;
            double d26 = d10;
            double d27 = d12;
            while (i5 < iCeil) {
                double d28 = d27 + d22;
                double dSin3 = Math.sin(d28);
                double dCos3 = Math.cos(d28);
                double d29 = (d5 + ((d14 * dCos) * dCos3)) - (d17 * dSin3);
                int i6 = i5;
                double d30 = d6 + (d7 * dSin * dCos3) + (d20 * dSin3);
                double d31 = (d16 * dSin3) - (d17 * dCos3);
                double d32 = (dSin3 * d19) + (dCos3 * d20);
                double d33 = d28 - d27;
                double dTan = Math.tan(d33 / 2.0d);
                double dSin4 = (Math.sin(d33) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d34 = d25 + (d24 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d34, (float) (d26 + (d23 * dSin4)), (float) (d29 - (dSin4 * d31)), (float) (d30 - (dSin4 * d32)), (float) d29, (float) d30);
                dSin = dSin;
                d22 = d22;
                d25 = d29;
                d19 = d19;
                d27 = d28;
                d23 = d32;
                dCos = dCos;
                d14 = d7;
                d26 = d30;
                i5 = i6 + 1;
                iCeil = iCeil;
                d24 = d31;
            }
        }

        private static void f(Path path, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z4, boolean z5) {
            double d5;
            double d6;
            double radians = Math.toRadians(f11);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d7 = f5;
            double d8 = f6;
            double d9 = f9;
            double d10 = ((d7 * dCos) + (d8 * dSin)) / d9;
            double d11 = f10;
            double d12 = ((((double) (-f5)) * dSin) + (d8 * dCos)) / d11;
            double d13 = f8;
            double d14 = ((((double) f7) * dCos) + (d13 * dSin)) / d9;
            double d15 = ((((double) (-f7)) * dSin) + (d13 * dCos)) / d11;
            double d16 = d10 - d14;
            double d17 = d12 - d15;
            double d18 = (d10 + d14) / 2.0d;
            double d19 = (d12 + d15) / 2.0d;
            double d20 = (d16 * d16) + (d17 * d17);
            if (d20 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d20);
                float fSqrt = (float) (Math.sqrt(d20) / 1.99999d);
                f(path, f5, f6, f7, f8, f9 * fSqrt, fSqrt * f10, f11, z4, z5);
                return;
            }
            double dSqrt = Math.sqrt(d21);
            double d22 = d16 * dSqrt;
            double d23 = dSqrt * d17;
            if (z4 == z5) {
                d5 = d18 - d23;
                d6 = d19 + d22;
            } else {
                d5 = d18 + d23;
                d6 = d19 - d22;
            }
            double dAtan2 = Math.atan2(d12 - d6, d10 - d5);
            double dAtan3 = Math.atan2(d15 - d6, d14 - d5) - dAtan2;
            if (z5 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d24 = d5 * d9;
            double d25 = d6 * d11;
            e(path, (d24 * dCos) - (d25 * dSin), (d24 * dSin) + (d25 * dCos), d9, d11, d7, d8, radians, dAtan2, dAtan3);
        }

        @Deprecated
        public static void g(b[] bVarArr, Path path) {
            h.h(bVarArr, path);
        }
    }

    private static void a(ArrayList<b> arrayList, char c5, float[] fArr) {
        arrayList.add(new b(c5, fArr));
    }

    static float[] b(float[] fArr, int i5, int i6) {
        if (i5 > i6) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i5 < 0 || i5 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i7 = i6 - i5;
        int iMin = Math.min(i7, length - i5);
        float[] fArr2 = new float[i7];
        System.arraycopy(fArr, i5, fArr2, 0, iMin);
        return fArr2;
    }

    public static b[] c(String str) {
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 1;
        while (i6 < str.length()) {
            int iG = g(str, i6);
            String strTrim = str.substring(i5, iG).trim();
            if (!strTrim.isEmpty()) {
                a(arrayList, strTrim.charAt(0), f(strTrim));
            }
            i5 = iG;
            i6 = iG + 1;
        }
        if (i6 - i5 == 1 && i5 < str.length()) {
            a(arrayList, str.charAt(i5), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    public static Path d(String str) {
        Path path = new Path();
        try {
            b.g(c(str), path);
            return path;
        } catch (RuntimeException e5) {
            throw new RuntimeException("Error in parsing " + str, e5);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    private static void e(String str, int i5, a aVar) {
        aVar.f13604b = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (int i6 = i5; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt == ' ') {
                z4 = false;
                z6 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z4 = false;
                        z6 = true;
                        break;
                    case '-':
                        if (i6 == i5 || z4) {
                            z4 = false;
                        } else {
                            aVar.f13604b = true;
                            z4 = false;
                            z6 = true;
                        }
                        break;
                    case '.':
                        if (z5) {
                            aVar.f13604b = true;
                            z4 = false;
                            z6 = true;
                        } else {
                            z4 = false;
                            z5 = true;
                        }
                        break;
                    default:
                        z4 = false;
                        break;
                }
            } else {
                z4 = true;
            }
            if (z6) {
                aVar.f13603a = i6;
            }
        }
        aVar.f13603a = i6;
    }

    private static float[] f(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i5 = 1;
            int i6 = 0;
            while (i5 < length) {
                e(str, i5, aVar);
                int i7 = aVar.f13603a;
                if (i5 < i7) {
                    fArr[i6] = Float.parseFloat(str.substring(i5, i7));
                    i6++;
                }
                i5 = aVar.f13604b ? i7 : i7 + 1;
            }
            return b(fArr, 0, i6);
        } catch (NumberFormatException e5) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e5);
        }
    }

    private static int g(String str, int i5) {
        while (i5 < str.length()) {
            char cCharAt = str.charAt(i5);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i5++;
        }
        return i5;
    }

    public static void h(b[] bVarArr, Path path) {
        float[] fArr = new float[6];
        char c5 = 'm';
        for (b bVar : bVarArr) {
            b.d(path, fArr, c5, bVar.f13605a, bVar.f13606b);
            c5 = bVar.f13605a;
        }
    }
}
