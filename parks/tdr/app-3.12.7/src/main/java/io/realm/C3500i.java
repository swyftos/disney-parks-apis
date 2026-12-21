package io.realm;

import io.realm.internal.core.NativeRealmAny;
import java.util.Date;

/* JADX INFO: renamed from: io.realm.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3500i extends I {
    C3500i(Date date) {
        super(date, N.a.DATE);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((Date) super.g(Date.class));
    }

    C3500i(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asDate(), N.a.DATE, nativeRealmAny);
    }
}
