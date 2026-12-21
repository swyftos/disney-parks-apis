package io.realm;

import io.realm.internal.Table;

/* JADX INFO: renamed from: io.realm.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableRealmSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C3584t extends AbstractC3489g0 {
    C3584t(AbstractC3452a abstractC3452a, io.realm.internal.b bVar) {
        super(abstractC3452a, bVar);
    }

    @Override // io.realm.AbstractC3489g0
    public AbstractC3477e0 e(String str) {
        throw new UnsupportedOperationException("This 'RealmSchema' is immutable. Please use 'DynamicRealm.getSchema() to get a mutable instance.");
    }

    @Override // io.realm.AbstractC3489g0
    public AbstractC3477e0 g(String str) {
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        if (!this.f34697f.X().hasTable(strU)) {
            return null;
        }
        return new C3578s(this.f34697f, this, this.f34697f.X().getTable(strU), i(str));
    }

    @Override // io.realm.AbstractC3489g0
    public void s(String str) {
        throw new UnsupportedOperationException("This 'RealmSchema' is immutable. Please use 'DynamicRealm.getSchema() to get a mutable instance.");
    }

    @Override // io.realm.AbstractC3489g0
    public AbstractC3477e0 u(String str, String str2) {
        throw new UnsupportedOperationException("This 'RealmSchema' is immutable. Please use 'DynamicRealm.getSchema() to get a mutable instance.");
    }
}
