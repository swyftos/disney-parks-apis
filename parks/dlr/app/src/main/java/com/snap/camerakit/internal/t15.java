package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t15 implements pq2 {
    public final /* synthetic */ List a;

    public t15(List list) {
        this.a = list;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ju juVar;
        Map map;
        Map map2;
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        c05 c05Var = (c05) y56Var.a;
        Boolean bool = (Boolean) y56Var.b;
        List<gp0> list = this.a;
        ArrayList arrayList = new ArrayList(t26.e(list, 10));
        for (gp0 gp0Var : list) {
            if (c05Var.b() && c05Var.a()) {
                Map map3 = gp0Var.b;
                juVar = dt5.b;
                if (!map3.containsKey(juVar)) {
                    if (c05Var.b()) {
                        map2 = gp0Var.b;
                        juVar = tj.b;
                        if (!map2.containsKey(juVar)) {
                            if (c05Var.c()) {
                                map = gp0Var.b;
                                juVar = p9.b;
                                if (!map.containsKey(juVar)) {
                                    juVar = gj5.b;
                                }
                            } else {
                                juVar = gj5.b;
                            }
                        }
                    } else if (c05Var.c()) {
                        map = gp0Var.b;
                        juVar = p9.b;
                        if (!map.containsKey(juVar)) {
                            juVar = gj5.b;
                        }
                    } else {
                        juVar = gj5.b;
                    }
                }
            } else if (c05Var.b()) {
                map2 = gp0Var.b;
                juVar = tj.b;
                if (!map2.containsKey(juVar)) {
                    if (c05Var.c()) {
                        map = gp0Var.b;
                        juVar = p9.b;
                        if (!map.containsKey(juVar)) {
                            juVar = gj5.b;
                        }
                    } else {
                        juVar = gj5.b;
                    }
                }
            } else if (c05Var.c()) {
                map = gp0Var.b;
                juVar = p9.b;
                if (!map.containsKey(juVar)) {
                    juVar = gj5.b;
                }
            } else {
                juVar = gj5.b;
            }
            arrayList.add(gp0.b(gp0Var, null, (bool.booleanValue() || juVar == gj5.b) ? juVar : new y(juVar), null, false, 0, 65531));
        }
        return arrayList;
    }
}
