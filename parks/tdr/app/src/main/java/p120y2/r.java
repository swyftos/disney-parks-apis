package p120y2;

import B2.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p072o2.d;
import p087r2.h;
import p125z2.c;

/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f21715a = c.a.a("k");

    static <T> List<a<T>> a(c cVar, d dVar, float f5, J<T> j5, boolean z4) throws IOException {
        c cVar2;
        d dVar2;
        float f6;
        J<T> j6;
        boolean z5;
        ArrayList arrayList = new ArrayList();
        if (cVar.U() == c.b.STRING) {
            dVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.h();
        while (cVar.E()) {
            if (cVar.Z(f21715a) != 0) {
                cVar.j0();
            } else if (cVar.U() == c.b.BEGIN_ARRAY) {
                cVar.c();
                if (cVar.U() == c.b.NUMBER) {
                    c cVar3 = cVar;
                    d dVar3 = dVar;
                    float f7 = f5;
                    J<T> j7 = j5;
                    boolean z6 = z4;
                    a aVarC = q.c(cVar3, dVar3, f7, j7, false, z6);
                    cVar2 = cVar3;
                    dVar2 = dVar3;
                    f6 = f7;
                    j6 = j7;
                    z5 = z6;
                    arrayList.add(aVarC);
                } else {
                    cVar2 = cVar;
                    dVar2 = dVar;
                    f6 = f5;
                    j6 = j5;
                    z5 = z4;
                    while (cVar2.E()) {
                        arrayList.add(q.c(cVar2, dVar2, f6, j6, true, z5));
                    }
                }
                cVar2.i();
                cVar = cVar2;
                dVar = dVar2;
                f5 = f6;
                j5 = j6;
                z4 = z5;
            } else {
                c cVar4 = cVar;
                arrayList.add(q.c(cVar4, dVar, f5, j5, false, z4));
                cVar = cVar4;
            }
        }
        cVar.k();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends a<T>> list) {
        int i5;
        T t5;
        int size = list.size();
        int i6 = 0;
        while (true) {
            i5 = size - 1;
            if (i6 >= i5) {
                break;
            }
            a<T> aVar = list.get(i6);
            i6++;
            a<T> aVar2 = list.get(i6);
            aVar.f216h = Float.valueOf(aVar2.f215g);
            if (aVar.f211c == null && (t5 = aVar2.f210b) != null) {
                aVar.f211c = t5;
                if (aVar instanceof h) {
                    ((h) aVar).i();
                }
            }
        }
        a<T> aVar3 = list.get(i5);
        if ((aVar3.f210b == null || aVar3.f211c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
