package com.google.android.gms.internal.identity;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class V extends W {
    final transient int c;
    final transient int d;
    final /* synthetic */ W e;

    V(W w, int i, int i2) {
        this.e = w;
        this.c = i;
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.identity.T
    final Object[] d() {
        return this.e.d();
    }

    @Override // com.google.android.gms.internal.identity.T
    final int g() {
        return this.e.g() + this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        P.c(i, this.d, "index");
        return this.e.get(i + this.c);
    }

    @Override // com.google.android.gms.internal.identity.T
    final int h() {
        return this.e.g() + this.c + this.d;
    }

    @Override // com.google.android.gms.internal.identity.T
    final boolean j() {
        return true;
    }

    @Override // com.google.android.gms.internal.identity.W
    /* JADX INFO: renamed from: n */
    public final W subList(int i, int i2) {
        P.e(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.identity.W, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
