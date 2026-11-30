package com.snap.camerakit.internal;

import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class h55 extends an implements hx {
    public h55(HashSet hashSet) {
        super(1, hashSet, HashSet.class, "contains", "contains(Ljava/lang/Object;)Z", 0);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "p0");
        return Boolean.valueOf(((HashSet) this.b).contains(str));
    }
}
