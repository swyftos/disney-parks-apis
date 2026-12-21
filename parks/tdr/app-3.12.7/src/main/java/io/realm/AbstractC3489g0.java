package io.realm;

import io.realm.internal.Table;
import io.realm.internal.Util;
import io.realm.internal.objectstore.OsKeyPathMapping;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.realm.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC3489g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Table> f34692a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<? extends Z>, Table> f34693b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<? extends Z>, AbstractC3477e0> f34694c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, AbstractC3477e0> f34695d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OsKeyPathMapping f34696e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AbstractC3452a f34697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.realm.internal.b f34698g;

    AbstractC3489g0(AbstractC3452a abstractC3452a, io.realm.internal.b bVar) {
        this.f34697f = abstractC3452a;
        this.f34698g = bVar;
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
        if (!this.f34697f.X().hasTable(Table.u(str))) {
            throw new IllegalArgumentException(str2);
        }
    }

    void c(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException(str2);
        }
    }

    public boolean d(String str) {
        return this.f34697f.X().hasTable(Table.u(str));
    }

    public abstract AbstractC3477e0 e(String str);

    public void f() {
        this.f34696e = new OsKeyPathMapping(this.f34697f.f34661e.getNativePtr());
    }

    public abstract AbstractC3477e0 g(String str);

    final io.realm.internal.c h(Class<? extends Z> cls) {
        a();
        return this.f34698g.a(cls);
    }

    protected final io.realm.internal.c i(String str) {
        a();
        return this.f34698g.b(str);
    }

    final OsKeyPathMapping j() {
        return this.f34696e;
    }

    AbstractC3477e0 k(Class<? extends Z> cls) {
        AbstractC3477e0 abstractC3477e0 = this.f34694c.get(cls);
        if (abstractC3477e0 != null) {
            return abstractC3477e0;
        }
        Class<? extends Z> clsC = Util.c(cls);
        if (p(clsC, cls)) {
            abstractC3477e0 = this.f34694c.get(clsC);
        }
        if (abstractC3477e0 == null) {
            C3578s c3578s = new C3578s(this.f34697f, this, m(cls), h(clsC));
            this.f34694c.put(clsC, c3578s);
            abstractC3477e0 = c3578s;
        }
        if (p(clsC, cls)) {
            this.f34694c.put(cls, abstractC3477e0);
        }
        return abstractC3477e0;
    }

    AbstractC3477e0 l(String str) {
        String strU = Table.u(str);
        AbstractC3477e0 abstractC3477e0 = this.f34695d.get(strU);
        if (abstractC3477e0 != null && abstractC3477e0.m().C() && abstractC3477e0.h().equals(str)) {
            return abstractC3477e0;
        }
        if (this.f34697f.X().hasTable(strU)) {
            AbstractC3452a abstractC3452a = this.f34697f;
            C3578s c3578s = new C3578s(abstractC3452a, this, abstractC3452a.X().getTable(strU));
            this.f34695d.put(strU, c3578s);
            return c3578s;
        }
        throw new IllegalArgumentException("The class " + str + " doesn't exist in this Realm.");
    }

    Table m(Class<? extends Z> cls) {
        Table table = this.f34693b.get(cls);
        if (table != null) {
            return table;
        }
        Class<? extends Z> clsC = Util.c(cls);
        if (p(clsC, cls)) {
            table = this.f34693b.get(clsC);
        }
        if (table == null) {
            table = this.f34697f.X().getTable(Table.u(this.f34697f.U().n().m(clsC)));
            this.f34693b.put(clsC, table);
        }
        if (p(clsC, cls)) {
            this.f34693b.put(cls, table);
        }
        return table;
    }

    Table n(String str) {
        String strU = Table.u(str);
        Table table = this.f34692a.get(strU);
        if (table != null) {
            return table;
        }
        Table table2 = this.f34697f.X().getTable(strU);
        this.f34692a.put(strU, table2);
        return table2;
    }

    final boolean o() {
        return this.f34698g != null;
    }

    final void q(String str, AbstractC3477e0 abstractC3477e0) {
        this.f34695d.put(str, abstractC3477e0);
    }

    void r() {
        io.realm.internal.b bVar = this.f34698g;
        if (bVar != null) {
            bVar.c();
        }
        this.f34692a.clear();
        this.f34693b.clear();
        this.f34694c.clear();
        this.f34695d.clear();
    }

    public abstract void s(String str);

    final AbstractC3477e0 t(String str) {
        return this.f34695d.remove(str);
    }

    public abstract AbstractC3477e0 u(String str, String str2);
}
