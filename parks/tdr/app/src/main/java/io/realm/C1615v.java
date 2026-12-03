package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1615v extends I {
    C1615v(Integer num) {
        super(num, N.a.INTEGER);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Number) super.g(Number.class));
    }

    @Override // io.realm.I
    public boolean equals(Object obj) {
        return obj != null && C1615v.class.equals(obj.getClass()) && ((Number) g(Number.class)).longValue() == ((Number) ((Q) obj).g(Number.class)).longValue();
    }

    C1615v(Long l) {
        super(l, N.a.INTEGER);
    }

    C1615v(NativeRealmAny nativeRealmAny) {
        super(Long.valueOf(nativeRealmAny.asLong()), N.a.INTEGER, nativeRealmAny);
    }
}
