package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xa3 implements yd1 {
    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        mq mqVar;
        mq mqVar2;
        o45 o45Var = new o45();
        o45Var.i = true;
        o45Var.j = true;
        ArrayList arrayList = new ArrayList(o45Var.f.size() + o45Var.e.size() + 3);
        arrayList.addAll(o45Var.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(o45Var.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        int i = o45Var.g;
        int i2 = o45Var.h;
        boolean z = y2.a;
        if (i != 2 && i2 != 2) {
            a23 a23Var = new a23(ds2.b, i, i2);
            mq mqVar3 = yy3.a;
            mq mqVar4 = new mq(Date.class, a23Var);
            if (z) {
                h66 h66Var = y2.c;
                h66Var.getClass();
                mqVar = new mq(h66Var.a, new a23(h66Var, i, i2));
                nw5 nw5Var = y2.b;
                nw5Var.getClass();
                mqVar2 = new mq(nw5Var.a, new a23(nw5Var, i, i2));
            } else {
                mqVar = null;
                mqVar2 = null;
            }
            arrayList.add(mqVar4);
            if (z) {
                arrayList.add(mqVar);
                arrayList.add(mqVar2);
            }
        }
        return new ou4(new rk4(o45Var.a, o45Var.c, o45Var.d, o45Var.i, o45Var.k, o45Var.j, o45Var.b, arrayList, o45Var.l, o45Var.m));
    }
}
