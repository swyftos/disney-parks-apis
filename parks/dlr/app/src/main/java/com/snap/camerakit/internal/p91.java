package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p91 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final z1 d;
    public final yd1 e;

    public p91(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, z1 z1Var, yd1 yd1Var4) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = z1Var;
        this.e = yd1Var4;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        b56 b56VarA;
        hx hxVar = (hx) this.a.get();
        x64 x64Var = (x64) this.b.get();
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        zq5 zq5Var = (zq5) this.e.get();
        vc0.j(hxVar, "groupLensRepositoryProvider");
        vc0.j(x64Var, "applicableLensRepository");
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(zq5Var, "internalCarouselConfiguration");
        a5 a5Var = new a5(new l2("DefaultLensesComponent.Module#mainLensRepository"), yq5Var.a);
        if (zq5Var.a) {
            b56VarA = new bi3(new ps1(configuration, a5Var, x64Var, hxVar), a5Var.g, true);
        } else {
            Set<String> observedGroupIds = configuration.getObservedGroupIds();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = observedGroupIds.iterator();
            while (it.hasNext()) {
                b56 b56Var = (b56) hxVar.a((String) it.next());
                if (b56Var != null) {
                    arrayList.add(b56Var);
                }
            }
            b56VarA = x64Var;
            if (!arrayList.isEmpty()) {
                b56VarA = eh4.a(arrayList, a5Var, true, 12);
            }
        }
        return (b56) vi0.c(b56VarA);
    }
}
