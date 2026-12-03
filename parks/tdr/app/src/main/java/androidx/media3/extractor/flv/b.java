package androidx.media3.extractor.flv;

import N0.C0574a;
import N0.v;
import androidx.media3.extractor.flv.b;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.E;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.r;
import p023e1.u;

/* JADX INFO: compiled from: FlvExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements InterfaceC1161p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f11508q = new u() { // from class: k1.a
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f11514f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f11523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f11524p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f11509a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f11510b = new v(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f11511c = new v(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f11512d = new v();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f11513e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11515g = 1;

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new b()};
    }

    @RequiresNonNull({"extractorOutput"})
    private void g() {
        if (this.f11522n) {
            return;
        }
        this.f11514f.q(new J.b(-9223372036854775807L));
        this.f11522n = true;
    }

    private long i() {
        if (this.f11516h) {
            return this.f11517i + this.f11521m;
        }
        if (this.f11513e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f11521m;
    }

    private v j(InterfaceC1162q interfaceC1162q) throws IOException {
        if (this.f11520l > this.f11512d.b()) {
            v vVar = this.f11512d;
            vVar.S(new byte[Math.max(vVar.b() * 2, this.f11520l)], 0);
        } else {
            this.f11512d.U(0);
        }
        this.f11512d.T(this.f11520l);
        interfaceC1162q.readFully(this.f11512d.e(), 0, this.f11520l);
        return this.f11512d;
    }

    @RequiresNonNull({"extractorOutput"})
    private boolean l(InterfaceC1162q interfaceC1162q) throws IOException {
        if (!interfaceC1162q.i(this.f11510b.e(), 0, 9, true)) {
            return false;
        }
        this.f11510b.U(0);
        this.f11510b.V(4);
        int iH = this.f11510b.H();
        boolean z4 = (iH & 4) != 0;
        boolean z5 = (iH & 1) != 0;
        if (z4 && this.f11523o == null) {
            this.f11523o = new a(this.f11514f.s(8, 1));
        }
        if (z5 && this.f11524p == null) {
            this.f11524p = new d(this.f11514f.s(9, 2));
        }
        this.f11514f.n();
        this.f11518j = this.f11510b.q() - 5;
        this.f11515g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    @RequiresNonNull({"extractorOutput"})
    private boolean m(InterfaceC1162q interfaceC1162q) throws IOException {
        boolean zA;
        boolean z4;
        long j5;
        long jI = i();
        int i5 = this.f11519k;
        if (i5 == 8 && this.f11523o != null) {
            g();
            zA = this.f11523o.a(j(interfaceC1162q), jI);
        } else {
            if (i5 != 9 || this.f11524p == null) {
                if (i5 != 18 || this.f11522n) {
                    interfaceC1162q.m(this.f11520l);
                    zA = false;
                    z4 = false;
                } else {
                    zA = this.f11513e.a(j(interfaceC1162q), jI);
                    long jD = this.f11513e.d();
                    if (jD != -9223372036854775807L) {
                        this.f11514f.q(new E(this.f11513e.e(), this.f11513e.f(), jD));
                        this.f11522n = true;
                    }
                }
                if (!this.f11516h && zA) {
                    this.f11516h = true;
                    if (this.f11513e.d() == -9223372036854775807L) {
                        j5 = -this.f11521m;
                    } else {
                        j5 = 0;
                    }
                    this.f11517i = j5;
                }
                this.f11518j = 4;
                this.f11515g = 2;
                return z4;
            }
            g();
            zA = this.f11524p.a(j(interfaceC1162q), jI);
        }
        z4 = true;
        if (!this.f11516h) {
            this.f11516h = true;
            if (this.f11513e.d() == -9223372036854775807L) {
                j5 = -this.f11521m;
            } else {
                j5 = 0;
            }
            this.f11517i = j5;
        }
        this.f11518j = 4;
        this.f11515g = 2;
        return z4;
    }

    private boolean n(InterfaceC1162q interfaceC1162q) throws IOException {
        if (!interfaceC1162q.i(this.f11511c.e(), 0, 11, true)) {
            return false;
        }
        this.f11511c.U(0);
        this.f11519k = this.f11511c.H();
        this.f11520l = this.f11511c.K();
        this.f11521m = this.f11511c.K();
        this.f11521m = (((long) (this.f11511c.H() << 24)) | this.f11521m) * 1000;
        this.f11511c.V(3);
        this.f11515g = 4;
        return true;
    }

    private void o(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.m(this.f11518j);
        this.f11518j = 0;
        this.f11515g = 3;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        if (j5 == 0) {
            this.f11515g = 1;
            this.f11516h = false;
        } else {
            this.f11515g = 3;
        }
        this.f11518j = 0;
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.o(this.f11509a.e(), 0, 3);
        this.f11509a.U(0);
        if (this.f11509a.K() != 4607062) {
            return false;
        }
        interfaceC1162q.o(this.f11509a.e(), 0, 2);
        this.f11509a.U(0);
        if ((this.f11509a.N() & 250) != 0) {
            return false;
        }
        interfaceC1162q.o(this.f11509a.e(), 0, 4);
        this.f11509a.U(0);
        int iQ = this.f11509a.q();
        interfaceC1162q.g();
        interfaceC1162q.k(iQ);
        interfaceC1162q.o(this.f11509a.e(), 0, 4);
        this.f11509a.U(0);
        return this.f11509a.q() == 0;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        C0574a.i(this.f11514f);
        while (true) {
            int i6 = this.f11515g;
            if (i6 != 1) {
                if (i6 == 2) {
                    o(interfaceC1162q);
                } else if (i6 != 3) {
                    if (i6 != 4) {
                        throw new IllegalStateException();
                    }
                    if (m(interfaceC1162q)) {
                        return 0;
                    }
                } else if (!n(interfaceC1162q)) {
                    return -1;
                }
            } else if (!l(interfaceC1162q)) {
                return -1;
            }
        }
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f11514f = rVar;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
