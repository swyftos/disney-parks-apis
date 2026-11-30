package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lz1 implements n3 {
    public final /* synthetic */ wd3 a;

    public lz1(wd3 wd3Var) {
        this.a = wd3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        Map map = (Map) obj;
        y56 y56Var = (y56) obj2;
        vc0.j(map, "state");
        vc0.j(y56Var, "<name for destructuring parameter 1>");
        sz0 sz0Var = (sz0) y56Var.a;
        nj1 nj1Var = (nj1) y56Var.b;
        if (!(sz0Var instanceof ca)) {
            if (sz0Var instanceof k50) {
                tb0 tb0Var = ((k50) sz0Var).a;
                if (!map.containsKey(tb0Var)) {
                    j52 j52Var = new j52();
                    ae2 ae2VarA = this.a.a.a(new dl5(tb0Var));
                    ae2VarA.getClass();
                    wy2 wy2Var = new wy2(ae2VarA);
                    gc0 gc0VarI = bd4.u(new ft(ye2.b), this.a.b, wy2Var instanceof q25 ? ((q25) wy2Var).a() : new w45(wy2Var)).v0(new jf1(tb0Var)).a0(y7.a).i(new np1(j52Var), oi4.e, oi4.c);
                    vc0.i(nj1Var, "compositeDisposable");
                    nj1Var.a(gc0VarI);
                    Map mapB = i45.b(new y56(tb0Var, new y56(new zg4(j52Var), gc0VarI)));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.putAll(mapB);
                    return linkedHashMap;
                }
            } else if (!(sz0Var instanceof gk) && !(sz0Var instanceof l0)) {
                if (sz0Var instanceof wu) {
                    tb0 tb0Var2 = ((wu) sz0Var).a;
                    y56 y56Var2 = (y56) map.get(tb0Var2);
                    if (y56Var2 != null) {
                        nj1Var.c((gc0) y56Var2.b);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                    linkedHashMap2.remove(tb0Var2);
                    int size = linkedHashMap2.size();
                    if (size == 0) {
                        return bi.a;
                    }
                    if (size != 1) {
                        return linkedHashMap2;
                    }
                    Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                    Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                    vc0.i(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
                    return mapSingletonMap;
                }
                if (!vc0.f(sz0Var, up0.a)) {
                    throw new vh3();
                }
            }
        }
        return map;
    }
}
