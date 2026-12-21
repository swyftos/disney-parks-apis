package J1;

import M0.C1466a;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: PsExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C implements InterfaceC3281p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p042d1.u f3791l = new p042d1.u() { // from class: J1.B
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return C.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.B f3792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a> f3793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M0.v f3794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f3795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z f3800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p042d1.r f3801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3802k;

    /* JADX INFO: compiled from: PsExtractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0906m f3803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final M0.B f3804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final M0.u f3805c = new M0.u(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3806d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3807e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3808f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3809g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f3810h;

        public a(InterfaceC0906m interfaceC0906m, M0.B b10) {
            this.f3803a = interfaceC0906m;
            this.f3804b = b10;
        }

        private void b() {
            this.f3805c.r(8);
            this.f3806d = this.f3805c.g();
            this.f3807e = this.f3805c.g();
            this.f3805c.r(6);
            this.f3809g = this.f3805c.h(8);
        }

        private void c() {
            this.f3810h = 0L;
            if (this.f3806d) {
                this.f3805c.r(4);
                long jH = ((long) this.f3805c.h(3)) << 30;
                this.f3805c.r(1);
                long jH2 = jH | ((long) (this.f3805c.h(15) << 15));
                this.f3805c.r(1);
                long jH3 = jH2 | ((long) this.f3805c.h(15));
                this.f3805c.r(1);
                if (!this.f3808f && this.f3807e) {
                    this.f3805c.r(4);
                    long jH4 = ((long) this.f3805c.h(3)) << 30;
                    this.f3805c.r(1);
                    long jH5 = jH4 | ((long) (this.f3805c.h(15) << 15));
                    this.f3805c.r(1);
                    long jH6 = jH5 | ((long) this.f3805c.h(15));
                    this.f3805c.r(1);
                    this.f3804b.b(jH6);
                    this.f3808f = true;
                }
                this.f3810h = this.f3804b.b(jH3);
            }
        }

        public void a(M0.v vVar) throws ParserException {
            vVar.l(this.f3805c.f7467a, 0, 3);
            this.f3805c.p(0);
            b();
            vVar.l(this.f3805c.f7467a, 0, this.f3809g);
            this.f3805c.p(0);
            c();
            this.f3803a.f(this.f3810h, 4);
            this.f3803a.a(vVar);
            this.f3803a.d(false);
        }

        public void d() {
            this.f3808f = false;
            this.f3803a.c();
        }
    }

    public C() {
        this(new M0.B(0L));
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new C()};
    }

    @RequiresNonNull({"output"})
    private void f(long j10) {
        if (this.f3802k) {
            return;
        }
        this.f3802k = true;
        if (this.f3795d.c() == -9223372036854775807L) {
            this.f3801j.k(new d1.J.b(this.f3795d.c()));
            return;
        }
        z zVar = new z(this.f3795d.d(), this.f3795d.c(), j10);
        this.f3800i = zVar;
        this.f3801j.k(zVar.b());
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        boolean z10 = this.f3792a.f() == -9223372036854775807L;
        if (!z10) {
            long jD = this.f3792a.d();
            z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
        }
        if (z10) {
            this.f3792a.i(j11);
        }
        z zVar = this.f3800i;
        if (zVar != null) {
            zVar.h(j11);
        }
        for (int i10 = 0; i10 < this.f3793b.size(); i10++) {
            this.f3793b.valueAt(i10).d();
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        this.f3801j = rVar;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        InterfaceC0906m nVar;
        C1466a.i(this.f3801j);
        long jB = interfaceC3282q.b();
        if (jB != -1 && !this.f3795d.e()) {
            return this.f3795d.g(interfaceC3282q, i10);
        }
        f(jB);
        z zVar = this.f3800i;
        if (zVar != null && zVar.d()) {
            return this.f3800i.c(interfaceC3282q, i10);
        }
        interfaceC3282q.f();
        long j10 = jB != -1 ? jB - interfaceC3282q.j() : -1L;
        if ((j10 != -1 && j10 < 4) || !interfaceC3282q.d(this.f3794c.e(), 0, 4, true)) {
            return -1;
        }
        this.f3794c.U(0);
        int iQ = this.f3794c.q();
        if (iQ == 441) {
            return -1;
        }
        if (iQ == 442) {
            interfaceC3282q.o(this.f3794c.e(), 0, 10);
            this.f3794c.U(9);
            interfaceC3282q.m((this.f3794c.H() & 7) + 14);
            return 0;
        }
        if (iQ == 443) {
            interfaceC3282q.o(this.f3794c.e(), 0, 2);
            this.f3794c.U(0);
            interfaceC3282q.m(this.f3794c.N() + 6);
            return 0;
        }
        if (((iQ & (-256)) >> 8) != 1) {
            interfaceC3282q.m(1);
            return 0;
        }
        int i11 = iQ & 255;
        a aVar = this.f3793b.get(i11);
        if (!this.f3796e) {
            if (aVar == null) {
                if (i11 == 189) {
                    nVar = new C0896c();
                    this.f3797f = true;
                    this.f3799h = interfaceC3282q.getPosition();
                } else if ((iQ & 224) == 192) {
                    nVar = new t();
                    this.f3797f = true;
                    this.f3799h = interfaceC3282q.getPosition();
                } else if ((iQ & 240) == 224) {
                    nVar = new n();
                    this.f3798g = true;
                    this.f3799h = interfaceC3282q.getPosition();
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.e(this.f3801j, new K.d(i11, 256));
                    aVar = new a(nVar, this.f3792a);
                    this.f3793b.put(i11, aVar);
                }
            }
            if (interfaceC3282q.getPosition() > ((this.f3797f && this.f3798g) ? this.f3799h + 8192 : 1048576L)) {
                this.f3796e = true;
                this.f3801j.n();
            }
        }
        interfaceC3282q.o(this.f3794c.e(), 0, 2);
        this.f3794c.U(0);
        int iN = this.f3794c.N() + 6;
        if (aVar == null) {
            interfaceC3282q.m(iN);
        } else {
            this.f3794c.Q(iN);
            interfaceC3282q.readFully(this.f3794c.e(), 0, iN);
            this.f3794c.U(6);
            aVar.a(this.f3794c);
            M0.v vVar = this.f3794c;
            vVar.T(vVar.b());
        }
        return 0;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC3282q.o(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC3282q.k(bArr[13] & 7);
        interfaceC3282q.o(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public C(M0.B b10) {
        this.f3792a = b10;
        this.f3794c = new M0.v(4096);
        this.f3793b = new SparseArray<>();
        this.f3795d = new A();
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
