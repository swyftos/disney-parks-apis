package p033l7;

import io.realm.EnumC1610u;
import io.realm.M;
import io.realm.Z;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Util;
import io.realm.internal.c;
import io.realm.internal.o;
import io.realm.internal.p;
import io.realm.internal.q;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FilterableMediator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b extends p {
    private final p a;
    private final Set<Class<? extends Z>> b;

    public b(p pVar, Collection<Class<? extends Z>> collection, boolean z) {
        this.a = pVar;
        HashSet hashSet = new HashSet();
        if (pVar != null) {
            Set<Class<? extends Z>> setK = pVar.k();
            if (z) {
                for (Class<? extends Z> cls : setK) {
                    if (!collection.contains(cls)) {
                        hashSet.add(cls);
                    }
                }
            } else {
                for (Class<? extends Z> cls2 : collection) {
                    if (setK.contains(cls2)) {
                        hashSet.add(cls2);
                    }
                }
            }
        }
        this.b = Collections.unmodifiableSet(hashSet);
    }

    private void y(Class<? extends Z> cls) {
        if (this.b.contains(cls)) {
            return;
        }
        throw new IllegalArgumentException(cls.getSimpleName() + " is not part of the schema for this Realm");
    }

    @Override // io.realm.internal.p
    public <E extends Z> E c(M m, E e, boolean z, Map<Z, o> map, Set<EnumC1610u> set) {
        y(Util.c(e.getClass()));
        return (E) this.a.c(m, e, z, map, set);
    }

    @Override // io.realm.internal.p
    public c d(Class<? extends Z> cls, OsSchemaInfo osSchemaInfo) {
        y(cls);
        return this.a.d(cls, osSchemaInfo);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E e(E e, int i, Map<Z, o.a<Z>> map) {
        y(Util.c(e.getClass()));
        return (E) this.a.e(e, i, map);
    }

    @Override // io.realm.internal.p
    protected <T extends Z> Class<T> g(String str) {
        return this.a.f(str);
    }

    @Override // io.realm.internal.p
    public Map<Class<? extends Z>, OsObjectSchemaInfo> h() {
        HashMap map = new HashMap();
        for (Map.Entry<Class<? extends Z>, OsObjectSchemaInfo> entry : this.a.h().entrySet()) {
            if (this.b.contains(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    @Override // io.realm.internal.p
    public Set<Class<? extends Z>> k() {
        return this.b;
    }

    @Override // io.realm.internal.p
    protected String n(Class<? extends Z> cls) {
        y(cls);
        return this.a.m(cls);
    }

    @Override // io.realm.internal.p
    protected boolean p(Class<? extends Z> cls) {
        return this.a.o(cls);
    }

    @Override // io.realm.internal.p
    public long q(M m, Z z, Map<Z, Long> map) {
        y(Util.c(z.getClass()));
        return this.a.q(m, z, map);
    }

    @Override // io.realm.internal.p
    public void r(M m, Collection<? extends Z> collection) {
        y(Util.c(collection.iterator().next().getClass()));
        this.a.r(m, collection);
    }

    @Override // io.realm.internal.p
    public long s(M m, Z z, Map<Z, Long> map) {
        y(Util.c(z.getClass()));
        return this.a.s(m, z, map);
    }

    @Override // io.realm.internal.p
    public void t(M m, Collection<? extends Z> collection) {
        y(Util.c(collection.iterator().next().getClass()));
        this.a.t(m, collection);
    }

    @Override // io.realm.internal.p
    public <E extends Z> boolean u(Class<E> cls) {
        y(Util.c(cls));
        return this.a.u(cls);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E v(Class<E> cls, Object obj, q qVar, c cVar, boolean z, List<String> list) {
        y(cls);
        return (E) this.a.v(cls, obj, qVar, cVar, z, list);
    }

    @Override // io.realm.internal.p
    public boolean w() {
        p pVar = this.a;
        if (pVar == null) {
            return true;
        }
        return pVar.w();
    }

    @Override // io.realm.internal.p
    public <E extends Z> void x(M m, E e, E e2, Map<Z, o> map, Set<EnumC1610u> set) {
        y(Util.c(e2.getClass()));
        this.a.x(m, e, e2, map, set);
    }
}
