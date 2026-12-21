package J1;

import M0.C1466a;
import java.util.List;
import p042d1.C3271f;
import p042d1.O;

/* JADX INFO: compiled from: SeiReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<J0.r> f3817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f3818b;

    public F(List<J0.r> list) {
        this.f3817a = list;
        this.f3818b = new O[list.size()];
    }

    public void a(long j10, M0.v vVar) {
        C3271f.a(j10, vVar, this.f3818b);
    }

    public void b(p042d1.r rVar, K.d dVar) {
        for (int i10 = 0; i10 < this.f3818b.length; i10++) {
            dVar.a();
            O oS = rVar.s(dVar.c(), 3);
            J0.r rVar2 = this.f3817a.get(i10);
            String str = rVar2.f3463n;
            C1466a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strB = rVar2.f3450a;
            if (strB == null) {
                strB = dVar.b();
            }
            oS.f(new J0.r.b().a0(strB).o0(str).q0(rVar2.f3454e).e0(rVar2.f3453d).L(rVar2.f3444G).b0(rVar2.f3466q).K());
            this.f3818b[i10] = oS;
        }
    }
}
