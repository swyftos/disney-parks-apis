package a4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f538a = new boolean[3];

    static void a(f fVar, x3.d dVar, e eVar) {
        eVar.f458t = -1;
        eVar.f460u = -1;
        e.b bVar = fVar.f423b0[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f423b0[0] == e.b.MATCH_PARENT) {
            int i6 = eVar.Q.f416g;
            int iY = fVar.Y() - eVar.S.f416g;
            d dVar2 = eVar.Q;
            dVar2.f418i = dVar.q(dVar2);
            d dVar3 = eVar.S;
            dVar3.f418i = dVar.q(dVar3);
            dVar.f(eVar.Q.f418i, i6);
            dVar.f(eVar.S.f418i, iY);
            eVar.f458t = 2;
            eVar.S0(i6, iY);
        }
        if (fVar.f423b0[1] == bVar2 || eVar.f423b0[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i7 = eVar.R.f416g;
        int iZ = fVar.z() - eVar.T.f416g;
        d dVar4 = eVar.R;
        dVar4.f418i = dVar.q(dVar4);
        d dVar5 = eVar.T;
        dVar5.f418i = dVar.q(dVar5);
        dVar.f(eVar.R.f418i, i7);
        dVar.f(eVar.T.f418i, iZ);
        if (eVar.f447n0 > 0 || eVar.X() == 8) {
            d dVar6 = eVar.U;
            dVar6.f418i = dVar.q(dVar6);
            dVar.f(eVar.U.f418i, eVar.f447n0 + i7);
        }
        eVar.f460u = 2;
        eVar.j1(i7, iZ);
    }

    public static final boolean b(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}
