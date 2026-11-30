package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a45 implements hx {
    public final m42 a;
    public final j b;
    public final ConcurrentHashMap c;

    public a45(m42 m42Var, j jVar) {
        vc0.j(m42Var, "lensContentTransformer");
        this.a = m42Var;
        this.b = jVar;
        this.c = new ConcurrentHashMap();
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "groupId");
        if (str.equals("UNKNOWN")) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.c;
        Object objPutIfAbsent = concurrentHashMap.get(str);
        if (objPutIfAbsent == null) {
            fu0.a.a("GroupSwitchingLensRepositoryProvider", "Creating LensRepository for group with id: [" + str + ']', new Object[0]);
            b56 b56VarA = this.b.a(str);
            m42 m42Var = this.a;
            vc0.j(m42Var, "transformer");
            e54 e54Var = new e54(b56VarA, m42Var);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(str, e54Var);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = e54Var;
            }
        }
        return (b56) objPutIfAbsent;
    }
}
