package p315y1;

import M0.C1466a;
import M0.G;
import M0.v;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.I;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.O;
import p042d1.r;

/* JADX INFO: compiled from: StreamReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f60858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f60859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f60860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f60861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f60862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f60863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f60864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f60865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f60867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f60868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f60869m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f60857a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f60866j = new b();

    /* JADX INFO: compiled from: StreamReader.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        J0.r f60870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f60871b;

        b() {
        }
    }

    @EnsuresNonNull({"trackOutput", "extractorOutput"})
    private void a() {
        C1466a.i(this.f60858b);
        G.h(this.f60859c);
    }

    @EnsuresNonNullIf(expression = {"setupData.format"}, result = true)
    private boolean i(InterfaceC3282q interfaceC3282q) throws IOException {
        while (this.f60857a.d(interfaceC3282q)) {
            this.f60867k = interfaceC3282q.getPosition() - this.f60862f;
            if (!h(this.f60857a.c(), this.f60862f, this.f60866j)) {
                return true;
            }
            this.f60862f = interfaceC3282q.getPosition();
        }
        this.f60864h = 3;
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    private int j(InterfaceC3282q interfaceC3282q) throws IOException {
        if (!i(interfaceC3282q)) {
            return -1;
        }
        J0.r rVar = this.f60866j.f60870a;
        this.f60865i = rVar.f3440C;
        if (!this.f60869m) {
            this.f60858b.f(rVar);
            this.f60869m = true;
        }
        g gVar = this.f60866j.f60871b;
        if (gVar != null) {
            this.f60860d = gVar;
        } else if (interfaceC3282q.b() == -1) {
            this.f60860d = new c();
        } else {
            f fVarB = this.f60857a.b();
            this.f60860d = new p315y1.a(this, this.f60862f, interfaceC3282q.b(), fVarB.f60850h + fVarB.f60851i, fVarB.f60845c, (fVarB.f60844b & 4) != 0);
        }
        this.f60864h = 2;
        this.f60857a.f();
        return 0;
    }

    @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
    private int k(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        long jA = this.f60860d.a(interfaceC3282q);
        if (jA >= 0) {
            i10.f32501a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.f60868l) {
            this.f60859c.k((J) C1466a.i(this.f60860d.b()));
            this.f60868l = true;
        }
        if (this.f60867k <= 0 && !this.f60857a.d(interfaceC3282q)) {
            this.f60864h = 3;
            return -1;
        }
        this.f60867k = 0L;
        v vVarC = this.f60857a.c();
        long jF = f(vVarC);
        if (jF >= 0) {
            long j10 = this.f60863g;
            if (j10 + jF >= this.f60861e) {
                long jB = b(j10);
                this.f60858b.d(vVarC, vVarC.g());
                this.f60858b.c(jB, 1, vVarC.g(), 0, null);
                this.f60861e = -1L;
            }
        }
        this.f60863g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f60865i);
    }

    protected long c(long j10) {
        return (((long) this.f60865i) * j10) / 1000000;
    }

    void d(r rVar, O o10) {
        this.f60859c = rVar;
        this.f60858b = o10;
        l(true);
    }

    protected void e(long j10) {
        this.f60863g = j10;
    }

    protected abstract long f(v vVar);

    final int g(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        a();
        int i11 = this.f60864h;
        if (i11 == 0) {
            return j(interfaceC3282q);
        }
        if (i11 == 1) {
            interfaceC3282q.m((int) this.f60862f);
            this.f60864h = 2;
            return 0;
        }
        if (i11 == 2) {
            G.h(this.f60860d);
            return k(interfaceC3282q, i10);
        }
        if (i11 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected abstract boolean h(v vVar, long j10, b bVar) throws IOException;

    protected void l(boolean z10) {
        if (z10) {
            this.f60866j = new b();
            this.f60862f = 0L;
            this.f60864h = 0;
        } else {
            this.f60864h = 1;
        }
        this.f60861e = -1L;
        this.f60863g = 0L;
    }

    final void m(long j10, long j11) {
        this.f60857a.e();
        if (j10 == 0) {
            l(!this.f60868l);
        } else if (this.f60864h != 0) {
            this.f60861e = c(j11);
            ((g) G.h(this.f60860d)).c(this.f60861e);
            this.f60864h = 2;
        }
    }

    /* JADX INFO: compiled from: StreamReader.java */
    private static final class c implements g {
        private c() {
        }

        @Override // p315y1.g
        public long a(InterfaceC3282q interfaceC3282q) {
            return -1L;
        }

        @Override // p315y1.g
        public J b() {
            return new J.b(-9223372036854775807L);
        }

        @Override // p315y1.g
        public void c(long j10) {
        }
    }
}
