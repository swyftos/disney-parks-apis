package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class I extends Q {
    private final Object c;

    I(Object obj, N.a aVar) {
        super(aVar);
        this.c = obj;
    }

    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        I i = (I) obj;
        Object obj2 = this.c;
        if (obj2 == null) {
            return i.c == null;
        }
        return obj2.equals(i.c);
    }

    @Override // io.realm.Q
    <T> T g(Class<T> cls) {
        return cls.cast(this.c);
    }

    public final int hashCode() {
        Object obj = this.c;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return this.c.toString();
    }

    I(Object obj, N.a aVar, NativeRealmAny nativeRealmAny) {
        super(aVar, nativeRealmAny);
        this.c = obj;
    }
}
