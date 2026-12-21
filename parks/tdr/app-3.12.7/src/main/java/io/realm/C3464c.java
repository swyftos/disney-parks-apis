package io.realm;

import io.realm.internal.core.NativeRealmAny;
import java.util.Arrays;

/* JADX INFO: renamed from: io.realm.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3464c extends I {
    C3464c(NativeRealmAny nativeRealmAny) {
        super(nativeRealmAny.asBinary(), N.a.BINARY, nativeRealmAny);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        return new NativeRealmAny((byte[]) super.g(byte[].class));
    }

    @Override // io.realm.I
    public boolean equals(Object obj) {
        if (obj == null || !C3464c.class.equals(obj.getClass())) {
            return false;
        }
        return Arrays.equals((byte[]) g(byte[].class), (byte[]) ((Q) obj).g(byte[].class));
    }
}
