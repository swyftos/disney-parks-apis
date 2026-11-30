package com.snap.camerakit.internal;

import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tq3 extends u {
    public final transient fg3 f;

    public tq3(TreeMap treeMap, fg3 fg3Var) {
        super(treeMap);
        this.f = fg3Var;
    }

    @Override // com.snap.camerakit.internal.u
    public final List a() {
        return (List) this.f.get();
    }
}
