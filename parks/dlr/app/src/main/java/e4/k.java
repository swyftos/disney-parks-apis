package e4;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f11320a = new boolean[3];

    static void a(f fVar, b4.d dVar, e eVar) {
        eVar.f11240t = -1;
        eVar.f11242u = -1;
        e.b bVar = fVar.f11205b0[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f11205b0[0] == e.b.MATCH_PARENT) {
            int i6 = eVar.Q.f11198g;
            int iY = fVar.Y() - eVar.S.f11198g;
            d dVar2 = eVar.Q;
            dVar2.f11200i = dVar.q(dVar2);
            d dVar3 = eVar.S;
            dVar3.f11200i = dVar.q(dVar3);
            dVar.f(eVar.Q.f11200i, i6);
            dVar.f(eVar.S.f11200i, iY);
            eVar.f11240t = 2;
            eVar.S0(i6, iY);
        }
        if (fVar.f11205b0[1] == bVar2 || eVar.f11205b0[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i7 = eVar.R.f11198g;
        int iZ = fVar.z() - eVar.T.f11198g;
        d dVar4 = eVar.R;
        dVar4.f11200i = dVar.q(dVar4);
        d dVar5 = eVar.T;
        dVar5.f11200i = dVar.q(dVar5);
        dVar.f(eVar.R.f11200i, i7);
        dVar.f(eVar.T.f11200i, iZ);
        if (eVar.f11229n0 > 0 || eVar.X() == 8) {
            d dVar6 = eVar.U;
            dVar6.f11200i = dVar.q(dVar6);
            dVar.f(eVar.U.f11200i, eVar.f11229n0 + i7);
        }
        eVar.f11242u = 2;
        eVar.j1(i7, iZ);
    }

    public static final boolean b(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}
