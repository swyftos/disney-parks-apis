package p002a1;

import K0.F;
import K0.I;
import Y0.v;
import java.util.Arrays;
import java.util.List;
import v5.t;

/* JADX INFO: compiled from: TrackSelectionUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class B {
    public static I a(z.a aVar, A[] aArr) {
        List[] listArr = new List[aArr.length];
        for (int i5 = 0; i5 < aArr.length; i5++) {
            A a5 = aArr[i5];
            listArr[i5] = a5 != null ? t.C(a5) : t.z();
        }
        return b(aVar, listArr);
    }

    public static I b(z.a aVar, List<? extends A>[] listArr) {
        boolean z4;
        t.a aVar2 = new t.a();
        for (int i5 = 0; i5 < aVar.d(); i5++) {
            v vVarF = aVar.f(i5);
            List<? extends A> list = listArr[i5];
            for (int i6 = 0; i6 < vVarF.f5326a; i6++) {
                F fB = vVarF.b(i6);
                boolean z5 = aVar.a(i5, i6, false) != 0;
                int i7 = fB.f1611a;
                int[] iArr = new int[i7];
                boolean[] zArr = new boolean[i7];
                for (int i8 = 0; i8 < fB.f1611a; i8++) {
                    iArr[i8] = aVar.g(i5, i6, i8);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= list.size()) {
                            z4 = false;
                            break;
                        }
                        A a5 = list.get(i9);
                        if (a5.d().equals(fB) && a5.c(i8) != -1) {
                            z4 = true;
                            break;
                        }
                        i9++;
                    }
                    zArr[i8] = z4;
                }
                aVar2.h(new I.a(fB, z5, iArr, zArr));
            }
        }
        v vVarH = aVar.h();
        for (int i10 = 0; i10 < vVarH.f5326a; i10++) {
            F fB2 = vVarH.b(i10);
            int[] iArr2 = new int[fB2.f1611a];
            Arrays.fill(iArr2, 0);
            aVar2.h(new I.a(fB2, false, iArr2, new boolean[fB2.f1611a]));
        }
        return new I(aVar2.k());
    }
}
