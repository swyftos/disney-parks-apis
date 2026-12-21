package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3532k0 extends I {
    C3532k0(String str) {
        super(str, N.a.STRING);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((String) super.g(String.class));
    }

    C3532k0(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asString(), N.a.STRING, nativeRealmAny);
    }
}
