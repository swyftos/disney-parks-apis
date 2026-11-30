package com.snap.camerakit.internal;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensesComponent;
import com.snap.camerakit.lenses.ViewLayoutModifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
public abstract class v20 {
    public static i91 a(ArrayList arrayList, bd4 bd4Var, u26 u26Var, a5 a5Var, hx hxVar) {
        p7 p7Var = new p7(hxVar);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList2.add(new y56(Integer.valueOf(i), Integer.valueOf(View.generateViewId())));
            i = i2;
        }
        Map mapC = i45.c(arrayList2);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int i3 = 0;
        for (Object obj2 : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList3.add(new y56(Integer.valueOf(i3), Integer.valueOf(View.generateViewId())));
            i3 = i4;
        }
        fk1 fk1VarB0 = bd4Var.I(a5Var.k).q0(new fs(arrayList, mapC, i45.c(arrayList3), p7Var)).r0().B0();
        un0 un0Var = new un0(new wa6(fk1VarB0));
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        int i5 = 0;
        for (Object obj3 : arrayList) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList4.add(((zg1) ((hx) obj3).a(u26Var)).a(fk1VarB0.q0(new sh(i5))));
            i5 = i6;
        }
        return new i91(new u83(new l45[]{un0Var, new i91(arrayList4)}));
    }

    public static final fk1 b(bd4 bd4Var, hx hxVar, a5 a5Var, int i, int i2) {
        return bd4Var.p(View.class).v0(new es(i)).D(new rh(i2, ViewGroup.class, true, hxVar, null, true, false, false)).R(a5Var.k).W(a5Var.k).I(a5Var.k).r0().B0();
    }

    public static final LinkedHashSet c(u26 u26Var, hx hxVar, Extension.Registry registry, nj1 nj1Var, gy gyVar, zg1 zg1Var, bd4 bd4Var, ViewStub viewStub, Map map, boolean z, yq5 yq5Var) {
        hx hxVar2;
        bd4 bd4VarD;
        l45 l45VarA;
        l45 l45VarA2;
        l45 l45VarA3;
        Extension.Point pointExtend;
        vc0.j(map, "carouselWidgetsConsumers");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a5 a5VarJ = yq5Var.j("attachLensesCarouselViews");
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                LensesComponent.Carousel.LayoutPlacement layoutPlacement = (LensesComponent.Carousel.LayoutPlacement) entry.getKey();
                for (Consumer consumer : (List) entry.getValue()) {
                    Object arrayList = linkedHashMap.get(layoutPlacement);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(layoutPlacement, arrayList);
                    }
                    ((List) arrayList).add(xp3.a(new ix0(a5VarJ, consumer), nj1Var));
                }
            }
        }
        LensesComponent.Carousel.LayoutPlacement.Above above = LensesComponent.Carousel.LayoutPlacement.Above.INSTANCE;
        Object arrayList2 = linkedHashMap.get(above);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            linkedHashMap.put(above, arrayList2);
        }
        ((List) arrayList2).add(zg1Var);
        if (viewStub != null) {
            hxVar2 = hxVar;
            bd4VarD = bd4.j0(viewStub).D(zm0.a(wl0.n.camera_kit_above_carousel_widgets, ViewGroup.class, true, hxVar2, null, true, false, false)).R(a5VarJ.a()).W(a5VarJ.a()).I(a5VarJ.a()).r0().B0();
        } else {
            hxVar2 = hxVar;
            bd4VarD = b(bd4Var, hxVar2, a5VarJ, wl0.m.camerakit_default_above_carousel_widgets_view_stub, wl0.n.camera_kit_above_carousel_widgets).D(new l81(bd4Var, gyVar.i0(), a5VarJ));
        }
        fk1 fk1VarB = b(bd4Var, hxVar2, a5VarJ, wl0.m.camerakit_behind_carousel_view_stub, wl0.n.camera_kit_behind_carousel_view);
        fk1 fk1VarB2 = b(bd4Var, hxVar2, a5VarJ, wl0.m.camerakit_in_front_carousel_view_stub, wl0.n.camera_kit_in_front_carousel_view);
        if (z && registry != null) {
            try {
                Object arrayList3 = linkedHashMap.get(above);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(above, arrayList3);
                }
                pointExtend = registry.extend(new b55((List) arrayList3, a5VarJ), rn.h(rn.h(ez1.c(ViewLayoutModifier.class).toString(), " (Kotlin reflection is not available)", ""), "$", "."), (Extension.Transformer) null);
            } catch (ClassNotFoundException | LinkageError unused) {
                pointExtend = eh5.a;
            }
            if (pointExtend != null) {
                xp3.a(ki1.b(pointExtend), nj1Var);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        d16 d16Var = d16.b;
        List list = (List) linkedHashMap.get(LensesComponent.Carousel.LayoutPlacement.Above.INSTANCE);
        if (list != null) {
            ArrayList arrayList4 = new ArrayList(t26.e(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList4.add(eb2.a((zg1) it.next()));
            }
            l45VarA = a(arrayList4, bd4VarD, u26Var, a5VarJ, cr5.b);
        } else {
            l45VarA = wb5.a;
        }
        linkedHashSet.add(l45VarA);
        List list2 = (List) linkedHashMap.get(LensesComponent.Carousel.LayoutPlacement.Behind.INSTANCE);
        if (list2 != null) {
            ArrayList arrayList5 = new ArrayList(t26.e(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList5.add(eb2.a((zg1) it2.next()));
            }
            l45VarA2 = a(arrayList5, fk1VarB, u26Var, a5VarJ, d16Var);
        } else {
            l45VarA2 = wb5.a;
        }
        linkedHashSet.add(l45VarA2);
        List list3 = (List) linkedHashMap.get(LensesComponent.Carousel.LayoutPlacement.InFront.INSTANCE);
        if (list3 != null) {
            ArrayList arrayList6 = new ArrayList(t26.e(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList6.add(eb2.a((zg1) it3.next()));
            }
            l45VarA3 = a(arrayList6, fk1VarB2, u26Var, a5VarJ, d16Var);
        } else {
            l45VarA3 = wb5.a;
        }
        linkedHashSet.add(l45VarA3);
        return linkedHashSet;
    }
}
