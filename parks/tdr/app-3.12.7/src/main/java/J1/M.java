package J1;

import M0.C1466a;
import java.util.List;
import p042d1.C3271f;
import p042d1.O;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<J0.r> f3874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f3875b;

    public M(List<J0.r> list) {
        this.f3874a = list;
        this.f3875b = new O[list.size()];
    }

    public void a(long j10, M0.v vVar) {
        if (vVar.a() < 9) {
            return;
        }
        int iQ = vVar.q();
        int iQ2 = vVar.q();
        int iH = vVar.H();
        if (iQ == 434 && iQ2 == 1195456820 && iH == 3) {
            C3271f.b(j10, vVar, this.f3875b);
        }
    }

    public void b(p042d1.r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f3875b.length; i10++) {
            dVar.a();
            O oS = rVar.s(dVar.c(), 3);
            J0.r rVar2 = this.f3874a.get(i10);
            String str = rVar2.f3463n;
            C1466a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            oS.f(new J0.r.b().a0(dVar.b()).o0(str).q0(rVar2.f3454e).e0(rVar2.f3453d).L(rVar2.f3444G).b0(rVar2.f3466q).K());
            this.f3875b[i10] = oS;
        }
    }
}
