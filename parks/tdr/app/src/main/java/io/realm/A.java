package io.realm;

import io.realm.internal.OsObjectStore;
import io.realm.internal.Table;
import java.util.Locale;

/* JADX INFO: compiled from: MutableRealmSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class A extends AbstractC1514g0 {
    A(AbstractC1477a abstractC1477a) {
        super(abstractC1477a, null);
    }

    @Override // io.realm.AbstractC1514g0
    public AbstractC1502e0 e(String str) {
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        int length = str.length();
        int i = Table.e;
        if (length > i) {
            throw new IllegalArgumentException(String.format(Locale.US, "Class name is too long. Limit is %1$d characters: %2$s", Integer.valueOf(i), Integer.valueOf(str.length())));
        }
        AbstractC1477a abstractC1477a = this.f;
        return new C1635z(abstractC1477a, this, abstractC1477a.Z().createTable(strU));
    }

    @Override // io.realm.AbstractC1514g0
    public AbstractC1502e0 g(String str) {
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        if (!this.f.Z().hasTable(strU)) {
            return null;
        }
        return new C1635z(this.f, this, this.f.Z().getTable(strU));
    }

    @Override // io.realm.AbstractC1514g0
    public void s(String str) {
        this.f.E();
        c(str, "Null or empty class names are not allowed");
        String strU = Table.u(str);
        if (OsObjectStore.b(this.f.Z(), str)) {
            t(strU);
            return;
        }
        throw new IllegalArgumentException("Cannot remove class because it is not in this Realm: " + str);
    }

    @Override // io.realm.AbstractC1514g0
    public AbstractC1502e0 u(String str, String str2) {
        this.f.E();
        c(str, "Class names cannot be empty or null");
        c(str2, "Class names cannot be empty or null");
        String strU = Table.u(str);
        String strU2 = Table.u(str2);
        b(str, "Cannot rename class because it doesn't exist in this Realm: " + str);
        if (this.f.Z().hasTable(strU2)) {
            throw new IllegalArgumentException(str + " cannot be renamed because the new class already exists: " + str2);
        }
        this.f.Z().renameTable(strU, strU2);
        Table table = this.f.Z().getTable(strU2);
        AbstractC1502e0 abstractC1502e0T = t(strU);
        if (abstractC1502e0T == null || !abstractC1502e0T.m().C() || !abstractC1502e0T.h().equals(str2)) {
            abstractC1502e0T = new C1635z(this.f, this, table);
        }
        q(strU2, abstractC1502e0T);
        return abstractC1502e0T;
    }
}
