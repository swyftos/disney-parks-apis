package io.realm;

import io.realm.internal.Table;
import io.realm.internal.core.NativeRealmAny;

/* JADX INFO: renamed from: io.realm.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1580o extends C1484b0 {
    C1580o(AbstractC1477a abstractC1477a, NativeRealmAny nativeRealmAny) {
        super(i(abstractC1477a, nativeRealmAny));
    }

    private static <T extends Z> T i(AbstractC1477a abstractC1477a, NativeRealmAny nativeRealmAny) {
        return (T) abstractC1477a.R(DynamicRealmObject.class, Table.l(nativeRealmAny.getRealmModelTableName(abstractC1477a.Z())), nativeRealmAny.getRealmModelRowKey());
    }

    @Override // io.realm.C1484b0, io.realm.Q
    Class<?> f() {
        return DynamicRealmObject.class;
    }
}
