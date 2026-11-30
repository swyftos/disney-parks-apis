package x7;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.y0;
import e6.u;
import e6.v;
import h6.b0;
import h6.c0;
import h6.q0;
import h6.t;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
public final class h extends s7.d {
    public static final a b = new a() { // from class: x7.g
        @Override // x7.h.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return h.c(i, i2, i3, i4, i5);
        }
    };
    private final a a;

    public interface a {
        boolean evaluate(int i, int i2, int i3, int i4, int i5);
    }

    private static final class b {
        private final int a;
        private final boolean b;
        private final int c;

        public b(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }

    public h() {
        this(null);
    }

    private static int A(c0 c0Var, int i) {
        byte[] bArrF = c0Var.f();
        int iG = c0Var.g();
        int i2 = iG;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iG + i) {
                return i;
            }
            if ((bArrF[i2] & 255) == 255 && bArrF[i3] == 0) {
                System.arraycopy(bArrF, i2 + 2, bArrF, i3, (i - (i2 - iG)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean B(c0 c0Var, int i, int i2, boolean z) {
        int iT;
        long jT;
        int iY;
        int i3;
        int iG = c0Var.g();
        while (true) {
            try {
                boolean z2 = true;
                if (c0Var.a() < i2) {
                    c0Var.f0(iG);
                    return true;
                }
                if (i >= 3) {
                    iT = c0Var.z();
                    jT = c0Var.S();
                    iY = c0Var.Y();
                } else {
                    iT = c0Var.T();
                    jT = c0Var.T();
                    iY = 0;
                }
                if (iT == 0 && jT == 0 && iY == 0) {
                    c0Var.f0(iG);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jT) != 0) {
                        c0Var.f0(iG);
                        return false;
                    }
                    jT = (((jT >> 24) & 255) << 21) | (jT & 255) | (((jT >> 8) & 255) << 7) | (((jT >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iY & 64) != 0 ? 1 : 0;
                    if ((iY & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iY & 32) != 0 ? 1 : 0;
                    if ((iY & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jT < i3) {
                    c0Var.f0(iG);
                    return false;
                }
                if (c0Var.a() < jT) {
                    c0Var.f0(iG);
                    return false;
                }
                c0Var.g0((int) jT);
            } catch (Throwable th2) {
                c0Var.f0(iG);
                throw th2;
            }
        }
    }

    public static /* synthetic */ boolean c(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i, int i2) {
        return i2 <= i ? q0.f : Arrays.copyOfRange(bArr, i, i2);
    }

    private static x7.a f(c0 c0Var, int i, int i2) {
        int iZ;
        String str;
        int iQ = c0Var.Q();
        Charset charsetW = w(iQ);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        c0Var.u(bArr, 0, i3);
        if (i2 == 2) {
            str = "image/" + com.google.common.base.c.f(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strF = com.google.common.base.c.f(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
            if (strF.indexOf(47) == -1) {
                str = "image/" + strF;
            } else {
                str = strF;
            }
        }
        int i4 = bArr[iZ + 1] & 255;
        int i5 = iZ + 2;
        int iY = y(bArr, i5, iQ);
        return new x7.a(str, new String(bArr, i5, iY - i5, charsetW), i4, d(bArr, iY + v(iQ), i3));
    }

    private static x7.b g(c0 c0Var, int i, String str) {
        byte[] bArr = new byte[i];
        c0Var.u(bArr, 0, i);
        return new x7.b(str, bArr);
    }

    private static c h(c0 c0Var, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int iG = c0Var.g();
        int iZ = z(c0Var.f(), iG);
        String str = new String(c0Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        c0Var.f0(iZ + 1);
        int iZ2 = c0Var.z();
        int iZ3 = c0Var.z();
        long jS = c0Var.S();
        if (jS == 4294967295L) {
            jS = -1;
        }
        long jS2 = c0Var.S();
        long j = jS2 == 4294967295L ? -1L : jS2;
        ArrayList arrayList = new ArrayList();
        int i4 = iG + i;
        while (c0Var.g() < i4) {
            i iVarK = k(i2, c0Var, z, i3, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iZ2, iZ3, jS, j, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(c0 c0Var, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int iG = c0Var.g();
        int iZ = z(c0Var.f(), iG);
        String str = new String(c0Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        c0Var.f0(iZ + 1);
        int iQ = c0Var.Q();
        boolean z2 = (iQ & 2) != 0;
        boolean z3 = (iQ & 1) != 0;
        int iQ2 = c0Var.Q();
        String[] strArr = new String[iQ2];
        for (int i4 = 0; i4 < iQ2; i4++) {
            int iG2 = c0Var.g();
            int iZ2 = z(c0Var.f(), iG2);
            strArr[i4] = new String(c0Var.f(), iG2, iZ2 - iG2, StandardCharsets.ISO_8859_1);
            c0Var.f0(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iG + i;
        while (c0Var.g() < i5) {
            i iVarK = k(i2, c0Var, z, i3, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z2, z3, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(c0 c0Var, int i) {
        if (i < 4) {
            return null;
        }
        int iQ = c0Var.Q();
        Charset charsetW = w(iQ);
        byte[] bArr = new byte[3];
        c0Var.u(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        c0Var.u(bArr2, 0, i2);
        int iY = y(bArr2, 0, iQ);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iQ);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iQ), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0237  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0237, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [x7.i] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [h6.c0] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [h6.c0] */
    /* JADX WARN: Type inference failed for: r1v9, types: [h6.c0] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private static i k(int i, c0 c0Var, boolean z, int i2, a aVar) throws Throwable {
        int iU;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z10;
        ?? r10;
        Throwable th2;
        ?? r2;
        int i3;
        ?? r11;
        ?? r3;
        ?? r12;
        ?? r13;
        Object objG;
        int i4 = i;
        c0 c0Var2 = c0Var;
        int iQ = c0Var2.Q();
        int iQ2 = c0Var2.Q();
        int iQ3 = c0Var2.Q();
        boolean z11 = false;
        int iQ4 = i4 >= 3 ? c0Var2.Q() : 0;
        if (i4 == 4) {
            iU = c0Var2.U();
            if (!z) {
                iU = (((iU >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH) << 21) | (iU & ApduCommand.APDU_DATA_MAX_LENGTH) | (((iU >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH) << 7) | (((iU >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH) << 14);
            }
        } else {
            iU = i4 == 3 ? c0Var2.U() : c0Var2.T();
        }
        int iA = iU;
        int iY = i4 >= 3 ? c0Var2.Y() : 0;
        if (iQ == 0 && iQ2 == 0 && iQ3 == 0 && iQ4 == 0 && iA == 0 && iY == 0) {
            c0Var2.f0(c0Var2.j());
            return null;
        }
        int iG = c0Var2.g() + iA;
        if (iG > c0Var2.j()) {
            t.h("Id3Decoder", "Frame size exceeds remaining tag data");
            c0Var2.f0(c0Var2.j());
            return null;
        }
        if (aVar != null) {
            boolean zEvaluate = aVar.evaluate(i4, iQ, iQ2, iQ3, iQ4);
            r1 = iQ;
            iA = iQ2;
            if (!zEvaluate) {
                i4 = i4;
                c0Var2.f0(iG);
                return null;
            }
        } else {
            iA = iQ2;
            r1 = iQ;
        }
        i4 = i4;
        if (i4 == 3) {
            z2 = (iY & 128) != 0;
            z4 = (iY & 64) != 0;
            z3 = (iY & 32) != 0;
            z10 = false;
            z11 = z2;
        } else if (i4 == 4) {
            boolean z12 = (iY & 64) != 0;
            boolean z13 = (iY & 8) != 0;
            boolean z14 = (iY & 4) != 0;
            z10 = (iY & 2) != 0;
            z11 = (iY & 1) != 0;
            z3 = z12;
            z2 = z11;
            z11 = z13;
            z4 = z14;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z10 = false;
        }
        if (z11 || z4) {
            t.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            c0Var2.f0(iG);
            return null;
        }
        if (z3) {
            iA--;
            c0Var2.g0(1);
        }
        if (z2) {
            iA -= 4;
            c0Var2.g0(4);
        }
        if (z10) {
            iA = A(c0Var2, iA);
        }
        try {
            try {
                if (r1 == 84 && iA == 88 && iQ3 == 88 && (i4 == 2 || iQ4 == 88)) {
                    objG = s(c0Var2, iA);
                } else if (r1 == 84) {
                    objG = q(c0Var2, iA, x(i4, r1, iA, iQ3, iQ4));
                } else if (r1 == 87 && iA == 88 && iQ3 == 88 && (i4 == 2 || iQ4 == 88)) {
                    objG = u(c0Var2, iA);
                } else if (r1 == 87) {
                    objG = t(c0Var2, iA, x(i4, r1, iA, iQ3, iQ4));
                } else {
                    if (r1 != 80 || iA != 82 || iQ3 != 73 || iQ4 != 86) {
                        if (r1 == 71 && iA == 69 && iQ3 == 79 && (iQ4 == 66 || i4 == 2)) {
                            objG = l(c0Var2, iA);
                        } else {
                            th2 = null;
                            try {
                                if (i4 != 2 ? r1 == 65 && iA == 80 && iQ3 == 73 && iQ4 == 67 : r1 == 80 && iA == 73 && iQ3 == 67) {
                                    objG = f(c0Var2, iA, i4);
                                } else {
                                    if (r1 != 67 || iA != 79 || iQ3 != 77 || (iQ4 != 77 && i4 != 2)) {
                                        if (r1 == 67 && iA == 72 && iQ3 == 65 && iQ4 == 80) {
                                            r1 = r1;
                                            iA = iA;
                                            iQ4 = iQ4;
                                            iA = iA;
                                            i3 = iQ3;
                                            try {
                                                objG = h(c0Var2, iA, i4, z, i2, aVar);
                                                i4 = i;
                                                r1 = c0Var;
                                            } catch (Exception | OutOfMemoryError e) {
                                                e = e;
                                                i4 = i;
                                                r3 = c0Var;
                                                r11 = r1;
                                                r3.f0(iG);
                                                r12 = th2;
                                                r13 = r11;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r2 = c0Var;
                                                r2.f0(iG);
                                                throw th;
                                            }
                                        } else {
                                            r1 = r1;
                                            iA = iA;
                                            iQ4 = iQ4;
                                            iA = iA;
                                            i3 = iQ3;
                                            try {
                                                if (r1 == 67 && iA == 84 && i3 == 79 && iQ4 == 67) {
                                                    i4 = i;
                                                    c0 c0Var3 = c0Var;
                                                    objG = i(c0Var3, iA, i4, z, i2, aVar);
                                                    r1 = c0Var3;
                                                } else {
                                                    i4 = i;
                                                    c0 c0Var4 = c0Var;
                                                    if (r1 == 77 && iA == 76 && i3 == 76 && iQ4 == 84) {
                                                        objG = n(c0Var4, iA);
                                                        r1 = c0Var4;
                                                    } else {
                                                        objG = g(c0Var4, iA, x(i4, r1, iA, i3, iQ4));
                                                        r1 = c0Var4;
                                                    }
                                                }
                                            } catch (Exception | OutOfMemoryError e2) {
                                                e = e2;
                                                r3 = r1;
                                                r11 = r1;
                                                r3.f0(iG);
                                                r12 = th2;
                                                r13 = r11;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r2 = r1;
                                                r2.f0(iG);
                                                throw th;
                                            }
                                        }
                                        if (r12 == 0) {
                                            t.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
                                        }
                                        return r12;
                                    }
                                    objG = j(c0Var2, iA);
                                }
                                r1 = c0Var2;
                                iA = iA;
                                r1 = r1;
                                i3 = iQ3;
                            } catch (Exception | OutOfMemoryError e3) {
                                e = e3;
                                r10 = r1;
                                iA = iA;
                                i3 = iQ3;
                                r3 = c0Var2;
                                r11 = r10;
                                r3.f0(iG);
                                r12 = th2;
                                r13 = r11;
                                if (r12 == 0) {
                                    t.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
                                }
                                return r12;
                            }
                        }
                        r1.f0(iG);
                        r12 = objG;
                        e = th2;
                        r13 = r1;
                        if (r12 == 0) {
                            t.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
                        }
                        return r12;
                    }
                    objG = o(c0Var2, iA);
                }
                r1 = c0Var2;
                iA = iA;
                th2 = null;
                r1 = r1;
                i3 = iQ3;
                r1.f0(iG);
                r12 = objG;
                e = th2;
                r13 = r1;
            } catch (Throwable th5) {
                th = th5;
                r2 = c0Var2;
            }
        } catch (Exception | OutOfMemoryError e4) {
            e = e4;
            r10 = r1;
            iA = iA;
            th2 = null;
        }
        if (r12 == 0) {
            t.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
        }
        return r12;
    }

    private static f l(c0 c0Var, int i) {
        int iQ = c0Var.Q();
        Charset charsetW = w(iQ);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c0Var.u(bArr, 0, i2);
        int iZ = z(bArr, 0);
        String strU = v.u(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
        int i3 = iZ + 1;
        int iY = y(bArr, i3, iQ);
        String strP = p(bArr, i3, iY, charsetW);
        int iV = iY + v(iQ);
        int iY2 = y(bArr, iV, iQ);
        return new f(strU, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iQ), i2));
    }

    private static b m(c0 c0Var) {
        if (c0Var.a() < 10) {
            t.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iT = c0Var.T();
        if (iT != 4801587) {
            t.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iT)));
            return null;
        }
        int iQ = c0Var.Q();
        c0Var.g0(1);
        int iQ2 = c0Var.Q();
        int iP = c0Var.P();
        if (iQ == 2) {
            if ((iQ2 & 64) != 0) {
                t.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iQ == 3) {
            if ((iQ2 & 64) != 0) {
                int iZ = c0Var.z();
                c0Var.g0(iZ);
                iP -= iZ + 4;
            }
        } else {
            if (iQ != 4) {
                t.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iQ);
                return null;
            }
            if ((iQ2 & 64) != 0) {
                int iP2 = c0Var.P();
                c0Var.g0(iP2 - 4);
                iP -= iP2;
            }
            if ((iQ2 & 16) != 0) {
                iP -= 10;
            }
        }
        return new b(iQ, iQ < 4 && (iQ2 & 128) != 0, iP);
    }

    private static l n(c0 c0Var, int i) {
        int iY = c0Var.Y();
        int iT = c0Var.T();
        int iT2 = c0Var.T();
        int iQ = c0Var.Q();
        int iQ2 = c0Var.Q();
        b0 b0Var = new b0();
        b0Var.m(c0Var);
        int i2 = ((i - 10) * 8) / (iQ + iQ2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iH = b0Var.h(iQ);
            int iH2 = b0Var.h(iQ2);
            iArr[i3] = iH;
            iArr2[i3] = iH2;
        }
        return new l(iY, iT, iT2, iArr, iArr2);
    }

    private static m o(c0 c0Var, int i) {
        byte[] bArr = new byte[i];
        c0Var.u(bArr, 0, i);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1), d(bArr, iZ + 1, i));
    }

    private static String p(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? ResidentOffersDataFactory.EMPTY_STRING : new String(bArr, i, i2 - i, charset);
    }

    private static n q(c0 c0Var, int i, String str) {
        if (i < 1) {
            return null;
        }
        int iQ = c0Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c0Var.u(bArr, 0, i2);
        return new n(str, null, r(bArr, iQ, 0));
    }

    private static y0<String> r(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return y0.y(ResidentOffersDataFactory.EMPTY_STRING);
        }
        y0.a aVarO = y0.o();
        int iY = y(bArr, i2, i);
        while (i2 < iY) {
            aVarO.i(new String(bArr, i2, iY - i2, w(i)));
            i2 = v(i) + iY;
            iY = y(bArr, i2, i);
        }
        y0<String> y0VarM = aVarO.m();
        return y0VarM.isEmpty() ? y0.y(ResidentOffersDataFactory.EMPTY_STRING) : y0VarM;
    }

    private static n s(c0 c0Var, int i) {
        if (i < 1) {
            return null;
        }
        int iQ = c0Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c0Var.u(bArr, 0, i2);
        int iY = y(bArr, 0, iQ);
        return new n("TXXX", new String(bArr, 0, iY, w(iQ)), r(bArr, iQ, iY + v(iQ)));
    }

    private static o t(c0 c0Var, int i, String str) {
        byte[] bArr = new byte[i];
        c0Var.u(bArr, 0, i);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    private static o u(c0 c0Var, int i) {
        if (i < 1) {
            return null;
        }
        int iQ = c0Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c0Var.u(bArr, 0, i2);
        int iY = y(bArr, 0, iQ);
        String str = new String(bArr, 0, iY, w(iQ));
        int iV = iY + v(iQ);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), StandardCharsets.ISO_8859_1));
    }

    private static int v(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static Charset w(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    private static String x(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int y(byte[] bArr, int i, int i2) {
        int iZ = z(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    @Override // s7.d
    protected u b(s7.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public u e(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        c0 c0Var = new c0(bArr, i);
        b bVarM = m(c0Var);
        if (bVarM == null) {
            return null;
        }
        int iG = c0Var.g();
        int i2 = bVarM.a == 2 ? 6 : 10;
        int iA = bVarM.c;
        if (bVarM.b) {
            iA = A(c0Var, bVarM.c);
        }
        c0Var.e0(iG + iA);
        boolean z = false;
        if (!B(c0Var, bVarM.a, i2, false)) {
            if (bVarM.a != 4 || !B(c0Var, 4, i2, true)) {
                t.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.a);
                return null;
            }
            z = true;
        }
        while (c0Var.a() >= i2) {
            i iVarK = k(bVarM.a, c0Var, z, i2, this.a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new u(arrayList);
    }

    public h(a aVar) {
        this.a = aVar;
    }
}
