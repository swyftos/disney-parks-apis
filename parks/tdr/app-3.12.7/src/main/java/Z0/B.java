package Z0;

import J0.F;
import J0.I;
import java.util.Arrays;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: TrackSelectionUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B {
    public static I a(z.a aVar, A[] aArr) {
        List[] listArr = new List[aArr.length];
        for (int i10 = 0; i10 < aArr.length; i10++) {
            A a10 = aArr[i10];
            listArr[i10] = a10 != null ? AbstractC5173t.C(a10) : AbstractC5173t.B();
        }
        return b(aVar, listArr);
    }

    public static I b(z.a aVar, List<? extends A>[] listArr) {
        boolean z10;
        AbstractC5173t.a aVar2 = new AbstractC5173t.a();
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            X0.v vVarF = aVar.f(i10);
            List<? extends A> list = listArr[i10];
            for (int i11 = 0; i11 < vVarF.f13083a; i11++) {
                F fB = vVarF.b(i11);
                boolean z11 = aVar.a(i10, i11, false) != 0;
                int i12 = fB.f3166a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < fB.f3166a; i13++) {
                    iArr[i13] = aVar.g(i10, i11, i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        A a10 = list.get(i14);
                        if (a10.d().equals(fB) && a10.c(i13) != -1) {
                            z10 = true;
                            break;
                        }
                        i14++;
                    }
                    zArr[i13] = z10;
                }
                aVar2.a(new I.a(fB, z11, iArr, zArr));
            }
        }
        X0.v vVarH = aVar.h();
        for (int i15 = 0; i15 < vVarH.f13083a; i15++) {
            F fB2 = vVarH.b(i15);
            int[] iArr2 = new int[fB2.f3166a];
            Arrays.fill(iArr2, 0);
            aVar2.a(new I.a(fB2, false, iArr2, new boolean[fB2.f3166a]));
        }
        return new I(aVar2.k());
    }
}
