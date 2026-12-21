package p100h7;

import io.realm.EnumC3590u;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f34038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<? extends Z>> f34039b;

    public b(p pVar, Collection<Class<? extends Z>> collection, boolean z10) {
        this.f34038a = pVar;
        HashSet hashSet = new HashSet();
        if (pVar != null) {
            Set<Class<? extends Z>> setK = pVar.k();
            if (z10) {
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
        this.f34039b = Collections.unmodifiableSet(hashSet);
    }

    private void y(Class<? extends Z> cls) {
        if (this.f34039b.contains(cls)) {
            return;
        }
        throw new IllegalArgumentException(cls.getSimpleName() + " is not part of the schema for this Realm");
    }

    @Override // io.realm.internal.p
    public <E extends Z> E c(M m10, E e10, boolean z10, Map<Z, o> map, Set<EnumC3590u> set) {
        y(Util.c(e10.getClass()));
        return (E) this.f34038a.c(m10, e10, z10, map, set);
    }

    @Override // io.realm.internal.p
    public c d(Class<? extends Z> cls, OsSchemaInfo osSchemaInfo) {
        y(cls);
        return this.f34038a.d(cls, osSchemaInfo);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E e(E e10, int i10, Map<Z, o.a<Z>> map) {
        y(Util.c(e10.getClass()));
        return (E) this.f34038a.e(e10, i10, map);
    }

    @Override // io.realm.internal.p
    protected <T extends Z> Class<T> g(String str) {
        return this.f34038a.f(str);
    }

    @Override // io.realm.internal.p
    public Map<Class<? extends Z>, OsObjectSchemaInfo> h() {
        HashMap map = new HashMap();
        for (Map.Entry<Class<? extends Z>, OsObjectSchemaInfo> entry : this.f34038a.h().entrySet()) {
            if (this.f34039b.contains(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    @Override // io.realm.internal.p
    public Set<Class<? extends Z>> k() {
        return this.f34039b;
    }

    @Override // io.realm.internal.p
    protected String n(Class<? extends Z> cls) {
        y(cls);
        return this.f34038a.m(cls);
    }

    @Override // io.realm.internal.p
    protected boolean p(Class<? extends Z> cls) {
        return this.f34038a.o(cls);
    }

    @Override // io.realm.internal.p
    public long q(M m10, Z z10, Map<Z, Long> map) {
        y(Util.c(z10.getClass()));
        return this.f34038a.q(m10, z10, map);
    }

    @Override // io.realm.internal.p
    public void r(M m10, Collection<? extends Z> collection) {
        y(Util.c(collection.iterator().next().getClass()));
        this.f34038a.r(m10, collection);
    }

    @Override // io.realm.internal.p
    public long s(M m10, Z z10, Map<Z, Long> map) {
        y(Util.c(z10.getClass()));
        return this.f34038a.s(m10, z10, map);
    }

    @Override // io.realm.internal.p
    public void t(M m10, Collection<? extends Z> collection) {
        y(Util.c(collection.iterator().next().getClass()));
        this.f34038a.t(m10, collection);
    }

    @Override // io.realm.internal.p
    public <E extends Z> boolean u(Class<E> cls) {
        y(Util.c(cls));
        return this.f34038a.u(cls);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E v(Class<E> cls, Object obj, q qVar, c cVar, boolean z10, List<String> list) {
        y(cls);
        return (E) this.f34038a.v(cls, obj, qVar, cVar, z10, list);
    }

    @Override // io.realm.internal.p
    public boolean w() {
        p pVar = this.f34038a;
        if (pVar == null) {
            return true;
        }
        return pVar.w();
    }

    @Override // io.realm.internal.p
    public <E extends Z> void x(M m10, E e10, E e11, Map<Z, o> map, Set<EnumC3590u> set) {
        y(Util.c(e11.getClass()));
        this.f34038a.x(m10, e10, e11, map, set);
    }
}
