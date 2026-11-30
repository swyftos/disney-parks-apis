package p7;

import androidx.recyclerview.widget.l;
import h6.c0;
import j7.i0;
import j7.m0;
import j7.n0;
import j7.q;
import j7.r;
import j7.s;
import j7.v;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements q {
    public static final v q = new v() { // from class: p7.b
        @Override // j7.v
        public final q[] createExtractors() {
            return c.a();
        }
    };
    private s f;
    private boolean h;
    private long i;
    private int j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private a o;
    private f p;
    private final c0 a = new c0(4);
    private final c0 b = new c0(9);
    private final c0 c = new c0(11);
    private final c0 d = new c0();
    private final d e = new d();
    private int g = 1;

    public static /* synthetic */ q[] a() {
        return new q[]{new c()};
    }

    private void g() {
        if (this.n) {
            return;
        }
        this.f.e(new n0.b(-9223372036854775807L));
        this.n = true;
    }

    private long h() {
        if (this.h) {
            return this.i + this.m;
        }
        if (this.e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.m;
    }

    private c0 i(r rVar) throws IOException {
        if (this.l > this.d.b()) {
            c0 c0Var = this.d;
            c0Var.d0(new byte[Math.max(c0Var.b() * 2, this.l)], 0);
        } else {
            this.d.f0(0);
        }
        this.d.e0(this.l);
        rVar.readFully(this.d.f(), 0, this.l);
        return this.d;
    }

    private boolean j(r rVar) throws IOException {
        if (!rVar.readFully(this.b.f(), 0, 9, true)) {
            return false;
        }
        this.b.f0(0);
        this.b.g0(4);
        int iQ = this.b.Q();
        boolean z = (iQ & 4) != 0;
        boolean z2 = (iQ & 1) != 0;
        if (z && this.o == null) {
            this.o = new a(this.f.track(8, 1));
        }
        if (z2 && this.p == null) {
            this.p = new f(this.f.track(9, 2));
        }
        this.f.endTracks();
        this.j = this.b.z() - 5;
        this.g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    private boolean k(r rVar) throws IOException {
        boolean zA;
        boolean z;
        long j;
        long jH = h();
        int i = this.k;
        if (i == 8 && this.o != null) {
            g();
            zA = this.o.a(i(rVar), jH);
        } else {
            if (i != 9 || this.p == null) {
                if (i != 18 || this.n) {
                    rVar.skipFully(this.l);
                    zA = false;
                    z = false;
                } else {
                    zA = this.e.a(i(rVar), jH);
                    long jD = this.e.d();
                    if (jD != -9223372036854775807L) {
                        this.f.e(new i0(this.e.e(), this.e.f(), jD));
                        this.n = true;
                    }
                }
                if (!this.h && zA) {
                    this.h = true;
                    if (this.e.d() == -9223372036854775807L) {
                        j = -this.m;
                    } else {
                        j = 0;
                    }
                    this.i = j;
                }
                this.j = 4;
                this.g = 2;
                return z;
            }
            g();
            zA = this.p.a(i(rVar), jH);
        }
        z = true;
        if (!this.h) {
            this.h = true;
            if (this.e.d() == -9223372036854775807L) {
                j = -this.m;
            } else {
                j = 0;
            }
            this.i = j;
        }
        this.j = 4;
        this.g = 2;
        return z;
    }

    private boolean l(r rVar) throws IOException {
        if (!rVar.readFully(this.c.f(), 0, 11, true)) {
            return false;
        }
        this.c.f0(0);
        this.k = this.c.Q();
        this.l = this.c.T();
        this.m = this.c.T();
        this.m = (((long) (this.c.Q() << 24)) | this.m) * 1000;
        this.c.g0(3);
        this.g = 4;
        return true;
    }

    private void m(r rVar) throws IOException {
        rVar.skipFully(this.j);
        this.j = 0;
        this.g = 3;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.f = sVar;
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        com.google.common.base.s.s(this.f);
        while (true) {
            int i = this.g;
            if (i != 1) {
                if (i == 2) {
                    m(rVar);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (k(rVar)) {
                        return 0;
                    }
                } else if (!l(rVar)) {
                    return -1;
                }
            } else if (!j(rVar)) {
                return -1;
            }
        }
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        rVar.peekFully(this.a.f(), 0, 3);
        this.a.f0(0);
        if (this.a.T() != 4607062) {
            return false;
        }
        rVar.peekFully(this.a.f(), 0, 2);
        this.a.f0(0);
        if ((this.a.Y() & l.e.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        rVar.peekFully(this.a.f(), 0, 4);
        this.a.f0(0);
        int iZ = this.a.z();
        rVar.resetPeekPosition();
        rVar.advancePeekPosition(iZ);
        rVar.peekFully(this.a.f(), 0, 4);
        this.a.f0(0);
        return this.a.z() == 0;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }
}
