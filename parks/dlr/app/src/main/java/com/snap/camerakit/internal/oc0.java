package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class oc0 {
    public static void a() {
        List list;
        bv bvVarA = bv.a();
        synchronized (bvVarA) {
            list = bvVarA.a;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
