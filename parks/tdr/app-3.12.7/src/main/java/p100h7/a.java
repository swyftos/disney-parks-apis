package p100h7;

import io.realm.EnumC3590u;
import io.realm.M;
import io.realm.Z;
import io.realm.exceptions.RealmException;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CompositeMediator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends Z>, p> f34036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Class<? extends Z>> f34037b = new HashMap();

    public a(p... pVarArr) {
        HashMap map = new HashMap();
        if (pVarArr != null) {
            for (p pVar : pVarArr) {
                for (Class<? extends Z> cls : pVar.k()) {
                    String strM = pVar.m(cls);
                    Class<? extends Z> cls2 = this.f34037b.get(strM);
                    if (cls2 != null && !cls2.equals(cls)) {
                        throw new IllegalStateException(String.format("It is not allowed for two different model classes to share the same internal name in Realm. The classes %s and %s are being included from the modules '%s' and '%s' and they share the same internal name '%s'.", cls2, cls, map.get(cls2), pVar, strM));
                    }
                    map.put(cls, pVar);
                    this.f34037b.put(strM, cls);
                }
            }
        }
        this.f34036a = Collections.unmodifiableMap(map);
    }

    private p y(Class<? extends Z> cls) {
        p pVar = this.f34036a.get(Util.c(cls));
        if (pVar != null) {
            return pVar;
        }
        throw new RealmException(cls.getSimpleName() + " is not part of the schema for this Realm");
    }

    private p z(String str) {
        return y(this.f34037b.get(str));
    }

    @Override // io.realm.internal.p
    public <E extends Z> E c(M m10, E e10, boolean z10, Map<Z, o> map, Set<EnumC3590u> set) {
        return (E) y(Util.c(e10.getClass())).c(m10, e10, z10, map, set);
    }

    @Override // io.realm.internal.p
    public c d(Class<? extends Z> cls, OsSchemaInfo osSchemaInfo) {
        return y(cls).d(cls, osSchemaInfo);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E e(E e10, int i10, Map<Z, o.a<Z>> map) {
        return (E) y(Util.c(e10.getClass())).e(e10, i10, map);
    }

    @Override // io.realm.internal.p
    protected <T extends Z> Class<T> g(String str) {
        return z(str).f(str);
    }

    @Override // io.realm.internal.p
    public Map<Class<? extends Z>, OsObjectSchemaInfo> h() {
        HashMap map = new HashMap();
        Iterator<p> it = this.f34036a.values().iterator();
        while (it.hasNext()) {
            map.putAll(it.next().h());
        }
        return map;
    }

    @Override // io.realm.internal.p
    public Set<Class<? extends Z>> k() {
        return this.f34036a.keySet();
    }

    @Override // io.realm.internal.p
    protected String n(Class<? extends Z> cls) {
        return y(cls).m(cls);
    }

    @Override // io.realm.internal.p
    protected boolean p(Class<? extends Z> cls) {
        return y(cls).o(cls);
    }

    @Override // io.realm.internal.p
    public long q(M m10, Z z10, Map<Z, Long> map) {
        return y(Util.c(z10.getClass())).q(m10, z10, map);
    }

    @Override // io.realm.internal.p
    public void r(M m10, Collection<? extends Z> collection) {
        y(Util.c(Util.c(collection.iterator().next().getClass()))).r(m10, collection);
    }

    @Override // io.realm.internal.p
    public long s(M m10, Z z10, Map<Z, Long> map) {
        return y(Util.c(z10.getClass())).s(m10, z10, map);
    }

    @Override // io.realm.internal.p
    public void t(M m10, Collection<? extends Z> collection) {
        y(Util.c(Util.c(collection.iterator().next().getClass()))).t(m10, collection);
    }

    @Override // io.realm.internal.p
    public <E extends Z> boolean u(Class<E> cls) {
        return y(Util.c(cls)).u(cls);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E v(Class<E> cls, Object obj, q qVar, c cVar, boolean z10, List<String> list) {
        return (E) y(cls).v(cls, obj, qVar, cVar, z10, list);
    }

    @Override // io.realm.internal.p
    public boolean w() {
        Iterator<Map.Entry<Class<? extends Z>, p>> it = this.f34036a.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().w()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.realm.internal.p
    public <E extends Z> void x(M m10, E e10, E e11, Map<Z, o> map, Set<EnumC3590u> set) {
        y(Util.c(e11.getClass())).x(m10, e10, e11, map, set);
    }
}
