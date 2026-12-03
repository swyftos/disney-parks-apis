package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1557k0 extends I {
    C1557k0(String str) {
        super(str, N.a.STRING);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((String) super.g(String.class));
    }

    C1557k0(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asString(), N.a.STRING, nativeRealmAny);
    }
}
