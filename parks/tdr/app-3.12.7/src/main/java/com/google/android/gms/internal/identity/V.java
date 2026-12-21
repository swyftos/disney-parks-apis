package com.google.android.gms.internal.identity;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class V extends W {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient int f26927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f26928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ W f26929e;

    V(W w10, int i10, int i11) {
        this.f26929e = w10;
        this.f26927c = i10;
        this.f26928d = i11;
    }

    @Override // com.google.android.gms.internal.identity.T
    final Object[] d() {
        return this.f26929e.d();
    }

    @Override // com.google.android.gms.internal.identity.T
    final int g() {
        return this.f26929e.g() + this.f26927c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        P.c(i10, this.f26928d, "index");
        return this.f26929e.get(i10 + this.f26927c);
    }

    @Override // com.google.android.gms.internal.identity.T
    final int h() {
        return this.f26929e.g() + this.f26927c + this.f26928d;
    }

    @Override // com.google.android.gms.internal.identity.T
    final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.internal.identity.W
    /* JADX INFO: renamed from: n */
    public final W subList(int i10, int i11) {
        P.e(i10, i11, this.f26928d);
        int i12 = this.f26927c;
        return this.f26929e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26928d;
    }

    @Override // com.google.android.gms.internal.identity.W, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
