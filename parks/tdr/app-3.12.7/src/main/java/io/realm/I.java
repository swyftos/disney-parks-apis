package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class I extends Q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f34542c;

    I(Object obj, N.a aVar) {
        super(aVar);
        this.f34542c = obj;
    }

    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        I i10 = (I) obj;
        Object obj2 = this.f34542c;
        if (obj2 == null) {
            return i10.f34542c == null;
        }
        return obj2.equals(i10.f34542c);
    }

    @Override // io.realm.Q
    <T> T g(Class<T> cls) {
        return cls.cast(this.f34542c);
    }

    public final int hashCode() {
        Object obj = this.f34542c;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return this.f34542c.toString();
    }

    I(Object obj, N.a aVar, NativeRealmAny nativeRealmAny) {
        super(aVar, nativeRealmAny);
        this.f34542c = obj;
    }
}
