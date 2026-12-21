package X;

/* JADX INFO: compiled from: Optimizer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f12999a = new boolean[3];

    static void a(f fVar, U.d dVar, e eVar) {
        eVar.f12937t = -1;
        eVar.f12939u = -1;
        e.b bVar = fVar.f12898Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f12898Z[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.f12887O.f12848g;
            int iU = fVar.U() - eVar.f12889Q.f12848g;
            d dVar2 = eVar.f12887O;
            dVar2.f12850i = dVar.q(dVar2);
            d dVar3 = eVar.f12889Q;
            dVar3.f12850i = dVar.q(dVar3);
            dVar.f(eVar.f12887O.f12850i, i10);
            dVar.f(eVar.f12889Q.f12850i, iU);
            eVar.f12937t = 2;
            eVar.L0(i10, iU);
        }
        if (fVar.f12898Z[1] == bVar2 || eVar.f12898Z[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.f12888P.f12848g;
        int iV = fVar.v() - eVar.f12890R.f12848g;
        d dVar4 = eVar.f12888P;
        dVar4.f12850i = dVar.q(dVar4);
        d dVar5 = eVar.f12890R;
        dVar5.f12850i = dVar.q(dVar5);
        dVar.f(eVar.f12888P.f12850i, i11);
        dVar.f(eVar.f12890R.f12850i, iV);
        if (eVar.f12922l0 > 0 || eVar.T() == 8) {
            d dVar6 = eVar.f12891S;
            dVar6.f12850i = dVar.q(dVar6);
            dVar.f(eVar.f12891S.f12850i, eVar.f12922l0 + i11);
        }
        eVar.f12939u = 2;
        eVar.c1(i11, iV);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
