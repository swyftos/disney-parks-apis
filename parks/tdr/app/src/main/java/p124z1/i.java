package p124z1;

import N0.C0574a;
import N0.G;
import N0.v;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.I;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.O;
import p023e1.r;

/* JADX INFO: compiled from: StreamReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f21839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f21840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f21841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f21842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f21843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f21844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21846i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f21848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21850m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f21838a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f21847j = new b();

    /* JADX INFO: compiled from: StreamReader.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        K0.r f21851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f21852b;

        b() {
        }
    }

    @EnsuresNonNull({"trackOutput", "extractorOutput"})
    private void a() {
        C0574a.i(this.f21839b);
        G.h(this.f21840c);
    }

    @EnsuresNonNullIf(expression = {"setupData.format"}, result = true)
    private boolean i(InterfaceC1162q interfaceC1162q) throws IOException {
        while (this.f21838a.d(interfaceC1162q)) {
            this.f21848k = interfaceC1162q.getPosition() - this.f21843f;
            if (!h(this.f21838a.c(), this.f21843f, this.f21847j)) {
                return true;
            }
            this.f21843f = interfaceC1162q.getPosition();
        }
        this.f21845h = 3;
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    private int j(InterfaceC1162q interfaceC1162q) throws IOException {
        if (!i(interfaceC1162q)) {
            return -1;
        }
        K0.r rVar = this.f21847j.f21851a;
        this.f21846i = rVar.f1885C;
        if (!this.f21850m) {
            this.f21839b.a(rVar);
            this.f21850m = true;
        }
        g gVar = this.f21847j.f21852b;
        if (gVar != null) {
            this.f21841d = gVar;
        } else if (interfaceC1162q.b() == -1) {
            this.f21841d = new c();
        } else {
            f fVarB = this.f21838a.b();
            this.f21841d = new p124z1.a(this, this.f21843f, interfaceC1162q.b(), fVarB.f21831h + fVarB.f21832i, fVarB.f21826c, (fVarB.f21825b & 4) != 0);
        }
        this.f21845h = 2;
        this.f21838a.f();
        return 0;
    }

    @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
    private int k(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        long jA = this.f21841d.a(interfaceC1162q);
        if (jA >= 0) {
            i5.f16994a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.f21849l) {
            this.f21840c.q((J) C0574a.i(this.f21841d.b()));
            this.f21849l = true;
        }
        if (this.f21848k <= 0 && !this.f21838a.d(interfaceC1162q)) {
            this.f21845h = 3;
            return -1;
        }
        this.f21848k = 0L;
        v vVarC = this.f21838a.c();
        long jF = f(vVarC);
        if (jF >= 0) {
            long j5 = this.f21844g;
            if (j5 + jF >= this.f21842e) {
                long jB = b(j5);
                this.f21839b.e(vVarC, vVarC.g());
                this.f21839b.b(jB, 1, vVarC.g(), 0, null);
                this.f21842e = -1L;
            }
        }
        this.f21844g += jF;
        return 0;
    }

    protected long b(long j5) {
        return (j5 * 1000000) / ((long) this.f21846i);
    }

    protected long c(long j5) {
        return (((long) this.f21846i) * j5) / 1000000;
    }

    void d(r rVar, O o5) {
        this.f21840c = rVar;
        this.f21839b = o5;
        l(true);
    }

    protected void e(long j5) {
        this.f21844g = j5;
    }

    protected abstract long f(v vVar);

    final int g(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        a();
        int i6 = this.f21845h;
        if (i6 == 0) {
            return j(interfaceC1162q);
        }
        if (i6 == 1) {
            interfaceC1162q.m((int) this.f21843f);
            this.f21845h = 2;
            return 0;
        }
        if (i6 == 2) {
            G.h(this.f21841d);
            return k(interfaceC1162q, i5);
        }
        if (i6 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected abstract boolean h(v vVar, long j5, b bVar) throws IOException;

    protected void l(boolean z4) {
        if (z4) {
            this.f21847j = new b();
            this.f21843f = 0L;
            this.f21845h = 0;
        } else {
            this.f21845h = 1;
        }
        this.f21842e = -1L;
        this.f21844g = 0L;
    }

    final void m(long j5, long j6) {
        this.f21838a.e();
        if (j5 == 0) {
            l(!this.f21849l);
        } else if (this.f21845h != 0) {
            this.f21842e = c(j6);
            ((g) G.h(this.f21841d)).c(this.f21842e);
            this.f21845h = 2;
        }
    }

    /* JADX INFO: compiled from: StreamReader.java */
    private static final class c implements g {
        private c() {
        }

        @Override // p124z1.g
        public long a(InterfaceC1162q interfaceC1162q) {
            return -1L;
        }

        @Override // p124z1.g
        public J b() {
            return new J.b(-9223372036854775807L);
        }

        @Override // p124z1.g
        public void c(long j5) {
        }
    }
}
