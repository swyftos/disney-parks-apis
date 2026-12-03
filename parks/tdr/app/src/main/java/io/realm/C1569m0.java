package io.realm;

import io.realm.internal.core.NativeRealmAny;
import java.util.UUID;

/* JADX INFO: renamed from: io.realm.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1569m0 extends I {
    C1569m0(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asUUID(), N.a.UUID, nativeRealmAny);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((UUID) super.g(UUID.class));
    }
}
