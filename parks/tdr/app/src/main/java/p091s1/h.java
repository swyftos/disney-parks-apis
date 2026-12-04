package p091s1;

import K0.x;
import K0.y;
import N0.G;
import N0.m;
import N0.u;
import N0.v;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p067n1.c;
import u5.d;
import v5.t;

/* JADX INFO: compiled from: Id3Decoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19778b = new a() { // from class: s1.g
        @Override // s1.h.a
        public final boolean a(int i5, int i6, int i7, int i8, int i9) {
            return h.c(i5, i6, i7, i8, i9);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19779a;

    /* JADX INFO: compiled from: Id3Decoder.java */
    public interface a {
        boolean a(int i5, int i6, int i7, int i8, int i9);
    }

    /* JADX INFO: compiled from: Id3Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f19781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19782c;

        public b(int i5, boolean z4, int i6) {
            this.f19780a = i5;
            this.f19781b = z4;
            this.f19782c = i6;
        }
    }

    public h() {
        this(null);
    }

    private static int A(v vVar, int i5) {
        byte[] bArrE = vVar.e();
        int iF = vVar.f();
        int i6 = iF;
        while (true) {
            int i7 = i6 + 1;
            if (i7 >= iF + i5) {
                return i5;
            }
            if ((bArrE[i6] & 255) == 255 && bArrE[i7] == 0) {
                System.arraycopy(bArrE, i6 + 2, bArrE, i7, (i5 - (i6 - iF)) - 2);
                i5--;
            }
            i6 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean B(v vVar, int i5, int i6, boolean z4) {
        int iK;
        long jK;
        int iN;
        int i7;
        int iF = vVar.f();
        while (true) {
            try {
                boolean z5 = true;
                if (vVar.a() < i6) {
                    vVar.U(iF);
                    return true;
                }
                if (i5 >= 3) {
                    iK = vVar.q();
                    jK = vVar.J();
                    iN = vVar.N();
                } else {
                    iK = vVar.K();
                    jK = vVar.K();
                    iN = 0;
                }
                if (iK == 0 && jK == 0 && iN == 0) {
                    vVar.U(iF);
                    return true;
                }
                if (i5 == 4 && !z4) {
                    if ((8421504 & jK) != 0) {
                        vVar.U(iF);
                        return false;
                    }
                    jK = (((jK >> 24) & 255) << 21) | (jK & 255) | (((jK >> 8) & 255) << 7) | (((jK >> 16) & 255) << 14);
                }
                if (i5 == 4) {
                    i7 = (iN & 64) != 0 ? 1 : 0;
                    if ((iN & 1) == 0) {
                        z5 = false;
                    }
                } else if (i5 == 3) {
                    i7 = (iN & 32) != 0 ? 1 : 0;
                    if ((iN & 128) == 0) {
                        z5 = false;
                    }
                } else {
                    i7 = 0;
                    z5 = false;
                }
                if (z5) {
                    i7 += 4;
                }
                if (jK < i7) {
                    vVar.U(iF);
                    return false;
                }
                if (vVar.a() < jK) {
                    vVar.U(iF);
                    return false;
                }
                vVar.V((int) jK);
            } catch (Throwable th) {
                vVar.U(iF);
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean c(int i5, int i6, int i7, int i8, int i9) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i5, int i6) {
        return i6 <= i5 ? G.f3057f : Arrays.copyOfRange(bArr, i5, i6);
    }

    private static p091s1.a f(v vVar, int i5, int i6) {
        int iZ;
        String str;
        int iH = vVar.H();
        Charset charsetW = w(iH);
        int i7 = i5 - 1;
        byte[] bArr = new byte[i7];
        vVar.l(bArr, 0, i7);
        if (i6 == 2) {
            str = "image/" + u5.b.e(new String(bArr, 0, 3, d.b));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strE = u5.b.e(new String(bArr, 0, iZ, d.b));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i8 = bArr[iZ + 1] & 255;
        int i9 = iZ + 2;
        int iY = y(bArr, i9, iH);
        return new p091s1.a(str, new String(bArr, i9, iY - i9, charsetW), i8, d(bArr, iY + v(iH), i7));
    }

    private static p091s1.b g(v vVar, int i5, String str) {
        byte[] bArr = new byte[i5];
        vVar.l(bArr, 0, i5);
        return new p091s1.b(str, bArr);
    }

    private static c h(v vVar, int i5, int i6, boolean z4, int i7, a aVar) throws Throwable {
        int iF = vVar.f();
        int iZ = z(vVar.e(), iF);
        String str = new String(vVar.e(), iF, iZ - iF, d.b);
        vVar.U(iZ + 1);
        int iQ = vVar.q();
        int iQ2 = vVar.q();
        long J4 = vVar.J();
        if (J4 == 4294967295L) {
            J4 = -1;
        }
        long J5 = vVar.J();
        long j5 = J5 == 4294967295L ? -1L : J5;
        ArrayList arrayList = new ArrayList();
        int i8 = iF + i5;
        while (vVar.f() < i8) {
            i iVarK = k(i6, vVar, z4, i7, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iQ, iQ2, J4, j5, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(v vVar, int i5, int i6, boolean z4, int i7, a aVar) throws Throwable {
        int iF = vVar.f();
        int iZ = z(vVar.e(), iF);
        String str = new String(vVar.e(), iF, iZ - iF, d.b);
        vVar.U(iZ + 1);
        int iH = vVar.H();
        boolean z5 = (iH & 2) != 0;
        boolean z6 = (iH & 1) != 0;
        int iH2 = vVar.H();
        String[] strArr = new String[iH2];
        for (int i8 = 0; i8 < iH2; i8++) {
            int iF2 = vVar.f();
            int iZ2 = z(vVar.e(), iF2);
            strArr[i8] = new String(vVar.e(), iF2, iZ2 - iF2, d.b);
            vVar.U(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i9 = iF + i5;
        while (vVar.f() < i9) {
            i iVarK = k(i6, vVar, z4, i7, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z5, z6, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(v vVar, int i5) {
        if (i5 < 4) {
            return null;
        }
        int iH = vVar.H();
        Charset charsetW = w(iH);
        byte[] bArr = new byte[3];
        vVar.l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i6 = i5 - 4;
        byte[] bArr2 = new byte[i6];
        vVar.l(bArr2, 0, i6);
        int iY = y(bArr2, 0, iH);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iH);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iH), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0237  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0237, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [s1.i] */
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
    /* JADX WARN: Type inference failed for: r1v24, types: [N0.v] */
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
    /* JADX WARN: Type inference failed for: r1v8, types: [N0.v] */
    /* JADX WARN: Type inference failed for: r1v9, types: [N0.v] */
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
    private static i k(int i5, v vVar, boolean z4, int i6, a aVar) throws Throwable {
        int iL;
        ?? r5;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        ?? r8;
        Throwable th;
        ?? r6;
        int i7;
        ?? r9;
        ?? r7;
        ?? r12;
        ?? r10;
        Parcelable parcelableG;
        int i8 = i5;
        v vVar2 = vVar;
        int iH = vVar2.H();
        int iH2 = vVar2.H();
        int iH3 = vVar2.H();
        boolean z9 = false;
        int iH4 = i8 >= 3 ? vVar2.H() : 0;
        if (i8 == 4) {
            iL = vVar2.L();
            if (!z4) {
                iL = (((iL >> 24) & 255) << 21) | (iL & 255) | (((iL >> 8) & 255) << 7) | (((iL >> 16) & 255) << 14);
            }
        } else {
            iL = i8 == 3 ? vVar2.L() : vVar2.K();
        }
        int iA = iL;
        int iN = i8 >= 3 ? vVar2.N() : 0;
        if (iH == 0 && iH2 == 0 && iH3 == 0 && iH4 == 0 && iA == 0 && iN == 0) {
            vVar2.U(vVar2.g());
            return null;
        }
        int iF = vVar2.f() + iA;
        if (iF > vVar2.g()) {
            m.h("Id3Decoder", "Frame size exceeds remaining tag data");
            vVar2.U(vVar2.g());
            return null;
        }
        if (aVar != null) {
            boolean zA = aVar.a(i8, iH, iH2, iH3, iH4);
            r5 = iH;
            iA = iH2;
            if (!zA) {
                i8 = i8;
                vVar2.U(iF);
                return null;
            }
        } else {
            iA = iH2;
            r5 = iH;
        }
        i8 = i8;
        if (i8 == 3) {
            z5 = (iN & 128) != 0;
            z7 = (iN & 64) != 0;
            z6 = (iN & 32) != 0;
            z8 = false;
            z9 = z5;
        } else if (i8 == 4) {
            boolean z10 = (iN & 64) != 0;
            boolean z11 = (iN & 8) != 0;
            boolean z12 = (iN & 4) != 0;
            z8 = (iN & 2) != 0;
            z9 = (iN & 1) != 0;
            z6 = z10;
            z5 = z9;
            z9 = z11;
            z7 = z12;
        } else {
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
        }
        if (z9 || z7) {
            m.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            vVar2.U(iF);
            return null;
        }
        if (z6) {
            iA--;
            vVar2.V(1);
        }
        if (z5) {
            iA -= 4;
            vVar2.V(4);
        }
        if (z8) {
            iA = A(vVar2, iA);
        }
        try {
            try {
                if (r5 == 84 && iA == 88 && iH3 == 88 && (i8 == 2 || iH4 == 88)) {
                    parcelableG = s(vVar2, iA);
                } else if (r5 == 84) {
                    parcelableG = q(vVar2, iA, x(i8, r5, iA, iH3, iH4));
                } else if (r5 == 87 && iA == 88 && iH3 == 88 && (i8 == 2 || iH4 == 88)) {
                    parcelableG = u(vVar2, iA);
                } else if (r5 == 87) {
                    parcelableG = t(vVar2, iA, x(i8, r5, iA, iH3, iH4));
                } else {
                    if (r5 != 80 || iA != 82 || iH3 != 73 || iH4 != 86) {
                        if (r5 == 71 && iA == 69 && iH3 == 79 && (iH4 == 66 || i8 == 2)) {
                            parcelableG = l(vVar2, iA);
                        } else {
                            th = null;
                            try {
                                if (i8 != 2 ? r5 == 65 && iA == 80 && iH3 == 73 && iH4 == 67 : r5 == 80 && iA == 73 && iH3 == 67) {
                                    parcelableG = f(vVar2, iA, i8);
                                } else {
                                    if (r5 != 67 || iA != 79 || iH3 != 77 || (iH4 != 77 && i8 != 2)) {
                                        if (r5 == 67 && iA == 72 && iH3 == 65 && iH4 == 80) {
                                            r5 = r5;
                                            iA = iA;
                                            iH4 = iH4;
                                            iA = iA;
                                            i7 = iH3;
                                            try {
                                                parcelableG = h(vVar2, iA, i8, z4, i6, aVar);
                                                i8 = i5;
                                                r5 = vVar;
                                            } catch (Exception | OutOfMemoryError e5) {
                                                e = e5;
                                                i8 = i5;
                                                r7 = vVar;
                                                r9 = r5;
                                                r7.U(iF);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r6 = vVar;
                                                r6.U(iF);
                                                throw th;
                                            }
                                        } else {
                                            r5 = r5;
                                            iA = iA;
                                            iH4 = iH4;
                                            iA = iA;
                                            i7 = iH3;
                                            try {
                                                if (r5 == 67 && iA == 84 && i7 == 79 && iH4 == 67) {
                                                    i8 = i5;
                                                    v vVar3 = vVar;
                                                    parcelableG = i(vVar3, iA, i8, z4, i6, aVar);
                                                    r5 = vVar3;
                                                } else {
                                                    i8 = i5;
                                                    v vVar4 = vVar;
                                                    if (r5 == 77 && iA == 76 && i7 == 76 && iH4 == 84) {
                                                        parcelableG = n(vVar4, iA);
                                                        r5 = vVar4;
                                                    } else {
                                                        parcelableG = g(vVar4, iA, x(i8, r5, iA, i7, iH4));
                                                        r5 = vVar4;
                                                    }
                                                }
                                            } catch (Exception | OutOfMemoryError e6) {
                                                e = e6;
                                                r7 = r5;
                                                r9 = r5;
                                                r7.U(iF);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r6 = r5;
                                                r6.U(iF);
                                                throw th;
                                            }
                                        }
                                        if (r12 == 0) {
                                            m.i("Id3Decoder", "Failed to decode frame: id=" + x(i8, r10, iA, i7, iH4) + ", frameSize=" + iA, e);
                                        }
                                        return r12;
                                    }
                                    parcelableG = j(vVar2, iA);
                                }
                                r5 = vVar2;
                                iA = iA;
                                r5 = r5;
                                i7 = iH3;
                            } catch (Exception | OutOfMemoryError e7) {
                                e = e7;
                                r8 = r5;
                                iA = iA;
                                i7 = iH3;
                                r7 = vVar2;
                                r9 = r8;
                                r7.U(iF);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    m.i("Id3Decoder", "Failed to decode frame: id=" + x(i8, r10, iA, i7, iH4) + ", frameSize=" + iA, e);
                                }
                                return r12;
                            }
                        }
                        r5.U(iF);
                        r12 = parcelableG;
                        e = th;
                        r10 = r5;
                        if (r12 == 0) {
                            m.i("Id3Decoder", "Failed to decode frame: id=" + x(i8, r10, iA, i7, iH4) + ", frameSize=" + iA, e);
                        }
                        return r12;
                    }
                    parcelableG = o(vVar2, iA);
                }
                r5 = vVar2;
                iA = iA;
                th = null;
                r5 = r5;
                i7 = iH3;
                r5.U(iF);
                r12 = parcelableG;
                e = th;
                r10 = r5;
            } catch (Throwable th4) {
                th = th4;
                r6 = vVar2;
            }
        } catch (Exception | OutOfMemoryError e8) {
            e = e8;
            r8 = r5;
            iA = iA;
            th = null;
        }
        if (r12 == 0) {
            m.i("Id3Decoder", "Failed to decode frame: id=" + x(i8, r10, iA, i7, iH4) + ", frameSize=" + iA, e);
        }
        return r12;
    }

    private static f l(v vVar, int i5) {
        int iH = vVar.H();
        Charset charsetW = w(iH);
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        vVar.l(bArr, 0, i6);
        int iZ = z(bArr, 0);
        String strP = y.p(new String(bArr, 0, iZ, d.b));
        int i7 = iZ + 1;
        int iY = y(bArr, i7, iH);
        String strP2 = p(bArr, i7, iY, charsetW);
        int iV = iY + v(iH);
        int iY2 = y(bArr, iV, iH);
        return new f(strP, strP2, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iH), i6));
    }

    private static b m(v vVar) {
        if (vVar.a() < 10) {
            m.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iK = vVar.K();
        if (iK != 4801587) {
            m.h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iK)));
            return null;
        }
        int iH = vVar.H();
        vVar.V(1);
        int iH2 = vVar.H();
        int iG = vVar.G();
        if (iH == 2) {
            if ((iH2 & 64) != 0) {
                m.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iH == 3) {
            if ((iH2 & 64) != 0) {
                int iQ = vVar.q();
                vVar.V(iQ);
                iG -= iQ + 4;
            }
        } else {
            if (iH != 4) {
                m.h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iH);
                return null;
            }
            if ((iH2 & 64) != 0) {
                int iG2 = vVar.G();
                vVar.V(iG2 - 4);
                iG -= iG2;
            }
            if ((iH2 & 16) != 0) {
                iG -= 10;
            }
        }
        return new b(iH, iH < 4 && (iH2 & 128) != 0, iG);
    }

    private static l n(v vVar, int i5) {
        int iN = vVar.N();
        int iK = vVar.K();
        int iK2 = vVar.K();
        int iH = vVar.H();
        int iH2 = vVar.H();
        u uVar = new u();
        uVar.m(vVar);
        int i6 = ((i5 - 10) * 8) / (iH + iH2);
        int[] iArr = new int[i6];
        int[] iArr2 = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            int iH3 = uVar.h(iH);
            int iH4 = uVar.h(iH2);
            iArr[i7] = iH3;
            iArr2[i7] = iH4;
        }
        return new l(iN, iK, iK2, iArr, iArr2);
    }

    private static m o(v vVar, int i5) {
        byte[] bArr = new byte[i5];
        vVar.l(bArr, 0, i5);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, d.b), d(bArr, iZ + 1, i5));
    }

    private static String p(byte[] bArr, int i5, int i6, Charset charset) {
        return (i6 <= i5 || i6 > bArr.length) ? "" : new String(bArr, i5, i6 - i5, charset);
    }

    private static n q(v vVar, int i5, String str) {
        if (i5 < 1) {
            return null;
        }
        int iH = vVar.H();
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        vVar.l(bArr, 0, i6);
        return new n(str, null, r(bArr, iH, 0));
    }

    private static t<String> r(byte[] bArr, int i5, int i6) {
        if (i6 >= bArr.length) {
            return t.C("");
        }
        t.a aVarS = t.s();
        int iY = y(bArr, i6, i5);
        while (i6 < iY) {
            aVarS.h(new String(bArr, i6, iY - i6, w(i5)));
            i6 = v(i5) + iY;
            iY = y(bArr, i6, i5);
        }
        t<String> tVarK = aVarS.k();
        return tVarK.isEmpty() ? t.C("") : tVarK;
    }

    private static n s(v vVar, int i5) {
        if (i5 < 1) {
            return null;
        }
        int iH = vVar.H();
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        vVar.l(bArr, 0, i6);
        int iY = y(bArr, 0, iH);
        return new n("TXXX", new String(bArr, 0, iY, w(iH)), r(bArr, iH, iY + v(iH)));
    }

    private static o t(v vVar, int i5, String str) {
        byte[] bArr = new byte[i5];
        vVar.l(bArr, 0, i5);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), d.b));
    }

    private static o u(v vVar, int i5) {
        if (i5 < 1) {
            return null;
        }
        int iH = vVar.H();
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        vVar.l(bArr, 0, i6);
        int iY = y(bArr, 0, iH);
        String str = new String(bArr, 0, iY, w(iH));
        int iV = iY + v(iH);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), d.b));
    }

    private static int v(int i5) {
        return (i5 == 0 || i5 == 3) ? 1 : 2;
    }

    private static Charset w(int i5) {
        if (i5 == 1) {
            return d.f;
        }
        if (i5 != 2) {
            return i5 != 3 ? d.b : d.c;
        }
        return d.d;
    }

    private static String x(int i5, int i6, int i7, int i8, int i9) {
        return i5 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
    }

    private static int y(byte[] bArr, int i5, int i6) {
        int iZ = z(bArr, i5);
        if (i6 == 0 || i6 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i5) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i5) {
        while (i5 < bArr.length) {
            if (bArr[i5] == 0) {
                return i5;
            }
            i5++;
        }
        return bArr.length;
    }

    @Override // p067n1.c
    protected x b(p067n1.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public x e(byte[] bArr, int i5) throws Throwable {
        ArrayList arrayList = new ArrayList();
        v vVar = new v(bArr, i5);
        b bVarM = m(vVar);
        if (bVarM == null) {
            return null;
        }
        int iF = vVar.f();
        int i6 = bVarM.f19780a == 2 ? 6 : 10;
        int iA = bVarM.f19782c;
        if (bVarM.f19781b) {
            iA = A(vVar, bVarM.f19782c);
        }
        vVar.T(iF + iA);
        boolean z4 = false;
        if (!B(vVar, bVarM.f19780a, i6, false)) {
            if (bVarM.f19780a != 4 || !B(vVar, 4, i6, true)) {
                m.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f19780a);
                return null;
            }
            z4 = true;
        }
        while (vVar.a() >= i6) {
            i iVarK = k(bVarM.f19780a, vVar, z4, i6, this.f19779a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new x(arrayList);
    }

    public h(a aVar) {
        this.f19779a = aVar;
    }
}
