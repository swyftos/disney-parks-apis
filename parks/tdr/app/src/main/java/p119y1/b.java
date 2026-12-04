package p119y1;

import K0.C0401h;
import K0.r;
import K0.x;
import K0.y;
import N0.C0574a;
import N0.C0577d;
import N0.G;
import N0.m;
import N0.u;
import N0.v;
import android.util.Pair;
import androidx.media3.common.ParserException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p023e1.B;
import p023e1.C;
import p023e1.C1146a;
import p023e1.C1147b;
import p023e1.C1148c;
import p023e1.C1149d;
import p023e1.C1159n;
import p023e1.C1163s;
import p023e1.H;
import p023e1.S;
import v5.t;

/* JADX INFO: compiled from: AtomParsers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f21486a = G.q0("OpusHead");

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f21490d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f21491e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final v f21492f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final v f21493g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f21494h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f21495i;

        public a(v vVar, v vVar2, boolean z4) throws ParserException {
            this.f21493g = vVar;
            this.f21492f = vVar2;
            this.f21491e = z4;
            vVar2.U(12);
            this.f21487a = vVar2.L();
            vVar.U(12);
            this.f21495i = vVar.L();
            C1163s.a(vVar.q() == 1, "first_chunk must be 1");
            this.f21488b = -1;
        }

        public boolean a() {
            int i5 = this.f21488b + 1;
            this.f21488b = i5;
            if (i5 == this.f21487a) {
                return false;
            }
            this.f21490d = this.f21491e ? this.f21492f.M() : this.f21492f.J();
            if (this.f21488b == this.f21494h) {
                this.f21489c = this.f21493g.L();
                this.f21493g.V(4);
                int i6 = this.f21495i - 1;
                this.f21495i = i6;
                this.f21494h = i6 > 0 ? this.f21493g.L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: y1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class C0233b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f21497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f21498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f21499d;

        public C0233b(String str, byte[] bArr, long j5, long j6) {
            this.f21496a = str;
            this.f21497b = bArr;
            this.f21498c = j5;
            this.f21499d = j6;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private interface c {
        int a();

        int b();

        int c();
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t[] f21500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r f21501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21503d = 0;

        public d(int i5) {
            this.f21500a = new t[i5];
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f21506c;

        public e(y1.a.b bVar, r rVar) {
            v vVar = bVar.f21485b;
            this.f21506c = vVar;
            vVar.U(12);
            int iL = vVar.L();
            if ("audio/raw".equals(rVar.f1908n)) {
                int iF0 = G.f0(rVar.f1886D, rVar.f1884B);
                if (iL == 0 || iL % iF0 != 0) {
                    m.h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iF0 + ", stsz sample size: " + iL);
                    iL = iF0;
                }
            }
            this.f21504a = iL == 0 ? -1 : iL;
            this.f21505b = vVar.L();
        }

        @Override // y1.b.c
        public int a() {
            int i5 = this.f21504a;
            return i5 == -1 ? this.f21506c.L() : i5;
        }

        @Override // y1.b.c
        public int b() {
            return this.f21504a;
        }

        @Override // y1.b.c
        public int c() {
            return this.f21505b;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f21507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21510d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21511e;

        public f(y1.a.b bVar) {
            v vVar = bVar.f21485b;
            this.f21507a = vVar;
            vVar.U(12);
            this.f21509c = vVar.L() & 255;
            this.f21508b = vVar.L();
        }

        @Override // y1.b.c
        public int a() {
            int i5 = this.f21509c;
            if (i5 == 8) {
                return this.f21507a.H();
            }
            if (i5 == 16) {
                return this.f21507a.N();
            }
            int i6 = this.f21510d;
            this.f21510d = i6 + 1;
            if (i6 % 2 != 0) {
                return this.f21511e & 15;
            }
            int iH = this.f21507a.H();
            this.f21511e = iH;
            return (iH & 240) >> 4;
        }

        @Override // y1.b.c
        public int b() {
            return -1;
        }

        @Override // y1.b.c
        public int c() {
            return this.f21508b;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f21512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f21513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21514c;

        public g(int i5, long j5, int i6) {
            this.f21512a = i5;
            this.f21513b = j5;
            this.f21514c = i6;
        }
    }

    private static s A(p119y1.a.C0232a c0232a, y1.a.b bVar, long j5, K0.m mVar, boolean z4, boolean z5) throws ParserException {
        long[] jArr;
        long[] jArr2;
        p119y1.a.C0232a c0232aF;
        Pair<long[], long[]> pairJ;
        p119y1.a.C0232a c0232a2 = (p119y1.a.C0232a) C0574a.e(c0232a.f(1835297121));
        int iE = e(m(((y1.a.b) C0574a.e(c0232a2.g(1751411826))).f21485b));
        if (iE == -1) {
            return null;
        }
        g gVarZ = z(((y1.a.b) C0574a.e(c0232a.g(1953196132))).f21485b);
        long j6 = j5 == -9223372036854775807L ? gVarZ.f21513b : j5;
        long j7 = r(bVar.f21485b).f3285c;
        long jU0 = j6 != -9223372036854775807L ? G.U0(j6, 1000000L, j7) : -9223372036854775807L;
        p119y1.a.C0232a c0232a3 = (p119y1.a.C0232a) C0574a.e(((p119y1.a.C0232a) C0574a.e(c0232a2.f(1835626086))).f(1937007212));
        Pair<Long, String> pairO = o(((y1.a.b) C0574a.e(c0232a2.g(1835296868))).f21485b);
        y1.a.b bVarG = c0232a3.g(1937011556);
        if (bVarG == null) {
            throw ParserException.a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d dVarX = x(bVarG.f21485b, gVarZ.f21512a, gVarZ.f21514c, (String) pairO.second, mVar, z5);
        if (z4 || (c0232aF = c0232a.f(1701082227)) == null || (pairJ = j(c0232aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairJ.first;
            jArr2 = (long[]) pairJ.second;
            jArr = jArr3;
        }
        if (dVarX.f21501b == null) {
            return null;
        }
        return new s(gVarZ.f21512a, iE, ((Long) pairO.first).longValue(), j7, jU0, dVarX.f21501b, dVarX.f21503d, dVarX.f21500a, dVarX.f21502c, jArr, jArr2);
    }

    public static List<v> B(p119y1.a.C0232a c0232a, B b5, long j5, K0.m mVar, boolean z4, boolean z5, u5.g<s, s> gVar) throws ParserException {
        s sVar;
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < c0232a.f21484d.size(); i5++) {
            p119y1.a.C0232a c0232a2 = c0232a.f21484d.get(i5);
            if (c0232a2.f21481a == 1953653099 && (sVar = (s) gVar.apply(A(c0232a2, (y1.a.b) C0574a.e(c0232a.g(1836476516)), j5, mVar, z4, z5))) != null) {
                arrayList.add(w(sVar, (p119y1.a.C0232a) C0574a.e(((p119y1.a.C0232a) C0574a.e(((p119y1.a.C0232a) C0574a.e(c0232a2.f(1835297121))).f(1835626086))).f(1937007212)), b5));
            }
        }
        return arrayList;
    }

    public static x C(y1.a.b bVar) {
        v vVar = bVar.f21485b;
        vVar.U(8);
        x xVar = new x(new x.b[0]);
        while (vVar.a() >= 8) {
            int iF = vVar.f();
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            if (iQ2 == 1835365473) {
                vVar.U(iF);
                xVar = xVar.b(D(vVar, iF + iQ));
            } else if (iQ2 == 1936553057) {
                vVar.U(iF);
                xVar = xVar.b(q.b(vVar, iF + iQ));
            } else if (iQ2 == -1451722374) {
                xVar = xVar.b(F(vVar));
            }
            vVar.U(iF + iQ);
        }
        return xVar;
    }

    private static x D(v vVar, int i5) {
        vVar.V(8);
        f(vVar);
        while (vVar.f() < i5) {
            int iF = vVar.f();
            int iQ = vVar.q();
            if (vVar.q() == 1768715124) {
                vVar.U(iF);
                return n(vVar, iF + iQ);
            }
            vVar.U(iF + iQ);
        }
        return null;
    }

    private static void E(v vVar, int i5, int i6, int i7, int i8, int i9, K0.m mVar, d dVar, int i10) throws ParserException {
        String str;
        int i11;
        int i12;
        int i13;
        int i14 = i6;
        int i15 = i7;
        K0.m mVarB = mVar;
        d dVar2 = dVar;
        vVar.U(i14 + 16);
        vVar.V(16);
        int iN = vVar.N();
        int iN2 = vVar.N();
        vVar.V(50);
        int iF = vVar.f();
        int iIntValue = i5;
        if (iIntValue == 1701733238) {
            Pair<Integer, t> pairU = u(vVar, i14, i15);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                mVarB = mVarB == null ? null : mVarB.b(((t) pairU.second).f21645b);
                dVar2.f21500a[i10] = (t) pairU.second;
            }
            vVar.U(iF);
        }
        String str2 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fS = 1.0f;
        int i16 = 8;
        int i17 = 8;
        t tVarC = null;
        String str3 = null;
        byte[] bArrT = null;
        int i18 = -1;
        int i19 = -1;
        int iJ = -1;
        int i20 = -1;
        int iK = -1;
        ByteBuffer byteBufferA = null;
        C0233b c0233bK = null;
        boolean z4 = false;
        while (iF - i14 < i15) {
            vVar.U(iF);
            int iF2 = vVar.f();
            int iQ = vVar.q();
            if (iQ == 0 && vVar.f() - i14 == i15) {
                break;
            }
            C1163s.a(iQ > 0, "childAtomSize must be positive");
            int iQ2 = vVar.q();
            if (iQ2 == 1635148611) {
                C1163s.a(str == null, null);
                vVar.U(iF2 + 8);
                C1149d c1149dB = C1149d.b(vVar);
                t tVar = c1149dB.f17067a;
                dVar2.f21502c = c1149dB.f17068b;
                if (!z4) {
                    fS = c1149dB.f17077k;
                }
                String str4 = c1149dB.f17078l;
                int i21 = c1149dB.f17076j;
                int i22 = c1149dB.f17073g;
                int i23 = c1149dB.f17074h;
                int i24 = c1149dB.f17075i;
                int i25 = c1149dB.f17071e;
                mVarB = mVarB;
                iF = iF;
                iIntValue = iIntValue;
                str2 = str2;
                i19 = i21;
                iJ = i22;
                i20 = i23;
                iK = i24;
                i17 = c1149dB.f17072f;
                i16 = i25;
                tVarC = tVar;
                str = "video/avc";
                str3 = str4;
            } else if (iQ2 == 1752589123) {
                C1163s.a(str == null, null);
                vVar.U(iF2 + 8);
                C cA = C.a(vVar);
                t tVar2 = cA.f16963a;
                dVar2.f21502c = cA.f16964b;
                if (!z4) {
                    fS = cA.f16972j;
                }
                int i26 = cA.f16973k;
                String str5 = cA.f16974l;
                int i27 = cA.f16969g;
                mVarB = mVarB;
                iF = iF;
                i19 = i26;
                iIntValue = iIntValue;
                str2 = str2;
                iJ = i27;
                i20 = cA.f16970h;
                iK = cA.f16971i;
                str = "video/hevc";
                i16 = cA.f16967e;
                str3 = str5;
                tVarC = tVar2;
                i17 = cA.f16968f;
            } else {
                if (iQ2 == 1685480259 || iQ2 == 1685485123) {
                    mVarB = mVarB;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i11 = i16;
                    i12 = iJ;
                    i13 = iK;
                    C1159n c1159nA = C1159n.a(vVar);
                    if (c1159nA != null) {
                        str = "video/dolby-vision";
                        str3 = c1159nA.f17147c;
                    }
                } else if (iQ2 == 1987076931) {
                    C1163s.a(str == null, null);
                    String str6 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    vVar.U(iF2 + 12);
                    vVar.V(2);
                    int iH = vVar.H();
                    int i28 = iH >> 4;
                    boolean z5 = (iH & 1) != 0;
                    int iH2 = vVar.H();
                    int iH3 = vVar.H();
                    iJ = C0401h.j(iH2);
                    i20 = z5 ? 1 : 2;
                    iK = C0401h.k(iH3);
                    mVarB = mVarB;
                    iF = iF;
                    i16 = i28;
                    i17 = i16;
                    iIntValue = iIntValue;
                    str2 = str2;
                    str = str6;
                } else if (iQ2 == 1635135811) {
                    int i29 = iQ - 8;
                    byte[] bArr = new byte[i29];
                    vVar.l(bArr, 0, i29);
                    tVarC = t.C(bArr);
                    vVar.U(iF2 + 8);
                    C0401h c0401hH = h(vVar);
                    int i30 = c0401hH.f1814e;
                    int i31 = c0401hH.f1815f;
                    int i32 = c0401hH.f1810a;
                    int i33 = c0401hH.f1811b;
                    iK = c0401hH.f1812c;
                    mVarB = mVarB;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    iJ = i32;
                    i20 = i33;
                    str = "video/av01";
                    i16 = i30;
                    i17 = i31;
                } else if (iQ2 == 1668050025) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer = byteBufferA;
                    byteBuffer.position(21);
                    byteBuffer.putShort(vVar.D());
                    byteBuffer.putShort(vVar.D());
                    byteBufferA = byteBuffer;
                } else if (iQ2 == 1835295606) {
                    if (byteBufferA == null) {
                        byteBufferA = a();
                    }
                    ByteBuffer byteBuffer2 = byteBufferA;
                    short sD = vVar.D();
                    short sD2 = vVar.D();
                    short sD3 = vVar.D();
                    short sD4 = vVar.D();
                    short sD5 = vVar.D();
                    short sD6 = vVar.D();
                    short sD7 = vVar.D();
                    int i34 = i16;
                    short sD8 = vVar.D();
                    long J4 = vVar.J();
                    long J5 = vVar.J();
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(sD5);
                    byteBuffer2.putShort(sD6);
                    byteBuffer2.putShort(sD);
                    byteBuffer2.putShort(sD2);
                    byteBuffer2.putShort(sD3);
                    byteBuffer2.putShort(sD4);
                    byteBuffer2.putShort(sD7);
                    byteBuffer2.putShort(sD8);
                    byteBuffer2.putShort((short) (J4 / 10000));
                    byteBuffer2.putShort((short) (J5 / 10000));
                    byteBufferA = byteBuffer2;
                    i16 = i34;
                } else {
                    mVarB = mVarB;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i11 = i16;
                    if (iQ2 == 1681012275) {
                        C1163s.a(str == null, null);
                        str = str2;
                    } else if (iQ2 == 1702061171) {
                        C1163s.a(str == null, null);
                        c0233bK = k(vVar, iF2);
                        String str7 = c0233bK.f21496a;
                        byte[] bArr2 = c0233bK.f21497b;
                        if (bArr2 != null) {
                            tVarC = t.C(bArr2);
                        }
                        str = str7;
                    } else if (iQ2 == 1885434736) {
                        fS = s(vVar, iF2);
                        i16 = i11;
                        z4 = true;
                    } else if (iQ2 == 1937126244) {
                        bArrT = t(vVar, iF2, iQ);
                    } else if (iQ2 == 1936995172) {
                        int iH4 = vVar.H();
                        vVar.V(3);
                        if (iH4 == 0) {
                            int iH5 = vVar.H();
                            if (iH5 == 0) {
                                i18 = 0;
                            } else if (iH5 == 1) {
                                i18 = 1;
                            } else if (iH5 == 2) {
                                i18 = 2;
                            } else if (iH5 == 3) {
                                i18 = 3;
                            }
                        }
                    } else {
                        i12 = iJ;
                        if (iQ2 == 1668246642) {
                            i13 = iK;
                            if (i12 == -1 && i13 == -1) {
                                int iQ3 = vVar.q();
                                if (iQ3 == 1852009592 || iQ3 == 1852009571) {
                                    int iN3 = vVar.N();
                                    int iN4 = vVar.N();
                                    vVar.V(2);
                                    boolean z6 = iQ == 19 && (vVar.H() & 128) != 0;
                                    iJ = C0401h.j(iN3);
                                    i20 = z6 ? 1 : 2;
                                    iK = C0401h.k(iN4);
                                } else {
                                    m.h("AtomParsers", "Unsupported color type: " + p119y1.a.a(iQ3));
                                }
                            }
                            i16 = i11;
                        } else {
                            i13 = iK;
                        }
                    }
                    i16 = i11;
                }
                iK = i13;
                iJ = i12;
                i16 = i11;
            }
            iF += iQ;
            i14 = i6;
            i15 = i7;
            dVar2 = dVar;
            iIntValue = iIntValue;
            str2 = str2;
            mVarB = mVarB;
        }
        K0.m mVar2 = mVarB;
        int i35 = i16;
        int i36 = iJ;
        int i37 = iK;
        if (str == null) {
            return;
        }
        r.b bVarP = new r.b().Z(i8).o0(str).O(str3).t0(iN).Y(iN2).k0(fS).n0(i9).l0(bArrT).r0(i18).b0(tVarC).g0(i19).U(mVar2).P(new C0401h.b().d(i36).c(i20).e(i37).f(byteBufferA != null ? byteBufferA.array() : null).g(i35).b(i17).a());
        if (c0233bK != null) {
            bVarP.M(y5.f.l(c0233bK.f21498c)).j0(y5.f.l(c0233bK.f21499d));
        }
        dVar.f21501b = bVarP.K();
    }

    private static x F(v vVar) {
        short sD = vVar.D();
        vVar.V(2);
        String strE = vVar.E(sD);
        int iMax = Math.max(strE.lastIndexOf(43), strE.lastIndexOf(45));
        try {
            return new x(new O0.b(Float.parseFloat(strE.substring(0, iMax)), Float.parseFloat(strE.substring(iMax, strE.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j5, long j6, long j7) {
        int length = jArr.length - 1;
        return jArr[0] <= j6 && j6 < jArr[G.o(4, 0, length)] && jArr[G.o(jArr.length - 4, 0, length)] < j7 && j7 <= j5;
    }

    private static boolean c(int i5) {
        return i5 != 1;
    }

    private static int d(v vVar, int i5, int i6, int i7) throws ParserException {
        int iF = vVar.f();
        C1163s.a(iF >= i6, null);
        while (iF - i6 < i7) {
            vVar.U(iF);
            int iQ = vVar.q();
            C1163s.a(iQ > 0, "childAtomSize must be positive");
            if (vVar.q() == i5) {
                return iF;
            }
            iF += iQ;
        }
        return -1;
    }

    private static int e(int i5) {
        if (i5 == 1936684398) {
            return 1;
        }
        if (i5 == 1986618469) {
            return 2;
        }
        if (i5 == 1952807028 || i5 == 1935832172 || i5 == 1937072756 || i5 == 1668047728) {
            return 3;
        }
        return i5 == 1835365473 ? 5 : -1;
    }

    public static void f(v vVar) {
        int iF = vVar.f();
        vVar.V(4);
        if (vVar.q() != 1751411826) {
            iF += 4;
        }
        vVar.U(iF);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01be  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01db  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:142:0x0201  */
    /* JADX WARN: Code duplicated, block: B:145:0x021e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0224  */
    /* JADX WARN: Code duplicated, block: B:151:0x023e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0243  */
    /* JADX WARN: Code duplicated, block: B:155:0x024e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0258  */
    /* JADX WARN: Code duplicated, block: B:158:0x025d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0268  */
    /* JADX WARN: Code duplicated, block: B:164:0x0276  */
    /* JADX WARN: Code duplicated, block: B:199:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:201:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:208:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:228:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    private static void g(v vVar, int i5, int i6, int i7, int i8, String str, boolean z4, K0.m mVar, d dVar, int i9) throws ParserException {
        int iN;
        int i10;
        int iN2;
        int I4;
        int iQ;
        int i11;
        String str2;
        String str3;
        int i12;
        String str4;
        t tVarC;
        String str5;
        C0233b c0233bK;
        int iQ2;
        boolean z5;
        int iQ3;
        String str6;
        int iD;
        byte[] bArr;
        char c5;
        int iH;
        byte[] bArr2;
        int iH2;
        String str7;
        byte[] bArr3;
        t tVarD;
        int i13 = i7;
        K0.m mVarB = mVar;
        vVar.U(i6 + 16);
        if (z4) {
            iN = vVar.N();
            vVar.V(6);
        } else {
            vVar.V(8);
            iN = 0;
        }
        if (iN == 0 || iN == 1) {
            i10 = 2;
            iN2 = vVar.N();
            vVar.V(6);
            I4 = vVar.I();
            vVar.U(vVar.f() - 4);
            iQ = vVar.q();
            if (iN == 1) {
                vVar.V(16);
            }
            i11 = -1;
        } else {
            if (iN != 2) {
                return;
            }
            vVar.V(16);
            I4 = (int) Math.round(vVar.o());
            iN2 = vVar.L();
            vVar.V(4);
            int iL = vVar.L();
            int iL2 = vVar.L();
            boolean z6 = (iL2 & 1) != 0;
            boolean z7 = (iL2 & 2) != 0;
            i10 = 2;
            if (z6) {
                if (iL == 32) {
                    i11 = 4;
                } else {
                    i11 = -1;
                }
            } else if (iL == 8) {
                i11 = 3;
            } else if (iL == 16) {
                i11 = z7 ? 268435456 : 2;
            } else if (iL == 24) {
                i11 = z7 ? 1342177280 : 21;
            } else if (iL == 32) {
                i11 = z7 ? 1610612736 : 22;
            } else {
                i11 = -1;
            }
            vVar.V(8);
            iQ = 0;
        }
        int iF = vVar.f();
        int iIntValue = i5;
        if (iIntValue == 1701733217) {
            Pair<Integer, t> pairU = u(vVar, i6, i13);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                mVarB = mVarB == null ? null : mVarB.b(((t) pairU.second).f21645b);
                dVar.f21500a[i9] = (t) pairU.second;
            }
            vVar.U(iF);
        }
        String str8 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue == 1936684916) {
                    i12 = i10;
                } else if (iIntValue == 1953984371) {
                    i12 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i11 == -1) {
                        i12 = i10;
                    } else {
                        i12 = i11;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    i12 = i11;
                    str3 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i12 = i11;
                    str3 = null;
                }
                str4 = str3;
                tVarC = null;
                str5 = null;
                c0233bK = null;
                while (iF - i6 < i13) {
                    vVar.U(iF);
                    iQ2 = vVar.q();
                    if (iQ2 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i14 = i12;
                    C1163s.a(z5, "childAtomSize must be positive");
                    iQ3 = vVar.q();
                    if (iQ3 == 1835557187) {
                        vVar.U(iF + 8);
                        vVar.V(1);
                        iH2 = vVar.H();
                        vVar.V(1);
                        if (Objects.equals(str4, str8)) {
                            str7 = String.format("mhm1.%02X", Integer.valueOf(iH2));
                        } else {
                            str7 = String.format("mha1.%02X", Integer.valueOf(iH2));
                        }
                        String str9 = str7;
                        int iN3 = vVar.N();
                        bArr3 = new byte[iN3];
                        vVar.l(bArr3, 0, iN3);
                        if (tVarC == null) {
                            tVarD = t.C(bArr3);
                        } else {
                            tVarD = t.D(bArr3, tVarC.get(0));
                        }
                        tVarC = tVarD;
                        str5 = str9;
                    } else {
                        if (iQ3 == 1835557200) {
                            vVar.U(iF + 8);
                            iH = vVar.H();
                            if (iH > 0) {
                                bArr2 = new byte[iH];
                                str6 = str8;
                                vVar.l(bArr2, 0, iH);
                                if (tVarC == null) {
                                    tVarC = t.C(bArr2);
                                } else {
                                    tVarC = t.D(tVarC.get(0), bArr2);
                                }
                            }
                        } else {
                            str6 = str8;
                            if (iQ3 != 1702061171 || (z4 && iQ3 == 2002876005)) {
                                if (iQ3 == 1702061171) {
                                    iD = iF;
                                } else {
                                    iD = d(vVar, 1702061171, iF, iQ2);
                                }
                                if (iD != -1) {
                                    c0233bK = k(vVar, iD);
                                    str4 = c0233bK.f21496a;
                                    bArr = c0233bK.f21497b;
                                    if (bArr != null) {
                                        if ("audio/vorbis".equals(str4)) {
                                            tVarC = S.e(bArr);
                                        } else {
                                            if ("audio/mp4a-latm".equals(str4)) {
                                                C1146a.b bVarE = C1146a.e(bArr);
                                                int i15 = bVarE.f17045a;
                                                int i16 = bVarE.f17046b;
                                                str5 = bVarE.f17047c;
                                                I4 = i15;
                                                iN2 = i16;
                                            }
                                            tVarC = t.C(bArr);
                                        }
                                    }
                                }
                            } else {
                                if (iQ3 == 1684103987) {
                                    vVar.U(iF + 8);
                                    dVar.f21501b = C1147b.d(vVar, Integer.toString(i8), str, mVarB);
                                } else if (iQ3 == 1684366131) {
                                    vVar.U(iF + 8);
                                    dVar.f21501b = C1147b.h(vVar, Integer.toString(i8), str, mVarB);
                                } else if (iQ3 == 1684103988) {
                                    vVar.U(iF + 8);
                                    dVar.f21501b = C1148c.b(vVar, Integer.toString(i8), str, mVarB);
                                } else if (iQ3 == 1684892784) {
                                    if (iQ <= 0) {
                                        throw ParserException.a("Invalid sample rate for Dolby TrueHD MLP stream: " + iQ, null);
                                    }
                                    I4 = iQ;
                                    iN2 = i10;
                                } else if (iQ3 == 1684305011 || iQ3 == 1969517683) {
                                    c5 = 24931;
                                    dVar.f21501b = new r.b().Z(i8).o0(str4).N(iN2).p0(I4).U(mVarB).e0(str).K();
                                } else if (iQ3 == 1682927731) {
                                    int i17 = iQ2 - 8;
                                    byte[] bArr4 = f21486a;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i17);
                                    vVar.U(iF + 8);
                                    vVar.l(bArrCopyOf, bArr4.length, i17);
                                    tVarC = H.a(bArrCopyOf);
                                } else if (iQ3 == 1684425825) {
                                    byte[] bArr5 = new byte[iQ2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[i10] = 97;
                                    bArr5[3] = 67;
                                    vVar.U(iF + 12);
                                    vVar.l(bArr5, 4, iQ2 - 12);
                                    tVarC = t.C(bArr5);
                                } else {
                                    c5 = 24931;
                                    if (iQ3 == 1634492771) {
                                        int i18 = iQ2 - 12;
                                        byte[] bArr6 = new byte[i18];
                                        vVar.U(iF + 12);
                                        vVar.l(bArr6, 0, i18);
                                        Pair<Integer, Integer> pairE = C0577d.e(bArr6);
                                        int iIntValue2 = ((Integer) pairE.first).intValue();
                                        int iIntValue3 = ((Integer) pairE.second).intValue();
                                        tVarC = t.C(bArr6);
                                        I4 = iIntValue2;
                                        iN2 = iIntValue3;
                                    }
                                }
                                c5 = 24931;
                            }
                            iF += iQ2;
                            i13 = i7;
                            i12 = i14;
                            str8 = str6;
                        }
                        iF += iQ2;
                        i13 = i7;
                        i12 = i14;
                        str8 = str6;
                    }
                    str6 = str8;
                    iF += iQ2;
                    i13 = i7;
                    i12 = i14;
                    str8 = str6;
                }
                int i19 = i12;
                if (dVar.f21501b == null || str4 == null) {
                }
                r.b bVarE0 = new r.b().Z(i8).o0(str4).O(str5).N(iN2).p0(I4).i0(i19).b0(tVarC).U(mVarB).e0(str);
                if (c0233bK != null) {
                    bVarE0.M(y5.f.l(c0233bK.f21498c)).j0(y5.f.l(c0233bK.f21499d));
                }
                dVar.f21501b = bVarE0.K();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i12 = i11;
        str4 = str3;
        tVarC = null;
        str5 = null;
        c0233bK = null;
        while (iF - i6 < i13) {
            vVar.U(iF);
            iQ2 = vVar.q();
            if (iQ2 > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i110 = i12;
            C1163s.a(z5, "childAtomSize must be positive");
            iQ3 = vVar.q();
            if (iQ3 == 1835557187) {
                vVar.U(iF + 8);
                vVar.V(1);
                iH2 = vVar.H();
                vVar.V(1);
                if (Objects.equals(str4, str8)) {
                    str7 = String.format("mhm1.%02X", Integer.valueOf(iH2));
                } else {
                    str7 = String.format("mha1.%02X", Integer.valueOf(iH2));
                }
                String str10 = str7;
                int iN4 = vVar.N();
                bArr3 = new byte[iN4];
                vVar.l(bArr3, 0, iN4);
                if (tVarC == null) {
                    tVarD = t.C(bArr3);
                } else {
                    tVarD = t.D(bArr3, tVarC.get(0));
                }
                tVarC = tVarD;
                str5 = str10;
            } else {
                if (iQ3 == 1835557200) {
                    vVar.U(iF + 8);
                    iH = vVar.H();
                    if (iH > 0) {
                        bArr2 = new byte[iH];
                        str6 = str8;
                        vVar.l(bArr2, 0, iH);
                        if (tVarC == null) {
                            tVarC = t.C(bArr2);
                        } else {
                            tVarC = t.D(tVarC.get(0), bArr2);
                        }
                    }
                } else {
                    str6 = str8;
                    if (iQ3 != 1702061171) {
                        if (iQ3 == 1702061171) {
                            iD = iF;
                        } else {
                            iD = d(vVar, 1702061171, iF, iQ2);
                        }
                        if (iD != -1) {
                            c0233bK = k(vVar, iD);
                            str4 = c0233bK.f21496a;
                            bArr = c0233bK.f21497b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    tVarC = S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C1146a.b bVarE2 = C1146a.e(bArr);
                                        int i111 = bVarE2.f17045a;
                                        int i112 = bVarE2.f17046b;
                                        str5 = bVarE2.f17047c;
                                        I4 = i111;
                                        iN2 = i112;
                                    }
                                    tVarC = t.C(bArr);
                                }
                            }
                        }
                    } else {
                        if (iQ3 == 1702061171) {
                            iD = iF;
                        } else {
                            iD = d(vVar, 1702061171, iF, iQ2);
                        }
                        if (iD != -1) {
                            c0233bK = k(vVar, iD);
                            str4 = c0233bK.f21496a;
                            bArr = c0233bK.f21497b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    tVarC = S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C1146a.b bVarE3 = C1146a.e(bArr);
                                        int i113 = bVarE3.f17045a;
                                        int i114 = bVarE3.f17046b;
                                        str5 = bVarE3.f17047c;
                                        I4 = i113;
                                        iN2 = i114;
                                    }
                                    tVarC = t.C(bArr);
                                }
                            }
                        }
                    }
                    iF += iQ2;
                    i13 = i7;
                    i12 = i110;
                    str8 = str6;
                }
                iF += iQ2;
                i13 = i7;
                i12 = i110;
                str8 = str6;
            }
            str6 = str8;
            iF += iQ2;
            i13 = i7;
            i12 = i110;
            str8 = str6;
        }
        int i115 = i12;
        if (dVar.f21501b == null) {
        }
    }

    private static C0401h h(v vVar) {
        C0401h.b bVar = new C0401h.b();
        u uVar = new u(vVar.e());
        uVar.p(vVar.f() * 8);
        uVar.s(1);
        int iH = uVar.h(3);
        uVar.r(6);
        boolean zG = uVar.g();
        boolean zG2 = uVar.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        uVar.r(13);
        uVar.q();
        int iH2 = uVar.h(4);
        if (iH2 != 1) {
            m.f("AtomParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (uVar.g()) {
            m.f("AtomParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = uVar.g();
        uVar.q();
        if (zG3 && uVar.h(8) > 127) {
            m.f("AtomParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = uVar.h(3);
        uVar.q();
        if (uVar.g()) {
            m.f("AtomParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (uVar.g()) {
            m.f("AtomParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (uVar.g()) {
            m.f("AtomParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = uVar.h(5);
        boolean z4 = false;
        for (int i5 = 0; i5 <= iH4; i5++) {
            uVar.r(12);
            if (uVar.h(5) > 7) {
                uVar.q();
            }
        }
        int iH5 = uVar.h(4);
        int iH6 = uVar.h(4);
        uVar.r(iH5 + 1);
        uVar.r(iH6 + 1);
        if (uVar.g()) {
            uVar.r(7);
        }
        uVar.r(7);
        boolean zG4 = uVar.g();
        if (zG4) {
            uVar.r(2);
        }
        if ((uVar.g() ? 2 : uVar.h(1)) > 0 && !uVar.g()) {
            uVar.r(1);
        }
        if (zG4) {
            uVar.r(3);
        }
        uVar.r(3);
        boolean zG5 = uVar.g();
        if (iH3 == 2 && zG5) {
            uVar.q();
        }
        if (iH3 != 1 && uVar.g()) {
            z4 = true;
        }
        if (uVar.g()) {
            int iH7 = uVar.h(8);
            int iH8 = uVar.h(8);
            bVar.d(C0401h.j(iH7)).c(((z4 || iH7 != 1 || iH8 != 13 || uVar.h(8) != 0) ? uVar.h(1) : 1) != 1 ? 2 : 1).e(C0401h.k(iH8));
        }
        return bVar.a();
    }

    static Pair<Integer, t> i(v vVar, int i5, int i6) throws ParserException {
        int i7 = i5 + 8;
        int i8 = -1;
        int i9 = 0;
        String strE = null;
        Integer numValueOf = null;
        while (i7 - i5 < i6) {
            vVar.U(i7);
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            if (iQ2 == 1718775137) {
                numValueOf = Integer.valueOf(vVar.q());
            } else if (iQ2 == 1935894637) {
                vVar.V(4);
                strE = vVar.E(4);
            } else if (iQ2 == 1935894633) {
                i8 = i7;
                i9 = iQ;
            }
            i7 += iQ;
        }
        if (!"cenc".equals(strE) && !"cbc1".equals(strE) && !"cens".equals(strE) && !"cbcs".equals(strE)) {
            return null;
        }
        C1163s.a(numValueOf != null, "frma atom is mandatory");
        C1163s.a(i8 != -1, "schi atom is mandatory");
        t tVarV = v(vVar, i8, i9, strE);
        C1163s.a(tVarV != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (t) G.h(tVarV));
    }

    private static Pair<long[], long[]> j(p119y1.a.C0232a c0232a) {
        y1.a.b bVarG = c0232a.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        v vVar = bVarG.f21485b;
        vVar.U(8);
        int iC = p119y1.a.c(vVar.q());
        int iL = vVar.L();
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        for (int i5 = 0; i5 < iL; i5++) {
            jArr[i5] = iC == 1 ? vVar.M() : vVar.J();
            jArr2[i5] = iC == 1 ? vVar.A() : vVar.q();
            if (vVar.D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            vVar.V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static C0233b k(v vVar, int i5) {
        vVar.U(i5 + 12);
        vVar.V(1);
        l(vVar);
        vVar.V(2);
        int iH = vVar.H();
        if ((iH & 128) != 0) {
            vVar.V(2);
        }
        if ((iH & 64) != 0) {
            vVar.V(vVar.H());
        }
        if ((iH & 32) != 0) {
            vVar.V(2);
        }
        vVar.V(1);
        l(vVar);
        String strF = y.f(vVar.H());
        if ("audio/mpeg".equals(strF) || "audio/vnd.dts".equals(strF) || "audio/vnd.dts.hd".equals(strF)) {
            return new C0233b(strF, null, -1L, -1L);
        }
        vVar.V(4);
        long J4 = vVar.J();
        long J5 = vVar.J();
        vVar.V(1);
        int iL = l(vVar);
        long j5 = J5;
        byte[] bArr = new byte[iL];
        vVar.l(bArr, 0, iL);
        if (j5 <= 0) {
            j5 = -1;
        }
        return new C0233b(strF, bArr, j5, J4 > 0 ? J4 : -1L);
    }

    private static int l(v vVar) {
        int iH = vVar.H();
        int i5 = iH & 127;
        while ((iH & 128) == 128) {
            iH = vVar.H();
            i5 = (i5 << 7) | (iH & 127);
        }
        return i5;
    }

    private static int m(v vVar) {
        vVar.U(16);
        return vVar.q();
    }

    private static x n(v vVar, int i5) {
        vVar.V(8);
        ArrayList arrayList = new ArrayList();
        while (vVar.f() < i5) {
            x.b bVarC = j.c(vVar);
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new x(arrayList);
    }

    private static Pair<Long, String> o(v vVar) {
        vVar.U(8);
        int iC = p119y1.a.c(vVar.q());
        vVar.V(iC == 0 ? 8 : 16);
        long J4 = vVar.J();
        vVar.V(iC == 0 ? 4 : 8);
        int iN = vVar.N();
        return Pair.create(Long.valueOf(J4), "" + ((char) (((iN >> 10) & 31) + 96)) + ((char) (((iN >> 5) & 31) + 96)) + ((char) ((iN & 31) + 96)));
    }

    public static x p(p119y1.a.C0232a c0232a) {
        y1.a.b bVarG = c0232a.g(1751411826);
        y1.a.b bVarG2 = c0232a.g(1801812339);
        y1.a.b bVarG3 = c0232a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || m(bVarG.f21485b) != 1835299937) {
            return null;
        }
        v vVar = bVarG2.f21485b;
        vVar.U(12);
        int iQ = vVar.q();
        String[] strArr = new String[iQ];
        for (int i5 = 0; i5 < iQ; i5++) {
            int iQ2 = vVar.q();
            vVar.V(4);
            strArr[i5] = vVar.E(iQ2 - 8);
        }
        v vVar2 = bVarG3.f21485b;
        vVar2.U(8);
        ArrayList arrayList = new ArrayList();
        while (vVar2.a() > 8) {
            int iF = vVar2.f();
            int iQ3 = vVar2.q();
            int iQ4 = vVar2.q() - 1;
            if (iQ4 < 0 || iQ4 >= iQ) {
                m.h("AtomParsers", "Skipped metadata with unknown key index: " + iQ4);
            } else {
                O0.a aVarH = j.h(vVar2, iF + iQ3, strArr[iQ4]);
                if (aVarH != null) {
                    arrayList.add(aVarH);
                }
            }
            vVar2.U(iF + iQ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new x(arrayList);
    }

    private static void q(v vVar, int i5, int i6, int i7, d dVar) {
        vVar.U(i6 + 16);
        if (i5 == 1835365492) {
            vVar.B();
            String strB = vVar.B();
            if (strB != null) {
                dVar.f21501b = new r.b().Z(i7).o0(strB).K();
            }
        }
    }

    public static O0.c r(v vVar) {
        long jA;
        long jA2;
        vVar.U(8);
        if (p119y1.a.c(vVar.q()) == 0) {
            jA = vVar.J();
            jA2 = vVar.J();
        } else {
            jA = vVar.A();
            jA2 = vVar.A();
        }
        return new O0.c(jA, jA2, vVar.J());
    }

    private static float s(v vVar, int i5) {
        vVar.U(i5 + 8);
        return vVar.L() / vVar.L();
    }

    private static byte[] t(v vVar, int i5, int i6) {
        int i7 = i5 + 8;
        while (i7 - i5 < i6) {
            vVar.U(i7);
            int iQ = vVar.q();
            if (vVar.q() == 1886547818) {
                return Arrays.copyOfRange(vVar.e(), i7, iQ + i7);
            }
            i7 += iQ;
        }
        return null;
    }

    private static Pair<Integer, t> u(v vVar, int i5, int i6) throws ParserException {
        Pair<Integer, t> pairI;
        int iF = vVar.f();
        while (iF - i5 < i6) {
            vVar.U(iF);
            int iQ = vVar.q();
            C1163s.a(iQ > 0, "childAtomSize must be positive");
            if (vVar.q() == 1936289382 && (pairI = i(vVar, iF, iQ)) != null) {
                return pairI;
            }
            iF += iQ;
        }
        return null;
    }

    private static t v(v vVar, int i5, int i6, String str) {
        int i7;
        int i8;
        int i9 = i5 + 8;
        while (true) {
            byte[] bArr = null;
            if (i9 - i5 >= i6) {
                return null;
            }
            vVar.U(i9);
            int iQ = vVar.q();
            if (vVar.q() == 1952804451) {
                int iC = p119y1.a.c(vVar.q());
                vVar.V(1);
                if (iC == 0) {
                    vVar.V(1);
                    i8 = 0;
                    i7 = 0;
                } else {
                    int iH = vVar.H();
                    i7 = iH & 15;
                    i8 = (iH & 240) >> 4;
                }
                boolean z4 = vVar.H() == 1;
                int iH2 = vVar.H();
                byte[] bArr2 = new byte[16];
                vVar.l(bArr2, 0, 16);
                if (z4 && iH2 == 0) {
                    int iH3 = vVar.H();
                    bArr = new byte[iH3];
                    vVar.l(bArr, 0, iH3);
                }
                return new t(z4, str, iH2, bArr2, i8, i7, bArr);
            }
            i9 += iQ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    private static v w(s sVar, p119y1.a.C0232a c0232a, B b5) throws ParserException {
        c fVar;
        boolean z4;
        int iL;
        int iL2;
        int iL3;
        boolean z5;
        long j5;
        long[] jArrCopyOf;
        int i5;
        int i6;
        long j6;
        boolean z6;
        int[] iArr;
        long[] jArr;
        ?? r5;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5;
        long j7;
        int[] iArr6;
        int[] iArr7;
        int i7;
        boolean z7;
        int i8;
        int i9;
        y1.a.b bVarG = c0232a.g(1937011578);
        if (bVarG != null) {
            fVar = new e(bVarG, sVar.f21638f);
        } else {
            y1.a.b bVarG2 = c0232a.g(1937013298);
            if (bVarG2 == null) {
                throw ParserException.a("Track has no sample table size information", null);
            }
            fVar = new f(bVarG2);
        }
        int iC = fVar.c();
        if (iC == 0) {
            return new v(sVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        y1.a.b bVarG3 = c0232a.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = (y1.a.b) C0574a.e(c0232a.g(1668232756));
            z4 = true;
        } else {
            z4 = false;
        }
        v vVar = bVarG3.f21485b;
        v vVar2 = ((y1.a.b) C0574a.e(c0232a.g(1937011555))).f21485b;
        v vVar3 = ((y1.a.b) C0574a.e(c0232a.g(1937011827))).f21485b;
        y1.a.b bVarG4 = c0232a.g(1937011571);
        v vVar4 = bVarG4 != null ? bVarG4.f21485b : null;
        y1.a.b bVarG5 = c0232a.g(1668576371);
        v vVar5 = bVarG5 != null ? bVarG5.f21485b : null;
        a aVar = new a(vVar2, vVar, z4);
        vVar3.U(12);
        int iL4 = vVar3.L() - 1;
        int iL5 = vVar3.L();
        int iL6 = vVar3.L();
        if (vVar5 != null) {
            vVar5.U(12);
            iL = vVar5.L();
        } else {
            iL = 0;
        }
        if (vVar4 != null) {
            vVar4.U(12);
            iL3 = vVar4.L();
            if (iL3 > 0) {
                iL2 = vVar4.L() - 1;
                z5 = false;
            } else {
                iL2 = -1;
                z5 = false;
                vVar4 = null;
            }
        } else {
            iL2 = -1;
            iL3 = 0;
            z5 = false;
        }
        int iB = fVar.b();
        String str = sVar.f21638f.f1908n;
        boolean z8 = (iB == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iL4 == 0 && iL == 0 && iL3 == 0)) ? z5 ? 1 : 0 : true;
        c cVar = fVar;
        if (z8) {
            int i10 = aVar.f21487a;
            long[] jArr2 = new long[i10];
            int[] iArr8 = new int[i10];
            while (aVar.a()) {
                int i11 = aVar.f21488b;
                jArr2[i11] = aVar.f21490d;
                iArr8[i11] = aVar.f21489c;
            }
            y1.e.b bVarA = p119y1.e.a(iB, jArr2, iArr8, iL6);
            long[] jArr3 = bVarA.f21522a;
            iArr = bVarA.f21523b;
            int i12 = bVarA.f21524c;
            long[] jArr4 = bVarA.f21525d;
            int[] iArr9 = bVarA.f21526e;
            j6 = bVarA.f21527f;
            jArr = jArr3;
            r5 = i12;
            jArrCopyOf = jArr4;
            iArr2 = iArr9;
            j5 = 0;
        } else {
            long[] jArr5 = new long[iC];
            j5 = 0;
            int[] iArrCopyOf = new int[iC];
            jArrCopyOf = new long[iC];
            v vVar6 = vVar5;
            int[] iArrCopyOf2 = new int[iC];
            v vVar7 = vVar4;
            int iL7 = iL2;
            int i13 = z5 ? 1 : 0;
            int iQ = i13;
            int i14 = iQ == true ? 1 : 0;
            int i15 = i14;
            long j8 = 0;
            long j9 = 0;
            int i16 = iL;
            int iQ2 = iL6;
            int i17 = iL5;
            int i18 = iL4;
            int i19 = i15 == true ? 1 : 0;
            while (true) {
                if (i13 >= iC) {
                    boolean z9 = iC == true ? 1 : 0;
                    i5 = i17;
                    i6 = i14;
                    break;
                }
                long j10 = j9;
                int i20 = i14;
                boolean zA = true;
                while (i20 == 0) {
                    zA = aVar.a();
                    if (!zA) {
                        break;
                    }
                    int i21 = i17;
                    long j11 = aVar.f21490d;
                    i20 = aVar.f21489c;
                    j10 = j11;
                    i17 = i21;
                    iQ2 = iQ2;
                    iC = iC == true ? 1 : 0;
                }
                int i22 = iC;
                i5 = i17;
                int i23 = iQ2;
                if (!zA) {
                    m.h("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i13);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i13);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i13);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i13);
                    jArr5 = jArrCopyOf2;
                    iC = i13;
                    i6 = i20;
                    break;
                }
                if (vVar6 != null) {
                    int iL8 = i15 == true ? 1 : 0;
                    while (iL8 == 0 && i16 > 0) {
                        iL8 = vVar6.L();
                        iQ = vVar6.q();
                        i16--;
                    }
                    i15 = iL8 - 1;
                }
                jArr5[i13] = j10;
                int iA = cVar.a();
                iArrCopyOf[i13] = iA;
                if (iA > i19) {
                    i19 = iA;
                }
                jArrCopyOf[i13] = j8 + ((long) iQ);
                iArrCopyOf2[i13] = vVar7 == null ? 1 : z5 ? 1 : 0;
                if (i13 == iL7) {
                    iArrCopyOf2[i13] = 1;
                    iL3--;
                    if (iL3 > 0) {
                        iL7 = ((v) C0574a.e(vVar7)).L() - 1;
                    }
                }
                j8 += (long) i23;
                int iL9 = i5 - 1;
                if (iL9 != 0 || i18 <= 0) {
                    iQ2 = i23;
                } else {
                    iL9 = vVar3.L();
                    i18--;
                    iQ2 = vVar3.q();
                }
                i17 = iL9;
                long j12 = j10 + ((long) iArrCopyOf[i13]);
                i14 = i20 - 1;
                i13++;
                j9 = j12;
                iC = i22 == true ? 1 : 0;
            }
            j6 = j8 + ((long) iQ);
            if (vVar6 == null) {
                z6 = true;
                break;
            }
            while (true) {
                if (i16 <= 0) {
                    z6 = true;
                    break;
                }
                if (vVar6.L() != 0) {
                    z6 = z5 ? 1 : 0;
                    break;
                }
                vVar6.q();
                i16--;
            }
            if (iL3 != 0 || i5 != 0 || i6 != 0 || i18 != 0 || i15 != 0 || !z6) {
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                sb.append(sVar.f21633a);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(iL3);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i5);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i6);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i18);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i15 == true ? 1 : 0 ? 1 : 0);
                sb.append(!z6 ? ", ctts invalid" : "");
                m.h("AtomParsers", sb.toString());
            }
            iArr = iArrCopyOf;
            jArr = jArr5;
            r5 = i19 == true ? 1 : 0;
            iArr2 = iArrCopyOf2;
        }
        long j13 = j6;
        long jU0 = G.U0(j13, 1000000L, sVar.f21635c);
        long[] jArr6 = sVar.f21640h;
        if (jArr6 == null) {
            G.V0(jArrCopyOf, 1000000L, sVar.f21635c);
            return new v(sVar, jArr, iArr, r5 == true ? 1 : 0, jArrCopyOf, iArr2, jU0);
        }
        int[] iArr10 = iArr;
        int i24 = iC;
        int[] iArr11 = iArr10;
        if (jArr6.length == 1 && sVar.f21634b == 1 && jArrCopyOf.length >= 2) {
            long j14 = ((long[]) C0574a.e(sVar.f21641i))[z5 ? 1 : 0];
            long jU1 = j14 + G.U0(sVar.f21640h[z5 ? 1 : 0], sVar.f21635c, sVar.f21636d);
            long[] jArr7 = jArr;
            long[] jArr8 = jArrCopyOf;
            jArrCopyOf = jArr8;
            if (b(jArr8, j13, j14, jU1)) {
                long jU2 = G.U0(j14 - jArrCopyOf[z5 ? 1 : 0], sVar.f21638f.f1885C, sVar.f21635c);
                long jU3 = G.U0(j13 - jU1, sVar.f21638f.f1885C, sVar.f21635c);
                if (jU2 != j5 || jU3 != j5) {
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    j13 = j13;
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    j13 = j13;
                    if (jU2 <= 2147483647L && jU3 <= 2147483647L) {
                        b5.f16961a = (int) jU2;
                        b5.f16962b = (int) jU3;
                        G.V0(jArrCopyOf, 1000000L, sVar.f21635c);
                        return new v(sVar, jArr7, iArr11, r5 == true ? 1 : 0, jArrCopyOf, iArr2, G.U0(sVar.f21640h[z5 ? 1 : 0], 1000000L, sVar.f21636d));
                    }
                }
            }
            iArr3 = iArr11;
            iArr3 = iArr11;
            iArr3 = iArr11;
            j13 = j13;
            iArr3 = iArr11;
            iArr3 = iArr11;
            iArr3 = iArr11;
            j13 = j13;
            jArr = jArr7;
            iArr3 = iArr11;
        }
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        long[] jArr9 = sVar.f21640h;
        if (jArr9.length == 1 && jArr9[z5 ? 1 : 0] == j5) {
            long j15 = ((long[]) C0574a.e(sVar.f21641i))[z5 ? 1 : 0];
            for (int i25 = z5 ? 1 : 0; i25 < jArrCopyOf.length; i25++) {
                jArrCopyOf[i25] = G.U0(jArrCopyOf[i25] - j15, 1000000L, sVar.f21635c);
            }
            return new v(sVar, jArr, iArr3, r5 == true ? 1 : 0, jArrCopyOf, iArr2, G.U0(j13 - j15, 1000000L, sVar.f21635c));
        }
        boolean z10 = sVar.f21634b == 1 ? true : z5 ? 1 : 0;
        int[] iArr12 = new int[jArr9.length];
        int[] iArr13 = new int[jArr9.length];
        long[] jArr10 = (long[]) C0574a.e(sVar.f21641i);
        int i26 = z5 ? 1 : 0;
        boolean z11 = i26 == true ? 1 : 0;
        int i27 = z11 ? 1 : 0;
        int i28 = i27;
        boolean z12 = z11;
        while (true) {
            long[] jArr11 = sVar.f21640h;
            iArr4 = iArr13;
            if (i26 >= jArr11.length) {
                break;
            }
            int[] iArr14 = iArr12;
            long[] jArr12 = jArr10;
            long j16 = jArr12[i26];
            if (j16 != -1) {
                long j17 = jArr11[i26];
                i7 = i26;
                boolean z13 = z12 ? 1 : 0;
                long jU4 = G.U0(j17, sVar.f21635c, sVar.f21636d);
                iArr7 = iArr14;
                iArr7[i7 == true ? 1 : 0] = G.g(jArrCopyOf, j16, true, true);
                long j18 = j16 + jU4;
                z7 = z5;
                iArr4[i7 == true ? 1 : 0] = G.d(jArrCopyOf, j18, z10, z7);
                while (true) {
                    i8 = iArr7[i7 == true ? 1 : 0];
                    i9 = iArr4[i7 == true ? 1 : 0];
                    if (i8 >= i9 || (iArr2[i8] & 1) != 0) {
                        break;
                    }
                    iArr7[i7 == true ? 1 : 0] = i8 + 1;
                }
                i27 += i9 - i8;
                z12 = (z13 ? 1 : 0) | (i28 != i8 ? true : z7 ? 1 : 0);
                i28 = i9;
            } else {
                iArr7 = iArr14;
                i7 = i26;
                boolean z14 = z12 ? 1 : 0;
                z7 = z5;
            }
            jArr10 = jArr12;
            z5 = z7;
            iArr13 = iArr4;
            i26 = i7 + 1;
            iArr12 = iArr7;
            z12 = z12;
        }
        int[] iArr15 = iArr12;
        boolean z15 = z5;
        boolean z16 = (z12 ? 1 : 0 ? 1 : 0) | (i27 != i24 ? true : z15);
        long[] jArr13 = z16 != 0 ? new long[i27] : jArr;
        if (z16 != 0) {
            iArr6 = new int[i27];
        } else {
            iArr5 = iArr3;
        }
        if (z16 != 0) {
            iArr5 = iArr6;
            r5 = z15;
        }
        int[] iArr16 = z16 != 0 ? new int[i27] : iArr2;
        long[] jArr14 = new long[i27];
        ?? r12 = z15;
        long j19 = j5;
        boolean z17 = z16;
        int[] iArr17 = iArr3;
        ?? r6 = r5;
        ?? r11 = z15;
        while (r11 < sVar.f21640h.length) {
            long j20 = sVar.f21641i[r11];
            int i29 = iArr15[r11];
            boolean z18 = z17;
            int i30 = iArr4[r11];
            ?? r38 = r6;
            if (z18 != 0) {
                int i31 = i30 - i29;
                System.arraycopy(jArr, i29, jArr13, r12, i31);
                System.arraycopy(iArr17, i29, iArr5, r12, i31);
                System.arraycopy(iArr2, i29, iArr16, r12, i31);
            }
            int i32 = r38 == true ? 1 : 0;
            int[] iArr18 = iArr17;
            ?? r13 = r12;
            while (i29 < i30) {
                long[] jArr15 = jArr;
                int[] iArr19 = iArr18;
                long jU5 = G.U0(j19, 1000000L, sVar.f21636d);
                long jU6 = G.U0(jArrCopyOf[i29] - j20, 1000000L, sVar.f21635c);
                int i33 = i30;
                long[] jArr16 = jArrCopyOf;
                if (c(sVar.f21634b)) {
                    j7 = j5;
                    jU6 = Math.max(j7, jU6);
                } else {
                    j7 = j5;
                }
                jArr14[r13] = jU5 + jU6;
                if (z18 != 0 && iArr5[r13] > i32) {
                    i32 = iArr19[i29];
                }
                i29++;
                j5 = j7;
                jArr = jArr15;
                iArr18 = iArr19;
                jArrCopyOf = jArr16;
                iArr2 = iArr2;
                i30 = i33;
                i32 = i32;
                r13++;
            }
            j19 += sVar.f21640h[r11];
            jArr = jArr;
            iArr17 = iArr18;
            jArrCopyOf = jArrCopyOf;
            iArr2 = iArr2;
            z17 = z18;
            r6 = i32;
            r11++;
            r12 = r13;
        }
        return new v(sVar, jArr13, iArr5, r6, jArr14, iArr16, G.U0(j19, 1000000L, sVar.f21636d));
    }

    private static d x(v vVar, int i5, int i6, String str, K0.m mVar, boolean z4) throws ParserException {
        vVar.U(12);
        int iQ = vVar.q();
        d dVar = new d(iQ);
        int i7 = 0;
        while (i7 < iQ) {
            int iF = vVar.f();
            int iQ2 = vVar.q();
            C1163s.a(iQ2 > 0, "childAtomSize must be positive");
            int iQ3 = vVar.q();
            if (iQ3 == 1635148593 || iQ3 == 1635148595 || iQ3 == 1701733238 || iQ3 == 1831958048 || iQ3 == 1836070006 || iQ3 == 1752589105 || iQ3 == 1751479857 || iQ3 == 1932670515 || iQ3 == 1211250227 || iQ3 == 1987063864 || iQ3 == 1987063865 || iQ3 == 1635135537 || iQ3 == 1685479798 || iQ3 == 1685479729 || iQ3 == 1685481573 || iQ3 == 1685481521) {
                d dVar2 = dVar;
                int i8 = i7;
                E(vVar, iQ3, iF, iQ2, i5, i6, mVar, dVar2, i8);
                dVar = dVar2;
                i7 = i8;
            } else if (iQ3 == 1836069985 || iQ3 == 1701733217 || iQ3 == 1633889587 || iQ3 == 1700998451 || iQ3 == 1633889588 || iQ3 == 1835823201 || iQ3 == 1685353315 || iQ3 == 1685353317 || iQ3 == 1685353320 || iQ3 == 1685353324 || iQ3 == 1685353336 || iQ3 == 1935764850 || iQ3 == 1935767394 || iQ3 == 1819304813 || iQ3 == 1936684916 || iQ3 == 1953984371 || iQ3 == 778924082 || iQ3 == 778924083 || iQ3 == 1835557169 || iQ3 == 1835560241 || iQ3 == 1634492771 || iQ3 == 1634492791 || iQ3 == 1970037111 || iQ3 == 1332770163 || iQ3 == 1716281667) {
                d dVar3 = dVar;
                g(vVar, iQ3, iF, iQ2, i5, str, z4, mVar, dVar3, i7);
                dVar = dVar3;
            } else if (iQ3 == 1414810956 || iQ3 == 1954034535 || iQ3 == 2004251764 || iQ3 == 1937010800 || iQ3 == 1664495672) {
                y(vVar, iQ3, iF, iQ2, i5, str, dVar);
            } else if (iQ3 == 1835365492) {
                q(vVar, iQ3, iF, i5, dVar);
            } else if (iQ3 == 1667329389) {
                dVar.f21501b = new r.b().Z(i5).o0("application/x-camera-motion").K();
            }
            vVar.U(iF + iQ2);
            i7++;
        }
        return dVar;
    }

    private static void y(v vVar, int i5, int i6, int i7, int i8, String str, d dVar) {
        vVar.U(i6 + 16);
        String str2 = "application/ttml+xml";
        t tVarC = null;
        long j5 = Long.MAX_VALUE;
        if (i5 != 1414810956) {
            if (i5 == 1954034535) {
                int i9 = i7 - 16;
                byte[] bArr = new byte[i9];
                vVar.l(bArr, 0, i9);
                tVarC = t.C(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i5 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i5 == 1937010800) {
                j5 = 0;
            } else {
                if (i5 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f21503d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f21501b = new r.b().Z(i8).o0(str2).e0(str).s0(j5).b0(tVarC).K();
    }

    private static g z(v vVar) {
        long j5;
        vVar.U(8);
        int iC = p119y1.a.c(vVar.q());
        vVar.V(iC == 0 ? 8 : 16);
        int iQ = vVar.q();
        vVar.V(4);
        int iF = vVar.f();
        int i5 = iC == 0 ? 4 : 8;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j5 = -9223372036854775807L;
            if (i7 >= i5) {
                vVar.V(i5);
                break;
            }
            if (vVar.e()[iF + i7] != -1) {
                long J4 = iC == 0 ? vVar.J() : vVar.M();
                if (J4 == 0) {
                    break;
                }
                j5 = J4;
                break;
            }
            i7++;
        }
        vVar.V(16);
        int iQ2 = vVar.q();
        int iQ3 = vVar.q();
        vVar.V(4);
        int iQ4 = vVar.q();
        int iQ5 = vVar.q();
        if (iQ2 == 0 && iQ3 == 65536 && iQ4 == -65536 && iQ5 == 0) {
            i6 = 90;
        } else if (iQ2 == 0 && iQ3 == -65536 && iQ4 == 65536 && iQ5 == 0) {
            i6 = 270;
        } else if (iQ2 == -65536 && iQ3 == 0 && iQ4 == 0 && iQ5 == -65536) {
            i6 = 180;
        }
        return new g(iQ, j5, i6);
    }
}
