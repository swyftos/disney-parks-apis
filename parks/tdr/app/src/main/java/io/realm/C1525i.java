package io.realm;

import io.realm.internal.core.NativeRealmAny;
import java.util.Date;

/* JADX INFO: renamed from: io.realm.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1525i extends I {
    C1525i(Date date) {
        super(date, N.a.DATE);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Date) super.g(Date.class));
    }

    C1525i(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asDate(), N.a.DATE, nativeRealmAny);
    }
}
