package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import c7.n;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.v0;
import e6.u;
import h6.c0;
import h6.l0;
import h6.n0;
import j7.r;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class f extends n {
    private static final AtomicInteger O = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private final k2 C;
    private final long D;
    private r6.g E;
    private m F;
    private int G;
    private boolean H;
    private volatile boolean I;
    private boolean J;
    private v0<Integer> K;
    private boolean L;
    private long M;
    private boolean N;
    public final int k;
    public final int l;
    public final Uri m;
    public final boolean n;
    public final int o;
    private final j6.f p;
    private final j6.j q;
    private final r6.g r;
    private final boolean s;
    private final boolean t;
    private final l0 u;
    private final r6.f v;
    private final List<androidx.media3.common.a> w;
    private final DrmInitData x;
    private final x7.h y;
    private final c0 z;

    private f(r6.f fVar, j6.f fVar2, j6.j jVar, androidx.media3.common.a aVar, boolean z, j6.f fVar3, j6.j jVar2, boolean z2, Uri uri, List<androidx.media3.common.a> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z10, l0 l0Var, long j4, DrmInitData drmInitData, r6.g gVar, x7.h hVar, c0 c0Var, boolean z11, boolean z12, k2 k2Var) {
        super(fVar2, jVar, aVar, i, obj, j, j2, j3);
        this.A = z;
        this.o = i2;
        this.M = z3 ? j2 - j : -9223372036854775807L;
        this.l = i3;
        this.q = jVar2;
        this.p = fVar3;
        this.H = jVar2 != null;
        this.B = z2;
        this.m = uri;
        this.s = z10;
        this.u = l0Var;
        this.D = j4;
        this.t = z4;
        this.v = fVar;
        this.w = list;
        this.x = drmInitData;
        this.r = gVar;
        this.y = hVar;
        this.z = c0Var;
        this.N = z11;
        this.n = z12;
        this.C = k2Var;
        this.K = v0.y();
        this.k = O.getAndIncrement();
    }

    private static j6.f h(j6.f fVar, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return fVar;
        }
        s.s(bArr2);
        return new a(fVar, bArr, bArr2);
    }

    public static f j(r6.f fVar, j6.f fVar2, androidx.media3.common.a aVar, long j, s6.f fVar3, c.e eVar, Uri uri, List<androidx.media3.common.a> list, int i, Object obj, boolean z, r6.k kVar, long j2, f fVar4, byte[] bArr, byte[] bArr2, boolean z2, boolean z3, k2 k2Var, f7.f.a aVar2) {
        boolean z4;
        j6.f fVarH;
        j6.j jVarA;
        boolean z10;
        Uri uri2;
        x7.h hVar;
        c0 c0Var;
        r6.g gVar;
        s6.f.g gVar2 = eVar.a;
        j6.j jVarA2 = new j6.j.b().i(n0.g(fVar3.a, gVar2.a)).h(gVar2.i).g(gVar2.j).b(eVar.d ? 8 : 0).a();
        boolean z11 = bArr != null;
        j6.f fVarH2 = h(fVar2, bArr, z11 ? l((String) s.s(gVar2.h)) : null);
        s6.f.C0303f c0303f = gVar2.b;
        if (c0303f != null) {
            boolean z12 = bArr2 != null;
            byte[] bArrL = z12 ? l((String) s.s(c0303f.h)) : null;
            z4 = true;
            jVarA = new j6.j.b().i(n0.g(fVar3.a, c0303f.a)).h(c0303f.i).g(c0303f.j).a();
            fVarH = h(fVar2, bArr2, bArrL);
            z10 = z12;
        } else {
            z4 = true;
            fVarH = null;
            jVarA = null;
            z10 = false;
        }
        long j3 = j + gVar2.e;
        long j4 = j3 + gVar2.c;
        int i2 = fVar3.j + gVar2.d;
        if (fVar4 != null) {
            j6.j jVar = fVar4.q;
            boolean z13 = (jVarA == jVar || (jVarA != null && jVar != null && jVarA.a.equals(jVar.a) && jVarA.g == fVar4.q.g)) ? z4 : false;
            uri2 = uri;
            boolean z14 = (uri2.equals(fVar4.m) && fVar4.J) ? z4 : false;
            hVar = fVar4.y;
            c0Var = fVar4.z;
            gVar = (z13 && z14 && !fVar4.L && fVar4.l == i2) ? fVar4.E : null;
        } else {
            uri2 = uri;
            hVar = new x7.h();
            c0Var = new c0(10);
            gVar = null;
        }
        return new f(fVar, fVarH2, jVarA2, aVar, z11, fVarH, jVarA, z10, uri2, list, i, obj, j3, j4, eVar.b, eVar.c, !eVar.d, i2, gVar2.k, z, kVar.a(i2), j2, gVar2.f, gVar, hVar, c0Var, z2, z3, k2Var);
    }

    private void k(j6.f fVar, j6.j jVar, boolean z, boolean z2) throws IOException {
        j6.j jVarE;
        long position;
        boolean z3 = false;
        if (z) {
            z3 = this.G != 0;
            jVarE = jVar;
        } else {
            jVarE = jVar.e(this.G);
        }
        try {
            j7.k kVarU = u(fVar, jVarE, z2);
            if (z3) {
                kVarU.skipFully(this.G);
            }
            while (!this.I && this.E.a(kVarU)) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & 16384) == 0) {
                            throw e;
                        }
                        this.E.c();
                        position = kVarU.getPosition();
                    }
                } catch (Throwable th2) {
                    this.G = (int) (kVarU.getPosition() - jVar.g);
                    throw th2;
                }
            }
            position = kVarU.getPosition();
            this.G = (int) (position - jVar.g);
            j6.i.a(fVar);
        } catch (Throwable th3) {
            j6.i.a(fVar);
            throw th3;
        }
    }

    private static byte[] l(String str) {
        if (com.google.common.base.c.f(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private void r() throws IOException {
        k(this.i, this.b, this.A, true);
    }

    private void s() throws IOException {
        if (this.H) {
            s.s(this.p);
            s.s(this.q);
            k(this.p, this.q, this.B, false);
            this.G = 0;
            this.H = false;
        }
    }

    private long t(r rVar) throws Throwable {
        x7.m mVar;
        rVar.resetPeekPosition();
        try {
            this.z.b0(10);
            rVar.peekFully(this.z.f(), 0, 10);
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
            rVar.peekFully(this.z.f(), 10, iP);
            u uVarE = this.y.e(this.z.f(), iP);
            if (uVarE == null || (mVar = (x7.m) uVarE.h(x7.m.class, new t() { // from class: androidx.media3.exoplayer.hls.e
                public final boolean apply(Object obj) {
                    return ((x7.m) obj).b.equals("com.apple.streaming.transportStreamTimestamp");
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

    private j7.k u(j6.f fVar, j6.j jVar, boolean z) throws Throwable {
        r6.g gVarE;
        long jB = fVar.b(jVar);
        if (z) {
            try {
                this.u.j(this.s, this.g, this.D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        j7.k kVar = new j7.k(fVar, jVar.g, jB);
        if (this.E == null) {
            long jT = t(kVar);
            kVar.resetPeekPosition();
            r6.g gVar = this.r;
            if (gVar != null) {
                gVarE = gVar.f();
            } else {
                gVarE = this.v.e(jVar.a, this.d, this.w, this.u, fVar.getResponseHeaders(), kVar, this.C);
                kVar = kVar;
            }
            this.E = gVarE;
            if (gVarE.e()) {
                this.F.f0(jT != -9223372036854775807L ? this.u.b(jT) : this.g);
            } else {
                this.F.f0(0L);
            }
            this.F.R();
            this.E.b(this.F);
        }
        this.F.c0(this.x);
        return kVar;
    }

    public static boolean x(f fVar, long j, Uri uri, boolean z, c.e eVar, long j2) {
        if (fVar == null) {
            return false;
        }
        if (uri.equals(fVar.m) && fVar.J) {
            return false;
        }
        return !z || j2 + eVar.a.e < j;
    }

    @Override // f7.m.e
    public void cancelLoad() {
        this.I = true;
    }

    @Override // c7.n
    public boolean f() {
        return this.J;
    }

    public void i() {
        this.N = false;
    }

    @Override // f7.m.e
    public void load() throws IOException {
        r6.g gVar;
        s.s(this.F);
        if (this.E == null && (gVar = this.r) != null && gVar.d()) {
            this.E = this.r;
            this.H = false;
        }
        s();
        if (this.I) {
            return;
        }
        if (!this.t) {
            r();
        }
        this.J = !this.I;
    }

    public int m(int i) {
        s.y(!this.N);
        if (i >= this.K.size()) {
            return 0;
        }
        return ((Integer) this.K.get(i)).intValue();
    }

    public long n() {
        long j = this.M;
        if (j != -9223372036854775807L) {
            return this.g + j;
        }
        return -9223372036854775807L;
    }

    public void o(m mVar, v0<Integer> v0Var) {
        this.F = mVar;
        this.K = v0Var;
    }

    public void p() {
        this.L = true;
    }

    public boolean q() {
        return this.M != -9223372036854775807L;
    }

    public void v(long j) {
        this.M = j;
    }

    public boolean w() {
        return this.N;
    }
}
