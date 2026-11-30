package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e50 implements pq2 {
    public final /* synthetic */ t34 a;
    public final /* synthetic */ ek0.b.a b;

    public e50(t34 t34Var, ek0.b.a aVar) {
        this.a = t34Var;
        this.b = aVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ek0.b.a.a.a u10Var;
        e91 e91Var = (e91) obj;
        vc0.j(e91Var, "lensAdjustmentProperties");
        gp0 gp0Var = e91Var.a;
        boolean z = e91Var.d;
        Map map = e91Var.b;
        if (map.isEmpty()) {
            u10Var = ek0.b.a.a.a.a;
        } else {
            ConcurrentHashMap concurrentHashMap = this.a.f;
            ek0.b.a aVar = this.b;
            Object objPutIfAbsent = concurrentHashMap.get(aVar);
            if (objPutIfAbsent == null) {
                Set setEntrySet = map.entrySet();
                int iA = i45.a(t26.e(setEntrySet, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put((String) ((y56) ((Map.Entry) it.next()).getValue()).a, new in3());
                }
                objPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, linkedHashMap);
                if (objPutIfAbsent == null) {
                    objPutIfAbsent = linkedHashMap;
                }
            }
            u10Var = new u10(map, new qu((Map) objPutIfAbsent));
        }
        return this.a.c.h.v0(new w9(gp0Var, u10Var)).q(new ak(z, this.a, gp0Var));
    }
}
