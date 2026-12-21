package io.realm;

import io.realm.internal.TableQuery;
import io.realm.internal.objectstore.OsKeyPathMapping;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Map;

/* JADX INFO: compiled from: RealmAnyNativeFunctionsImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class P implements io.realm.internal.m {
    @Override // io.realm.internal.m
    public void a(long j10, Map.Entry<String, N> entry) {
        OsObjectBuilder.nativeAddRealmAnyDictionaryEntry(j10, entry.getKey(), entry.getValue().b());
    }

    @Override // io.realm.internal.m
    public void b(long j10, N n10) {
        OsObjectBuilder.nativeAddRealmAnyListItem(j10, n10.b());
    }

    public void c(TableQuery tableQuery, OsKeyPathMapping osKeyPathMapping, String str, N... nArr) {
        long[] jArr = new long[nArr.length];
        for (int i10 = 0; i10 < nArr.length; i10++) {
            try {
                jArr[i10] = nArr[i10].b();
            } catch (IllegalStateException e10) {
                throw new IllegalArgumentException("Unmanaged Realm objects are not valid query arguments", e10);
            }
        }
        tableQuery.y(osKeyPathMapping, str, jArr);
    }
}
