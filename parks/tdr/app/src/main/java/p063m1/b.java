package p063m1;

import K0.x;
import N0.C0574a;
import N0.v;
import java.io.IOException;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.r;
import p096t1.a;
import p119y1.m;

/* JADX INFO: compiled from: JpegMotionPhotoExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b implements InterfaceC1161p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f18209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18212e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f18214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1162q f18215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f18216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m f18217j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f18208a = new v(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f18213f = -1;

    private void d(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f18208a.Q(2);
        interfaceC1162q.o(this.f18208a.e(), 0, 2);
        interfaceC1162q.k(this.f18208a.N() - 2);
    }

    private void g() {
        ((r) C0574a.e(this.f18209b)).n();
        this.f18209b.q(new J.b(-9223372036854775807L));
        this.f18210c = 6;
    }

    private static a i(String str, long j5) throws IOException {
        c cVarA;
        if (j5 == -1 || (cVarA = f.a(str)) == null) {
            return null;
        }
        return cVarA.a(j5);
    }

    private void j(a aVar) {
        ((r) C0574a.e(this.f18209b)).s(1024, 4).a(new K0.r.b().Q("image/jpeg").h0(new x(aVar)).K());
    }

    private int l(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f18208a.Q(2);
        interfaceC1162q.o(this.f18208a.e(), 0, 2);
        return this.f18208a.N();
    }

    private void m(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f18208a.Q(2);
        interfaceC1162q.readFully(this.f18208a.e(), 0, 2);
        int iN = this.f18208a.N();
        this.f18211d = iN;
        if (iN == 65498) {
            if (this.f18213f != -1) {
                this.f18210c = 4;
                return;
            } else {
                g();
                return;
            }
        }
        if ((iN < 65488 || iN > 65497) && iN != 65281) {
            this.f18210c = 1;
        }
    }

    private void n(InterfaceC1162q interfaceC1162q) throws IOException {
        String strB;
        if (this.f18211d == 65505) {
            v vVar = new v(this.f18212e);
            interfaceC1162q.readFully(vVar.e(), 0, this.f18212e);
            if (this.f18214g == null && "http://ns.adobe.com/xap/1.0/".equals(vVar.B()) && (strB = vVar.B()) != null) {
                a aVarI = i(strB, interfaceC1162q.b());
                this.f18214g = aVarI;
                if (aVarI != null) {
                    this.f18213f = aVarI.f19845d;
                }
            }
        } else {
            interfaceC1162q.m(this.f18212e);
        }
        this.f18210c = 0;
    }

    private void o(InterfaceC1162q interfaceC1162q) throws IOException {
        this.f18208a.Q(2);
        interfaceC1162q.readFully(this.f18208a.e(), 0, 2);
        this.f18212e = this.f18208a.N() - 2;
        this.f18210c = 2;
    }

    private void p(InterfaceC1162q interfaceC1162q) throws IOException {
        if (!interfaceC1162q.e(this.f18208a.e(), 0, 1, true)) {
            g();
            return;
        }
        interfaceC1162q.g();
        if (this.f18217j == null) {
            this.f18217j = new m(B1.r.a.f187a, 8);
        }
        d dVar = new d(interfaceC1162q, this.f18213f);
        this.f18216i = dVar;
        if (!this.f18217j.c(dVar)) {
            g();
        } else {
            this.f18217j.h(new e(this.f18213f, (r) C0574a.e(this.f18209b)));
            q();
        }
    }

    private void q() {
        j((a) C0574a.e(this.f18214g));
        this.f18210c = 5;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
        m mVar = this.f18217j;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        if (j5 == 0) {
            this.f18210c = 0;
            this.f18217j = null;
        } else if (this.f18210c == 5) {
            ((m) C0574a.e(this.f18217j)).b(j5, j6);
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        if (l(interfaceC1162q) != 65496) {
            return false;
        }
        int iL = l(interfaceC1162q);
        this.f18211d = iL;
        if (iL == 65504) {
            d(interfaceC1162q);
            this.f18211d = l(interfaceC1162q);
        }
        if (this.f18211d != 65505) {
            return false;
        }
        interfaceC1162q.k(2);
        this.f18208a.Q(6);
        interfaceC1162q.o(this.f18208a.e(), 0, 6);
        return this.f18208a.J() == 1165519206 && this.f18208a.N() == 0;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        int i6 = this.f18210c;
        if (i6 == 0) {
            m(interfaceC1162q);
            return 0;
        }
        if (i6 == 1) {
            o(interfaceC1162q);
            return 0;
        }
        if (i6 == 2) {
            n(interfaceC1162q);
            return 0;
        }
        if (i6 == 4) {
            long position = interfaceC1162q.getPosition();
            long j5 = this.f18213f;
            if (position != j5) {
                i5.f16994a = j5;
                return 1;
            }
            p(interfaceC1162q);
            return 0;
        }
        if (i6 != 5) {
            if (i6 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f18216i == null || interfaceC1162q != this.f18215h) {
            this.f18215h = interfaceC1162q;
            this.f18216i = new d(interfaceC1162q, this.f18213f);
        }
        int iE = ((m) C0574a.e(this.f18217j)).e(this.f18216i, i5);
        if (iE == 1) {
            i5.f16994a += this.f18213f;
        }
        return iE;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f18209b = rVar;
    }
}
