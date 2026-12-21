package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2876h2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28613a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f28615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C2896l2 f28616d;

    /* synthetic */ C2876h2(C2896l2 c2896l2, C2871g2 c2871g2) {
        this.f28616d = c2896l2;
    }

    private final Iterator a() {
        if (this.f28615c == null) {
            this.f28615c = this.f28616d.f28623c.entrySet().iterator();
        }
        return this.f28615c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f28613a + 1;
        C2896l2 c2896l2 = this.f28616d;
        if (i10 >= c2896l2.f28622b) {
            return !c2896l2.f28623c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f28614b = true;
        int i10 = this.f28613a + 1;
        this.f28613a = i10;
        C2896l2 c2896l2 = this.f28616d;
        return i10 < c2896l2.f28622b ? (C2866f2) c2896l2.f28621a[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f28614b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f28614b = false;
        this.f28616d.p();
        int i10 = this.f28613a;
        C2896l2 c2896l2 = this.f28616d;
        if (i10 >= c2896l2.f28622b) {
            a().remove();
        } else {
            this.f28613a = i10 - 1;
            c2896l2.m(i10);
        }
    }
}
