package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class iy4 {
    public static m53 a(m53 m53Var, List list) {
        gt0.a(m53Var, "channel");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m53Var = new jo4(m53Var, (cc4) it.next());
        }
        return m53Var;
    }
}
