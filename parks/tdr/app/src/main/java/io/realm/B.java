package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B extends Q {
    B() {
        super(N.a.NULL);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny();
    }

    public boolean equals(Object obj) {
        return obj != null && B.class.equals(obj.getClass());
    }

    @Override // io.realm.Q
    public <T> T g(Class<T> cls) {
        return null;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return "null";
    }

    B(NativeRealmAny nativeRealmAny) {
        super(N.a.NULL, nativeRealmAny);
    }
}
