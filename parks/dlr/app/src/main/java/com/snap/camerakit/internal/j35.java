package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j35 implements pq2 {
    public final /* synthetic */ e76 a;

    public j35(e76 e76Var) {
        this.a = e76Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:93:0x012c A[SYNTHETIC] */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List listSingletonList;
        Object next;
        int iIntValue;
        y56 y56Var;
        Integer numValueOf;
        Object next2;
        Iterator it;
        Object next3;
        LensesComponent.Carousel.View.Item item;
        int iIntValue2;
        f75 f75Var = (f75) obj;
        vc0.j(f75Var, "scanResult");
        e76 e76Var = this.a;
        boolean z = e76Var.h;
        boolean z2 = e76Var.i;
        boolean z3 = e76Var.j;
        ex4 ex4Var = f75Var.a;
        if (!(ex4Var instanceof za4)) {
            return LensesComponent.Carousel.View.Model.Hidden.INSTANCE;
        }
        za4 za4Var = (za4) ex4Var;
        List<gp0> listA = za4Var.a();
        List<gp0> listB = za4Var.b();
        ArrayList arrayList = new ArrayList(t26.e(listA, 10));
        for (gp0 gp0Var : listA) {
            arrayList.add(new jl1(gp0Var.a.a, o06.a(gp0Var.e), (String) e76Var.e.a(gp0Var), new kx5(e76Var, gp0Var)));
        }
        ArrayList arrayList2 = new ArrayList(t26.e(listB, 10));
        for (gp0 gp0Var2 : listB) {
            arrayList2.add(new jl1(gp0Var2.a.a, o06.a(gp0Var2.e), (String) e76Var.e.a(gp0Var2), new kx5(e76Var, gp0Var2)));
        }
        if (z3 || (arrayList.isEmpty() && arrayList2.isEmpty())) {
            listSingletonList = Collections.singletonList(LensesComponent.Carousel.View.Item.Idle.INSTANCE);
            vc0.i(listSingletonList, "singletonList(element)");
        } else {
            listSingletonList = y7.a;
        }
        ArrayList arrayListJ = wy4.j(wy4.j(arrayList, listSingletonList), arrayList2);
        if (arrayListJ.isEmpty()) {
            return LensesComponent.Carousel.View.Model.Hidden.INSTANCE;
        }
        int i = 0;
        if (za4Var instanceof cq3) {
            String str = ((cq3) ex4Var).c().a;
            Iterator it2 = arrayListJ.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!vc0.f(((LensesComponent.Carousel.View.Item) next2).getId(), str));
            LensesComponent.Carousel.View.Item item2 = (LensesComponent.Carousel.View.Item) next2;
            if (item2 == null) {
                fu0.a.a("DefaultCarouselPresenter", t74.a("Could not find selectedItem: ", str, " in the list, returning original item position"), new Object[0]);
                it = arrayListJ.iterator();
                do {
                    if (it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                } while (!(((LensesComponent.Carousel.View.Item) next3) instanceof LensesComponent.Carousel.View.Item.Idle));
                item = (LensesComponent.Carousel.View.Item) next3;
                if (item == null) {
                    iIntValue2 = 0;
                } else {
                    int iIndexOf = arrayListJ.indexOf(item);
                    numValueOf = iIndexOf != -1 ? Integer.valueOf(iIndexOf) : null;
                    if (numValueOf != null) {
                        iIntValue2 = numValueOf.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                }
            } else {
                int iIndexOf2 = arrayListJ.indexOf(item2);
                Integer numValueOf2 = iIndexOf2 == -1 ? null : Integer.valueOf(iIndexOf2);
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    fu0.a.a("DefaultCarouselPresenter", t74.a("Could not find selectedItem: ", str, " in the list, returning original item position"), new Object[0]);
                    it = arrayListJ.iterator();
                    do {
                        if (it.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it.next();
                    } while (!(((LensesComponent.Carousel.View.Item) next3) instanceof LensesComponent.Carousel.View.Item.Idle));
                    item = (LensesComponent.Carousel.View.Item) next3;
                    if (item == null) {
                        iIntValue2 = 0;
                    } else {
                        int iIndexOf3 = arrayListJ.indexOf(item);
                        if (iIndexOf3 != -1) {
                        }
                        if (numValueOf != null) {
                            iIntValue2 = numValueOf.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                    }
                }
            }
            y56Var = new y56(Integer.valueOf(iIntValue2), Boolean.valueOf(z2));
        } else {
            Iterator it3 = arrayListJ.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!(((LensesComponent.Carousel.View.Item) next) instanceof LensesComponent.Carousel.View.Item.Idle));
            LensesComponent.Carousel.View.Item item3 = (LensesComponent.Carousel.View.Item) next;
            if (item3 == null) {
                iIntValue = 0;
            } else {
                int iIndexOf4 = arrayListJ.indexOf(item3);
                numValueOf = iIndexOf4 != -1 ? Integer.valueOf(iIndexOf4) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            y56Var = new y56(Integer.valueOf(iIntValue), Boolean.valueOf(z2 && !z));
        }
        int iIntValue3 = ((Number) y56Var.a).intValue();
        boolean zBooleanValue = ((Boolean) y56Var.b).booleanValue();
        if (iIntValue3 < arrayListJ.size() && iIntValue3 >= 0) {
            i = iIntValue3;
        }
        return new LensesComponent.Carousel.View.Model.Visible(arrayListJ, i, zBooleanValue);
    }
}
