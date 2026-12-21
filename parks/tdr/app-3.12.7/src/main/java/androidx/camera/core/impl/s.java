package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: MutableOptionsBundle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s extends t implements r {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final k.c f16882L = k.c.OPTIONAL;

    private s(TreeMap<k.a<?>, Map<k.c, Object>> treeMap) {
        super(treeMap);
    }

    public static s b0() {
        return new s(new TreeMap(t.f16883J));
    }

    public static s c0(k kVar) {
        TreeMap treeMap = new TreeMap(t.f16883J);
        for (k.a<?> aVar : kVar.e()) {
            Set<k.c> setF = kVar.f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (k.c cVar : setF) {
                arrayMap.put(cVar, kVar.d(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new s(treeMap);
    }

    public <ValueT> ValueT d0(k.a<ValueT> aVar) {
        return (ValueT) this.f16885I.remove(aVar);
    }

    @Override // androidx.camera.core.impl.r
    public <ValueT> void p(k.a<ValueT> aVar, k.c cVar, ValueT valuet) {
        Map<k.c, Object> map = this.f16885I.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f16885I.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        k.c cVar2 = (k.c) Collections.min(map.keySet());
        if (Objects.equals(map.get(cVar2), valuet) || !k.C(cVar2, cVar)) {
            map.put(cVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.c() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
    }

    @Override // androidx.camera.core.impl.r
    public <ValueT> void r(k.a<ValueT> aVar, ValueT valuet) {
        p(aVar, f16882L, valuet);
    }
}
