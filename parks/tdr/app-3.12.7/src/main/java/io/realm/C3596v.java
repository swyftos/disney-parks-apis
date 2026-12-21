package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3596v extends I {
    C3596v(Integer num) {
        super(num, N.a.INTEGER);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Number) super.g(Number.class));
    }

    @Override // io.realm.I
    public boolean equals(Object obj) {
        return obj != null && C3596v.class.equals(obj.getClass()) && ((Number) g(Number.class)).longValue() == ((Number) ((Q) obj).g(Number.class)).longValue();
    }

    C3596v(Long l10) {
        super(l10, N.a.INTEGER);
    }

    C3596v(NativeRealmAny nativeRealmAny) {
        super(Long.valueOf(nativeRealmAny.asLong()), N.a.INTEGER, nativeRealmAny);
    }
}
