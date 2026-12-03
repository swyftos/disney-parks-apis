package io.realm;

import io.realm.internal.core.NativeRealmAny;
import org.bson.types.Decimal128;

/* JADX INFO: renamed from: io.realm.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1556k extends I {
    C1556k(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asDecimal128(), N.a.DECIMAL128, nativeRealmAny);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Decimal128) super.g(Decimal128.class));
    }
}
