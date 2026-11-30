package de;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class q implements s, ee.a.b {
    private final com.airbnb.lottie.p a;
    private final String b;
    private final ee.a<Float, Float> c;
    private ke.o d;

    public q(com.airbnb.lottie.p pVar, le.b bVar, ke.n nVar) {
        this.a = pVar;
        this.b = nVar.c();
        ee.a<Float, Float> aVarA = nVar.b().a();
        this.c = aVarA;
        bVar.j(aVarA);
        aVarA.a(this);
    }

    private static int c(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int f(int i, int i2) {
        return i - (c(i, i2) * i2);
    }

    private ke.o j(ke.o oVar) {
        List<ie.a> listA = oVar.a();
        boolean zD = oVar.d();
        int size = listA.size() - 1;
        int i = 0;
        while (size >= 0) {
            ie.a aVar = listA.get(size);
            ie.a aVar2 = listA.get(f(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? aVar2.c() : oVar.b();
            i = (((size != 0 || zD) ? aVar2.b() : pointFC).equals(pointFC) && aVar.a().equals(pointFC) && !(!oVar.d() && (size == 0 || size == listA.size() - 1))) ? i + 2 : i + 1;
            size--;
        }
        ke.o oVar2 = this.d;
        if (oVar2 == null || oVar2.a().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new ie.a());
            }
            this.d = new ke.o(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.e(zD);
        return this.d;
    }

    @Override // de.s
    public void a(ee.a.b bVar) {
        this.c.a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    @Override // de.s
    public ke.o b(ke.o oVar) {
        boolean z;
        ke.o oVar2;
        List<ie.a> listA = oVar.a();
        if (listA.size() > 2) {
            float fFloatValue = this.c.h().floatValue();
            if (fFloatValue != 0.0f) {
                ke.o oVarJ = j(oVar);
                oVarJ.f(oVar.b().x, oVar.b().y);
                List<ie.a> listA2 = oVarJ.a();
                boolean zD = oVar.d();
                int i = 0;
                int i2 = 0;
                while (i < listA.size()) {
                    ie.a aVar = listA.get(i);
                    ie.a aVar2 = listA.get(f(i - 1, listA.size()));
                    ie.a aVar3 = listA.get(f(i - 2, listA.size()));
                    PointF pointFC = (i != 0 || zD) ? aVar2.c() : oVar.b();
                    PointF pointFB = (i != 0 || zD) ? aVar2.b() : pointFC;
                    PointF pointFA = aVar.a();
                    PointF pointFC2 = aVar3.c();
                    PointF pointFC3 = aVar.c();
                    if (oVar.d()) {
                        z = false;
                    } else {
                        z = true;
                        if (i != 0 && i != listA.size() - 1) {
                            z = false;
                        }
                    }
                    if (pointFB.equals(pointFC) && pointFA.equals(pointFC) && !z) {
                        float f = pointFC.x;
                        float f2 = f - pointFC2.x;
                        float f3 = pointFC.y;
                        float f4 = f3 - pointFC2.y;
                        float f5 = pointFC3.x - f;
                        float f6 = pointFC3.y - f3;
                        ke.o oVar3 = oVarJ;
                        float fHypot = (float) Math.hypot(f2, f4);
                        float fHypot2 = (float) Math.hypot(f5, f6);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f7 = pointFC.x;
                        float f8 = ((pointFC2.x - f7) * fMin) + f7;
                        float f9 = pointFC.y;
                        float f10 = ((pointFC2.y - f9) * fMin) + f9;
                        float f11 = ((pointFC3.x - f7) * fMin2) + f7;
                        float f12 = ((pointFC3.y - f9) * fMin2) + f9;
                        float f13 = f8 - ((f8 - f7) * 0.5519f);
                        float f14 = f10 - ((f10 - f9) * 0.5519f);
                        float f15 = f11 - ((f11 - f7) * 0.5519f);
                        float f16 = f12 - ((f12 - f9) * 0.5519f);
                        ie.a aVar4 = listA2.get(f(i2 - 1, listA2.size()));
                        ie.a aVar5 = listA2.get(i2);
                        aVar4.e(f8, f10);
                        aVar4.f(f8, f10);
                        oVar2 = oVar3;
                        if (i == 0) {
                            oVar2.f(f8, f10);
                        }
                        aVar5.d(f13, f14);
                        ie.a aVar6 = listA2.get(i2 + 1);
                        aVar5.e(f15, f16);
                        aVar5.f(f11, f12);
                        aVar6.d(f11, f12);
                        i2 += 2;
                    } else {
                        oVar2 = oVarJ;
                        ie.a aVar7 = listA2.get(f(i2 - 1, listA2.size()));
                        ie.a aVar8 = listA2.get(i2);
                        aVar7.e(aVar2.b().x, aVar2.b().y);
                        aVar7.f(aVar2.c().x, aVar2.c().y);
                        aVar8.d(aVar.a().x, aVar.a().y);
                        i2++;
                    }
                    i++;
                    oVarJ = oVar2;
                    listA = listA;
                }
                return oVarJ;
            }
        }
        return oVar;
    }

    @Override // ee.a.b
    public void g() {
        this.a.invalidateSelf();
    }

    @Override // de.c
    public void h(List<c> list, List<c> list2) {
    }

    public ee.a<Float, Float> i() {
        return this.c;
    }
}
