package p303x2;

import A2.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p173n2.d;
import p212q2.h;
import p316y2.c;

/* JADX INFO: compiled from: KeyframesParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f60359a = c.a.a("k");

    static <T> List<a<T>> a(c cVar, d dVar, float f10, J<T> j10, boolean z10) throws IOException {
        c cVar2;
        d dVar2;
        float f11;
        J<T> j11;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (cVar.U() == c.b.STRING) {
            dVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.h();
        while (cVar.D()) {
            if (cVar.X(f60359a) != 0) {
                cVar.c0();
            } else if (cVar.U() == c.b.BEGIN_ARRAY) {
                cVar.c();
                if (cVar.U() == c.b.NUMBER) {
                    c cVar3 = cVar;
                    d dVar3 = dVar;
                    float f12 = f10;
                    J<T> j12 = j10;
                    boolean z12 = z10;
                    a aVarC = q.c(cVar3, dVar3, f12, j12, false, z12);
                    cVar2 = cVar3;
                    dVar2 = dVar3;
                    f11 = f12;
                    j11 = j12;
                    z11 = z12;
                    arrayList.add(aVarC);
                } else {
                    cVar2 = cVar;
                    dVar2 = dVar;
                    f11 = f10;
                    j11 = j10;
                    z11 = z10;
                    while (cVar2.D()) {
                        arrayList.add(q.c(cVar2, dVar2, f11, j11, true, z11));
                    }
                }
                cVar2.i();
                cVar = cVar2;
                dVar = dVar2;
                f10 = f11;
                j10 = j11;
                z10 = z11;
            } else {
                c cVar4 = cVar;
                arrayList.add(q.c(cVar4, dVar, f10, j10, false, z10));
                cVar = cVar4;
            }
        }
        cVar.k();
        b(arrayList);
        return arrayList;
    }

    public static <T> void b(List<? extends a<T>> list) {
        int i10;
        T t10;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            a<T> aVar = list.get(i11);
            i11++;
            a<T> aVar2 = list.get(i11);
            aVar.f110h = Float.valueOf(aVar2.f109g);
            if (aVar.f105c == null && (t10 = aVar2.f104b) != null) {
                aVar.f105c = t10;
                if (aVar instanceof h) {
                    ((h) aVar).i();
                }
            }
        }
        a<T> aVar3 = list.get(i10);
        if ((aVar3.f104b == null || aVar3.f105c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
