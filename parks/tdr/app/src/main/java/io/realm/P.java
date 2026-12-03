package io.realm;

import io.realm.internal.TableQuery;
import io.realm.internal.objectstore.OsKeyPathMapping;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Map;

/* JADX INFO: compiled from: RealmAnyNativeFunctionsImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class P implements io.realm.internal.m {
    @Override // io.realm.internal.m
    public void a(long j, Map.Entry<String, N> entry) {
        OsObjectBuilder.nativeAddRealmAnyDictionaryEntry(j, entry.getKey(), entry.getValue().b());
    }

    @Override // io.realm.internal.m
    public void b(long j, N n) {
        OsObjectBuilder.nativeAddRealmAnyListItem(j, n.b());
    }

    public void c(TableQuery tableQuery, OsKeyPathMapping osKeyPathMapping, String str, N... nArr) {
        long[] jArr = new long[nArr.length];
        for (int i = 0; i < nArr.length; i++) {
            try {
                jArr[i] = nArr[i].b();
            } catch (IllegalStateException e) {
                throw new IllegalArgumentException("Unmanaged Realm objects are not valid query arguments", e);
            }
        }
        tableQuery.y(osKeyPathMapping, str, jArr);
    }
}
