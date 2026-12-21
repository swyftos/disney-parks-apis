package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3074v2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f29262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C3089y2 f29263d;

    /* synthetic */ C3074v2(C3089y2 c3089y2, C3084x2 c3084x2) {
        Objects.requireNonNull(c3089y2);
        this.f29263d = c3089y2;
        this.f29260a = -1;
    }

    private final Iterator a() {
        if (this.f29262c == null) {
            this.f29262c = this.f29263d.f29283c.entrySet().iterator();
        }
        return this.f29262c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f29260a + 1;
        C3089y2 c3089y2 = this.f29263d;
        if (i10 >= c3089y2.f29282b) {
            return !c3089y2.f29283c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f29261b = true;
        int i10 = this.f29260a + 1;
        this.f29260a = i10;
        C3089y2 c3089y2 = this.f29263d;
        return i10 < c3089y2.f29282b ? (C3064t2) c3089y2.f29281a[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f29261b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f29261b = false;
        C3089y2 c3089y2 = this.f29263d;
        c3089y2.p();
        int i10 = this.f29260a;
        if (i10 >= c3089y2.f29282b) {
            a().remove();
        } else {
            this.f29260a = i10 - 1;
            c3089y2.m(i10);
        }
    }
}
