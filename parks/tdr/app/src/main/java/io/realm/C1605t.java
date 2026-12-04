package io.realm;

import io.realm.internal.Table;

/* JADX INFO: renamed from: io.realm.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImmutableRealmSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C1605t extends AbstractC1514g0 {
    C1605t(AbstractC1477a abstractC1477a, io.realm.internal.b bVar) {
        super(abstractC1477a, bVar);
    }

    @Override // io.realm.AbstractC1514g0
    public AbstractC1502e0 e(String str) {
        throw new UnsupportedOperationException("This 'RealmSchema' is immutable. Please use 'DynamicRealm.getSchema() to get a mutable instance.");
    }

    @Override // io.realm.AbstractC1514g0
    public AbstractC1502e0 g(String str) {
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        if (!this.f.Z().hasTable(strU)) {
            return null;
        }
        return new C1600s(this.f, this, this.f.Z().getTable(strU), i(str));
    }

    @Override // io.realm.AbstractC1514g0
    public void s(String str) {
        throw new UnsupportedOperationException("This 'RealmSchema' is immutable. Please use 'DynamicRealm.getSchema() to get a mutable instance.");
    }

    @Override // io.realm.AbstractC1514g0
    public AbstractC1502e0 u(String str, String str2) {
        throw new UnsupportedOperationException("This 'RealmSchema' is immutable. Please use 'DynamicRealm.getSchema() to get a mutable instance.");
    }
}
