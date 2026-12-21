package com.google.android.gms.internal.identity;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class X extends W {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final W f26931e = new X(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f26932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f26933d;

    X(Object[] objArr, int i10) {
        this.f26932c = objArr;
        this.f26933d = i10;
    }

    @Override // com.google.android.gms.internal.identity.T
    final Object[] d() {
        return this.f26932c;
    }

    @Override // com.google.android.gms.internal.identity.T
    final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        P.c(i10, this.f26933d, "index");
        Object obj = this.f26932c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.identity.T
    final int h() {
        return this.f26933d;
    }

    @Override // com.google.android.gms.internal.identity.T
    final boolean j() {
        return false;
    }

    @Override // com.google.android.gms.internal.identity.W, com.google.android.gms.internal.identity.T
    final int k(Object[] objArr, int i10) {
        System.arraycopy(this.f26932c, 0, objArr, 0, this.f26933d);
        return this.f26933d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26933d;
    }
}
