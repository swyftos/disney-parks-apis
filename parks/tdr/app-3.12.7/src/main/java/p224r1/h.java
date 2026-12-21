package p224r1;

import J0.x;
import J0.y;
import M0.G;
import M0.m;
import M0.u;
import M0.v;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p160m1.c;
import p254t5.d;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: Id3Decoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f50967b = new a() { // from class: r1.g
        @Override // r1.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return h.c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f50968a;

    /* JADX INFO: compiled from: Id3Decoder.java */
    public interface a {
        boolean a(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: compiled from: Id3Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f50969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f50970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f50971c;

        public b(int i10, boolean z10, int i11) {
            this.f50969a = i10;
            this.f50970b = z10;
            this.f50971c = i11;
        }
    }

    public h() {
        this(null);
    }

    private static int A(v vVar, int i10) {
        byte[] bArrE = vVar.e();
        int iF = vVar.f();
        int i11 = iF;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iF + i10) {
                return i10;
            }
            if ((bArrE[i11] & 255) == 255 && bArrE[i12] == 0) {
                System.arraycopy(bArrE, i11 + 2, bArrE, i12, (i10 - (i11 - iF)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean B(v vVar, int i10, int i11, boolean z10) {
        int iK;
        long jK;
        int iN;
        int i12;
        int iF = vVar.f();
        while (true) {
            try {
                boolean z11 = true;
                if (vVar.a() < i11) {
                    vVar.U(iF);
                    return true;
                }
                if (i10 >= 3) {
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
                if (i10 == 4 && !z10) {
                    if ((8421504 & jK) != 0) {
                        vVar.U(iF);
                        return false;
                    }
                    jK = (((jK >> 24) & 255) << 21) | (jK & 255) | (((jK >> 8) & 255) << 7) | (((jK >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iN & 64) != 0 ? 1 : 0;
                    if ((iN & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iN & 32) != 0 ? 1 : 0;
                    if ((iN & 128) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jK < i12) {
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

    public static /* synthetic */ boolean c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? G.f7404f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static p224r1.a f(v vVar, int i10, int i11) {
        int iZ;
        String str;
        int iH = vVar.H();
        Charset charsetW = w(iH);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        vVar.l(bArr, 0, i12);
        if (i11 == 2) {
            str = "image/" + p254t5.b.e(new String(bArr, 0, 3, d.f51846b));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strE = p254t5.b.e(new String(bArr, 0, iZ, d.f51846b));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i13 = bArr[iZ + 1] & 255;
        int i14 = iZ + 2;
        int iY = y(bArr, i14, iH);
        return new p224r1.a(str, new String(bArr, i14, iY - i14, charsetW), i13, d(bArr, iY + v(iH), i12));
    }

    private static p224r1.b g(v vVar, int i10, String str) {
        byte[] bArr = new byte[i10];
        vVar.l(bArr, 0, i10);
        return new p224r1.b(str, bArr);
    }

    private static c h(v vVar, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iF = vVar.f();
        int iZ = z(vVar.e(), iF);
        String str = new String(vVar.e(), iF, iZ - iF, d.f51846b);
        vVar.U(iZ + 1);
        int iQ = vVar.q();
        int iQ2 = vVar.q();
        long J10 = vVar.J();
        if (J10 == 4294967295L) {
            J10 = -1;
        }
        long J11 = vVar.J();
        long j10 = J11 == 4294967295L ? -1L : J11;
        ArrayList arrayList = new ArrayList();
        int i13 = iF + i10;
        while (vVar.f() < i13) {
            i iVarK = k(i11, vVar, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iQ, iQ2, J10, j10, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(v vVar, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iF = vVar.f();
        int iZ = z(vVar.e(), iF);
        String str = new String(vVar.e(), iF, iZ - iF, d.f51846b);
        vVar.U(iZ + 1);
        int iH = vVar.H();
        boolean z11 = (iH & 2) != 0;
        boolean z12 = (iH & 1) != 0;
        int iH2 = vVar.H();
        String[] strArr = new String[iH2];
        for (int i13 = 0; i13 < iH2; i13++) {
            int iF2 = vVar.f();
            int iZ2 = z(vVar.e(), iF2);
            strArr[i13] = new String(vVar.e(), iF2, iZ2 - iF2, d.f51846b);
            vVar.U(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iF + i10;
        while (vVar.f() < i14) {
            i iVarK = k(i11, vVar, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(v vVar, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iH = vVar.H();
        Charset charsetW = w(iH);
        byte[] bArr = new byte[3];
        vVar.l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        vVar.l(bArr2, 0, i11);
        int iY = y(bArr2, 0, iH);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iH);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iH), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0237  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x0237, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [r1.i] */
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
    /* JADX WARN: Type inference failed for: r1v24, types: [M0.v] */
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
    /* JADX WARN: Type inference failed for: r1v8, types: [M0.v] */
    /* JADX WARN: Type inference failed for: r1v9, types: [M0.v] */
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
    private static i k(int i10, v vVar, boolean z10, int i11, a aVar) throws Throwable {
        int iL;
        ?? r10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ?? r11;
        Throwable th;
        ?? r12;
        int i12;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        Parcelable parcelableG;
        int i13 = i10;
        v vVar2 = vVar;
        int iH = vVar2.H();
        int iH2 = vVar2.H();
        int iH3 = vVar2.H();
        boolean z15 = false;
        int iH4 = i13 >= 3 ? vVar2.H() : 0;
        if (i13 == 4) {
            iL = vVar2.L();
            if (!z10) {
                iL = (((iL >> 24) & 255) << 21) | (iL & 255) | (((iL >> 8) & 255) << 7) | (((iL >> 16) & 255) << 14);
            }
        } else {
            iL = i13 == 3 ? vVar2.L() : vVar2.K();
        }
        int iA = iL;
        int iN = i13 >= 3 ? vVar2.N() : 0;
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
            boolean zA = aVar.a(i13, iH, iH2, iH3, iH4);
            r10 = iH;
            iA = iH2;
            if (!zA) {
                i13 = i13;
                vVar2.U(iF);
                return null;
            }
        } else {
            iA = iH2;
            r10 = iH;
        }
        i13 = i13;
        if (i13 == 3) {
            z11 = (iN & 128) != 0;
            z13 = (iN & 64) != 0;
            z12 = (iN & 32) != 0;
            z14 = false;
            z15 = z11;
        } else if (i13 == 4) {
            boolean z16 = (iN & 64) != 0;
            boolean z17 = (iN & 8) != 0;
            boolean z18 = (iN & 4) != 0;
            z14 = (iN & 2) != 0;
            z15 = (iN & 1) != 0;
            z12 = z16;
            z11 = z15;
            z15 = z17;
            z13 = z18;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if (z15 || z13) {
            m.h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            vVar2.U(iF);
            return null;
        }
        if (z12) {
            iA--;
            vVar2.V(1);
        }
        if (z11) {
            iA -= 4;
            vVar2.V(4);
        }
        if (z14) {
            iA = A(vVar2, iA);
        }
        try {
            try {
                if (r10 == 84 && iA == 88 && iH3 == 88 && (i13 == 2 || iH4 == 88)) {
                    parcelableG = s(vVar2, iA);
                } else if (r10 == 84) {
                    parcelableG = q(vVar2, iA, x(i13, r10, iA, iH3, iH4));
                } else if (r10 == 87 && iA == 88 && iH3 == 88 && (i13 == 2 || iH4 == 88)) {
                    parcelableG = u(vVar2, iA);
                } else if (r10 == 87) {
                    parcelableG = t(vVar2, iA, x(i13, r10, iA, iH3, iH4));
                } else {
                    if (r10 != 80 || iA != 82 || iH3 != 73 || iH4 != 86) {
                        if (r10 == 71 && iA == 69 && iH3 == 79 && (iH4 == 66 || i13 == 2)) {
                            parcelableG = l(vVar2, iA);
                        } else {
                            th = null;
                            try {
                                if (i13 != 2 ? r10 == 65 && iA == 80 && iH3 == 73 && iH4 == 67 : r10 == 80 && iA == 73 && iH3 == 67) {
                                    parcelableG = f(vVar2, iA, i13);
                                } else {
                                    if (r10 != 67 || iA != 79 || iH3 != 77 || (iH4 != 77 && i13 != 2)) {
                                        if (r10 == 67 && iA == 72 && iH3 == 65 && iH4 == 80) {
                                            r10 = r10;
                                            iA = iA;
                                            iH4 = iH4;
                                            iA = iA;
                                            i12 = iH3;
                                            try {
                                                parcelableG = h(vVar2, iA, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = vVar;
                                            } catch (Exception | OutOfMemoryError e10) {
                                                e = e10;
                                                i13 = i10;
                                                r14 = vVar;
                                                r13 = r10;
                                                r14.U(iF);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r12 = vVar;
                                                r12.U(iF);
                                                throw th;
                                            }
                                        } else {
                                            r10 = r10;
                                            iA = iA;
                                            iH4 = iH4;
                                            iA = iA;
                                            i12 = iH3;
                                            try {
                                                if (r10 == 67 && iA == 84 && i12 == 79 && iH4 == 67) {
                                                    i13 = i10;
                                                    v vVar3 = vVar;
                                                    parcelableG = i(vVar3, iA, i13, z10, i11, aVar);
                                                    r10 = vVar3;
                                                } else {
                                                    i13 = i10;
                                                    v vVar4 = vVar;
                                                    if (r10 == 77 && iA == 76 && i12 == 76 && iH4 == 84) {
                                                        parcelableG = n(vVar4, iA);
                                                        r10 = vVar4;
                                                    } else {
                                                        parcelableG = g(vVar4, iA, x(i13, r10, iA, i12, iH4));
                                                        r10 = vVar4;
                                                    }
                                                }
                                            } catch (Exception | OutOfMemoryError e11) {
                                                e = e11;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.U(iF);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r12 = r10;
                                                r12.U(iF);
                                                throw th;
                                            }
                                        }
                                        if (r15 == 0) {
                                            m.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                                        }
                                        return r15;
                                    }
                                    parcelableG = j(vVar2, iA);
                                }
                                r10 = vVar2;
                                iA = iA;
                                r10 = r10;
                                i12 = iH3;
                            } catch (Exception | OutOfMemoryError e12) {
                                e = e12;
                                r11 = r10;
                                iA = iA;
                                i12 = iH3;
                                r14 = vVar2;
                                r13 = r11;
                                r14.U(iF);
                                r15 = th;
                                r16 = r13;
                                if (r15 == 0) {
                                    m.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                                }
                                return r15;
                            }
                        }
                        r10.U(iF);
                        r15 = parcelableG;
                        e = th;
                        r16 = r10;
                        if (r15 == 0) {
                            m.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
                        }
                        return r15;
                    }
                    parcelableG = o(vVar2, iA);
                }
                r10 = vVar2;
                iA = iA;
                th = null;
                r10 = r10;
                i12 = iH3;
                r10.U(iF);
                r15 = parcelableG;
                e = th;
                r16 = r10;
            } catch (Throwable th4) {
                th = th4;
                r12 = vVar2;
            }
        } catch (Exception | OutOfMemoryError e13) {
            e = e13;
            r11 = r10;
            iA = iA;
            th = null;
        }
        if (r15 == 0) {
            m.i("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iH4) + ", frameSize=" + iA, e);
        }
        return r15;
    }

    private static f l(v vVar, int i10) {
        int iH = vVar.H();
        Charset charsetW = w(iH);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.l(bArr, 0, i11);
        int iZ = z(bArr, 0);
        String strP = y.p(new String(bArr, 0, iZ, d.f51846b));
        int i12 = iZ + 1;
        int iY = y(bArr, i12, iH);
        String strP2 = p(bArr, i12, iY, charsetW);
        int iV = iY + v(iH);
        int iY2 = y(bArr, iV, iH);
        return new f(strP, strP2, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iH), i11));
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

    private static l n(v vVar, int i10) {
        int iN = vVar.N();
        int iK = vVar.K();
        int iK2 = vVar.K();
        int iH = vVar.H();
        int iH2 = vVar.H();
        u uVar = new u();
        uVar.m(vVar);
        int i11 = ((i10 - 10) * 8) / (iH + iH2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iH3 = uVar.h(iH);
            int iH4 = uVar.h(iH2);
            iArr[i12] = iH3;
            iArr2[i12] = iH4;
        }
        return new l(iN, iK, iK2, iArr, iArr2);
    }

    private static m o(v vVar, int i10) {
        byte[] bArr = new byte[i10];
        vVar.l(bArr, 0, i10);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, d.f51846b), d(bArr, iZ + 1, i10));
    }

    private static String p(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    private static n q(v vVar, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iH = vVar.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.l(bArr, 0, i11);
        return new n(str, null, r(bArr, iH, 0));
    }

    private static AbstractC5173t<String> r(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return AbstractC5173t.C("");
        }
        AbstractC5173t.a aVarS = AbstractC5173t.s();
        int iY = y(bArr, i11, i10);
        while (i11 < iY) {
            aVarS.a(new String(bArr, i11, iY - i11, w(i10)));
            i11 = v(i10) + iY;
            iY = y(bArr, i11, i10);
        }
        AbstractC5173t<String> abstractC5173tK = aVarS.k();
        return abstractC5173tK.isEmpty() ? AbstractC5173t.C("") : abstractC5173tK;
    }

    private static n s(v vVar, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iH = vVar.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.l(bArr, 0, i11);
        int iY = y(bArr, 0, iH);
        return new n("TXXX", new String(bArr, 0, iY, w(iH)), r(bArr, iH, iY + v(iH)));
    }

    private static o t(v vVar, int i10, String str) {
        byte[] bArr = new byte[i10];
        vVar.l(bArr, 0, i10);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), d.f51846b));
    }

    private static o u(v vVar, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iH = vVar.H();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        vVar.l(bArr, 0, i11);
        int iY = y(bArr, 0, iH);
        String str = new String(bArr, 0, iY, w(iH));
        int iV = iY + v(iH);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), d.f51846b));
    }

    private static int v(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static Charset w(int i10) {
        if (i10 == 1) {
            return d.f51850f;
        }
        if (i10 != 2) {
            return i10 != 3 ? d.f51846b : d.f51847c;
        }
        return d.f51848d;
    }

    private static String x(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int y(byte[] bArr, int i10, int i11) {
        int iZ = z(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i10) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    @Override // p160m1.c
    protected x b(p160m1.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public x e(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        v vVar = new v(bArr, i10);
        b bVarM = m(vVar);
        if (bVarM == null) {
            return null;
        }
        int iF = vVar.f();
        int i11 = bVarM.f50969a == 2 ? 6 : 10;
        int iA = bVarM.f50971c;
        if (bVarM.f50970b) {
            iA = A(vVar, bVarM.f50971c);
        }
        vVar.T(iF + iA);
        boolean z10 = false;
        if (!B(vVar, bVarM.f50969a, i11, false)) {
            if (bVarM.f50969a != 4 || !B(vVar, 4, i11, true)) {
                m.h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f50969a);
                return null;
            }
            z10 = true;
        }
        while (vVar.a() >= i11) {
            i iVarK = k(bVarM.f50969a, vVar, z10, i11, this.f50968a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new x(arrayList);
    }

    public h(a aVar) {
        this.f50968a = aVar;
    }
}
