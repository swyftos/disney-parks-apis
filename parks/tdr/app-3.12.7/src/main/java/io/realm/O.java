package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.core.NativeRealmAny;
import java.util.Locale;

/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O extends AbstractC3606x<N> {
    O(AbstractC3452a abstractC3452a, OsList osList, Class<N> cls) {
        super(abstractC3452a, osList, cls);
    }

    @Override // io.realm.AbstractC3606x
    public void c(Object obj) {
        this.f37509b.j(C3488g.c(this.f37508a, (N) obj).b());
    }

    @Override // io.realm.AbstractC3606x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof N)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.util.RealmAny", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC3606x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC3606x
    public void l(int i10, Object obj) {
        d(i10);
        this.f37509b.D(i10, C3488g.c(this.f37508a, (N) obj).b());
    }

    @Override // io.realm.AbstractC3606x
    protected void s(int i10, Object obj) {
        this.f37509b.U(i10, C3488g.c(this.f37508a, (N) obj).b());
    }

    @Override // io.realm.AbstractC3606x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public N h(int i10) {
        NativeRealmAny nativeRealmAny = (NativeRealmAny) this.f37509b.t(i10);
        if (nativeRealmAny == null) {
            nativeRealmAny = new NativeRealmAny();
        }
        return new N(Q.b(this.f37508a, nativeRealmAny));
    }
}
