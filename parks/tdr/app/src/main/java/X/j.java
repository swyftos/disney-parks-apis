package X;

/* JADX INFO: compiled from: Optimizer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f4917a = new boolean[3];

    static void a(f fVar, U.d dVar, e eVar) {
        eVar.f4855t = -1;
        eVar.f4857u = -1;
        e.b bVar = fVar.f4816Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f4816Z[0] == e.b.MATCH_PARENT) {
            int i5 = eVar.f4805O.f4766g;
            int iU = fVar.U() - eVar.f4807Q.f4766g;
            d dVar2 = eVar.f4805O;
            dVar2.f4768i = dVar.q(dVar2);
            d dVar3 = eVar.f4807Q;
            dVar3.f4768i = dVar.q(dVar3);
            dVar.f(eVar.f4805O.f4768i, i5);
            dVar.f(eVar.f4807Q.f4768i, iU);
            eVar.f4855t = 2;
            eVar.L0(i5, iU);
        }
        if (fVar.f4816Z[1] == bVar2 || eVar.f4816Z[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i6 = eVar.f4806P.f4766g;
        int iV = fVar.v() - eVar.f4808R.f4766g;
        d dVar4 = eVar.f4806P;
        dVar4.f4768i = dVar.q(dVar4);
        d dVar5 = eVar.f4808R;
        dVar5.f4768i = dVar.q(dVar5);
        dVar.f(eVar.f4806P.f4768i, i6);
        dVar.f(eVar.f4808R.f4768i, iV);
        if (eVar.f4840l0 > 0 || eVar.T() == 8) {
            d dVar6 = eVar.f4809S;
            dVar6.f4768i = dVar.q(dVar6);
            dVar.f(eVar.f4809S.f4768i, eVar.f4840l0 + i6);
        }
        eVar.f4857u = 2;
        eVar.c1(i6, iV);
    }

    public static final boolean b(int i5, int i6) {
        return (i5 & i6) == i6;
    }
}
