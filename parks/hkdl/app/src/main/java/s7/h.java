package s7;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.collect.j0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import x5.u;
import z5.d0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h extends n7.d {
    public static final a b = new a() { // from class: s7.g
        @Override // s7.h.a
        public final boolean a(int i, int i2, int i3, int i4, int i5) {
            return h.c(i, i2, i3, i4, i5);
        }
    };
    private final a a;

    public interface a {
        boolean a(int i, int i2, int i3, int i4, int i5);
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

    private static int A(e0 e0Var, int i) {
        byte[] bArrF = e0Var.f();
        int iG = e0Var.g();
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
    private static boolean B(e0 e0Var, int i, int i2, boolean z) {
        int iT;
        long jT;
        int iY;
        int i3;
        int iG = e0Var.g();
        while (true) {
            try {
                boolean z2 = true;
                if (e0Var.a() < i2) {
                    e0Var.f0(iG);
                    return true;
                }
                if (i >= 3) {
                    iT = e0Var.z();
                    jT = e0Var.S();
                    iY = e0Var.Y();
                } else {
                    iT = e0Var.T();
                    jT = e0Var.T();
                    iY = 0;
                }
                if (iT == 0 && jT == 0 && iY == 0) {
                    e0Var.f0(iG);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jT) != 0) {
                        e0Var.f0(iG);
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
                    if ((iY & BmTrackAnimation.TRACK_MOVE_FORWARD) == 0) {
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
                    e0Var.f0(iG);
                    return false;
                }
                if (e0Var.a() < jT) {
                    e0Var.f0(iG);
                    return false;
                }
                e0Var.g0((int) jT);
            } catch (Throwable th2) {
                e0Var.f0(iG);
                throw th2;
            }
        }
    }

    public static /* synthetic */ boolean c(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i, int i2) {
        return i2 <= i ? t0.f : Arrays.copyOfRange(bArr, i, i2);
    }

    private static s7.a f(e0 e0Var, int i, int i2) {
        int iZ;
        String str;
        int iQ = e0Var.Q();
        Charset charsetW = w(iQ);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        e0Var.u(bArr, 0, i3);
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
        return new s7.a(str, new String(bArr, i5, iY - i5, charsetW), i4, d(bArr, iY + v(iQ), i3));
    }

    private static s7.b g(e0 e0Var, int i, String str) {
        byte[] bArr = new byte[i];
        e0Var.u(bArr, 0, i);
        return new s7.b(str, bArr);
    }

    private static c h(e0 e0Var, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int iG = e0Var.g();
        int iZ = z(e0Var.f(), iG);
        String str = new String(e0Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        e0Var.f0(iZ + 1);
        int iZ2 = e0Var.z();
        int iZ3 = e0Var.z();
        long jS = e0Var.S();
        if (jS == 4294967295L) {
            jS = -1;
        }
        long jS2 = e0Var.S();
        long j = jS2 == 4294967295L ? -1L : jS2;
        ArrayList arrayList = new ArrayList();
        int i4 = iG + i;
        while (e0Var.g() < i4) {
            i iVarK = k(i2, e0Var, z, i3, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iZ2, iZ3, jS, j, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(e0 e0Var, int i, int i2, boolean z, int i3, a aVar) throws Throwable {
        int iG = e0Var.g();
        int iZ = z(e0Var.f(), iG);
        String str = new String(e0Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        e0Var.f0(iZ + 1);
        int iQ = e0Var.Q();
        boolean z2 = (iQ & 2) != 0;
        boolean z3 = (iQ & 1) != 0;
        int iQ2 = e0Var.Q();
        String[] strArr = new String[iQ2];
        for (int i4 = 0; i4 < iQ2; i4++) {
            int iG2 = e0Var.g();
            int iZ2 = z(e0Var.f(), iG2);
            strArr[i4] = new String(e0Var.f(), iG2, iZ2 - iG2, StandardCharsets.ISO_8859_1);
            e0Var.f0(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iG + i;
        while (e0Var.g() < i5) {
            i iVarK = k(i2, e0Var, z, i3, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z2, z3, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(e0 e0Var, int i) {
        if (i < 4) {
            return null;
        }
        int iQ = e0Var.Q();
        Charset charsetW = w(iQ);
        byte[] bArr = new byte[3];
        e0Var.u(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        e0Var.u(bArr2, 0, i2);
        int iY = y(bArr2, 0, iQ);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iQ);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iQ), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0237  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0237, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [s7.i] */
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
    /* JADX WARN: Type inference failed for: r1v24, types: [z5.e0] */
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
    /* JADX WARN: Type inference failed for: r1v8, types: [z5.e0] */
    /* JADX WARN: Type inference failed for: r1v9, types: [z5.e0] */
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
    private static i k(int i, e0 e0Var, boolean z, int i2, a aVar) throws Throwable {
        int iU;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ?? r10;
        Throwable th2;
        ?? r2;
        int i3;
        ?? r11;
        ?? r3;
        ?? r12;
        ?? r13;
        u.a aVarG;
        int i4 = i;
        e0 e0Var2 = e0Var;
        int iQ = e0Var2.Q();
        int iQ2 = e0Var2.Q();
        int iQ3 = e0Var2.Q();
        boolean z10 = false;
        int iQ4 = i4 >= 3 ? e0Var2.Q() : 0;
        if (i4 == 4) {
            iU = e0Var2.U();
            if (!z) {
                iU = (((iU >> 24) & 255) << 21) | (iU & 255) | (((iU >> 8) & 255) << 7) | (((iU >> 16) & 255) << 14);
            }
        } else {
            iU = i4 == 3 ? e0Var2.U() : e0Var2.T();
        }
        int iA = iU;
        int iY = i4 >= 3 ? e0Var2.Y() : 0;
        if (iQ == 0 && iQ2 == 0 && iQ3 == 0 && iQ4 == 0 && iA == 0 && iY == 0) {
            e0Var2.f0(e0Var2.j());
            return null;
        }
        int iG = e0Var2.g() + iA;
        if (iG > e0Var2.j()) {
            v.h("Id3Decoder", "Frame size exceeds remaining tag data");
            e0Var2.f0(e0Var2.j());
            return null;
        }
        if (aVar != null) {
            boolean zA = aVar.a(i4, iQ, iQ2, iQ3, iQ4);
            r1 = iQ;
            iA = iQ2;
            if (!zA) {
                i4 = i4;
                e0Var2.f0(iG);
                return null;
            }
        } else {
            iA = iQ2;
            r1 = iQ;
        }
        i4 = i4;
        if (i4 == 3) {
            z2 = (iY & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0;
            z4 = (iY & 64) != 0;
            z3 = (iY & 32) != 0;
            z5 = false;
            z10 = z2;
        } else if (i4 == 4) {
            boolean z11 = (iY & 64) != 0;
            boolean z12 = (iY & 8) != 0;
            boolean z13 = (iY & 4) != 0;
            z5 = (iY & 2) != 0;
            z10 = (iY & 1) != 0;
            z3 = z11;
            z2 = z10;
            z10 = z12;
            z4 = z13;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (z10 || z4) {
            v.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            e0Var2.f0(iG);
            return null;
        }
        if (z3) {
            iA--;
            e0Var2.g0(1);
        }
        if (z2) {
            iA -= 4;
            e0Var2.g0(4);
        }
        if (z5) {
            iA = A(e0Var2, iA);
        }
        try {
            try {
                if (r1 == 84 && iA == 88 && iQ3 == 88 && (i4 == 2 || iQ4 == 88)) {
                    aVarG = s(e0Var2, iA);
                } else if (r1 == 84) {
                    aVarG = q(e0Var2, iA, x(i4, r1, iA, iQ3, iQ4));
                } else if (r1 == 87 && iA == 88 && iQ3 == 88 && (i4 == 2 || iQ4 == 88)) {
                    aVarG = u(e0Var2, iA);
                } else if (r1 == 87) {
                    aVarG = t(e0Var2, iA, x(i4, r1, iA, iQ3, iQ4));
                } else {
                    if (r1 != 80 || iA != 82 || iQ3 != 73 || iQ4 != 86) {
                        if (r1 == 71 && iA == 69 && iQ3 == 79 && (iQ4 == 66 || i4 == 2)) {
                            aVarG = l(e0Var2, iA);
                        } else {
                            th2 = null;
                            try {
                                if (i4 != 2 ? r1 == 65 && iA == 80 && iQ3 == 73 && iQ4 == 67 : r1 == 80 && iA == 73 && iQ3 == 67) {
                                    aVarG = f(e0Var2, iA, i4);
                                } else {
                                    if (r1 != 67 || iA != 79 || iQ3 != 77 || (iQ4 != 77 && i4 != 2)) {
                                        if (r1 == 67 && iA == 72 && iQ3 == 65 && iQ4 == 80) {
                                            r1 = r1;
                                            iA = iA;
                                            iQ4 = iQ4;
                                            iA = iA;
                                            i3 = iQ3;
                                            try {
                                                aVarG = h(e0Var2, iA, i4, z, i2, aVar);
                                                i4 = i;
                                                r1 = e0Var;
                                            } catch (Exception | OutOfMemoryError e) {
                                                e = e;
                                                i4 = i;
                                                r3 = e0Var;
                                                r11 = r1;
                                                r3.f0(iG);
                                                r12 = th2;
                                                r13 = r11;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r2 = e0Var;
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
                                                    e0 e0Var3 = e0Var;
                                                    aVarG = i(e0Var3, iA, i4, z, i2, aVar);
                                                    r1 = e0Var3;
                                                } else {
                                                    i4 = i;
                                                    e0 e0Var4 = e0Var;
                                                    if (r1 == 77 && iA == 76 && i3 == 76 && iQ4 == 84) {
                                                        aVarG = n(e0Var4, iA);
                                                        r1 = e0Var4;
                                                    } else {
                                                        aVarG = g(e0Var4, iA, x(i4, r1, iA, i3, iQ4));
                                                        r1 = e0Var4;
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
                                            v.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
                                        }
                                        return r12;
                                    }
                                    aVarG = j(e0Var2, iA);
                                }
                                r1 = e0Var2;
                                iA = iA;
                                r1 = r1;
                                i3 = iQ3;
                            } catch (Exception | OutOfMemoryError e3) {
                                e = e3;
                                r10 = r1;
                                iA = iA;
                                i3 = iQ3;
                                r3 = e0Var2;
                                r11 = r10;
                                r3.f0(iG);
                                r12 = th2;
                                r13 = r11;
                                if (r12 == 0) {
                                    v.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
                                }
                                return r12;
                            }
                        }
                        r1.f0(iG);
                        r12 = aVarG;
                        e = th2;
                        r13 = r1;
                        if (r12 == 0) {
                            v.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
                        }
                        return r12;
                    }
                    aVarG = o(e0Var2, iA);
                }
                r1 = e0Var2;
                iA = iA;
                th2 = null;
                r1 = r1;
                i3 = iQ3;
                r1.f0(iG);
                r12 = aVarG;
                e = th2;
                r13 = r1;
            } catch (Throwable th5) {
                th = th5;
                r2 = e0Var2;
            }
        } catch (Exception | OutOfMemoryError e4) {
            e = e4;
            r10 = r1;
            iA = iA;
            th2 = null;
        }
        if (r12 == 0) {
            v.i("Id3Decoder", "Failed to decode frame: id=" + x(i4, r13, iA, i3, iQ4) + ", frameSize=" + iA, e);
        }
        return r12;
    }

    private static f l(e0 e0Var, int i) {
        int iQ = e0Var.Q();
        Charset charsetW = w(iQ);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        e0Var.u(bArr, 0, i2);
        int iZ = z(bArr, 0);
        String strU = x5.v.u(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
        int i3 = iZ + 1;
        int iY = y(bArr, i3, iQ);
        String strP = p(bArr, i3, iY, charsetW);
        int iV = iY + v(iQ);
        int iY2 = y(bArr, iV, iQ);
        return new f(strU, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iQ), i2));
    }

    private static b m(e0 e0Var) {
        if (e0Var.a() < 10) {
            v.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iT = e0Var.T();
        if (iT != 4801587) {
            v.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iT)));
            return null;
        }
        int iQ = e0Var.Q();
        e0Var.g0(1);
        int iQ2 = e0Var.Q();
        int iP = e0Var.P();
        if (iQ == 2) {
            if ((iQ2 & 64) != 0) {
                v.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iQ == 3) {
            if ((iQ2 & 64) != 0) {
                int iZ = e0Var.z();
                e0Var.g0(iZ);
                iP -= iZ + 4;
            }
        } else {
            if (iQ != 4) {
                v.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iQ);
                return null;
            }
            if ((iQ2 & 64) != 0) {
                int iP2 = e0Var.P();
                e0Var.g0(iP2 - 4);
                iP -= iP2;
            }
            if ((iQ2 & 16) != 0) {
                iP -= 10;
            }
        }
        return new b(iQ, iQ < 4 && (iQ2 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0, iP);
    }

    private static l n(e0 e0Var, int i) {
        int iY = e0Var.Y();
        int iT = e0Var.T();
        int iT2 = e0Var.T();
        int iQ = e0Var.Q();
        int iQ2 = e0Var.Q();
        d0 d0Var = new d0();
        d0Var.m(e0Var);
        int i2 = ((i - 10) * 8) / (iQ + iQ2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iH = d0Var.h(iQ);
            int iH2 = d0Var.h(iQ2);
            iArr[i3] = iH;
            iArr2[i3] = iH2;
        }
        return new l(iY, iT, iT2, iArr, iArr2);
    }

    private static m o(e0 e0Var, int i) {
        byte[] bArr = new byte[i];
        e0Var.u(bArr, 0, i);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1), d(bArr, iZ + 1, i));
    }

    private static String p(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    private static n q(e0 e0Var, int i, String str) {
        if (i < 1) {
            return null;
        }
        int iQ = e0Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        e0Var.u(bArr, 0, i2);
        return new n(str, null, r(bArr, iQ, 0));
    }

    private static j0<String> r(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return j0.x("");
        }
        j0.a aVarM = j0.m();
        int iY = y(bArr, i2, i);
        while (i2 < iY) {
            aVarM.i(new String(bArr, i2, iY - i2, w(i)));
            i2 = v(i) + iY;
            iY = y(bArr, i2, i);
        }
        j0<String> j0VarM = aVarM.m();
        return j0VarM.isEmpty() ? j0.x("") : j0VarM;
    }

    private static n s(e0 e0Var, int i) {
        if (i < 1) {
            return null;
        }
        int iQ = e0Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        e0Var.u(bArr, 0, i2);
        int iY = y(bArr, 0, iQ);
        return new n("TXXX", new String(bArr, 0, iY, w(iQ)), r(bArr, iQ, iY + v(iQ)));
    }

    private static o t(e0 e0Var, int i, String str) {
        byte[] bArr = new byte[i];
        e0Var.u(bArr, 0, i);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    private static o u(e0 e0Var, int i) {
        if (i < 1) {
            return null;
        }
        int iQ = e0Var.Q();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        e0Var.u(bArr, 0, i2);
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

    @Override // n7.d
    protected u b(n7.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public u e(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        e0 e0Var = new e0(bArr, i);
        b bVarM = m(e0Var);
        if (bVarM == null) {
            return null;
        }
        int iG = e0Var.g();
        int i2 = bVarM.a == 2 ? 6 : 10;
        int iA = bVarM.c;
        if (bVarM.b) {
            iA = A(e0Var, bVarM.c);
        }
        e0Var.e0(iG + iA);
        boolean z = false;
        if (!B(e0Var, bVarM.a, i2, false)) {
            if (bVarM.a != 4 || !B(e0Var, 4, i2, true)) {
                v.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.a);
                return null;
            }
            z = true;
        }
        while (e0Var.a() >= i2) {
            i iVarK = k(bVarM.a, e0Var, z, i2, this.a);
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
