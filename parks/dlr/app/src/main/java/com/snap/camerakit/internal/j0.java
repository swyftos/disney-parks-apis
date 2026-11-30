package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j0 {
    public static final j0 b = new j0(new hs1(), k22.a);
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public j0(ic2... ic2VarArr) {
        for (ic2 ic2Var : ic2VarArr) {
            this.a.put(ic2Var.a(), ic2Var);
        }
    }
}
