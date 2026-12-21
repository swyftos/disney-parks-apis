package J1;

import M0.C1466a;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p042d1.O;

/* JADX INFO: compiled from: PassthroughSectionPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private J0.r f4170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private M0.B f4171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f4172c;

    public x(String str) {
        this.f4170a = new J0.r.b().o0(str).K();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    private void c() {
        C1466a.i(this.f4171b);
        M0.G.h(this.f4172c);
    }

    @Override // J1.D
    public void a(M0.v vVar) {
        c();
        long jE = this.f4171b.e();
        long jF = this.f4171b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        J0.r rVar = this.f4170a;
        if (jF != rVar.f3468s) {
            J0.r rVarK = rVar.a().s0(jF).K();
            this.f4170a = rVarK;
            this.f4172c.f(rVarK);
        }
        int iA = vVar.a();
        this.f4172c.d(vVar, iA);
        this.f4172c.c(jE, 1, iA, 0, null);
    }

    @Override // J1.D
    public void b(M0.B b10, p042d1.r rVar, K.d dVar) {
        this.f4171b = b10;
        dVar.a();
        O oS = rVar.s(dVar.c(), 5);
        this.f4172c = oS;
        oS.f(this.f4170a);
    }
}
