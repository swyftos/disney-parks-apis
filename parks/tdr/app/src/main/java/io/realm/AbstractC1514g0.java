package io.realm;

import io.realm.internal.Table;
import io.realm.internal.Util;
import io.realm.internal.objectstore.OsKeyPathMapping;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.realm.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1514g0 {
    private final Map<String, Table> a = new HashMap();
    private final Map<Class<? extends Z>, Table> b = new HashMap();
    private final Map<Class<? extends Z>, AbstractC1502e0> c = new HashMap();
    private final Map<String, AbstractC1502e0> d = new HashMap();
    private OsKeyPathMapping e = null;
    final AbstractC1477a f;
    private final io.realm.internal.b g;

    AbstractC1514g0(AbstractC1477a abstractC1477a, io.realm.internal.b bVar) {
        this.f = abstractC1477a;
        this.g = bVar;
    }

    private void a() {
        if (!o()) {
            throw new IllegalStateException("Attempt to use column key before set.");
        }
    }

    private boolean p(Class<? extends Z> cls, Class<? extends Z> cls2) {
        return cls.equals(cls2);
    }

    void b(String str, String str2) {
        if (!this.f.Z().hasTable(Table.u(str))) {
            throw new IllegalArgumentException(str2);
        }
    }

    void c(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException(str2);
        }
    }

    public boolean d(String str) {
        return this.f.Z().hasTable(Table.u(str));
    }

    public abstract AbstractC1502e0 e(String str);

    public void f() {
        this.e = new OsKeyPathMapping(this.f.e.getNativePtr());
    }

    public abstract AbstractC1502e0 g(String str);

    final io.realm.internal.c h(Class<? extends Z> cls) {
        a();
        return this.g.a(cls);
    }

    protected final io.realm.internal.c i(String str) {
        a();
        return this.g.b(str);
    }

    final OsKeyPathMapping j() {
        return this.e;
    }

    AbstractC1502e0 k(Class<? extends Z> cls) {
        AbstractC1502e0 abstractC1502e0 = this.c.get(cls);
        if (abstractC1502e0 != null) {
            return abstractC1502e0;
        }
        Class<? extends Z> clsC = Util.c(cls);
        if (p(clsC, cls)) {
            abstractC1502e0 = this.c.get(clsC);
        }
        if (abstractC1502e0 == null) {
            C1600s c1600s = new C1600s(this.f, this, m(cls), h(clsC));
            this.c.put(clsC, c1600s);
            abstractC1502e0 = c1600s;
        }
        if (p(clsC, cls)) {
            this.c.put(cls, abstractC1502e0);
        }
        return abstractC1502e0;
    }

    AbstractC1502e0 l(String str) {
        String strU = Table.u(str);
        AbstractC1502e0 abstractC1502e0 = this.d.get(strU);
        if (abstractC1502e0 != null && abstractC1502e0.m().C() && abstractC1502e0.h().equals(str)) {
            return abstractC1502e0;
        }
        if (this.f.Z().hasTable(strU)) {
            AbstractC1477a abstractC1477a = this.f;
            C1600s c1600s = new C1600s(abstractC1477a, this, abstractC1477a.Z().getTable(strU));
            this.d.put(strU, c1600s);
            return c1600s;
        }
        throw new IllegalArgumentException("The class " + str + " doesn't exist in this Realm.");
    }

    Table m(Class<? extends Z> cls) {
        Table table = this.b.get(cls);
        if (table != null) {
            return table;
        }
        Class<? extends Z> clsC = Util.c(cls);
        if (p(clsC, cls)) {
            table = this.b.get(clsC);
        }
        if (table == null) {
            table = this.f.Z().getTable(Table.u(this.f.U().n().m(clsC)));
            this.b.put(clsC, table);
        }
        if (p(clsC, cls)) {
            this.b.put(cls, table);
        }
        return table;
    }

    Table n(String str) {
        String strU = Table.u(str);
        Table table = this.a.get(strU);
        if (table != null) {
            return table;
        }
        Table table2 = this.f.Z().getTable(strU);
        this.a.put(strU, table2);
        return table2;
    }

    final boolean o() {
        return this.g != null;
    }

    final void q(String str, AbstractC1502e0 abstractC1502e0) {
        this.d.put(str, abstractC1502e0);
    }

    void r() {
        io.realm.internal.b bVar = this.g;
        if (bVar != null) {
            bVar.c();
        }
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
    }

    public abstract void s(String str);

    final AbstractC1502e0 t(String str) {
        return this.d.remove(str);
    }

    public abstract AbstractC1502e0 u(String str, String str2);
}
