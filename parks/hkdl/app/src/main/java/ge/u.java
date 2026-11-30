package ge;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class u {
    static he.c.a a = he.c.a.a("k");

    static <T> List<je.a<T>> a(he.c cVar, ud.j jVar, float f, n0<T> n0Var, boolean z) throws IOException {
        he.c cVar2;
        ud.j jVar2;
        float f2;
        n0<T> n0Var2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (cVar.M() == he.c.b.STRING) {
            jVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.f();
        while (cVar.l()) {
            if (cVar.S(a) != 0) {
                cVar.V();
            } else if (cVar.M() == he.c.b.BEGIN_ARRAY) {
                cVar.b();
                if (cVar.M() == he.c.b.NUMBER) {
                    he.c cVar3 = cVar;
                    ud.j jVar3 = jVar;
                    float f3 = f;
                    n0<T> n0Var3 = n0Var;
                    boolean z3 = z;
                    je.a aVarC = t.c(cVar3, jVar3, f3, n0Var3, false, z3);
                    cVar2 = cVar3;
                    jVar2 = jVar3;
                    f2 = f3;
                    n0Var2 = n0Var3;
                    z2 = z3;
                    arrayList.add(aVarC);
                } else {
                    cVar2 = cVar;
                    jVar2 = jVar;
                    f2 = f;
                    n0Var2 = n0Var;
                    z2 = z;
                    while (cVar2.l()) {
                        arrayList.add(t.c(cVar2, jVar2, f2, n0Var2, true, z2));
                    }
                }
                cVar2.i();
                cVar = cVar2;
                jVar = jVar2;
                f = f2;
                n0Var = n0Var2;
                z = z2;
            } else {
                he.c cVar4 = cVar;
                arrayList.add(t.c(cVar4, jVar, f, n0Var, false, z));
                cVar = cVar4;
            }
        }
        cVar.k();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends je.a<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            je.a<T> aVar = list.get(i2);
            i2++;
            je.a<T> aVar2 = list.get(i2);
            aVar.h = Float.valueOf(aVar2.g);
            if (aVar.c == null && (t = aVar2.b) != null) {
                aVar.c = t;
                if (aVar instanceof xd.i) {
                    ((xd.i) aVar).j();
                }
            }
        }
        je.a<T> aVar3 = list.get(i);
        if ((aVar3.b == null || aVar3.c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
