package p033l7;

import io.realm.EnumC1610u;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends p {
    private final Map<Class<? extends Z>, p> a;
    private final Map<String, Class<? extends Z>> b = new HashMap();

    public a(p... pVarArr) {
        HashMap map = new HashMap();
        if (pVarArr != null) {
            for (p pVar : pVarArr) {
                for (Class<? extends Z> cls : pVar.k()) {
                    String strM = pVar.m(cls);
                    Class<? extends Z> cls2 = this.b.get(strM);
                    if (cls2 != null && !cls2.equals(cls)) {
                        throw new IllegalStateException(String.format("It is not allowed for two different model classes to share the same internal name in Realm. The classes %s and %s are being included from the modules '%s' and '%s' and they share the same internal name '%s'.", cls2, cls, map.get(cls2), pVar, strM));
                    }
                    map.put(cls, pVar);
                    this.b.put(strM, cls);
                }
            }
        }
        this.a = Collections.unmodifiableMap(map);
    }

    private p y(Class<? extends Z> cls) {
        p pVar = this.a.get(Util.c(cls));
        if (pVar != null) {
            return pVar;
        }
        throw new RealmException(cls.getSimpleName() + " is not part of the schema for this Realm");
    }

    private p z(String str) {
        return y(this.b.get(str));
    }

    @Override // io.realm.internal.p
    public <E extends Z> E c(M m, E e, boolean z, Map<Z, o> map, Set<EnumC1610u> set) {
        return (E) y(Util.c(e.getClass())).c(m, e, z, map, set);
    }

    @Override // io.realm.internal.p
    public c d(Class<? extends Z> cls, OsSchemaInfo osSchemaInfo) {
        return y(cls).d(cls, osSchemaInfo);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E e(E e, int i, Map<Z, o.a<Z>> map) {
        return (E) y(Util.c(e.getClass())).e(e, i, map);
    }

    @Override // io.realm.internal.p
    protected <T extends Z> Class<T> g(String str) {
        return z(str).f(str);
    }

    @Override // io.realm.internal.p
    public Map<Class<? extends Z>, OsObjectSchemaInfo> h() {
        HashMap map = new HashMap();
        Iterator<p> it = this.a.values().iterator();
        while (it.hasNext()) {
            map.putAll(it.next().h());
        }
        return map;
    }

    @Override // io.realm.internal.p
    public Set<Class<? extends Z>> k() {
        return this.a.keySet();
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
    public long q(M m, Z z, Map<Z, Long> map) {
        return y(Util.c(z.getClass())).q(m, z, map);
    }

    @Override // io.realm.internal.p
    public void r(M m, Collection<? extends Z> collection) {
        y(Util.c(Util.c(collection.iterator().next().getClass()))).r(m, collection);
    }

    @Override // io.realm.internal.p
    public long s(M m, Z z, Map<Z, Long> map) {
        return y(Util.c(z.getClass())).s(m, z, map);
    }

    @Override // io.realm.internal.p
    public void t(M m, Collection<? extends Z> collection) {
        y(Util.c(Util.c(collection.iterator().next().getClass()))).t(m, collection);
    }

    @Override // io.realm.internal.p
    public <E extends Z> boolean u(Class<E> cls) {
        return y(Util.c(cls)).u(cls);
    }

    @Override // io.realm.internal.p
    public <E extends Z> E v(Class<E> cls, Object obj, q qVar, c cVar, boolean z, List<String> list) {
        return (E) y(cls).v(cls, obj, qVar, cVar, z, list);
    }

    @Override // io.realm.internal.p
    public boolean w() {
        Iterator<Map.Entry<Class<? extends Z>, p>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().w()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.realm.internal.p
    public <E extends Z> void x(M m, E e, E e2, Map<Z, o> map, Set<EnumC1610u> set) {
        y(Util.c(e2.getClass())).x(m, e, e2, map, set);
    }
}
