package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ax0 implements uh4 {
    public final wg3 a;
    public final kr3 b;

    public ax0(wg3 wg3Var, kr3 kr3Var) {
        this.a = wg3Var;
        this.b = kr3Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String strConcat;
        boolean z;
        boolean z2;
        int iMax;
        List list = (List) obj;
        vc0.j(list, "internalLenses");
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(t54.d((gp0) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            gp0 gp0VarB = (gp0) obj2;
            LensesComponent.Lens lens = (LensesComponent.Lens) arrayList.get(i);
            String name = lens.getName();
            if (name == null || (strConcat = name.concat(" Lens")) == null) {
                strConcat = Utils.Str.EMPTY_STRING;
            }
            LensesComponent.Carousel.Side side = gp0VarB.l ? LensesComponent.Carousel.Side.LEFT : LensesComponent.Carousel.Side.RIGHT;
            int i3 = gp0VarB.m;
            if (i3 == -1) {
                i3 = i;
            }
            ki kiVar = new ki(lens, arrayList, strConcat, side, i3);
            Consumer consumer = (Consumer) this.a.a();
            if (consumer != null) {
                consumer.accept(kiVar);
            }
            if (kiVar.c) {
                this.b.a(lens.getId(), kiVar.d);
                boolean z3 = kiVar.e;
                if (z3 || kiVar.g) {
                    if (z3) {
                        if (kiVar.f == LensesComponent.Carousel.Side.LEFT) {
                            z = true;
                        } else {
                            z2 = false;
                        }
                        if (kiVar.g) {
                            iMax = Math.max(-1, kiVar.h);
                        } else {
                            iMax = gp0VarB.m;
                        }
                        gp0VarB = gp0.b(gp0VarB, null, null, null, z2, iMax, 59391);
                    } else {
                        z = gp0VarB.l;
                    }
                    z2 = z;
                    if (kiVar.g) {
                        iMax = Math.max(-1, kiVar.h);
                    } else {
                        iMax = gp0VarB.m;
                    }
                    gp0VarB = gp0.b(gp0VarB, null, null, null, z2, iMax, 59391);
                }
            } else {
                gp0VarB = null;
            }
            if (gp0VarB != null) {
                arrayList2.add(gp0VarB);
            }
            i = i2;
        }
        return arrayList2;
    }
}
