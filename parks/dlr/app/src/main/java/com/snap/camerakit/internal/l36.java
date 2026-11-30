package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l36 implements pq2 {
    public final /* synthetic */ ek0.b.a a;

    public l36(ek0.b.a aVar) {
        this.a = aVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Map map = (Map) obj;
        vc0.j(map, "mapping");
        e91 e91Var = (e91) map.get(this.a);
        return e91Var == null ? lt5.a : bd4.j0(e91Var);
    }
}
