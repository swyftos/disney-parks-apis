package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w85 {
    public static final long a(Iterable iterable) {
        vc0.j(iterable, "<this>");
        o5 o5Var = new o5(Boolean.FALSE, 0L, 0L);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            y56 y56Var = (y56) it.next();
            boolean zBooleanValue = ((Boolean) o5Var.a).booleanValue();
            long jLongValue = ((Number) o5Var.b).longValue();
            long jLongValue2 = ((Number) o5Var.c).longValue();
            Boolean bool = (Boolean) y56Var.a;
            boolean zBooleanValue2 = bool.booleanValue();
            long jLongValue3 = ((Number) y56Var.b).longValue();
            o5Var = (!zBooleanValue || zBooleanValue2) ? new o5(bool, Long.valueOf(jLongValue3), Long.valueOf(jLongValue2)) : new o5(bool, Long.valueOf(jLongValue3), Long.valueOf((jLongValue3 - jLongValue) + jLongValue2));
        }
        return ((Number) o5Var.c).longValue();
    }
}
