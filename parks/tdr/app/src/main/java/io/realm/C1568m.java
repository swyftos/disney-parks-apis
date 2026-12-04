package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1568m extends I {
    C1568m(NativeRealmAny nativeRealmAny) {
        super(Double.valueOf(nativeRealmAny.asDouble()), N.a.DOUBLE, nativeRealmAny);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Double) super.g(Double.class));
    }
}
