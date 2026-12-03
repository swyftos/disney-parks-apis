package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1478a0<T> extends AbstractC1625x<T> {
    private final String d;

    C1478a0(AbstractC1477a abstractC1477a, OsList osList, Class<T> cls, String str) {
        super(abstractC1477a, osList, cls);
        this.d = str;
    }

    @Override // io.realm.AbstractC1625x
    public void c(Object obj) {
        Z zB = (Z) obj;
        boolean zA = C1513g.a(this.a, zB, this.d, "list");
        if (!C1513g.d(this.a, zB)) {
            if (zA) {
                zB = C1513g.b(this.a, zB);
            }
            this.b.k(((io.realm.internal.o) zB).wd().f().T());
        } else {
            if (obj instanceof DynamicRealmObject) {
                throw new IllegalArgumentException("Embedded objects are not supported by RealmLists of DynamicRealmObjects yet.");
            }
            C1513g.e((M) this.a, zB, this.b.n());
        }
    }

    @Override // io.realm.AbstractC1625x
    protected void e(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("RealmList does not accept null values.");
        }
        if (!(obj instanceof Z)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.String", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC1625x
    public boolean g() {
        return true;
    }

    @Override // io.realm.AbstractC1625x
    public T h(int i) {
        return (T) this.a.T(this.c, this.d, this.b.s(i));
    }

    @Override // io.realm.AbstractC1625x
    protected void k(int i) {
        throw new RuntimeException("Should not reach here.");
    }

    @Override // io.realm.AbstractC1625x
    public void l(int i, Object obj) {
        d(i);
        Z zB = (Z) obj;
        boolean zA = C1513g.a(this.a, zB, this.d, "list");
        if (!C1513g.d(this.a, zB)) {
            if (zA) {
                zB = C1513g.b(this.a, zB);
            }
            this.b.E(i, ((io.realm.internal.o) zB).wd().f().T());
        } else {
            if (obj instanceof DynamicRealmObject) {
                throw new IllegalArgumentException("Embedded objects are not supported by RealmLists of DynamicRealmObjects yet.");
            }
            C1513g.e((M) this.a, zB, this.b.o(i));
        }
    }

    @Override // io.realm.AbstractC1625x
    protected void r(int i) {
        throw new RuntimeException("Should not reach here.");
    }

    @Override // io.realm.AbstractC1625x
    protected void s(int i, Object obj) {
        Z zB = (Z) obj;
        boolean zA = C1513g.a(this.a, zB, this.d, "list");
        if (!C1513g.d(this.a, zB)) {
            if (zA) {
                zB = C1513g.b(this.a, zB);
            }
            this.b.V(i, ((io.realm.internal.o) zB).wd().f().T());
        } else {
            if (obj instanceof DynamicRealmObject) {
                throw new IllegalArgumentException("Embedded objects are not supported by RealmLists of DynamicRealmObjects yet.");
            }
            C1513g.e((M) this.a, zB, this.b.p(i));
        }
    }
}
