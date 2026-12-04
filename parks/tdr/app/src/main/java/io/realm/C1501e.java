package io.realm;

import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1501e extends I {
    C1501e(Boolean bool) {
        super(bool, N.a.BOOLEAN);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Boolean) super.g(Boolean.class));
    }

    C1501e(NativeRealmAny nativeRealmAny) {
        super(Boolean.valueOf(nativeRealmAny.asBoolean()), N.a.BOOLEAN, nativeRealmAny);
    }
}
