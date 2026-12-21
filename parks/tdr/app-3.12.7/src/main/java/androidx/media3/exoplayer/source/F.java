package androidx.media3.exoplayer.source;

import J0.InterfaceC0890i;
import M0.C1466a;
import M0.InterfaceC1472g;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.DrmSession;
import java.io.IOException;
import p042d1.O;

/* JADX INFO: compiled from: SampleQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class F implements O {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private J0.r f20462A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private J0.r f20463B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f20464C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f20466E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f20467F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f20468G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f20469a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f20472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.h.a f20473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f20474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J0.r f20475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DrmSession f20476h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f20484p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20485q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20486r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20487s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20491w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f20494z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f20470b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f20477i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f20478j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f20479k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f20482n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f20481m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f20480l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private O.a[] f20483o = new O.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J<c> f20471c = new J<>(new InterfaceC1472g() { // from class: androidx.media3.exoplayer.source.E
        @Override // M0.InterfaceC1472g
        public final void accept(Object obj) {
            ((F.c) obj).f20499b.a();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f20488t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f20489u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f20490v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f20493y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20492x = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f20465D = true;

    /* JADX INFO: compiled from: SampleQueue.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f20496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O.a f20497c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SampleQueue.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J0.r f20498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.i.b f20499b;

        private c(J0.r rVar, androidx.media3.exoplayer.drm.i.b bVar) {
            this.f20498a = rVar;
            this.f20499b = bVar;
        }
    }

    /* JADX INFO: compiled from: SampleQueue.java */
    public interface d {
        void f(J0.r rVar);
    }

    protected F(p002a1.b bVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.drm.h.a aVar) {
        this.f20472d = iVar;
        this.f20473e = aVar;
        this.f20469a = new D(bVar);
    }

    private boolean D() {
        return this.f20487s != this.f20484p;
    }

    private boolean G(int i10) {
        DrmSession drmSession = this.f20476h;
        if (drmSession == null || drmSession.getState() == 4) {
            return true;
        }
        return (this.f20481m[i10] & 1073741824) == 0 && this.f20476h.b();
    }

    private void I(J0.r rVar, Q0.m mVar) {
        J0.r rVar2 = this.f20475g;
        boolean z10 = rVar2 == null;
        J0.m mVar2 = rVar2 == null ? null : rVar2.f3467r;
        this.f20475g = rVar;
        J0.m mVar3 = rVar.f3467r;
        androidx.media3.exoplayer.drm.i iVar = this.f20472d;
        mVar.f10027b = iVar != null ? rVar.b(iVar.b(rVar)) : rVar;
        mVar.f10026a = this.f20476h;
        if (this.f20472d == null) {
            return;
        }
        if (z10 || !M0.G.c(mVar2, mVar3)) {
            DrmSession drmSession = this.f20476h;
            DrmSession drmSessionE = this.f20472d.e(this.f20473e, rVar);
            this.f20476h = drmSessionE;
            mVar.f10026a = drmSessionE;
            if (drmSession != null) {
                drmSession.h(this.f20473e);
            }
        }
    }

    private synchronized int J(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, boolean z10, boolean z11, b bVar) {
        try {
            decoderInputBuffer.f19319e = false;
            if (!D()) {
                if (!z11 && !this.f20491w) {
                    J0.r rVar = this.f20463B;
                    if (rVar == null || (!z10 && rVar == this.f20475g)) {
                        return -3;
                    }
                    I((J0.r) C1466a.e(rVar), mVar);
                    return -5;
                }
                decoderInputBuffer.r(4);
                decoderInputBuffer.f19320f = Long.MIN_VALUE;
                return -4;
            }
            J0.r rVar2 = this.f20471c.e(y()).f20498a;
            if (!z10 && rVar2 == this.f20475g) {
                int iZ = z(this.f20487s);
                if (!G(iZ)) {
                    decoderInputBuffer.f19319e = true;
                    return -3;
                }
                decoderInputBuffer.r(this.f20481m[iZ]);
                if (this.f20487s == this.f20484p - 1 && (z11 || this.f20491w)) {
                    decoderInputBuffer.j(536870912);
                }
                decoderInputBuffer.f19320f = this.f20482n[iZ];
                bVar.f20495a = this.f20480l[iZ];
                bVar.f20496b = this.f20479k[iZ];
                bVar.f20497c = this.f20483o[iZ];
                return -4;
            }
            I(rVar2, mVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void N() {
        DrmSession drmSession = this.f20476h;
        if (drmSession != null) {
            drmSession.h(this.f20473e);
            this.f20476h = null;
            this.f20475g = null;
        }
    }

    private synchronized void Q() {
        this.f20487s = 0;
        this.f20469a.n();
    }

    private synchronized boolean U(J0.r rVar) {
        try {
            this.f20493y = false;
            if (M0.G.c(rVar, this.f20463B)) {
                return false;
            }
            if (this.f20471c.g() || !this.f20471c.f().f20498a.equals(rVar)) {
                this.f20463B = rVar;
            } else {
                this.f20463B = this.f20471c.f().f20498a;
            }
            boolean z10 = this.f20465D;
            J0.r rVar2 = this.f20463B;
            this.f20465D = z10 & J0.y.a(rVar2.f3463n, rVar2.f3459j);
            this.f20466E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean h(long j10) {
        if (this.f20484p == 0) {
            return j10 > this.f20489u;
        }
        if (w() >= j10) {
            return false;
        }
        q(this.f20485q + j(j10));
        return true;
    }

    private synchronized void i(long j10, int i10, long j11, int i11, O.a aVar) {
        try {
            int i12 = this.f20484p;
            if (i12 > 0) {
                int iZ = z(i12 - 1);
                C1466a.a(this.f20479k[iZ] + ((long) this.f20480l[iZ]) <= j11);
            }
            this.f20491w = (536870912 & i10) != 0;
            this.f20490v = Math.max(this.f20490v, j10);
            int iZ2 = z(this.f20484p);
            this.f20482n[iZ2] = j10;
            this.f20479k[iZ2] = j11;
            this.f20480l[iZ2] = i11;
            this.f20481m[iZ2] = i10;
            this.f20483o[iZ2] = aVar;
            this.f20478j[iZ2] = this.f20464C;
            if (this.f20471c.g() || !this.f20471c.f().f20498a.equals(this.f20463B)) {
                J0.r rVar = (J0.r) C1466a.e(this.f20463B);
                androidx.media3.exoplayer.drm.i iVar = this.f20472d;
                this.f20471c.a(C(), new c(rVar, iVar != null ? iVar.c(this.f20473e, rVar) : androidx.media3.exoplayer.drm.i.b.f20016a));
            }
            int i13 = this.f20484p + 1;
            this.f20484p = i13;
            int i14 = this.f20477i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                O.a[] aVarArr = new O.a[i15];
                int i16 = this.f20486r;
                int i17 = i14 - i16;
                System.arraycopy(this.f20479k, i16, jArr2, 0, i17);
                System.arraycopy(this.f20482n, this.f20486r, jArr3, 0, i17);
                System.arraycopy(this.f20481m, this.f20486r, iArr, 0, i17);
                System.arraycopy(this.f20480l, this.f20486r, iArr2, 0, i17);
                System.arraycopy(this.f20483o, this.f20486r, aVarArr, 0, i17);
                System.arraycopy(this.f20478j, this.f20486r, jArr, 0, i17);
                int i18 = this.f20486r;
                System.arraycopy(this.f20479k, 0, jArr2, i17, i18);
                System.arraycopy(this.f20482n, 0, jArr3, i17, i18);
                System.arraycopy(this.f20481m, 0, iArr, i17, i18);
                System.arraycopy(this.f20480l, 0, iArr2, i17, i18);
                System.arraycopy(this.f20483o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f20478j, 0, jArr, i17, i18);
                this.f20479k = jArr2;
                this.f20482n = jArr3;
                this.f20481m = iArr;
                this.f20480l = iArr2;
                this.f20483o = aVarArr;
                this.f20478j = jArr;
                this.f20486r = 0;
                this.f20477i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int j(long j10) {
        int i10 = this.f20484p;
        int iZ = z(i10 - 1);
        while (i10 > this.f20487s && this.f20482n[iZ] >= j10) {
            i10--;
            iZ--;
            if (iZ == -1) {
                iZ = this.f20477i - 1;
            }
        }
        return i10;
    }

    public static F k(p002a1.b bVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.drm.h.a aVar) {
        return new F(bVar, (androidx.media3.exoplayer.drm.i) C1466a.e(iVar), (androidx.media3.exoplayer.drm.h.a) C1466a.e(aVar));
    }

    private synchronized long l(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th;
        try {
            try {
                int i10 = this.f20484p;
                if (i10 != 0) {
                    long[] jArr = this.f20482n;
                    int i11 = this.f20486r;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f20487s;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iS = s(i11, i10, j10, z10);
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
        int i10 = this.f20484p;
        if (i10 == 0) {
            return -1L;
        }
        return n(i10);
    }

    private long n(int i10) {
        this.f20489u = Math.max(this.f20489u, x(i10));
        this.f20484p -= i10;
        int i11 = this.f20485q + i10;
        this.f20485q = i11;
        int i12 = this.f20486r + i10;
        this.f20486r = i12;
        int i13 = this.f20477i;
        if (i12 >= i13) {
            this.f20486r = i12 - i13;
        }
        int i14 = this.f20487s - i10;
        this.f20487s = i14;
        if (i14 < 0) {
            this.f20487s = 0;
        }
        this.f20471c.d(i11);
        if (this.f20484p != 0) {
            return this.f20479k[this.f20486r];
        }
        int i15 = this.f20486r;
        if (i15 == 0) {
            i15 = this.f20477i;
        }
        int i16 = i15 - 1;
        return this.f20479k[i16] + ((long) this.f20480l[i16]);
    }

    private long q(int i10) {
        int iC = C() - i10;
        boolean z10 = false;
        C1466a.a(iC >= 0 && iC <= this.f20484p - this.f20487s);
        int i11 = this.f20484p - iC;
        this.f20484p = i11;
        this.f20490v = Math.max(this.f20489u, x(i11));
        if (iC == 0 && this.f20491w) {
            z10 = true;
        }
        this.f20491w = z10;
        this.f20471c.c(i10);
        int i12 = this.f20484p;
        if (i12 == 0) {
            return 0L;
        }
        int iZ = z(i12 - 1);
        return this.f20479k[iZ] + ((long) this.f20480l[iZ]);
    }

    private int r(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f20482n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f20477i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    private int s(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f20482n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f20481m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f20477i) {
                i10 = 0;
            }
        }
        return i12;
    }

    private long x(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iZ = z(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f20482n[iZ]);
            if ((this.f20481m[iZ] & 1) != 0) {
                return jMax;
            }
            iZ--;
            if (iZ == -1) {
                iZ = this.f20477i - 1;
            }
        }
        return jMax;
    }

    private int z(int i10) {
        int i11 = this.f20486r + i10;
        int i12 = this.f20477i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    public final synchronized int A(long j10, boolean z10) throws Throwable {
        Throwable th;
        try {
            try {
                int iZ = z(this.f20487s);
                if (!D() || j10 < this.f20482n[iZ]) {
                    return 0;
                }
                if (j10 <= this.f20490v || !z10) {
                    int iS = s(iZ, this.f20484p - this.f20487s, j10, true);
                    if (iS == -1) {
                        return 0;
                    }
                    return iS;
                }
                try {
                    return this.f20484p - this.f20487s;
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

    public final synchronized J0.r B() {
        return this.f20493y ? null : this.f20463B;
    }

    public final int C() {
        return this.f20485q + this.f20484p;
    }

    public final synchronized boolean E() {
        return this.f20491w;
    }

    public synchronized boolean F(boolean z10) {
        J0.r rVar;
        boolean z11 = true;
        if (D()) {
            if (this.f20471c.e(y()).f20498a != this.f20475g) {
                return true;
            }
            return G(z(this.f20487s));
        }
        if (!z10 && !this.f20491w && ((rVar = this.f20463B) == null || rVar == this.f20475g)) {
            z11 = false;
        }
        return z11;
    }

    public void H() throws IOException {
        DrmSession drmSession = this.f20476h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) C1466a.e(this.f20476h.d()));
        }
    }

    public void K() {
        p();
        N();
    }

    public int L(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, int i10, boolean z10) {
        int iJ = J(mVar, decoderInputBuffer, (i10 & 2) != 0, z10, this.f20470b);
        if (iJ == -4 && !decoderInputBuffer.n()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f20469a.e(decoderInputBuffer, this.f20470b);
                } else {
                    this.f20469a.l(decoderInputBuffer, this.f20470b);
                }
            }
            if (!z11) {
                this.f20487s++;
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

    public void P(boolean z10) {
        this.f20469a.m();
        this.f20484p = 0;
        this.f20485q = 0;
        this.f20486r = 0;
        this.f20487s = 0;
        this.f20492x = true;
        this.f20488t = Long.MIN_VALUE;
        this.f20489u = Long.MIN_VALUE;
        this.f20490v = Long.MIN_VALUE;
        this.f20491w = false;
        this.f20471c.b();
        if (z10) {
            this.f20462A = null;
            this.f20463B = null;
            this.f20493y = true;
            this.f20465D = true;
        }
    }

    public final synchronized boolean R(int i10) {
        Q();
        int i11 = this.f20485q;
        if (i10 >= i11 && i10 <= this.f20484p + i11) {
            this.f20488t = Long.MIN_VALUE;
            this.f20487s = i10 - i11;
            return true;
        }
        return false;
    }

    public final synchronized boolean S(long j10, boolean z10) throws Throwable {
        F f10;
        long j11;
        int iS;
        try {
            try {
                Q();
                int iZ = z(this.f20487s);
                if (!D() || j10 < this.f20482n[iZ] || (j10 > this.f20490v && !z10)) {
                    return false;
                }
                if (this.f20465D) {
                    f10 = this;
                    j11 = j10;
                    iS = f10.r(iZ, this.f20484p - this.f20487s, j11, z10);
                } else {
                    f10 = this;
                    j11 = j10;
                    iS = f10.s(iZ, f10.f20484p - f10.f20487s, j11, true);
                }
                if (iS == -1) {
                    return false;
                }
                f10.f20488t = j11;
                f10.f20487s += iS;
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

    public final void T(long j10) {
        this.f20488t = j10;
    }

    public final void V(d dVar) {
        this.f20474f = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void W(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f20487s + i10 <= this.f20484p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z10 = false;
        }
        C1466a.a(z10);
        this.f20487s += i10;
    }

    @Override // p042d1.O
    public final void a(M0.v vVar, int i10, int i11) {
        this.f20469a.p(vVar, i10);
    }

    @Override // p042d1.O
    public final int b(InterfaceC0890i interfaceC0890i, int i10, boolean z10, int i11) throws IOException {
        return this.f20469a.o(interfaceC0890i, i10, z10);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // p042d1.O
    public void c(long j10, int i10, int i11, int i12, O.a aVar) {
        int i13;
        if (this.f20494z) {
            f((J0.r) C1466a.i(this.f20462A));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.f20492x) {
            if (!z10) {
                return;
            } else {
                this.f20492x = false;
            }
        }
        long j11 = this.f20467F + j10;
        if (!this.f20465D) {
            i13 = i10;
        } else {
            if (j11 < this.f20488t) {
                return;
            }
            if (i14 == 0) {
                if (!this.f20466E) {
                    M0.m.h("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f20463B);
                    this.f20466E = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f20468G) {
            if (!z10 || !h(j11)) {
                return;
            } else {
                this.f20468G = false;
            }
        }
        i(j11, i13, (this.f20469a.d() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    @Override // p042d1.O
    public final void f(J0.r rVar) {
        J0.r rVarT = t(rVar);
        this.f20494z = false;
        this.f20462A = rVar;
        boolean zU = U(rVarT);
        d dVar = this.f20474f;
        if (dVar == null || !zU) {
            return;
        }
        dVar.f(rVarT);
    }

    public final void o(long j10, boolean z10, boolean z11) {
        this.f20469a.b(l(j10, z10, z11));
    }

    public final void p() {
        this.f20469a.b(m());
    }

    protected J0.r t(J0.r rVar) {
        return (this.f20467F == 0 || rVar.f3468s == Long.MAX_VALUE) ? rVar : rVar.a().s0(rVar.f3468s + this.f20467F).K();
    }

    public final int u() {
        return this.f20485q;
    }

    public final synchronized long v() {
        return this.f20490v;
    }

    public final synchronized long w() {
        return Math.max(this.f20489u, x(this.f20487s));
    }

    public final int y() {
        return this.f20485q + this.f20487s;
    }
}
