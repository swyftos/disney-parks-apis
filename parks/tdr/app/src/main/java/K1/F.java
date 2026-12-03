package K1;

import N0.C0574a;
import java.util.List;
import p023e1.C1151f;
import p023e1.O;

/* JADX INFO: compiled from: SeiReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<K0.r> f2262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O[] f2263b;

    public F(List<K0.r> list) {
        this.f2262a = list;
        this.f2263b = new O[list.size()];
    }

    public void a(long j5, N0.v vVar) {
        C1151f.a(j5, vVar, this.f2263b);
    }

    public void b(p023e1.r rVar, K.d dVar) {
        for (int i5 = 0; i5 < this.f2263b.length; i5++) {
            dVar.a();
            O oS = rVar.s(dVar.c(), 3);
            K0.r rVar2 = this.f2262a.get(i5);
            String str = rVar2.f1908n;
            C0574a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strB = rVar2.f1895a;
            if (strB == null) {
                strB = dVar.b();
            }
            oS.a(new K0.r.b().a0(strB).o0(str).q0(rVar2.f1899e).e0(rVar2.f1898d).L(rVar2.f1889G).b0(rVar2.f1911q).K());
            this.f2263b[i5] = oS;
        }
    }
}
