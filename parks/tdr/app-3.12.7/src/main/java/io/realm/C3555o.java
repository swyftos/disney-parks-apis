package io.realm;

import io.realm.internal.Table;
import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3555o extends C3459b0 {
    C3555o(AbstractC3452a abstractC3452a, NativeRealmAny nativeRealmAny) {
        super(i(abstractC3452a, nativeRealmAny));
    }

    private static <T extends Z> T i(AbstractC3452a abstractC3452a, NativeRealmAny nativeRealmAny) {
        return (T) abstractC3452a.S(DynamicRealmObject.class, Table.l(nativeRealmAny.getRealmModelTableName(abstractC3452a.X())), nativeRealmAny.getRealmModelRowKey());
    }

    @Override // io.realm.C3459b0, io.realm.Q
    Class<?> f() {
        return DynamicRealmObject.class;
    }
}
