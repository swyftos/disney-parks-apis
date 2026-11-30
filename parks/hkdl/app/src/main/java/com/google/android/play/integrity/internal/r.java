package com.google.android.play.integrity.internal;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class r extends s {
    final transient int d;
    final transient int e;
    final /* synthetic */ s f;

    r(s sVar, int i, int i2) {
        this.f = sVar;
        this.d = i;
        this.e = i2;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int c() {
        return this.f.d() + this.d + this.e;
    }

    @Override // com.google.android.play.integrity.internal.p
    final int d() {
        return this.f.d() + this.d;
    }

    @Override // com.google.android.play.integrity.internal.p
    final Object[] e() {
        return this.f.e();
    }

    @Override // com.google.android.play.integrity.internal.s
    /* JADX INFO: renamed from: f */
    public final s subList(int i, int i2) {
        m.c(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        m.a(i, this.e, "index");
        return this.f.get(i + this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }

    @Override // com.google.android.play.integrity.internal.s, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
