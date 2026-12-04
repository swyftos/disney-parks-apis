package androidx.media3.exoplayer.source;

import K0.InterfaceC0402i;
import N0.C0574a;
import N0.InterfaceC0580g;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.DrmSession;
import java.io.IOException;
import p023e1.O;

/* JADX INFO: compiled from: SampleQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class F implements O {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private K0.r f11110A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private K0.r f11111B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f11112C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f11114E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f11115F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f11116G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f11117a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f11120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.h.a f11121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f11122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private K0.r f11123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DrmSession f11124h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11135s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11139w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f11142z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f11118b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11125i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f11126j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f11127k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f11130n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f11129m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f11128l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private O.a[] f11131o = new O.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J<c> f11119c = new J<>(new InterfaceC0580g() { // from class: androidx.media3.exoplayer.source.E
        @Override // N0.InterfaceC0580g
        public final void accept(Object obj) {
            ((F.c) obj).f11147b.a();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f11136t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11137u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f11138v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f11141y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11140x = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f11113D = true;

    /* JADX INFO: compiled from: SampleQueue.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f11144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O.a f11145c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SampleQueue.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K0.r f11146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.i.b f11147b;

        private c(K0.r rVar, androidx.media3.exoplayer.drm.i.b bVar) {
            this.f11146a = rVar;
            this.f11147b = bVar;
        }
    }

    /* JADX INFO: compiled from: SampleQueue.java */
    public interface d {
        void i(K0.r rVar);
    }

    protected F(p008b1.b bVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.drm.h.a aVar) {
        this.f11120d = iVar;
        this.f11121e = aVar;
        this.f11117a = new D(bVar);
    }

    private boolean D() {
        return this.f11135s != this.f11132p;
    }

    private boolean G(int i5) {
        DrmSession drmSession = this.f11124h;
        if (drmSession == null || drmSession.getState() == 4) {
            return true;
        }
        return (this.f11129m[i5] & 1073741824) == 0 && this.f11124h.b();
    }

    private void I(K0.r rVar, R0.m mVar) {
        K0.r rVar2 = this.f11123g;
        boolean z4 = rVar2 == null;
        K0.m mVar2 = rVar2 == null ? null : rVar2.f1912r;
        this.f11123g = rVar;
        K0.m mVar3 = rVar.f1912r;
        androidx.media3.exoplayer.drm.i iVar = this.f11120d;
        mVar.f3814b = iVar != null ? rVar.b(iVar.c(rVar)) : rVar;
        mVar.f3813a = this.f11124h;
        if (this.f11120d == null) {
            return;
        }
        if (z4 || !N0.G.c(mVar2, mVar3)) {
            DrmSession drmSession = this.f11124h;
            DrmSession drmSessionE = this.f11120d.e(this.f11121e, rVar);
            this.f11124h = drmSessionE;
            mVar.f3813a = drmSessionE;
            if (drmSession != null) {
                drmSession.h(this.f11121e);
            }
        }
    }

    private synchronized int J(R0.m mVar, DecoderInputBuffer decoderInputBuffer, boolean z4, boolean z5, b bVar) {
        try {
            decoderInputBuffer.f9967e = false;
            if (!D()) {
                if (!z5 && !this.f11139w) {
                    K0.r rVar = this.f11111B;
                    if (rVar == null || (!z4 && rVar == this.f11123g)) {
                        return -3;
                    }
                    I((K0.r) C0574a.e(rVar), mVar);
                    return -5;
                }
                decoderInputBuffer.r(4);
                decoderInputBuffer.f9968f = Long.MIN_VALUE;
                return -4;
            }
            K0.r rVar2 = this.f11119c.e(y()).f11146a;
            if (!z4 && rVar2 == this.f11123g) {
                int iZ = z(this.f11135s);
                if (!G(iZ)) {
                    decoderInputBuffer.f9967e = true;
                    return -3;
                }
                decoderInputBuffer.r(this.f11129m[iZ]);
                if (this.f11135s == this.f11132p - 1 && (z5 || this.f11139w)) {
                    decoderInputBuffer.j(536870912);
                }
                decoderInputBuffer.f9968f = this.f11130n[iZ];
                bVar.f11143a = this.f11128l[iZ];
                bVar.f11144b = this.f11127k[iZ];
                bVar.f11145c = this.f11131o[iZ];
                return -4;
            }
            I(rVar2, mVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void N() {
        DrmSession drmSession = this.f11124h;
        if (drmSession != null) {
            drmSession.h(this.f11121e);
            this.f11124h = null;
            this.f11123g = null;
        }
    }

    private synchronized void Q() {
        this.f11135s = 0;
        this.f11117a.n();
    }

    private synchronized boolean U(K0.r rVar) {
        try {
            this.f11141y = false;
            if (N0.G.c(rVar, this.f11111B)) {
                return false;
            }
            if (this.f11119c.g() || !this.f11119c.f().f11146a.equals(rVar)) {
                this.f11111B = rVar;
            } else {
                this.f11111B = this.f11119c.f().f11146a;
            }
            boolean z4 = this.f11113D;
            K0.r rVar2 = this.f11111B;
            this.f11113D = z4 & K0.y.a(rVar2.f1908n, rVar2.f1904j);
            this.f11114E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean h(long j5) {
        if (this.f11132p == 0) {
            return j5 > this.f11137u;
        }
        if (w() >= j5) {
            return false;
        }
        q(this.f11133q + j(j5));
        return true;
    }

    private synchronized void i(long j5, int i5, long j6, int i6, O.a aVar) {
        try {
            int i7 = this.f11132p;
            if (i7 > 0) {
                int iZ = z(i7 - 1);
                C0574a.a(this.f11127k[iZ] + ((long) this.f11128l[iZ]) <= j6);
            }
            this.f11139w = (536870912 & i5) != 0;
            this.f11138v = Math.max(this.f11138v, j5);
            int iZ2 = z(this.f11132p);
            this.f11130n[iZ2] = j5;
            this.f11127k[iZ2] = j6;
            this.f11128l[iZ2] = i6;
            this.f11129m[iZ2] = i5;
            this.f11131o[iZ2] = aVar;
            this.f11126j[iZ2] = this.f11112C;
            if (this.f11119c.g() || !this.f11119c.f().f11146a.equals(this.f11111B)) {
                K0.r rVar = (K0.r) C0574a.e(this.f11111B);
                androidx.media3.exoplayer.drm.i iVar = this.f11120d;
                this.f11119c.a(C(), new c(rVar, iVar != null ? iVar.d(this.f11121e, rVar) : androidx.media3.exoplayer.drm.i.b.f10664a));
            }
            int i8 = this.f11132p + 1;
            this.f11132p = i8;
            int i9 = this.f11125i;
            if (i8 == i9) {
                int i10 = i9 + 1000;
                long[] jArr = new long[i10];
                long[] jArr2 = new long[i10];
                long[] jArr3 = new long[i10];
                int[] iArr = new int[i10];
                int[] iArr2 = new int[i10];
                O.a[] aVarArr = new O.a[i10];
                int i11 = this.f11134r;
                int i12 = i9 - i11;
                System.arraycopy(this.f11127k, i11, jArr2, 0, i12);
                System.arraycopy(this.f11130n, this.f11134r, jArr3, 0, i12);
                System.arraycopy(this.f11129m, this.f11134r, iArr, 0, i12);
                System.arraycopy(this.f11128l, this.f11134r, iArr2, 0, i12);
                System.arraycopy(this.f11131o, this.f11134r, aVarArr, 0, i12);
                System.arraycopy(this.f11126j, this.f11134r, jArr, 0, i12);
                int i13 = this.f11134r;
                System.arraycopy(this.f11127k, 0, jArr2, i12, i13);
                System.arraycopy(this.f11130n, 0, jArr3, i12, i13);
                System.arraycopy(this.f11129m, 0, iArr, i12, i13);
                System.arraycopy(this.f11128l, 0, iArr2, i12, i13);
                System.arraycopy(this.f11131o, 0, aVarArr, i12, i13);
                System.arraycopy(this.f11126j, 0, jArr, i12, i13);
                this.f11127k = jArr2;
                this.f11130n = jArr3;
                this.f11129m = iArr;
                this.f11128l = iArr2;
                this.f11131o = aVarArr;
                this.f11126j = jArr;
                this.f11134r = 0;
                this.f11125i = i10;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int j(long j5) {
        int i5 = this.f11132p;
        int iZ = z(i5 - 1);
        while (i5 > this.f11135s && this.f11130n[iZ] >= j5) {
            i5--;
            iZ--;
            if (iZ == -1) {
                iZ = this.f11125i - 1;
            }
        }
        return i5;
    }

    public static F k(p008b1.b bVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.drm.h.a aVar) {
        return new F(bVar, (androidx.media3.exoplayer.drm.i) C0574a.e(iVar), (androidx.media3.exoplayer.drm.h.a) C0574a.e(aVar));
    }

    private synchronized long l(long j5, boolean z4, boolean z5) throws Throwable {
        Throwable th;
        try {
            try {
                int i5 = this.f11132p;
                if (i5 != 0) {
                    long[] jArr = this.f11130n;
                    int i6 = this.f11134r;
                    if (j5 >= jArr[i6]) {
                        if (z5) {
                            try {
                                int i7 = this.f11135s;
                                if (i7 != i5) {
                                    i5 = i7 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iS = s(i6, i5, j5, z4);
                        if (iS == -1) {
                            return -1L;
                        }
                        return n(iS);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    private synchronized long m() {
        int i5 = this.f11132p;
        if (i5 == 0) {
            return -1L;
        }
        return n(i5);
    }

    private long n(int i5) {
        this.f11137u = Math.max(this.f11137u, x(i5));
        this.f11132p -= i5;
        int i6 = this.f11133q + i5;
        this.f11133q = i6;
        int i7 = this.f11134r + i5;
        this.f11134r = i7;
        int i8 = this.f11125i;
        if (i7 >= i8) {
            this.f11134r = i7 - i8;
        }
        int i9 = this.f11135s - i5;
        this.f11135s = i9;
        if (i9 < 0) {
            this.f11135s = 0;
        }
        this.f11119c.d(i6);
        if (this.f11132p != 0) {
            return this.f11127k[this.f11134r];
        }
        int i10 = this.f11134r;
        if (i10 == 0) {
            i10 = this.f11125i;
        }
        int i11 = i10 - 1;
        return this.f11127k[i11] + ((long) this.f11128l[i11]);
    }

    private long q(int i5) {
        int iC = C() - i5;
        boolean z4 = false;
        C0574a.a(iC >= 0 && iC <= this.f11132p - this.f11135s);
        int i6 = this.f11132p - iC;
        this.f11132p = i6;
        this.f11138v = Math.max(this.f11137u, x(i6));
        if (iC == 0 && this.f11139w) {
            z4 = true;
        }
        this.f11139w = z4;
        this.f11119c.c(i5);
        int i7 = this.f11132p;
        if (i7 == 0) {
            return 0L;
        }
        int iZ = z(i7 - 1);
        return this.f11127k[iZ] + ((long) this.f11128l[iZ]);
    }

    private int r(int i5, int i6, long j5, boolean z4) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.f11130n[i5] >= j5) {
                return i7;
            }
            i5++;
            if (i5 == this.f11125i) {
                i5 = 0;
            }
        }
        if (z4) {
            return i6;
        }
        return -1;
    }

    private int s(int i5, int i6, long j5, boolean z4) {
        int i7 = -1;
        for (int i8 = 0; i8 < i6; i8++) {
            long j6 = this.f11130n[i5];
            if (j6 > j5) {
                break;
            }
            if (!z4 || (this.f11129m[i5] & 1) != 0) {
                if (j6 == j5) {
                    return i8;
                }
                i7 = i8;
            }
            i5++;
            if (i5 == this.f11125i) {
                i5 = 0;
            }
        }
        return i7;
    }

    private long x(int i5) {
        long jMax = Long.MIN_VALUE;
        if (i5 == 0) {
            return Long.MIN_VALUE;
        }
        int iZ = z(i5 - 1);
        for (int i6 = 0; i6 < i5; i6++) {
            jMax = Math.max(jMax, this.f11130n[iZ]);
            if ((this.f11129m[iZ] & 1) != 0) {
                return jMax;
            }
            iZ--;
            if (iZ == -1) {
                iZ = this.f11125i - 1;
            }
        }
        return jMax;
    }

    private int z(int i5) {
        int i6 = this.f11134r + i5;
        int i7 = this.f11125i;
        return i6 < i7 ? i6 : i6 - i7;
    }

    public final synchronized int A(long j5, boolean z4) throws Throwable {
        Throwable th;
        try {
            try {
                int iZ = z(this.f11135s);
                if (!D() || j5 < this.f11130n[iZ]) {
                    return 0;
                }
                if (j5 <= this.f11138v || !z4) {
                    int iS = s(iZ, this.f11132p - this.f11135s, j5, true);
                    if (iS == -1) {
                        return 0;
                    }
                    return iS;
                }
                try {
                    return this.f11132p - this.f11135s;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public final synchronized K0.r B() {
        return this.f11141y ? null : this.f11111B;
    }

    public final int C() {
        return this.f11133q + this.f11132p;
    }

    public final synchronized boolean E() {
        return this.f11139w;
    }

    public synchronized boolean F(boolean z4) {
        K0.r rVar;
        boolean z5 = true;
        if (D()) {
            if (this.f11119c.e(y()).f11146a != this.f11123g) {
                return true;
            }
            return G(z(this.f11135s));
        }
        if (!z4 && !this.f11139w && ((rVar = this.f11111B) == null || rVar == this.f11123g)) {
            z5 = false;
        }
        return z5;
    }

    public void H() throws IOException {
        DrmSession drmSession = this.f11124h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) C0574a.e(this.f11124h.d()));
        }
    }

    public void K() {
        p();
        N();
    }

    public int L(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5, boolean z4) {
        int iJ = J(mVar, decoderInputBuffer, (i5 & 2) != 0, z4, this.f11118b);
        if (iJ == -4 && !decoderInputBuffer.n()) {
            boolean z5 = (i5 & 1) != 0;
            if ((i5 & 4) == 0) {
                if (z5) {
                    this.f11117a.e(decoderInputBuffer, this.f11118b);
                } else {
                    this.f11117a.l(decoderInputBuffer, this.f11118b);
                }
            }
            if (!z5) {
                this.f11135s++;
            }
        }
        return iJ;
    }

    public void M() {
        P(true);
        N();
    }

    public final void O() {
        P(false);
    }

    public void P(boolean z4) {
        this.f11117a.m();
        this.f11132p = 0;
        this.f11133q = 0;
        this.f11134r = 0;
        this.f11135s = 0;
        this.f11140x = true;
        this.f11136t = Long.MIN_VALUE;
        this.f11137u = Long.MIN_VALUE;
        this.f11138v = Long.MIN_VALUE;
        this.f11139w = false;
        this.f11119c.b();
        if (z4) {
            this.f11110A = null;
            this.f11111B = null;
            this.f11141y = true;
            this.f11113D = true;
        }
    }

    public final synchronized boolean R(int i5) {
        Q();
        int i6 = this.f11133q;
        if (i5 >= i6 && i5 <= this.f11132p + i6) {
            this.f11136t = Long.MIN_VALUE;
            this.f11135s = i5 - i6;
            return true;
        }
        return false;
    }

    public final synchronized boolean S(long j5, boolean z4) throws Throwable {
        F f5;
        long j6;
        int iS;
        try {
            try {
                Q();
                int iZ = z(this.f11135s);
                if (!D() || j5 < this.f11130n[iZ] || (j5 > this.f11138v && !z4)) {
                    return false;
                }
                if (this.f11113D) {
                    f5 = this;
                    j6 = j5;
                    iS = f5.r(iZ, this.f11132p - this.f11135s, j6, z4);
                } else {
                    f5 = this;
                    j6 = j5;
                    iS = f5.s(iZ, f5.f11132p - f5.f11135s, j6, true);
                }
                if (iS == -1) {
                    return false;
                }
                f5.f11136t = j6;
                f5.f11135s += iS;
                return true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void T(long j5) {
        this.f11136t = j5;
    }

    public final void V(d dVar) {
        this.f11122f = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void W(int i5) {
        boolean z4;
        if (i5 >= 0) {
            try {
                if (this.f11135s + i5 <= this.f11132p) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z4 = false;
        }
        C0574a.a(z4);
        this.f11135s += i5;
    }

    @Override // p023e1.O
    public final void a(K0.r rVar) {
        K0.r rVarT = t(rVar);
        this.f11142z = false;
        this.f11110A = rVar;
        boolean zU = U(rVarT);
        d dVar = this.f11122f;
        if (dVar == null || !zU) {
            return;
        }
        dVar.i(rVarT);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // p023e1.O
    public void b(long j5, int i5, int i6, int i7, O.a aVar) {
        int i8;
        if (this.f11142z) {
            a((K0.r) C0574a.i(this.f11110A));
        }
        int i9 = i5 & 1;
        boolean z4 = i9 != 0;
        if (this.f11140x) {
            if (!z4) {
                return;
            } else {
                this.f11140x = false;
            }
        }
        long j6 = this.f11115F + j5;
        if (!this.f11113D) {
            i8 = i5;
        } else {
            if (j6 < this.f11136t) {
                return;
            }
            if (i9 == 0) {
                if (!this.f11114E) {
                    N0.m.h("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f11111B);
                    this.f11114E = true;
                }
                i8 = i5 | 1;
            } else {
                i8 = i5;
            }
        }
        if (this.f11116G) {
            if (!z4 || !h(j6)) {
                return;
            } else {
                this.f11116G = false;
            }
        }
        i(j6, i8, (this.f11117a.d() - ((long) i6)) - ((long) i7), i6, aVar);
    }

    @Override // p023e1.O
    public final void c(N0.v vVar, int i5, int i6) {
        this.f11117a.p(vVar, i5);
    }

    @Override // p023e1.O
    public final int d(InterfaceC0402i interfaceC0402i, int i5, boolean z4, int i6) throws IOException {
        return this.f11117a.o(interfaceC0402i, i5, z4);
    }

    public final void o(long j5, boolean z4, boolean z5) {
        this.f11117a.b(l(j5, z4, z5));
    }

    public final void p() {
        this.f11117a.b(m());
    }

    protected K0.r t(K0.r rVar) {
        return (this.f11115F == 0 || rVar.f1913s == Long.MAX_VALUE) ? rVar : rVar.a().s0(rVar.f1913s + this.f11115F).K();
    }

    public final int u() {
        return this.f11133q;
    }

    public final synchronized long v() {
        return this.f11138v;
    }

    public final synchronized long w() {
        return Math.max(this.f11137u, x(this.f11135s));
    }

    public final int y() {
        return this.f11133q + this.f11135s;
    }
}
