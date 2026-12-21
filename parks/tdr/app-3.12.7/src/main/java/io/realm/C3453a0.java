package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3453a0<T> extends AbstractC3606x<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34673d;

    C3453a0(AbstractC3452a abstractC3452a, OsList osList, Class<T> cls, String str) {
        super(abstractC3452a, osList, cls);
        this.f34673d = str;
    }

    @Override // io.realm.AbstractC3606x
    public void c(Object obj) {
        Z zB = (Z) obj;
        boolean zA = C3488g.a(this.f37508a, zB, this.f34673d, "list");
        if (!C3488g.d(this.f37508a, zB)) {
            if (zA) {
                zB = C3488g.b(this.f37508a, zB);
            }
            this.f37509b.k(((io.realm.internal.o) zB).Kd().f().S());
        } else {
            if (obj instanceof DynamicRealmObject) {
                throw new IllegalArgumentException("Embedded objects are not supported by RealmLists of DynamicRealmObjects yet.");
            }
            C3488g.e((M) this.f37508a, zB, this.f37509b.n());
        }
    }

    @Override // io.realm.AbstractC3606x
    protected void e(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("RealmList does not accept null values.");
        }
        if (!(obj instanceof Z)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.String", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC3606x
    public boolean g() {
        return true;
    }

    @Override // io.realm.AbstractC3606x
    public T h(int i10) {
        return (T) this.f37508a.T(this.f37510c, this.f34673d, this.f37509b.s(i10));
    }

    @Override // io.realm.AbstractC3606x
    protected void k(int i10) {
        throw new RuntimeException("Should not reach here.");
    }

    @Override // io.realm.AbstractC3606x
    public void l(int i10, Object obj) {
        d(i10);
        Z zB = (Z) obj;
        boolean zA = C3488g.a(this.f37508a, zB, this.f34673d, "list");
        if (!C3488g.d(this.f37508a, zB)) {
            if (zA) {
                zB = C3488g.b(this.f37508a, zB);
            }
            this.f37509b.E(i10, ((io.realm.internal.o) zB).Kd().f().S());
        } else {
            if (obj instanceof DynamicRealmObject) {
                throw new IllegalArgumentException("Embedded objects are not supported by RealmLists of DynamicRealmObjects yet.");
            }
            C3488g.e((M) this.f37508a, zB, this.f37509b.o(i10));
        }
    }

    @Override // io.realm.AbstractC3606x
    protected void r(int i10) {
        throw new RuntimeException("Should not reach here.");
    }

    @Override // io.realm.AbstractC3606x
    protected void s(int i10, Object obj) {
        Z zB = (Z) obj;
        boolean zA = C3488g.a(this.f37508a, zB, this.f34673d, "list");
        if (!C3488g.d(this.f37508a, zB)) {
            if (zA) {
                zB = C3488g.b(this.f37508a, zB);
            }
            this.f37509b.V(i10, ((io.realm.internal.o) zB).Kd().f().S());
        } else {
            if (obj instanceof DynamicRealmObject) {
                throw new IllegalArgumentException("Embedded objects are not supported by RealmLists of DynamicRealmObjects yet.");
            }
            C3488g.e((M) this.f37508a, zB, this.f37509b.p(i10));
        }
    }
}
