package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class K extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient C f28801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient AbstractC3091z f28802d;

    K(C c10, AbstractC3091z abstractC3091z) {
        this.f28801c = c10;
        this.f28802d = abstractC3091z;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final int a(Object[] objArr, int i10) {
        return this.f28802d.a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f28801c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.D, com.google.android.gms.internal.play_billing.AbstractC3076w
    public final AbstractC3091z h() {
        return this.f28802d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    /* JADX INFO: renamed from: i */
    public final O iterator() {
        return this.f28802d.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f28802d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f28801c.size();
    }
}
