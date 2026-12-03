package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.core.NativeRealmAny;
import java.util.Locale;

/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class O extends AbstractC1625x<N> {
    O(AbstractC1477a abstractC1477a, OsList osList, Class<N> cls) {
        super(abstractC1477a, osList, cls);
    }

    @Override // io.realm.AbstractC1625x
    public void c(Object obj) {
        this.b.j(C1513g.c(this.a, (N) obj).b());
    }

    @Override // io.realm.AbstractC1625x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof N)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.util.RealmAny", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC1625x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC1625x
    public void l(int i, Object obj) {
        d(i);
        this.b.D(i, C1513g.c(this.a, (N) obj).b());
    }

    @Override // io.realm.AbstractC1625x
    protected void s(int i, Object obj) {
        this.b.U(i, C1513g.c(this.a, (N) obj).b());
    }

    @Override // io.realm.AbstractC1625x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public N h(int i) {
        NativeRealmAny nativeRealmAny = (NativeRealmAny) this.b.t(i);
        if (nativeRealmAny == null) {
            nativeRealmAny = new NativeRealmAny();
        }
        return new N(Q.b(this.a, nativeRealmAny));
    }
}
