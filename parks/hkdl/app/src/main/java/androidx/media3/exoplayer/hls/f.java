package androidx.media3.exoplayer.hls;

import a7.n;
import android.net.Uri;
import androidx.media3.common.DrmInitData;
import com.google.common.base.p;
import com.google.common.base.q;
import com.google.common.collect.j0;
import e7.r;
import g6.k2;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import x5.u;
import z5.e0;
import z5.o0;
import z5.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f extends n {
    private static final AtomicInteger O = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private final k2 C;
    private final long D;
    private m6.g E;
    private m F;
    private int G;
    private boolean H;
    private volatile boolean I;
    private boolean J;
    private j0<Integer> K;
    private boolean L;
    private long M;
    private boolean N;
    public final int k;
    public final int l;
    public final Uri m;
    public final boolean n;
    public final int o;
    private final c6.g p;
    private final c6.k q;
    private final m6.g r;
    private final boolean s;
    private final boolean t;
    private final o0 u;
    private final m6.f v;
    private final List<androidx.media3.common.a> w;
    private final DrmInitData x;
    private final s7.h y;
    private final e0 z;

    private f(m6.f fVar, c6.g gVar, c6.k kVar, androidx.media3.common.a aVar, boolean z, c6.g gVar2, c6.k kVar2, boolean z2, Uri uri, List<androidx.media3.common.a> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, o0 o0Var, long j4, DrmInitData drmInitData, m6.g gVar3, s7.h hVar, e0 e0Var, boolean z10, boolean z11, k2 k2Var) {
        super(gVar, kVar, aVar, i, obj, j, j2, j3);
        this.A = z;
        this.o = i2;
        this.M = z3 ? j2 - j : -9223372036854775807L;
        this.l = i3;
        this.q = kVar2;
        this.p = gVar2;
        this.H = kVar2 != null;
        this.B = z2;
        this.m = uri;
        this.s = z5;
        this.u = o0Var;
        this.D = j4;
        this.t = z4;
        this.v = fVar;
        this.w = list;
        this.x = drmInitData;
        this.r = gVar3;
        this.y = hVar;
        this.z = e0Var;
        this.N = z10;
        this.n = z11;
        this.C = k2Var;
        this.K = j0.w();
        this.k = O.getAndIncrement();
    }

    private static c6.g j(c6.g gVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return gVar;
        }
        p.s(bArr2);
        return new a(gVar, bArr, bArr2);
    }

    public static f l(m6.f fVar, c6.g gVar, androidx.media3.common.a aVar, long j, o6.f fVar2, c.e eVar, Uri uri, List<androidx.media3.common.a> list, int i, Object obj, boolean z, m6.k kVar, long j2, f fVar3, byte[] bArr, byte[] bArr2, boolean z2, boolean z3, k2 k2Var, androidx.media3.exoplayer.upstream.f.a aVar2) {
        boolean z4;
        c6.g gVarJ;
        c6.k kVarA;
        boolean z5;
        Uri uri2;
        s7.h hVar;
        e0 e0Var;
        m6.g gVar2;
        o6.f.g gVar3 = eVar.a;
        c6.k kVarA2 = new c6.k.b().i(q0.g(fVar2.a, gVar3.a)).h(gVar3.i).g(gVar3.j).b(eVar.d ? 8 : 0).a();
        boolean z10 = bArr != null;
        c6.g gVarJ2 = j(gVar, bArr, z10 ? n((String) p.s(gVar3.h)) : null);
        o6.f.C0228f c0228f = gVar3.b;
        if (c0228f != null) {
            boolean z11 = bArr2 != null;
            byte[] bArrN = z11 ? n((String) p.s(c0228f.h)) : null;
            z4 = true;
            kVarA = new c6.k.b().i(q0.g(fVar2.a, c0228f.a)).h(c0228f.i).g(c0228f.j).a();
            gVarJ = j(gVar, bArr2, bArrN);
            z5 = z11;
        } else {
            z4 = true;
            gVarJ = null;
            kVarA = null;
            z5 = false;
        }
        long j3 = j + gVar3.e;
        long j4 = j3 + gVar3.c;
        int i2 = fVar2.j + gVar3.d;
        if (fVar3 != null) {
            c6.k kVar2 = fVar3.q;
            boolean z12 = (kVarA == kVar2 || (kVarA != null && kVar2 != null && kVarA.a.equals(kVar2.a) && kVarA.g == fVar3.q.g)) ? z4 : false;
            uri2 = uri;
            boolean z13 = (uri2.equals(fVar3.m) && fVar3.J) ? z4 : false;
            hVar = fVar3.y;
            e0Var = fVar3.z;
            gVar2 = (z12 && z13 && !fVar3.L && fVar3.l == i2) ? fVar3.E : null;
        } else {
            uri2 = uri;
            hVar = new s7.h();
            e0Var = new e0(10);
            gVar2 = null;
        }
        return new f(fVar, gVarJ2, kVarA2, aVar, z10, gVarJ, kVarA, z5, uri2, list, i, obj, j3, j4, eVar.b, eVar.c, !eVar.d, i2, gVar3.k, z, kVar.a(i2), j2, gVar3.f, gVar2, hVar, e0Var, z2, z3, k2Var);
    }

    private void m(c6.g gVar, c6.k kVar, boolean z, boolean z2) throws IOException {
        c6.k kVarE;
        long position;
        boolean z3 = false;
        if (z) {
            z3 = this.G != 0;
            kVarE = kVar;
        } else {
            kVarE = kVar.e(this.G);
        }
        try {
            e7.k kVarW = w(gVar, kVarE, z2);
            if (z3) {
                kVarW.o(this.G);
            }
            while (!this.I && this.E.a(kVarW)) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & 16384) == 0) {
                            throw e;
                        }
                        this.E.c();
                        position = kVarW.getPosition();
                    }
                } catch (Throwable th2) {
                    this.G = (int) (kVarW.getPosition() - kVar.g);
                    throw th2;
                }
            }
            position = kVarW.getPosition();
            this.G = (int) (position - kVar.g);
            c6.j.a(gVar);
        } catch (Throwable th3) {
            c6.j.a(gVar);
            throw th3;
        }
    }

    private static byte[] n(String str) {
        if (com.google.common.base.c.f(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private void t() throws IOException {
        m(this.i, this.b, this.A, true);
    }

    private void u() throws IOException {
        if (this.H) {
            p.s(this.p);
            p.s(this.q);
            m(this.p, this.q, this.B, false);
            this.G = 0;
            this.H = false;
        }
    }

    private long v(r rVar) throws Throwable {
        s7.m mVar;
        rVar.i();
        try {
            this.z.b0(10);
            rVar.f(this.z.f(), 0, 10);
            if (this.z.T() != 4801587) {
                return -9223372036854775807L;
            }
            this.z.g0(3);
            int iP = this.z.P();
            int i = iP + 10;
            if (i > this.z.b()) {
                byte[] bArrF = this.z.f();
                this.z.b0(i);
                System.arraycopy(bArrF, 0, this.z.f(), 0, 10);
            }
            rVar.f(this.z.f(), 10, iP);
            u uVarE = this.y.e(this.z.f(), iP);
            if (uVarE == null || (mVar = (s7.m) uVarE.h(s7.m.class, new q() { // from class: androidx.media3.exoplayer.hls.e
                public final boolean apply(Object obj) {
                    return ((s7.m) obj).b.equals("com.apple.streaming.transportStreamTimestamp");
                }
            })) == null) {
                return -9223372036854775807L;
            }
            System.arraycopy(mVar.c, 0, this.z.f(), 0, 8);
            this.z.f0(0);
            this.z.e0(8);
            return this.z.J() & 8589934591L;
        } catch (EOFException unused) {
            return -9223372036854775807L;
        }
    }

    private e7.k w(c6.g gVar, c6.k kVar, boolean z) throws Throwable {
        m6.g gVarE;
        long jOpen = gVar.open(kVar);
        if (z) {
            try {
                this.u.j(this.s, this.g, this.D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        e7.k kVar2 = new e7.k(gVar, kVar.g, jOpen);
        if (this.E == null) {
            long jV = v(kVar2);
            kVar2.i();
            m6.g gVar2 = this.r;
            if (gVar2 != null) {
                gVarE = gVar2.f();
            } else {
                gVarE = this.v.e(kVar.a, this.d, this.w, this.u, gVar.getResponseHeaders(), kVar2, this.C);
                kVar2 = kVar2;
            }
            this.E = gVarE;
            if (gVarE.e()) {
                this.F.t0(jV != -9223372036854775807L ? this.u.b(jV) : this.g);
            } else {
                this.F.t0(0L);
            }
            this.F.f0();
            this.E.b(this.F);
        }
        this.F.q0(this.x);
        return kVar2;
    }

    public static boolean z(f fVar, long j, Uri uri, boolean z, c.e eVar, long j2) {
        if (fVar == null) {
            return false;
        }
        if (uri.equals(fVar.m) && fVar.J) {
            return false;
        }
        return !z || j2 + eVar.a.e < j;
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void a() throws IOException {
        m6.g gVar;
        p.s(this.F);
        if (this.E == null && (gVar = this.r) != null && gVar.d()) {
            this.E = this.r;
            this.H = false;
        }
        u();
        if (this.I) {
            return;
        }
        if (!this.t) {
            t();
        }
        this.J = !this.I;
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void c() {
        this.I = true;
    }

    @Override // a7.n
    public boolean h() {
        return this.J;
    }

    public void k() {
        this.N = false;
    }

    public int o(int i) {
        p.y(!this.N);
        if (i >= this.K.size()) {
            return 0;
        }
        return ((Integer) this.K.get(i)).intValue();
    }

    public long p() {
        long j = this.M;
        if (j != -9223372036854775807L) {
            return this.g + j;
        }
        return -9223372036854775807L;
    }

    public void q(m mVar, j0<Integer> j0Var) {
        this.F = mVar;
        this.K = j0Var;
    }

    public void r() {
        this.L = true;
    }

    public boolean s() {
        return this.M != -9223372036854775807L;
    }

    public void x(long j) {
        this.M = j;
    }

    public boolean y() {
        return this.N;
    }
}
