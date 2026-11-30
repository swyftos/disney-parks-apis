package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.flutter.embedding.android.KeyboardMap;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class qg extends ro2 {
    public static final w96 b = new w96() { // from class: com.snap.camerakit.internal.pg
        @Override // com.snap.camerakit.internal.w96
        public final boolean a(int i, int i2, int i3, int i4, int i5) {
            return qg.p(i, i2, i3, i4, i5);
        }
    };
    public final w96 a;

    public qg(w96 w96Var) {
        this.a = w96Var;
    }

    public static int a(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static int b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int c(byte[] bArr, int i, int i2) {
        int iB = b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iB;
        }
        while (iB < bArr.length - 1) {
            if ((iB - i) % 2 == 0 && bArr[iB + 1] == 0) {
                return iB;
            }
            iB = b(bArr, iB + 1);
        }
        return bArr.length;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x0210  */
    /* JADX WARN: Code duplicated, block: B:167:0x0216  */
    /* JADX WARN: Code duplicated, block: B:173:0x0225 A[Catch: all -> 0x020e, UnsupportedEncodingException -> 0x0256, TryCatch #2 {UnsupportedEncodingException -> 0x0256, blocks: (B:175:0x0237, B:162:0x0209, B:172:0x0220, B:173:0x0225), top: B:188:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0237 A[Catch: all -> 0x020e, UnsupportedEncodingException -> 0x0256, TRY_LEAVE, TryCatch #2 {UnsupportedEncodingException -> 0x0256, blocks: (B:175:0x0237, B:162:0x0209, B:172:0x0220, B:173:0x0225), top: B:188:0x011c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x0237, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11, types: [com.snap.camerakit.internal.cs2] */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.snap.camerakit.internal.t70] */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.snap.camerakit.internal.t70] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.snap.camerakit.internal.t70] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static cs2 d(int i, t70 t70Var, boolean z, int i2, w96 w96Var) throws Throwable {
        int iS;
        ?? r1;
        boolean z2;
        boolean z3;
        ?? r16;
        boolean z4;
        boolean z5;
        ?? r2;
        int i3;
        int i4;
        ?? r10;
        int i5;
        t70 t70Var2;
        cs2 egVar;
        ?? r11;
        int i6 = i;
        int iP = t70Var.p();
        int iP2 = t70Var.p();
        int iP3 = t70Var.p();
        int iP4 = i6 >= 3 ? t70Var.p() : 0;
        if (i6 == 4) {
            iS = t70Var.s();
            if (!z) {
                iS = (((iS >> 24) & 255) << 21) | (iS & 255) | (((iS >> 8) & 255) << 7) | (((iS >> 16) & 255) << 14);
            }
        } else {
            iS = i6 == 3 ? t70Var.s() : t70Var.r();
        }
        int iU = iS;
        int iU2 = i6 >= 3 ? t70Var.u() : 0;
        if (iP == 0 && iP2 == 0 && iP3 == 0 && iP4 == 0 && iU == 0 && iU2 == 0) {
            t70Var.l(t70Var.c);
            return null;
        }
        int i7 = t70Var.b + iU;
        if (i7 > t70Var.c) {
            LogInstrumentation.w("Id3Decoder", "Frame size exceeds remaining tag data");
            t70Var.l(t70Var.c);
            return null;
        }
        if (w96Var != null) {
            r1 = iP2;
            if (!w96Var.a(i6, iP, iP2, iP3, iP4)) {
                i6 = i6;
                t70Var.l(i7);
                return null;
            }
        } else {
            r1 = iP2;
        }
        i6 = i6;
        if (i6 == 3) {
            z2 = (iU2 & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0;
            z4 = (iU2 & 64) != 0;
            z5 = false;
            r16 = (iU2 & 32) != 0;
            z3 = z2;
        } else if (i6 == 4) {
            boolean z6 = (iU2 & 64) != 0;
            boolean z7 = (iU2 & 8) != 0;
            z4 = (iU2 & 4) != 0;
            z5 = (iU2 & 2) != 0;
            if ((iU2 & 1) != 0) {
                boolean z8 = z7;
                r16 = z6;
                z2 = z8;
                z3 = true;
            } else {
                boolean z9 = z7;
                r16 = z6;
                z2 = z9;
                z3 = false;
            }
        } else {
            z2 = false;
            z3 = false;
            r16 = 0;
            z4 = false;
            z5 = false;
        }
        if (z2 || z4) {
            LogInstrumentation.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            t70Var.l(i7);
            return null;
        }
        if (r16 != 0) {
            iU--;
            t70Var.l(t70Var.b + 1);
        }
        if (z3) {
            iU -= 4;
            t70Var.l(t70Var.b + 4);
        }
        if (z5) {
            iU = u(iU, t70Var);
        }
        try {
            try {
                try {
                    try {
                        if (iP == 84 && r1 == 88 && iP3 == 88 && (i6 == 2 || iP4 == 88)) {
                            egVar = s(iU, t70Var);
                        } else if (iP == 84) {
                            egVar = f(iU, t70Var, i(i6, iP, r1, iP3, iP4));
                        } else {
                            if (iP != 87 || r1 != 88 || iP3 != 88 || (i6 != 2 && iP4 != 88)) {
                                if (iP == 87) {
                                    egVar = n(iU, t70Var, i(i6, iP, r1, iP3, iP4));
                                } else {
                                    r16 = 0;
                                    try {
                                        if (iP == 80 && r1 == 82 && iP3 == 73 && iP4 == 86) {
                                            egVar = r(iU, t70Var);
                                        } else if (iP == 71 && r1 == 69 && iP3 == 79 && (iP4 == 66 || i6 == 2)) {
                                            egVar = l(iU, t70Var);
                                        } else if (i6 == 2) {
                                            if (iP == 80 && r1 == 73 && iP3 == 67) {
                                                egVar = h(t70Var, iU, i6);
                                            } else if (iP != 67 && r1 == 79 && iP3 == 77 && (iP4 == 77 || i6 == 2)) {
                                                egVar = e(iU, t70Var);
                                            } else if (iP != 67 && r1 == 72 && iP3 == 65 && iP4 == 80) {
                                                int i8 = iU;
                                                i3 = iP3;
                                                i4 = i8;
                                                r11 = r1;
                                                i5 = iP4;
                                                try {
                                                    egVar = g(t70Var, i4, i6, z, i2, w96Var);
                                                    i6 = i;
                                                    r1 = t70Var;
                                                    r16 = r16;
                                                } catch (UnsupportedEncodingException unused) {
                                                    r1 = t70Var;
                                                    LogInstrumentation.w("Id3Decoder", "Unsupported character encoding");
                                                    r1.l(i7);
                                                    return r16;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    r2 = t70Var;
                                                    r2.l(i7);
                                                    throw th;
                                                }
                                            } else {
                                                int i9 = iU;
                                                i3 = iP3;
                                                i4 = i9;
                                                r10 = r1;
                                                i5 = iP4;
                                                if (iP != 67 && r10 == 84 && i3 == 79 && i5 == 67) {
                                                    i6 = i;
                                                    t70 t70Var3 = t70Var;
                                                    egVar = m(t70Var3, i4, i6, z, i2, w96Var);
                                                    r1 = t70Var3;
                                                    r11 = r10;
                                                    r16 = r16;
                                                } else {
                                                    i6 = i;
                                                    t70Var2 = t70Var;
                                                    if (iP != 77 && r10 == 76 && i3 == 76 && i5 == 84) {
                                                        egVar = q(i4, t70Var2);
                                                    } else {
                                                        String strI = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr = new byte[i4];
                                                        t70Var2.d(bArr, 0, i4);
                                                        egVar = new eg(strI, bArr);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                }
                                            }
                                        } else if (iP == 65 && r1 == 80 && iP3 == 73 && iP4 == 67) {
                                            egVar = h(t70Var, iU, i6);
                                        } else {
                                            if (iP != 67) {
                                            }
                                            if (iP != 67) {
                                                int i10 = iU;
                                                i3 = iP3;
                                                i4 = i10;
                                                r10 = r1;
                                                i5 = iP4;
                                                if (iP != 67) {
                                                    i6 = i;
                                                    t70Var2 = t70Var;
                                                    if (iP != 77) {
                                                        String strI2 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr2 = new byte[i4];
                                                        t70Var2.d(bArr2, 0, i4);
                                                        egVar = new eg(strI2, bArr2);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strI3 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr3 = new byte[i4];
                                                        t70Var2.d(bArr3, 0, i4);
                                                        egVar = new eg(strI3, bArr3);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                } else {
                                                    i6 = i;
                                                    t70Var2 = t70Var;
                                                    if (iP != 77) {
                                                        String strI4 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr4 = new byte[i4];
                                                        t70Var2.d(bArr4, 0, i4);
                                                        egVar = new eg(strI4, bArr4);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strI5 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr5 = new byte[i4];
                                                        t70Var2.d(bArr5, 0, i4);
                                                        egVar = new eg(strI5, bArr5);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                }
                                            } else {
                                                int i11 = iU;
                                                i3 = iP3;
                                                i4 = i11;
                                                r10 = r1;
                                                i5 = iP4;
                                                if (iP != 67) {
                                                    i6 = i;
                                                    t70Var2 = t70Var;
                                                    if (iP != 77) {
                                                        String strI6 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr6 = new byte[i4];
                                                        t70Var2.d(bArr6, 0, i4);
                                                        egVar = new eg(strI6, bArr6);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strI7 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr7 = new byte[i4];
                                                        t70Var2.d(bArr7, 0, i4);
                                                        egVar = new eg(strI7, bArr7);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                } else {
                                                    i6 = i;
                                                    t70Var2 = t70Var;
                                                    if (iP != 77) {
                                                        String strI8 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr8 = new byte[i4];
                                                        t70Var2.d(bArr8, 0, i4);
                                                        egVar = new eg(strI8, bArr8);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    } else {
                                                        String strI9 = i(i6, iP, r10 == true ? 1 : 0, i3, i5);
                                                        byte[] bArr9 = new byte[i4];
                                                        t70Var2.d(bArr9, 0, i4);
                                                        egVar = new eg(strI9, bArr9);
                                                        r1 = t70Var2;
                                                        r11 = r10;
                                                        r16 = r16;
                                                    }
                                                }
                                            }
                                        }
                                        int i12 = iU;
                                        i3 = iP3;
                                        i4 = i12;
                                        r11 = r1;
                                        i5 = iP4;
                                        r1 = t70Var;
                                        r16 = r16;
                                    } catch (UnsupportedEncodingException unused2) {
                                        r1 = t70Var;
                                    }
                                }
                                if (egVar == null) {
                                    r1 = t70Var2;
                                    r11 = r10;
                                    r16 = r16;
                                    LogInstrumentation.w("Id3Decoder", "Failed to decode frame: id=" + i(i6, iP, r11, i3, i5) + ", frameSize=" + i4);
                                }
                                r1 = t70Var2;
                                r11 = r10;
                                r16 = r16;
                                r1.l(i7);
                                return egVar;
                            }
                            egVar = t(iU, t70Var);
                        }
                        int i13 = iU;
                        i3 = iP3;
                        i4 = i13;
                        r11 = r1;
                        i5 = iP4;
                        r1 = t70Var;
                        r16 = 0;
                        if (egVar == null) {
                            r1 = t70Var2;
                            r11 = r10;
                            r16 = r16;
                            LogInstrumentation.w("Id3Decoder", "Failed to decode frame: id=" + i(i6, iP, r11, i3, i5) + ", frameSize=" + i4);
                        }
                        r1 = t70Var2;
                        r11 = r10;
                        r16 = r16;
                        r1.l(i7);
                        return egVar;
                    } catch (UnsupportedEncodingException unused3) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r2 = t70Var;
                }
            } catch (UnsupportedEncodingException unused4) {
                r1 = t70Var;
                r16 = 0;
            }
        } catch (Throwable th3) {
            th = th3;
            r2 = r1;
        }
    }

    public static l20 e(int i, t70 t70Var) {
        if (i < 4) {
            return null;
        }
        int iP = t70Var.p();
        String strO = o(iP);
        byte[] bArr = new byte[3];
        t70Var.d(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        t70Var.d(bArr2, 0, i2);
        int iC = c(bArr2, 0, iP);
        String str2 = new String(bArr2, 0, iC, strO);
        int iA = a(iP) + iC;
        return new l20(str, str2, j(iA, c(bArr2, iA, iP), strO, bArr2));
    }

    public static nh5 f(int i, t70 t70Var, String str) {
        if (i < 1) {
            return null;
        }
        int iP = t70Var.p();
        String strO = o(iP);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        t70Var.d(bArr, 0, i2);
        return new nh5(str, null, new String(bArr, 0, c(bArr, 0, iP), strO));
    }

    public static xv g(t70 t70Var, int i, int i2, boolean z, int i3, w96 w96Var) throws Throwable {
        int i4 = t70Var.b;
        int iB = b(t70Var.a, i4);
        String str = new String(t70Var.a, i4, iB - i4, "ISO-8859-1");
        t70Var.l(iB + 1);
        int iA = t70Var.a();
        int iA2 = t70Var.a();
        long jQ = t70Var.q();
        if (jQ == KeyboardMap.kValueMask) {
            jQ = -1;
        }
        long jQ2 = t70Var.q();
        long j = jQ2 == KeyboardMap.kValueMask ? -1L : jQ2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (t70Var.b < i5) {
            cs2 cs2VarD = d(i2, t70Var, z, i3, w96Var);
            if (cs2VarD != null) {
                arrayList.add(cs2VarD);
            }
        }
        return new xv(str, iA, iA2, jQ, j, (cs2[]) arrayList.toArray(new cs2[0]));
    }

    public static z4 h(t70 t70Var, int i, int i2) {
        int iB;
        String strA;
        int iP = t70Var.p();
        String strO = o(iP);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        t70Var.d(bArr, 0, i3);
        if (i2 == 2) {
            strA = "image/" + xj3.a(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(strA)) {
                strA = "image/jpeg";
            }
            iB = 2;
        } else {
            iB = b(bArr, 0);
            strA = xj3.a(new String(bArr, 0, iB, "ISO-8859-1"));
            if (strA.indexOf(47) == -1) {
                strA = "image/".concat(strA);
            }
        }
        int i4 = bArr[iB + 1] & UByte.MAX_VALUE;
        int i5 = iB + 2;
        int iC = c(bArr, i5, iP);
        String str = new String(bArr, i5, iC - i5, strO);
        int iA = a(iP) + iC;
        return new z4(strA, str, i4, i3 <= iA ? up3.f : Arrays.copyOfRange(bArr, iA, i3));
    }

    public static String i(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static String j(int i, int i2, String str, byte[] bArr) {
        return (i2 <= i || i2 > bArr.length) ? Utils.Str.EMPTY_STRING : new String(bArr, i, i2 - i, str);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[PHI: r3
  0x0089: PHI (r3v17 int) = (r3v6 int), (r3v20 int) binds: [B:41:0x0086, B:33:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean k(t70 t70Var, int i, int i2, boolean z) {
        int iR;
        long jR;
        int iU;
        int i3;
        int i4 = t70Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (t70Var.c - t70Var.b < i2) {
                    t70Var.l(i4);
                    return true;
                }
                if (i >= 3) {
                    iR = t70Var.a();
                    jR = t70Var.q();
                    iU = t70Var.u();
                } else {
                    iR = t70Var.r();
                    jR = t70Var.r();
                    iU = 0;
                }
                if (iR == 0 && jR == 0 && iU == 0) {
                    t70Var.l(i4);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jR) != 0) {
                        t70Var.l(i4);
                        return false;
                    }
                    jR = (((jR >> 24) & 255) << 21) | (jR & 255) | (((jR >> 8) & 255) << 7) | (((jR >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iU & 64) != 0 ? 1 : 0;
                    if ((iU & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iU & 32) != 0 ? 1 : 0;
                    if ((iU & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jR < i3) {
                    t70Var.l(i4);
                    return false;
                }
                int i5 = t70Var.c;
                int i6 = t70Var.b;
                if (i5 - i6 < jR) {
                    t70Var.l(i4);
                    return false;
                }
                t70Var.l(i6 + ((int) jR));
            } catch (Throwable th) {
                t70Var.l(i4);
                throw th;
            }
        }
    }

    public static vf2 l(int i, t70 t70Var) {
        int iP = t70Var.p();
        String strO = o(iP);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        t70Var.d(bArr, 0, i2);
        int iB = b(bArr, 0);
        String str = new String(bArr, 0, iB, "ISO-8859-1");
        int i3 = iB + 1;
        int iC = c(bArr, i3, iP);
        String strJ = j(i3, iC, strO, bArr);
        int iA = a(iP) + iC;
        int iC2 = c(bArr, iA, iP);
        String strJ2 = j(iA, iC2, strO, bArr);
        int iA2 = a(iP) + iC2;
        return new vf2(str, strJ, strJ2, i2 <= iA2 ? up3.f : Arrays.copyOfRange(bArr, iA2, i2));
    }

    public static yv m(t70 t70Var, int i, int i2, boolean z, int i3, w96 w96Var) throws Throwable {
        int i4 = t70Var.b;
        int iB = b(t70Var.a, i4);
        String str = new String(t70Var.a, i4, iB - i4, "ISO-8859-1");
        t70Var.l(iB + 1);
        int iP = t70Var.p();
        boolean z2 = (iP & 2) != 0;
        boolean z3 = (iP & 1) != 0;
        int iP2 = t70Var.p();
        String[] strArr = new String[iP2];
        for (int i5 = 0; i5 < iP2; i5++) {
            int i6 = t70Var.b;
            int iB2 = b(t70Var.a, i6);
            strArr[i5] = new String(t70Var.a, i6, iB2 - i6, "ISO-8859-1");
            t70Var.l(iB2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (t70Var.b < i7) {
            cs2 cs2VarD = d(i2, t70Var, z, i3, w96Var);
            if (cs2VarD != null) {
                arrayList.add(cs2VarD);
            }
        }
        return new yv(str, z2, z3, strArr, (cs2[]) arrayList.toArray(new cs2[0]));
    }

    public static zs5 n(int i, t70 t70Var, String str) {
        byte[] bArr = new byte[i];
        t70Var.d(bArr, 0, i);
        return new zs5(str, null, new String(bArr, 0, b(bArr, 0), "ISO-8859-1"));
    }

    public static String o(int i) {
        if (i == 1) {
            return "UTF-16";
        }
        if (i != 2) {
            return i != 3 ? "ISO-8859-1" : Constants.UTF_8;
        }
        return "UTF-16BE";
    }

    public static /* synthetic */ boolean p(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public static aw3 q(int i, t70 t70Var) {
        int iU = t70Var.u();
        int iR = t70Var.r();
        int iR2 = t70Var.r();
        int iP = t70Var.p();
        int iP2 = t70Var.p();
        um umVar = new um();
        byte[] bArr = t70Var.a;
        int i2 = t70Var.c;
        umVar.a = bArr;
        umVar.d = i2;
        int i3 = t70Var.b * 8;
        int i4 = i3 / 8;
        umVar.b = i4;
        umVar.c = i3 - (i4 * 8);
        umVar.b();
        int i5 = ((i - 10) * 8) / (iP + iP2);
        int[] iArr = new int[i5];
        int[] iArr2 = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            int iA = umVar.a(iP);
            int iA2 = umVar.a(iP2);
            iArr[i6] = iA;
            iArr2[i6] = iA2;
        }
        return new aw3(iU, iR, iR2, iArr, iArr2);
    }

    public static qi4 r(int i, t70 t70Var) {
        byte[] bArr = new byte[i];
        t70Var.d(bArr, 0, i);
        int iB = b(bArr, 0);
        String str = new String(bArr, 0, iB, "ISO-8859-1");
        int i2 = iB + 1;
        return new qi4(str, i <= i2 ? up3.f : Arrays.copyOfRange(bArr, i2, i));
    }

    public static nh5 s(int i, t70 t70Var) {
        if (i < 1) {
            return null;
        }
        int iP = t70Var.p();
        String strO = o(iP);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        t70Var.d(bArr, 0, i2);
        int iC = c(bArr, 0, iP);
        String str = new String(bArr, 0, iC, strO);
        int iA = a(iP) + iC;
        return new nh5("TXXX", str, j(iA, c(bArr, iA, iP), strO, bArr));
    }

    public static zs5 t(int i, t70 t70Var) {
        if (i < 1) {
            return null;
        }
        int iP = t70Var.p();
        String strO = o(iP);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        t70Var.d(bArr, 0, i2);
        int iC = c(bArr, 0, iP);
        String str = new String(bArr, 0, iC, strO);
        int iA = a(iP) + iC;
        return new zs5("WXXX", str, j(iA, b(bArr, iA), "ISO-8859-1", bArr));
    }

    public static int u(int i, t70 t70Var) {
        byte[] bArr = t70Var.a;
        int i2 = t70Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & UByte.MAX_VALUE) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }
}
