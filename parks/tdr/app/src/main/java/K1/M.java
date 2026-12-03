package K1;

import N0.C0574a;
import java.util.List;
import p023e1.C1151f;
import p023e1.O;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<K0.r> f2319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f2320b;

    public M(List<K0.r> list) {
        this.f2319a = list;
        this.f2320b = new O[list.size()];
    }

    public void a(long j5, N0.v vVar) {
        if (vVar.a() < 9) {
            return;
        }
        int iQ = vVar.q();
        int iQ2 = vVar.q();
        int iH = vVar.H();
        if (iQ == 434 && iQ2 == 1195456820 && iH == 3) {
            C1151f.b(j5, vVar, this.f2320b);
        }
    }

    public void b(p023e1.r rVar, K.d dVar) {
        for (int i5 = 0; i5 < this.f2320b.length; i5++) {
            dVar.a();
            O oS = rVar.s(dVar.c(), 3);
            K0.r rVar2 = this.f2319a.get(i5);
            String str = rVar2.f1908n;
            C0574a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            oS.a(new K0.r.b().a0(dVar.b()).o0(str).q0(rVar2.f1899e).e0(rVar2.f1898d).L(rVar2.f1889G).b0(rVar2.f1911q).K());
            this.f2320b[i5] = oS;
        }
    }
}
