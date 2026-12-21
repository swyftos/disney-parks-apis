package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.k;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: OptionsBundle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class t implements k {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected static final Comparator<k.a<?>> f16883J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final t f16884K;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected final TreeMap<k.a<?>, Map<k.c, Object>> f16885I;

    static {
        Comparator<k.a<?>> comparator = new Comparator() { // from class: x.d0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((k.a) obj).c().compareTo(((k.a) obj2).c());
            }
        };
        f16883J = comparator;
        f16884K = new t(new TreeMap(comparator));
    }

    t(TreeMap<k.a<?>, Map<k.c, Object>> treeMap) {
        this.f16885I = treeMap;
    }

    public static t Z() {
        return f16884K;
    }

    public static t a0(k kVar) {
        if (t.class.equals(kVar.getClass())) {
            return (t) kVar;
        }
        TreeMap treeMap = new TreeMap(f16883J);
        for (k.a<?> aVar : kVar.e()) {
            Set<k.c> setF = kVar.f(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (k.c cVar : setF) {
                arrayMap.put(cVar, kVar.d(aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new t(treeMap);
    }

    @Override // androidx.camera.core.impl.k
    public <ValueT> ValueT a(k.a<ValueT> aVar) {
        Map<k.c, Object> map = this.f16885I.get(aVar);
        if (map != null) {
            return (ValueT) map.get((k.c) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.k
    public boolean b(k.a<?> aVar) {
        return this.f16885I.containsKey(aVar);
    }

    @Override // androidx.camera.core.impl.k
    public void c(String str, k.b bVar) {
        for (Map.Entry<k.a<?>, Map<k.c, Object>> entry : this.f16885I.tailMap(k.a.a(str, Void.class)).entrySet()) {
            if (!entry.getKey().c().startsWith(str) || !bVar.a(entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.core.impl.k
    public <ValueT> ValueT d(k.a<ValueT> aVar, k.c cVar) {
        Map<k.c, Object> map = this.f16885I.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(cVar)) {
            return (ValueT) map.get(cVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
    }

    @Override // androidx.camera.core.impl.k
    public Set<k.a<?>> e() {
        return Collections.unmodifiableSet(this.f16885I.keySet());
    }

    @Override // androidx.camera.core.impl.k
    public Set<k.c> f(k.a<?> aVar) {
        Map<k.c, Object> map = this.f16885I.get(aVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.k
    public <ValueT> ValueT g(k.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) a(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // androidx.camera.core.impl.k
    public k.c h(k.a<?> aVar) {
        Map<k.c, Object> map = this.f16885I.get(aVar);
        if (map != null) {
            return (k.c) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }
}
