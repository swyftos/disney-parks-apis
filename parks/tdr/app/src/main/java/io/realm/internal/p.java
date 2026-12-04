package io.realm.internal;

import io.realm.EnumC1610u;
import io.realm.M;
import io.realm.Z;
import io.realm.exceptions.RealmException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: RealmProxyMediator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class p {
    protected static void a(Class<? extends Z> cls) {
        if (cls == null) {
            throw new NullPointerException("A class extending RealmObject must be provided");
        }
    }

    protected static void b(String str) {
        if (str == null || str.isEmpty()) {
            throw new NullPointerException("A class extending RealmObject must be provided");
        }
    }

    protected static RealmException i(Class<? extends Z> cls) {
        return new RealmException(String.format("'%s' is not part of the schema for this Realm.", cls.toString()));
    }

    protected static RealmException j(String str) {
        return new RealmException(String.format("'%s' is not part of the schema for this Realm.", str));
    }

    protected static IllegalStateException l(String str) {
        return new IllegalStateException("This class is not marked embedded: " + str);
    }

    public abstract <E extends Z> E c(M m, E e, boolean z, Map<Z, o> map, Set<EnumC1610u> set);

    public abstract c d(Class<? extends Z> cls, OsSchemaInfo osSchemaInfo);

    public abstract <E extends Z> E e(E e, int i, Map<Z, o.a<Z>> map);

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return k().equals(((p) obj).k());
        }
        return false;
    }

    public final <T extends Z> Class<T> f(String str) {
        return g(str);
    }

    protected abstract <T extends Z> Class<T> g(String str);

    public abstract Map<Class<? extends Z>, OsObjectSchemaInfo> h();

    public int hashCode() {
        return k().hashCode();
    }

    public abstract Set<Class<? extends Z>> k();

    public final String m(Class<? extends Z> cls) {
        return n(Util.c(cls));
    }

    protected abstract String n(Class<? extends Z> cls);

    public boolean o(Class<? extends Z> cls) {
        return p(cls);
    }

    protected abstract boolean p(Class<? extends Z> cls);

    public abstract long q(M m, Z z, Map<Z, Long> map);

    public abstract void r(M m, Collection<? extends Z> collection);

    public abstract long s(M m, Z z, Map<Z, Long> map);

    public abstract void t(M m, Collection<? extends Z> collection);

    public abstract <E extends Z> boolean u(Class<E> cls);

    public abstract <E extends Z> E v(Class<E> cls, Object obj, q qVar, c cVar, boolean z, List<String> list);

    public boolean w() {
        return false;
    }

    public abstract <E extends Z> void x(M m, E e, E e2, Map<Z, o> map, Set<EnumC1610u> set);
}
