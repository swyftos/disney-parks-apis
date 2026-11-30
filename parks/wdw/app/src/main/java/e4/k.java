package e4;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f11087a = new boolean[3];

    static void a(f fVar, b4.d dVar, e eVar) {
        eVar.f11007t = -1;
        eVar.f11009u = -1;
        e.b bVar = fVar.f10972b0[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f10972b0[0] == e.b.MATCH_PARENT) {
            int i6 = eVar.Q.f10965g;
            int iY = fVar.Y() - eVar.S.f10965g;
            d dVar2 = eVar.Q;
            dVar2.f10967i = dVar.q(dVar2);
            d dVar3 = eVar.S;
            dVar3.f10967i = dVar.q(dVar3);
            dVar.f(eVar.Q.f10967i, i6);
            dVar.f(eVar.S.f10967i, iY);
            eVar.f11007t = 2;
            eVar.S0(i6, iY);
        }
        if (fVar.f10972b0[1] == bVar2 || eVar.f10972b0[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i7 = eVar.R.f10965g;
        int iZ = fVar.z() - eVar.T.f10965g;
        d dVar4 = eVar.R;
        dVar4.f10967i = dVar.q(dVar4);
        d dVar5 = eVar.T;
        dVar5.f10967i = dVar.q(dVar5);
        dVar.f(eVar.R.f10967i, i7);
        dVar.f(eVar.T.f10967i, iZ);
        if (eVar.f10996n0 > 0 || eVar.X() == 8) {
            d dVar6 = eVar.U;
            dVar6.f10967i = dVar.q(dVar6);
            dVar.f(eVar.U.f10967i, eVar.f10996n0 + i7);
        }
        eVar.f11009u = 2;
        eVar.j1(i7, iZ);
    }

    public static final boolean b(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}
