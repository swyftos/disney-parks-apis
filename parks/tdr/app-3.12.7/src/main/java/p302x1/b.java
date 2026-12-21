package p302x1;

import J0.C0889h;
import J0.r;
import J0.x;
import J0.y;
import M0.C1466a;
import M0.C1469d;
import M0.G;
import M0.m;
import M0.u;
import M0.v;
import android.util.Pair;
import androidx.media3.common.ParserException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p042d1.B;
import p042d1.C;
import p042d1.C3266a;
import p042d1.C3267b;
import p042d1.C3268c;
import p042d1.C3269d;
import p042d1.C3279n;
import p042d1.C3283s;
import p042d1.H;
import p042d1.S;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: AtomParsers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f60130a = G.q0("OpusHead");

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f60133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f60134d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f60135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final v f60136f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final v f60137g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f60138h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f60139i;

        public a(v vVar, v vVar2, boolean z10) throws ParserException {
            this.f60137g = vVar;
            this.f60136f = vVar2;
            this.f60135e = z10;
            vVar2.U(12);
            this.f60131a = vVar2.L();
            vVar.U(12);
            this.f60139i = vVar.L();
            C3283s.a(vVar.q() == 1, "first_chunk must be 1");
            this.f60132b = -1;
        }

        public boolean a() {
            int i10 = this.f60132b + 1;
            this.f60132b = i10;
            if (i10 == this.f60131a) {
                return false;
            }
            this.f60134d = this.f60135e ? this.f60136f.M() : this.f60136f.J();
            if (this.f60132b == this.f60138h) {
                this.f60133c = this.f60137g.L();
                this.f60137g.V(4);
                int i11 = this.f60139i - 1;
                this.f60139i = i11;
                this.f60138h = i11 > 0 ? this.f60137g.L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: x1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class C0567b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f60141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f60142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f60143d;

        public C0567b(String str, byte[] bArr, long j10, long j11) {
            this.f60140a = str;
            this.f60141b = bArr;
            this.f60142c = j10;
            this.f60143d = j11;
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
        public final t[] f60144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r f60145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f60146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f60147d = 0;

        public d(int i10) {
            this.f60144a = new t[i10];
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f60150c;

        public e(x1.a.b bVar, r rVar) {
            v vVar = bVar.f60129b;
            this.f60150c = vVar;
            vVar.U(12);
            int iL = vVar.L();
            if ("audio/raw".equals(rVar.f3463n)) {
                int iF0 = G.f0(rVar.f3441D, rVar.f3439B);
                if (iL == 0 || iL % iF0 != 0) {
                    m.h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iF0 + ", stsz sample size: " + iL);
                    iL = iF0;
                }
            }
            this.f60148a = iL == 0 ? -1 : iL;
            this.f60149b = vVar.L();
        }

        @Override // x1.b.c
        public int a() {
            int i10 = this.f60148a;
            return i10 == -1 ? this.f60150c.L() : i10;
        }

        @Override // x1.b.c
        public int b() {
            return this.f60148a;
        }

        @Override // x1.b.c
        public int c() {
            return this.f60149b;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f60151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f60154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f60155e;

        public f(x1.a.b bVar) {
            v vVar = bVar.f60129b;
            this.f60151a = vVar;
            vVar.U(12);
            this.f60153c = vVar.L() & 255;
            this.f60152b = vVar.L();
        }

        @Override // x1.b.c
        public int a() {
            int i10 = this.f60153c;
            if (i10 == 8) {
                return this.f60151a.H();
            }
            if (i10 == 16) {
                return this.f60151a.N();
            }
            int i11 = this.f60154d;
            this.f60154d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f60155e & 15;
            }
            int iH = this.f60151a.H();
            this.f60155e = iH;
            return (iH & 240) >> 4;
        }

        @Override // x1.b.c
        public int b() {
            return -1;
        }

        @Override // x1.b.c
        public int c() {
            return this.f60152b;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f60157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60158c;

        public g(int i10, long j10, int i11) {
            this.f60156a = i10;
            this.f60157b = j10;
            this.f60158c = i11;
        }
    }

    private static s A(p302x1.a.C0566a c0566a, x1.a.b bVar, long j10, J0.m mVar, boolean z10, boolean z11) throws ParserException {
        long[] jArr;
        long[] jArr2;
        p302x1.a.C0566a c0566aF;
        Pair<long[], long[]> pairJ;
        p302x1.a.C0566a c0566a2 = (p302x1.a.C0566a) C1466a.e(c0566a.f(1835297121));
        int iE = e(m(((x1.a.b) C1466a.e(c0566a2.g(1751411826))).f60129b));
        if (iE == -1) {
            return null;
        }
        g gVarZ = z(((x1.a.b) C1466a.e(c0566a.g(1953196132))).f60129b);
        long j11 = j10 == -9223372036854775807L ? gVarZ.f60157b : j10;
        long j12 = r(bVar.f60129b).f8923c;
        long jU0 = j11 != -9223372036854775807L ? G.U0(j11, 1000000L, j12) : -9223372036854775807L;
        p302x1.a.C0566a c0566a3 = (p302x1.a.C0566a) C1466a.e(((p302x1.a.C0566a) C1466a.e(c0566a2.f(1835626086))).f(1937007212));
        Pair<Long, String> pairO = o(((x1.a.b) C1466a.e(c0566a2.g(1835296868))).f60129b);
        x1.a.b bVarG = c0566a3.g(1937011556);
        if (bVarG == null) {
            throw ParserException.a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d dVarX = x(bVarG.f60129b, gVarZ.f60156a, gVarZ.f60158c, (String) pairO.second, mVar, z11);
        if (z10 || (c0566aF = c0566a.f(1701082227)) == null || (pairJ = j(c0566aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairJ.first;
            jArr2 = (long[]) pairJ.second;
            jArr = jArr3;
        }
        if (dVarX.f60145b == null) {
            return null;
        }
        return new s(gVarZ.f60156a, iE, ((Long) pairO.first).longValue(), j12, jU0, dVarX.f60145b, dVarX.f60147d, dVarX.f60144a, dVarX.f60146c, jArr, jArr2);
    }

    public static List<v> B(p302x1.a.C0566a c0566a, B b10, long j10, J0.m mVar, boolean z10, boolean z11, p254t5.g<s, s> gVar) throws ParserException {
        s sVarApply;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c0566a.f60128d.size(); i10++) {
            p302x1.a.C0566a c0566a2 = c0566a.f60128d.get(i10);
            if (c0566a2.f60125a == 1953653099 && (sVarApply = gVar.apply(A(c0566a2, (x1.a.b) C1466a.e(c0566a.g(1836476516)), j10, mVar, z10, z11))) != null) {
                arrayList.add(w(sVarApply, (p302x1.a.C0566a) C1466a.e(((p302x1.a.C0566a) C1466a.e(((p302x1.a.C0566a) C1466a.e(c0566a2.f(1835297121))).f(1835626086))).f(1937007212)), b10));
            }
        }
        return arrayList;
    }

    public static x C(x1.a.b bVar) {
        v vVar = bVar.f60129b;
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

    private static x D(v vVar, int i10) {
        vVar.V(8);
        f(vVar);
        while (vVar.f() < i10) {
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

    private static void E(v vVar, int i10, int i11, int i12, int i13, int i14, J0.m mVar, d dVar, int i15) throws ParserException {
        String str;
        int i16;
        int i17;
        int i18;
        int i19 = i11;
        int i20 = i12;
        J0.m mVarB = mVar;
        d dVar2 = dVar;
        vVar.U(i19 + 16);
        vVar.V(16);
        int iN = vVar.N();
        int iN2 = vVar.N();
        vVar.V(50);
        int iF = vVar.f();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, t> pairU = u(vVar, i19, i20);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                mVarB = mVarB == null ? null : mVarB.b(((t) pairU.second).f60289b);
                dVar2.f60144a[i15] = (t) pairU.second;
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
        int i21 = 8;
        int i22 = 8;
        List<byte[]> listC = null;
        String str3 = null;
        byte[] bArrT = null;
        int i23 = -1;
        int i24 = -1;
        int iJ = -1;
        int i25 = -1;
        int iK = -1;
        ByteBuffer byteBufferA = null;
        C0567b c0567bK = null;
        boolean z10 = false;
        while (iF - i19 < i20) {
            vVar.U(iF);
            int iF2 = vVar.f();
            int iQ = vVar.q();
            if (iQ == 0 && vVar.f() - i19 == i20) {
                break;
            }
            C3283s.a(iQ > 0, "childAtomSize must be positive");
            int iQ2 = vVar.q();
            if (iQ2 == 1635148611) {
                C3283s.a(str == null, null);
                vVar.U(iF2 + 8);
                C3269d c3269dB = C3269d.b(vVar);
                List<byte[]> list = c3269dB.f32574a;
                dVar2.f60146c = c3269dB.f32575b;
                if (!z10) {
                    fS = c3269dB.f32584k;
                }
                String str4 = c3269dB.f32585l;
                int i26 = c3269dB.f32583j;
                int i27 = c3269dB.f32580g;
                int i28 = c3269dB.f32581h;
                int i29 = c3269dB.f32582i;
                int i30 = c3269dB.f32578e;
                mVarB = mVarB;
                iF = iF;
                iIntValue = iIntValue;
                str2 = str2;
                i24 = i26;
                iJ = i27;
                i25 = i28;
                iK = i29;
                i22 = c3269dB.f32579f;
                i21 = i30;
                listC = list;
                str = "video/avc";
                str3 = str4;
            } else if (iQ2 == 1752589123) {
                C3283s.a(str == null, null);
                vVar.U(iF2 + 8);
                C cA = C.a(vVar);
                List<byte[]> list2 = cA.f32470a;
                dVar2.f60146c = cA.f32471b;
                if (!z10) {
                    fS = cA.f32479j;
                }
                int i31 = cA.f32480k;
                String str5 = cA.f32481l;
                int i32 = cA.f32476g;
                mVarB = mVarB;
                iF = iF;
                i24 = i31;
                iIntValue = iIntValue;
                str2 = str2;
                iJ = i32;
                i25 = cA.f32477h;
                iK = cA.f32478i;
                str = "video/hevc";
                i21 = cA.f32474e;
                str3 = str5;
                listC = list2;
                i22 = cA.f32475f;
            } else {
                if (iQ2 == 1685480259 || iQ2 == 1685485123) {
                    mVarB = mVarB;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i16 = i21;
                    i17 = iJ;
                    i18 = iK;
                    C3279n c3279nA = C3279n.a(vVar);
                    if (c3279nA != null) {
                        str = "video/dolby-vision";
                        str3 = c3279nA.f32654c;
                    }
                } else if (iQ2 == 1987076931) {
                    C3283s.a(str == null, null);
                    String str6 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    vVar.U(iF2 + 12);
                    vVar.V(2);
                    int iH = vVar.H();
                    int i33 = iH >> 4;
                    boolean z11 = (iH & 1) != 0;
                    int iH2 = vVar.H();
                    int iH3 = vVar.H();
                    iJ = C0889h.j(iH2);
                    i25 = z11 ? 1 : 2;
                    iK = C0889h.k(iH3);
                    mVarB = mVarB;
                    iF = iF;
                    i21 = i33;
                    i22 = i21;
                    iIntValue = iIntValue;
                    str2 = str2;
                    str = str6;
                } else if (iQ2 == 1635135811) {
                    int i34 = iQ - 8;
                    byte[] bArr = new byte[i34];
                    vVar.l(bArr, 0, i34);
                    listC = AbstractC5173t.C(bArr);
                    vVar.U(iF2 + 8);
                    C0889h c0889hH = h(vVar);
                    int i35 = c0889hH.f3369e;
                    int i36 = c0889hH.f3370f;
                    int i37 = c0889hH.f3365a;
                    int i38 = c0889hH.f3366b;
                    iK = c0889hH.f3367c;
                    mVarB = mVarB;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    iJ = i37;
                    i25 = i38;
                    str = "video/av01";
                    i21 = i35;
                    i22 = i36;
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
                    int i39 = i21;
                    short sD8 = vVar.D();
                    long J10 = vVar.J();
                    long J11 = vVar.J();
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(sD5);
                    byteBuffer2.putShort(sD6);
                    byteBuffer2.putShort(sD);
                    byteBuffer2.putShort(sD2);
                    byteBuffer2.putShort(sD3);
                    byteBuffer2.putShort(sD4);
                    byteBuffer2.putShort(sD7);
                    byteBuffer2.putShort(sD8);
                    byteBuffer2.putShort((short) (J10 / 10000));
                    byteBuffer2.putShort((short) (J11 / 10000));
                    byteBufferA = byteBuffer2;
                    i21 = i39;
                } else {
                    mVarB = mVarB;
                    iF = iF;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i16 = i21;
                    if (iQ2 == 1681012275) {
                        C3283s.a(str == null, null);
                        str = str2;
                    } else if (iQ2 == 1702061171) {
                        C3283s.a(str == null, null);
                        c0567bK = k(vVar, iF2);
                        String str7 = c0567bK.f60140a;
                        byte[] bArr2 = c0567bK.f60141b;
                        if (bArr2 != null) {
                            listC = AbstractC5173t.C(bArr2);
                        }
                        str = str7;
                    } else if (iQ2 == 1885434736) {
                        fS = s(vVar, iF2);
                        i21 = i16;
                        z10 = true;
                    } else if (iQ2 == 1937126244) {
                        bArrT = t(vVar, iF2, iQ);
                    } else if (iQ2 == 1936995172) {
                        int iH4 = vVar.H();
                        vVar.V(3);
                        if (iH4 == 0) {
                            int iH5 = vVar.H();
                            if (iH5 == 0) {
                                i23 = 0;
                            } else if (iH5 == 1) {
                                i23 = 1;
                            } else if (iH5 == 2) {
                                i23 = 2;
                            } else if (iH5 == 3) {
                                i23 = 3;
                            }
                        }
                    } else {
                        i17 = iJ;
                        if (iQ2 == 1668246642) {
                            i18 = iK;
                            if (i17 == -1 && i18 == -1) {
                                int iQ3 = vVar.q();
                                if (iQ3 == 1852009592 || iQ3 == 1852009571) {
                                    int iN3 = vVar.N();
                                    int iN4 = vVar.N();
                                    vVar.V(2);
                                    boolean z12 = iQ == 19 && (vVar.H() & 128) != 0;
                                    iJ = C0889h.j(iN3);
                                    i25 = z12 ? 1 : 2;
                                    iK = C0889h.k(iN4);
                                } else {
                                    m.h("AtomParsers", "Unsupported color type: " + p302x1.a.a(iQ3));
                                }
                            }
                            i21 = i16;
                        } else {
                            i18 = iK;
                        }
                    }
                    i21 = i16;
                }
                iK = i18;
                iJ = i17;
                i21 = i16;
            }
            iF += iQ;
            i19 = i11;
            i20 = i12;
            dVar2 = dVar;
            iIntValue = iIntValue;
            str2 = str2;
            mVarB = mVarB;
        }
        J0.m mVar2 = mVarB;
        int i40 = i21;
        int i41 = iJ;
        int i42 = iK;
        if (str == null) {
            return;
        }
        r.b bVarP = new r.b().Z(i13).o0(str).O(str3).t0(iN).Y(iN2).k0(fS).n0(i14).l0(bArrT).r0(i23).b0(listC).g0(i24).U(mVar2).P(new C0889h.b().d(i41).c(i25).e(i42).f(byteBufferA != null ? byteBufferA.array() : null).g(i40).b(i22).a());
        if (c0567bK != null) {
            bVarP.M(p306x5.f.l(c0567bK.f60142c)).j0(p306x5.f.l(c0567bK.f60143d));
        }
        dVar.f60145b = bVarP.K();
    }

    private static x F(v vVar) {
        short sD = vVar.D();
        vVar.V(2);
        String strE = vVar.E(sD);
        int iMax = Math.max(strE.lastIndexOf(43), strE.lastIndexOf(45));
        try {
            return new x(new N0.b(Float.parseFloat(strE.substring(0, iMax)), Float.parseFloat(strE.substring(iMax, strE.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[G.o(4, 0, length)] && jArr[G.o(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static boolean c(int i10) {
        return i10 != 1;
    }

    private static int d(v vVar, int i10, int i11, int i12) throws ParserException {
        int iF = vVar.f();
        C3283s.a(iF >= i11, null);
        while (iF - i11 < i12) {
            vVar.U(iF);
            int iQ = vVar.q();
            C3283s.a(iQ > 0, "childAtomSize must be positive");
            if (vVar.q() == i10) {
                return iF;
            }
            iF += iQ;
        }
        return -1;
    }

    private static int e(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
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
    private static void g(v vVar, int i10, int i11, int i12, int i13, String str, boolean z10, J0.m mVar, d dVar, int i14) throws ParserException {
        int iN;
        int i15;
        int iN2;
        int I10;
        int iQ;
        int i16;
        String str2;
        String str3;
        int i17;
        String str4;
        List<byte[]> listC;
        String str5;
        C0567b c0567bK;
        int iQ2;
        boolean z11;
        int iQ3;
        String str6;
        int iD;
        byte[] bArr;
        char c10;
        int iH;
        byte[] bArr2;
        int iH2;
        String str7;
        byte[] bArr3;
        AbstractC5173t abstractC5173tD;
        int i18 = i12;
        J0.m mVarB = mVar;
        vVar.U(i11 + 16);
        if (z10) {
            iN = vVar.N();
            vVar.V(6);
        } else {
            vVar.V(8);
            iN = 0;
        }
        if (iN == 0 || iN == 1) {
            i15 = 2;
            iN2 = vVar.N();
            vVar.V(6);
            I10 = vVar.I();
            vVar.U(vVar.f() - 4);
            iQ = vVar.q();
            if (iN == 1) {
                vVar.V(16);
            }
            i16 = -1;
        } else {
            if (iN != 2) {
                return;
            }
            vVar.V(16);
            I10 = (int) Math.round(vVar.o());
            iN2 = vVar.L();
            vVar.V(4);
            int iL = vVar.L();
            int iL2 = vVar.L();
            boolean z12 = (iL2 & 1) != 0;
            boolean z13 = (iL2 & 2) != 0;
            i15 = 2;
            if (z12) {
                if (iL == 32) {
                    i16 = 4;
                } else {
                    i16 = -1;
                }
            } else if (iL == 8) {
                i16 = 3;
            } else if (iL == 16) {
                i16 = z13 ? 268435456 : 2;
            } else if (iL == 24) {
                i16 = z13 ? 1342177280 : 21;
            } else if (iL == 32) {
                i16 = z13 ? 1610612736 : 22;
            } else {
                i16 = -1;
            }
            vVar.V(8);
            iQ = 0;
        }
        int iF = vVar.f();
        int iIntValue = i10;
        if (iIntValue == 1701733217) {
            Pair<Integer, t> pairU = u(vVar, i11, i18);
            if (pairU != null) {
                iIntValue = ((Integer) pairU.first).intValue();
                mVarB = mVarB == null ? null : mVarB.b(((t) pairU.second).f60289b);
                dVar.f60144a[i14] = (t) pairU.second;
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
                    i17 = i15;
                } else if (iIntValue == 1953984371) {
                    i17 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i16 == -1) {
                        i17 = i15;
                    } else {
                        i17 = i16;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    i17 = i16;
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
                    i17 = i16;
                    str3 = null;
                }
                str4 = str3;
                listC = null;
                str5 = null;
                c0567bK = null;
                while (iF - i11 < i18) {
                    vVar.U(iF);
                    iQ2 = vVar.q();
                    if (iQ2 > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    int i19 = i17;
                    C3283s.a(z11, "childAtomSize must be positive");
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
                        if (listC == null) {
                            abstractC5173tD = AbstractC5173t.C(bArr3);
                        } else {
                            abstractC5173tD = AbstractC5173t.D(bArr3, listC.get(0));
                        }
                        listC = abstractC5173tD;
                        str5 = str9;
                    } else {
                        if (iQ3 == 1835557200) {
                            vVar.U(iF + 8);
                            iH = vVar.H();
                            if (iH > 0) {
                                bArr2 = new byte[iH];
                                str6 = str8;
                                vVar.l(bArr2, 0, iH);
                                if (listC == null) {
                                    listC = AbstractC5173t.C(bArr2);
                                } else {
                                    listC = AbstractC5173t.D(listC.get(0), bArr2);
                                }
                            }
                        } else {
                            str6 = str8;
                            if (iQ3 != 1702061171 || (z10 && iQ3 == 2002876005)) {
                                if (iQ3 == 1702061171) {
                                    iD = iF;
                                } else {
                                    iD = d(vVar, 1702061171, iF, iQ2);
                                }
                                if (iD != -1) {
                                    c0567bK = k(vVar, iD);
                                    str4 = c0567bK.f60140a;
                                    bArr = c0567bK.f60141b;
                                    if (bArr != null) {
                                        if ("audio/vorbis".equals(str4)) {
                                            listC = S.e(bArr);
                                        } else {
                                            if ("audio/mp4a-latm".equals(str4)) {
                                                C3266a.b bVarE = C3266a.e(bArr);
                                                int i20 = bVarE.f32552a;
                                                int i21 = bVarE.f32553b;
                                                str5 = bVarE.f32554c;
                                                I10 = i20;
                                                iN2 = i21;
                                            }
                                            listC = AbstractC5173t.C(bArr);
                                        }
                                    }
                                }
                            } else {
                                if (iQ3 == 1684103987) {
                                    vVar.U(iF + 8);
                                    dVar.f60145b = C3267b.d(vVar, Integer.toString(i13), str, mVarB);
                                } else if (iQ3 == 1684366131) {
                                    vVar.U(iF + 8);
                                    dVar.f60145b = C3267b.h(vVar, Integer.toString(i13), str, mVarB);
                                } else if (iQ3 == 1684103988) {
                                    vVar.U(iF + 8);
                                    dVar.f60145b = C3268c.b(vVar, Integer.toString(i13), str, mVarB);
                                } else if (iQ3 == 1684892784) {
                                    if (iQ <= 0) {
                                        throw ParserException.a("Invalid sample rate for Dolby TrueHD MLP stream: " + iQ, null);
                                    }
                                    I10 = iQ;
                                    iN2 = i15;
                                } else if (iQ3 == 1684305011 || iQ3 == 1969517683) {
                                    c10 = 24931;
                                    dVar.f60145b = new r.b().Z(i13).o0(str4).N(iN2).p0(I10).U(mVarB).e0(str).K();
                                } else if (iQ3 == 1682927731) {
                                    int i22 = iQ2 - 8;
                                    byte[] bArr4 = f60130a;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i22);
                                    vVar.U(iF + 8);
                                    vVar.l(bArrCopyOf, bArr4.length, i22);
                                    listC = H.a(bArrCopyOf);
                                } else if (iQ3 == 1684425825) {
                                    byte[] bArr5 = new byte[iQ2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[i15] = 97;
                                    bArr5[3] = 67;
                                    vVar.U(iF + 12);
                                    vVar.l(bArr5, 4, iQ2 - 12);
                                    listC = AbstractC5173t.C(bArr5);
                                } else {
                                    c10 = 24931;
                                    if (iQ3 == 1634492771) {
                                        int i23 = iQ2 - 12;
                                        byte[] bArr6 = new byte[i23];
                                        vVar.U(iF + 12);
                                        vVar.l(bArr6, 0, i23);
                                        Pair<Integer, Integer> pairE = C1469d.e(bArr6);
                                        int iIntValue2 = ((Integer) pairE.first).intValue();
                                        int iIntValue3 = ((Integer) pairE.second).intValue();
                                        listC = AbstractC5173t.C(bArr6);
                                        I10 = iIntValue2;
                                        iN2 = iIntValue3;
                                    }
                                }
                                c10 = 24931;
                            }
                            iF += iQ2;
                            i18 = i12;
                            i17 = i19;
                            str8 = str6;
                        }
                        iF += iQ2;
                        i18 = i12;
                        i17 = i19;
                        str8 = str6;
                    }
                    str6 = str8;
                    iF += iQ2;
                    i18 = i12;
                    i17 = i19;
                    str8 = str6;
                }
                int i24 = i17;
                if (dVar.f60145b == null || str4 == null) {
                }
                r.b bVarE0 = new r.b().Z(i13).o0(str4).O(str5).N(iN2).p0(I10).i0(i24).b0(listC).U(mVarB).e0(str);
                if (c0567bK != null) {
                    bVarE0.M(p306x5.f.l(c0567bK.f60142c)).j0(p306x5.f.l(c0567bK.f60143d));
                }
                dVar.f60145b = bVarE0.K();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i17 = i16;
        str4 = str3;
        listC = null;
        str5 = null;
        c0567bK = null;
        while (iF - i11 < i18) {
            vVar.U(iF);
            iQ2 = vVar.q();
            if (iQ2 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i110 = i17;
            C3283s.a(z11, "childAtomSize must be positive");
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
                if (listC == null) {
                    abstractC5173tD = AbstractC5173t.C(bArr3);
                } else {
                    abstractC5173tD = AbstractC5173t.D(bArr3, listC.get(0));
                }
                listC = abstractC5173tD;
                str5 = str10;
            } else {
                if (iQ3 == 1835557200) {
                    vVar.U(iF + 8);
                    iH = vVar.H();
                    if (iH > 0) {
                        bArr2 = new byte[iH];
                        str6 = str8;
                        vVar.l(bArr2, 0, iH);
                        if (listC == null) {
                            listC = AbstractC5173t.C(bArr2);
                        } else {
                            listC = AbstractC5173t.D(listC.get(0), bArr2);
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
                            c0567bK = k(vVar, iD);
                            str4 = c0567bK.f60140a;
                            bArr = c0567bK.f60141b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listC = S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C3266a.b bVarE2 = C3266a.e(bArr);
                                        int i25 = bVarE2.f32552a;
                                        int i26 = bVarE2.f32553b;
                                        str5 = bVarE2.f32554c;
                                        I10 = i25;
                                        iN2 = i26;
                                    }
                                    listC = AbstractC5173t.C(bArr);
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
                            c0567bK = k(vVar, iD);
                            str4 = c0567bK.f60140a;
                            bArr = c0567bK.f60141b;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listC = S.e(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        C3266a.b bVarE3 = C3266a.e(bArr);
                                        int i27 = bVarE3.f32552a;
                                        int i28 = bVarE3.f32553b;
                                        str5 = bVarE3.f32554c;
                                        I10 = i27;
                                        iN2 = i28;
                                    }
                                    listC = AbstractC5173t.C(bArr);
                                }
                            }
                        }
                    }
                    iF += iQ2;
                    i18 = i12;
                    i17 = i110;
                    str8 = str6;
                }
                iF += iQ2;
                i18 = i12;
                i17 = i110;
                str8 = str6;
            }
            str6 = str8;
            iF += iQ2;
            i18 = i12;
            i17 = i110;
            str8 = str6;
        }
        int i29 = i17;
        if (dVar.f60145b == null) {
        }
    }

    private static C0889h h(v vVar) {
        C0889h.b bVar = new C0889h.b();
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
        boolean z10 = false;
        for (int i10 = 0; i10 <= iH4; i10++) {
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
            z10 = true;
        }
        if (uVar.g()) {
            int iH7 = uVar.h(8);
            int iH8 = uVar.h(8);
            bVar.d(C0889h.j(iH7)).c(((z10 || iH7 != 1 || iH8 != 13 || uVar.h(8) != 0) ? uVar.h(1) : 1) != 1 ? 2 : 1).e(C0889h.k(iH8));
        }
        return bVar.a();
    }

    static Pair<Integer, t> i(v vVar, int i10, int i11) throws ParserException {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strE = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            vVar.U(i12);
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            if (iQ2 == 1718775137) {
                numValueOf = Integer.valueOf(vVar.q());
            } else if (iQ2 == 1935894637) {
                vVar.V(4);
                strE = vVar.E(4);
            } else if (iQ2 == 1935894633) {
                i13 = i12;
                i14 = iQ;
            }
            i12 += iQ;
        }
        if (!"cenc".equals(strE) && !"cbc1".equals(strE) && !"cens".equals(strE) && !"cbcs".equals(strE)) {
            return null;
        }
        C3283s.a(numValueOf != null, "frma atom is mandatory");
        C3283s.a(i13 != -1, "schi atom is mandatory");
        t tVarV = v(vVar, i13, i14, strE);
        C3283s.a(tVarV != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (t) G.h(tVarV));
    }

    private static Pair<long[], long[]> j(p302x1.a.C0566a c0566a) {
        x1.a.b bVarG = c0566a.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        v vVar = bVarG.f60129b;
        vVar.U(8);
        int iC = p302x1.a.c(vVar.q());
        int iL = vVar.L();
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        for (int i10 = 0; i10 < iL; i10++) {
            jArr[i10] = iC == 1 ? vVar.M() : vVar.J();
            jArr2[i10] = iC == 1 ? vVar.A() : vVar.q();
            if (vVar.D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            vVar.V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static C0567b k(v vVar, int i10) {
        vVar.U(i10 + 12);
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
            return new C0567b(strF, null, -1L, -1L);
        }
        vVar.V(4);
        long J10 = vVar.J();
        long J11 = vVar.J();
        vVar.V(1);
        int iL = l(vVar);
        long j10 = J11;
        byte[] bArr = new byte[iL];
        vVar.l(bArr, 0, iL);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new C0567b(strF, bArr, j10, J10 > 0 ? J10 : -1L);
    }

    private static int l(v vVar) {
        int iH = vVar.H();
        int i10 = iH & 127;
        while ((iH & 128) == 128) {
            iH = vVar.H();
            i10 = (i10 << 7) | (iH & 127);
        }
        return i10;
    }

    private static int m(v vVar) {
        vVar.U(16);
        return vVar.q();
    }

    private static x n(v vVar, int i10) {
        vVar.V(8);
        ArrayList arrayList = new ArrayList();
        while (vVar.f() < i10) {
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
        int iC = p302x1.a.c(vVar.q());
        vVar.V(iC == 0 ? 8 : 16);
        long J10 = vVar.J();
        vVar.V(iC == 0 ? 4 : 8);
        int iN = vVar.N();
        return Pair.create(Long.valueOf(J10), "" + ((char) (((iN >> 10) & 31) + 96)) + ((char) (((iN >> 5) & 31) + 96)) + ((char) ((iN & 31) + 96)));
    }

    public static x p(p302x1.a.C0566a c0566a) {
        x1.a.b bVarG = c0566a.g(1751411826);
        x1.a.b bVarG2 = c0566a.g(1801812339);
        x1.a.b bVarG3 = c0566a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || m(bVarG.f60129b) != 1835299937) {
            return null;
        }
        v vVar = bVarG2.f60129b;
        vVar.U(12);
        int iQ = vVar.q();
        String[] strArr = new String[iQ];
        for (int i10 = 0; i10 < iQ; i10++) {
            int iQ2 = vVar.q();
            vVar.V(4);
            strArr[i10] = vVar.E(iQ2 - 8);
        }
        v vVar2 = bVarG3.f60129b;
        vVar2.U(8);
        ArrayList arrayList = new ArrayList();
        while (vVar2.a() > 8) {
            int iF = vVar2.f();
            int iQ3 = vVar2.q();
            int iQ4 = vVar2.q() - 1;
            if (iQ4 < 0 || iQ4 >= iQ) {
                m.h("AtomParsers", "Skipped metadata with unknown key index: " + iQ4);
            } else {
                N0.a aVarH = j.h(vVar2, iF + iQ3, strArr[iQ4]);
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

    private static void q(v vVar, int i10, int i11, int i12, d dVar) {
        vVar.U(i11 + 16);
        if (i10 == 1835365492) {
            vVar.B();
            String strB = vVar.B();
            if (strB != null) {
                dVar.f60145b = new r.b().Z(i12).o0(strB).K();
            }
        }
    }

    public static N0.c r(v vVar) {
        long jA;
        long jA2;
        vVar.U(8);
        if (p302x1.a.c(vVar.q()) == 0) {
            jA = vVar.J();
            jA2 = vVar.J();
        } else {
            jA = vVar.A();
            jA2 = vVar.A();
        }
        return new N0.c(jA, jA2, vVar.J());
    }

    private static float s(v vVar, int i10) {
        vVar.U(i10 + 8);
        return vVar.L() / vVar.L();
    }

    private static byte[] t(v vVar, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            vVar.U(i12);
            int iQ = vVar.q();
            if (vVar.q() == 1886547818) {
                return Arrays.copyOfRange(vVar.e(), i12, iQ + i12);
            }
            i12 += iQ;
        }
        return null;
    }

    private static Pair<Integer, t> u(v vVar, int i10, int i11) throws ParserException {
        Pair<Integer, t> pairI;
        int iF = vVar.f();
        while (iF - i10 < i11) {
            vVar.U(iF);
            int iQ = vVar.q();
            C3283s.a(iQ > 0, "childAtomSize must be positive");
            if (vVar.q() == 1936289382 && (pairI = i(vVar, iF, iQ)) != null) {
                return pairI;
            }
            iF += iQ;
        }
        return null;
    }

    private static t v(v vVar, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            vVar.U(i14);
            int iQ = vVar.q();
            if (vVar.q() == 1952804451) {
                int iC = p302x1.a.c(vVar.q());
                vVar.V(1);
                if (iC == 0) {
                    vVar.V(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iH = vVar.H();
                    i12 = iH & 15;
                    i13 = (iH & 240) >> 4;
                }
                boolean z10 = vVar.H() == 1;
                int iH2 = vVar.H();
                byte[] bArr2 = new byte[16];
                vVar.l(bArr2, 0, 16);
                if (z10 && iH2 == 0) {
                    int iH3 = vVar.H();
                    bArr = new byte[iH3];
                    vVar.l(bArr, 0, iH3);
                }
                return new t(z10, str, iH2, bArr2, i13, i12, bArr);
            }
            i14 += iQ;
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
    private static v w(s sVar, p302x1.a.C0566a c0566a, B b10) throws ParserException {
        c fVar;
        boolean z10;
        int iL;
        int iL2;
        int iL3;
        boolean z11;
        long j10;
        long[] jArrCopyOf;
        int i10;
        int i11;
        long j11;
        boolean z12;
        int[] iArr;
        long[] jArr;
        ?? r10;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5;
        long j12;
        int[] iArr6;
        int[] iArr7;
        int i12;
        boolean z13;
        int i13;
        int i14;
        x1.a.b bVarG = c0566a.g(1937011578);
        if (bVarG != null) {
            fVar = new e(bVarG, sVar.f60282f);
        } else {
            x1.a.b bVarG2 = c0566a.g(1937013298);
            if (bVarG2 == null) {
                throw ParserException.a("Track has no sample table size information", null);
            }
            fVar = new f(bVarG2);
        }
        int iC = fVar.c();
        if (iC == 0) {
            return new v(sVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        x1.a.b bVarG3 = c0566a.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = (x1.a.b) C1466a.e(c0566a.g(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        v vVar = bVarG3.f60129b;
        v vVar2 = ((x1.a.b) C1466a.e(c0566a.g(1937011555))).f60129b;
        v vVar3 = ((x1.a.b) C1466a.e(c0566a.g(1937011827))).f60129b;
        x1.a.b bVarG4 = c0566a.g(1937011571);
        v vVar4 = bVarG4 != null ? bVarG4.f60129b : null;
        x1.a.b bVarG5 = c0566a.g(1668576371);
        v vVar5 = bVarG5 != null ? bVarG5.f60129b : null;
        a aVar = new a(vVar2, vVar, z10);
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
                z11 = false;
            } else {
                iL2 = -1;
                z11 = false;
                vVar4 = null;
            }
        } else {
            iL2 = -1;
            iL3 = 0;
            z11 = false;
        }
        int iB = fVar.b();
        String str = sVar.f60282f.f3463n;
        boolean z14 = (iB == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iL4 == 0 && iL == 0 && iL3 == 0)) ? z11 ? 1 : 0 : true;
        c cVar = fVar;
        if (z14) {
            int i15 = aVar.f60131a;
            long[] jArr2 = new long[i15];
            int[] iArr8 = new int[i15];
            while (aVar.a()) {
                int i16 = aVar.f60132b;
                jArr2[i16] = aVar.f60134d;
                iArr8[i16] = aVar.f60133c;
            }
            x1.e.b bVarA = p302x1.e.a(iB, jArr2, iArr8, iL6);
            long[] jArr3 = bVarA.f60166a;
            iArr = bVarA.f60167b;
            int i17 = bVarA.f60168c;
            long[] jArr4 = bVarA.f60169d;
            int[] iArr9 = bVarA.f60170e;
            j11 = bVarA.f60171f;
            jArr = jArr3;
            r10 = i17;
            jArrCopyOf = jArr4;
            iArr2 = iArr9;
            j10 = 0;
        } else {
            long[] jArr5 = new long[iC];
            j10 = 0;
            int[] iArrCopyOf = new int[iC];
            jArrCopyOf = new long[iC];
            v vVar6 = vVar5;
            int[] iArrCopyOf2 = new int[iC];
            v vVar7 = vVar4;
            int iL7 = iL2;
            int i18 = z11 ? 1 : 0;
            int iQ = i18;
            int i19 = iQ == true ? 1 : 0;
            int i20 = i19;
            long j13 = 0;
            long j14 = 0;
            int i21 = iL;
            int iQ2 = iL6;
            int i22 = iL5;
            int i23 = iL4;
            int i24 = i20 == true ? 1 : 0;
            while (true) {
                if (i18 >= iC) {
                    boolean z15 = iC == true ? 1 : 0;
                    i10 = i22;
                    i11 = i19;
                    break;
                }
                long j15 = j14;
                int i25 = i19;
                boolean zA = true;
                while (i25 == 0) {
                    zA = aVar.a();
                    if (!zA) {
                        break;
                    }
                    int i26 = i22;
                    long j16 = aVar.f60134d;
                    i25 = aVar.f60133c;
                    j15 = j16;
                    i22 = i26;
                    iQ2 = iQ2;
                    iC = iC == true ? 1 : 0;
                }
                int i27 = iC;
                i10 = i22;
                int i28 = iQ2;
                if (!zA) {
                    m.h("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i18);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i18);
                    jArr5 = jArrCopyOf2;
                    iC = i18;
                    i11 = i25;
                    break;
                }
                if (vVar6 != null) {
                    int iL8 = i20 == true ? 1 : 0;
                    while (iL8 == 0 && i21 > 0) {
                        iL8 = vVar6.L();
                        iQ = vVar6.q();
                        i21--;
                    }
                    i20 = iL8 - 1;
                }
                jArr5[i18] = j15;
                int iA = cVar.a();
                iArrCopyOf[i18] = iA;
                if (iA > i24) {
                    i24 = iA;
                }
                jArrCopyOf[i18] = j13 + ((long) iQ);
                iArrCopyOf2[i18] = vVar7 == null ? 1 : z11 ? 1 : 0;
                if (i18 == iL7) {
                    iArrCopyOf2[i18] = 1;
                    iL3--;
                    if (iL3 > 0) {
                        iL7 = ((v) C1466a.e(vVar7)).L() - 1;
                    }
                }
                j13 += (long) i28;
                int iL9 = i10 - 1;
                if (iL9 != 0 || i23 <= 0) {
                    iQ2 = i28;
                } else {
                    iL9 = vVar3.L();
                    i23--;
                    iQ2 = vVar3.q();
                }
                i22 = iL9;
                long j17 = j15 + ((long) iArrCopyOf[i18]);
                i19 = i25 - 1;
                i18++;
                j14 = j17;
                iC = i27 == true ? 1 : 0;
            }
            j11 = j13 + ((long) iQ);
            if (vVar6 == null) {
                z12 = true;
                break;
            }
            while (true) {
                if (i21 <= 0) {
                    z12 = true;
                    break;
                }
                if (vVar6.L() != 0) {
                    z12 = z11 ? 1 : 0;
                    break;
                }
                vVar6.q();
                i21--;
            }
            if (iL3 != 0 || i10 != 0 || i11 != 0 || i23 != 0 || i20 != 0 || !z12) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(sVar.f60277a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(iL3);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i10);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i11);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i23);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i20 == true ? 1 : 0 ? 1 : 0);
                sb2.append(!z12 ? ", ctts invalid" : "");
                m.h("AtomParsers", sb2.toString());
            }
            iArr = iArrCopyOf;
            jArr = jArr5;
            r10 = i24 == true ? 1 : 0;
            iArr2 = iArrCopyOf2;
        }
        long j18 = j11;
        long jU0 = G.U0(j18, 1000000L, sVar.f60279c);
        long[] jArr6 = sVar.f60284h;
        if (jArr6 == null) {
            G.V0(jArrCopyOf, 1000000L, sVar.f60279c);
            return new v(sVar, jArr, iArr, r10 == true ? 1 : 0, jArrCopyOf, iArr2, jU0);
        }
        int[] iArr10 = iArr;
        int i29 = iC;
        int[] iArr11 = iArr10;
        if (jArr6.length == 1 && sVar.f60278b == 1 && jArrCopyOf.length >= 2) {
            long j19 = ((long[]) C1466a.e(sVar.f60285i))[z11 ? 1 : 0];
            long jU1 = j19 + G.U0(sVar.f60284h[z11 ? 1 : 0], sVar.f60279c, sVar.f60280d);
            long[] jArr7 = jArr;
            long[] jArr8 = jArrCopyOf;
            jArrCopyOf = jArr8;
            if (b(jArr8, j18, j19, jU1)) {
                long jU2 = G.U0(j19 - jArrCopyOf[z11 ? 1 : 0], sVar.f60282f.f3440C, sVar.f60279c);
                long jU3 = G.U0(j18 - jU1, sVar.f60282f.f3440C, sVar.f60279c);
                if (jU2 != j10 || jU3 != j10) {
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    j18 = j18;
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    iArr3 = iArr11;
                    j18 = j18;
                    if (jU2 <= 2147483647L && jU3 <= 2147483647L) {
                        b10.f32468a = (int) jU2;
                        b10.f32469b = (int) jU3;
                        G.V0(jArrCopyOf, 1000000L, sVar.f60279c);
                        return new v(sVar, jArr7, iArr11, r10 == true ? 1 : 0, jArrCopyOf, iArr2, G.U0(sVar.f60284h[z11 ? 1 : 0], 1000000L, sVar.f60280d));
                    }
                }
            }
            iArr3 = iArr11;
            iArr3 = iArr11;
            iArr3 = iArr11;
            j18 = j18;
            iArr3 = iArr11;
            iArr3 = iArr11;
            iArr3 = iArr11;
            j18 = j18;
            jArr = jArr7;
            iArr3 = iArr11;
        }
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        iArr3 = iArr11;
        long[] jArr9 = sVar.f60284h;
        if (jArr9.length == 1 && jArr9[z11 ? 1 : 0] == j10) {
            long j20 = ((long[]) C1466a.e(sVar.f60285i))[z11 ? 1 : 0];
            for (int i30 = z11 ? 1 : 0; i30 < jArrCopyOf.length; i30++) {
                jArrCopyOf[i30] = G.U0(jArrCopyOf[i30] - j20, 1000000L, sVar.f60279c);
            }
            return new v(sVar, jArr, iArr3, r10 == true ? 1 : 0, jArrCopyOf, iArr2, G.U0(j18 - j20, 1000000L, sVar.f60279c));
        }
        boolean z16 = sVar.f60278b == 1 ? true : z11 ? 1 : 0;
        int[] iArr12 = new int[jArr9.length];
        int[] iArr13 = new int[jArr9.length];
        long[] jArr10 = (long[]) C1466a.e(sVar.f60285i);
        int i31 = z11 ? 1 : 0;
        boolean z17 = i31 == true ? 1 : 0;
        int i32 = z17 ? 1 : 0;
        int i33 = i32;
        boolean z18 = z17;
        while (true) {
            long[] jArr11 = sVar.f60284h;
            iArr4 = iArr13;
            if (i31 >= jArr11.length) {
                break;
            }
            int[] iArr14 = iArr12;
            long[] jArr12 = jArr10;
            long j21 = jArr12[i31];
            if (j21 != -1) {
                long j22 = jArr11[i31];
                i12 = i31;
                boolean z19 = z18 ? 1 : 0;
                long jU4 = G.U0(j22, sVar.f60279c, sVar.f60280d);
                iArr7 = iArr14;
                iArr7[i12 == true ? 1 : 0] = G.g(jArrCopyOf, j21, true, true);
                long j23 = j21 + jU4;
                z13 = z11;
                iArr4[i12 == true ? 1 : 0] = G.d(jArrCopyOf, j23, z16, z13);
                while (true) {
                    i13 = iArr7[i12 == true ? 1 : 0];
                    i14 = iArr4[i12 == true ? 1 : 0];
                    if (i13 >= i14 || (iArr2[i13] & 1) != 0) {
                        break;
                    }
                    iArr7[i12 == true ? 1 : 0] = i13 + 1;
                }
                i32 += i14 - i13;
                z18 = (z19 ? 1 : 0) | (i33 != i13 ? true : z13 ? 1 : 0);
                i33 = i14;
            } else {
                iArr7 = iArr14;
                i12 = i31;
                boolean z20 = z18 ? 1 : 0;
                z13 = z11;
            }
            jArr10 = jArr12;
            z11 = z13;
            iArr13 = iArr4;
            i31 = i12 + 1;
            iArr12 = iArr7;
            z18 = z18;
        }
        int[] iArr15 = iArr12;
        boolean z21 = z11;
        boolean z22 = (z18 ? 1 : 0 ? 1 : 0) | (i32 != i29 ? true : z21);
        long[] jArr13 = z22 != 0 ? new long[i32] : jArr;
        if (z22 != 0) {
            iArr6 = new int[i32];
        } else {
            iArr5 = iArr3;
        }
        if (z22 != 0) {
            iArr5 = iArr6;
            r10 = z21;
        }
        int[] iArr16 = z22 != 0 ? new int[i32] : iArr2;
        long[] jArr14 = new long[i32];
        ?? r12 = z21;
        long j24 = j10;
        boolean z23 = z22;
        int[] iArr17 = iArr3;
        ?? r11 = r10;
        ?? r13 = z21;
        while (r13 < sVar.f60284h.length) {
            long j25 = sVar.f60285i[r13];
            int i34 = iArr15[r13];
            boolean z24 = z23;
            int i35 = iArr4[r13];
            ?? r38 = r11;
            if (z24 != 0) {
                int i36 = i35 - i34;
                System.arraycopy(jArr, i34, jArr13, r12, i36);
                System.arraycopy(iArr17, i34, iArr5, r12, i36);
                System.arraycopy(iArr2, i34, iArr16, r12, i36);
            }
            int i37 = r38 == true ? 1 : 0;
            int[] iArr18 = iArr17;
            ?? r14 = r12;
            while (i34 < i35) {
                long[] jArr15 = jArr;
                int[] iArr19 = iArr18;
                long jU5 = G.U0(j24, 1000000L, sVar.f60280d);
                long jU6 = G.U0(jArrCopyOf[i34] - j25, 1000000L, sVar.f60279c);
                int i38 = i35;
                long[] jArr16 = jArrCopyOf;
                if (c(sVar.f60278b)) {
                    j12 = j10;
                    jU6 = Math.max(j12, jU6);
                } else {
                    j12 = j10;
                }
                jArr14[r14] = jU5 + jU6;
                if (z24 != 0 && iArr5[r14] > i37) {
                    i37 = iArr19[i34];
                }
                i34++;
                j10 = j12;
                jArr = jArr15;
                iArr18 = iArr19;
                jArrCopyOf = jArr16;
                iArr2 = iArr2;
                i35 = i38;
                i37 = i37;
                r14++;
            }
            j24 += sVar.f60284h[r13];
            jArr = jArr;
            iArr17 = iArr18;
            jArrCopyOf = jArrCopyOf;
            iArr2 = iArr2;
            z23 = z24;
            r11 = i37;
            r13++;
            r12 = r14;
        }
        return new v(sVar, jArr13, iArr5, r11, jArr14, iArr16, G.U0(j24, 1000000L, sVar.f60280d));
    }

    private static d x(v vVar, int i10, int i11, String str, J0.m mVar, boolean z10) throws ParserException {
        vVar.U(12);
        int iQ = vVar.q();
        d dVar = new d(iQ);
        int i12 = 0;
        while (i12 < iQ) {
            int iF = vVar.f();
            int iQ2 = vVar.q();
            C3283s.a(iQ2 > 0, "childAtomSize must be positive");
            int iQ3 = vVar.q();
            if (iQ3 == 1635148593 || iQ3 == 1635148595 || iQ3 == 1701733238 || iQ3 == 1831958048 || iQ3 == 1836070006 || iQ3 == 1752589105 || iQ3 == 1751479857 || iQ3 == 1932670515 || iQ3 == 1211250227 || iQ3 == 1987063864 || iQ3 == 1987063865 || iQ3 == 1635135537 || iQ3 == 1685479798 || iQ3 == 1685479729 || iQ3 == 1685481573 || iQ3 == 1685481521) {
                d dVar2 = dVar;
                int i13 = i12;
                E(vVar, iQ3, iF, iQ2, i10, i11, mVar, dVar2, i13);
                dVar = dVar2;
                i12 = i13;
            } else if (iQ3 == 1836069985 || iQ3 == 1701733217 || iQ3 == 1633889587 || iQ3 == 1700998451 || iQ3 == 1633889588 || iQ3 == 1835823201 || iQ3 == 1685353315 || iQ3 == 1685353317 || iQ3 == 1685353320 || iQ3 == 1685353324 || iQ3 == 1685353336 || iQ3 == 1935764850 || iQ3 == 1935767394 || iQ3 == 1819304813 || iQ3 == 1936684916 || iQ3 == 1953984371 || iQ3 == 778924082 || iQ3 == 778924083 || iQ3 == 1835557169 || iQ3 == 1835560241 || iQ3 == 1634492771 || iQ3 == 1634492791 || iQ3 == 1970037111 || iQ3 == 1332770163 || iQ3 == 1716281667) {
                d dVar3 = dVar;
                g(vVar, iQ3, iF, iQ2, i10, str, z10, mVar, dVar3, i12);
                dVar = dVar3;
            } else if (iQ3 == 1414810956 || iQ3 == 1954034535 || iQ3 == 2004251764 || iQ3 == 1937010800 || iQ3 == 1664495672) {
                y(vVar, iQ3, iF, iQ2, i10, str, dVar);
            } else if (iQ3 == 1835365492) {
                q(vVar, iQ3, iF, i10, dVar);
            } else if (iQ3 == 1667329389) {
                dVar.f60145b = new r.b().Z(i10).o0("application/x-camera-motion").K();
            }
            vVar.U(iF + iQ2);
            i12++;
        }
        return dVar;
    }

    private static void y(v vVar, int i10, int i11, int i12, int i13, String str, d dVar) {
        vVar.U(i11 + 16);
        String str2 = "application/ttml+xml";
        AbstractC5173t abstractC5173tC = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                vVar.l(bArr, 0, i14);
                abstractC5173tC = AbstractC5173t.C(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f60147d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f60145b = new r.b().Z(i13).o0(str2).e0(str).s0(j10).b0(abstractC5173tC).K();
    }

    private static g z(v vVar) {
        long j10;
        vVar.U(8);
        int iC = p302x1.a.c(vVar.q());
        vVar.V(iC == 0 ? 8 : 16);
        int iQ = vVar.q();
        vVar.V(4);
        int iF = vVar.f();
        int i10 = iC == 0 ? 4 : 8;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i12 >= i10) {
                vVar.V(i10);
                break;
            }
            if (vVar.e()[iF + i12] != -1) {
                long J10 = iC == 0 ? vVar.J() : vVar.M();
                if (J10 == 0) {
                    break;
                }
                j10 = J10;
                break;
            }
            i12++;
        }
        vVar.V(16);
        int iQ2 = vVar.q();
        int iQ3 = vVar.q();
        vVar.V(4);
        int iQ4 = vVar.q();
        int iQ5 = vVar.q();
        if (iQ2 == 0 && iQ3 == 65536 && iQ4 == -65536 && iQ5 == 0) {
            i11 = 90;
        } else if (iQ2 == 0 && iQ3 == -65536 && iQ4 == 65536 && iQ5 == 0) {
            i11 = 270;
        } else if (iQ2 == -65536 && iQ3 == 0 && iQ4 == 0 && iQ5 == -65536) {
            i11 = 180;
        }
        return new g(iQ, j10, i11);
    }
}
