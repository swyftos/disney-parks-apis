package K1;

import N0.C0574a;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p023e1.O;

/* JADX INFO: compiled from: PassthroughSectionPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private K0.r f2615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private N0.B f2616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f2617c;

    public x(String str) {
        this.f2615a = new K0.r.b().o0(str).K();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    private void b() {
        C0574a.i(this.f2616b);
        N0.G.h(this.f2617c);
    }

    @Override // K1.D
    public void a(N0.B b5, p023e1.r rVar, K.d dVar) {
        this.f2616b = b5;
        dVar.a();
        O oS = rVar.s(dVar.c(), 5);
        this.f2617c = oS;
        oS.a(this.f2615a);
    }

    @Override // K1.D
    public void c(N0.v vVar) {
        b();
        long jE = this.f2616b.e();
        long jF = this.f2616b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        K0.r rVar = this.f2615a;
        if (jF != rVar.f1913s) {
            K0.r rVarK = rVar.a().s0(jF).K();
            this.f2615a = rVarK;
            this.f2617c.a(rVarK);
        }
        int iA = vVar.a();
        this.f2617c.e(vVar, iA);
        this.f2617c.b(jE, 1, iA, 0, null);
    }
}
