package io.realm;

import io.realm.internal.OsObjectStore;
import io.realm.internal.Table;
import java.util.Locale;

/* JADX INFO: compiled from: MutableRealmSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class A extends AbstractC3489g0 {
    A(AbstractC3452a abstractC3452a) {
        super(abstractC3452a, null);
    }

    @Override // io.realm.AbstractC3489g0
    public AbstractC3477e0 e(String str) {
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        int length = str.length();
        int i10 = Table.f34800e;
        if (length > i10) {
            throw new IllegalArgumentException(String.format(Locale.US, "Class name is too long. Limit is %1$d characters: %2$s", Integer.valueOf(i10), Integer.valueOf(str.length())));
        }
        AbstractC3452a abstractC3452a = this.f34697f;
        return new C3616z(abstractC3452a, this, abstractC3452a.X().createTable(strU));
    }

    @Override // io.realm.AbstractC3489g0
    public AbstractC3477e0 g(String str) {
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        if (!this.f34697f.X().hasTable(strU)) {
            return null;
        }
        return new C3616z(this.f34697f, this, this.f34697f.X().getTable(strU));
    }

    @Override // io.realm.AbstractC3489g0
    public void s(String str) {
        this.f34697f.D();
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        if (OsObjectStore.b(this.f34697f.X(), str)) {
            t(strU);
            return;
        }
        throw new IllegalArgumentException("Cannot remove class because it is not in this Realm: " + str);
    }

    @Override // io.realm.AbstractC3489g0
    public AbstractC3477e0 u(String str, String str2) {
        this.f34697f.D();
        c(str, "Class names cannot be empty or null");
        c(str2, "Class names cannot be empty or null");
        String strU = Table.u(str);
        String strU2 = Table.u(str2);
        b(str, "Cannot rename class because it doesn't exist in this Realm: " + str);
        if (this.f34697f.X().hasTable(strU2)) {
            throw new IllegalArgumentException(str + " cannot be renamed because the new class already exists: " + str2);
        }
        this.f34697f.X().renameTable(strU, strU2);
        Table table = this.f34697f.X().getTable(strU2);
        AbstractC3477e0 abstractC3477e0T = t(strU);
        if (abstractC3477e0T == null || !abstractC3477e0T.m().C() || !abstractC3477e0T.h().equals(str2)) {
            abstractC3477e0T = new C3616z(this.f34697f, this, table);
        }
        q(strU2, abstractC3477e0T);
        return abstractC3477e0T;
    }
}
