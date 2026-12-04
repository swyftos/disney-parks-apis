package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1285v2 implements Iterator {
    private int a;
    private boolean b;
    private Iterator c;
    final /* synthetic */ C1300y2 d;

    /* synthetic */ C1285v2(C1300y2 c1300y2, C1295x2 c1295x2) {
        Objects.requireNonNull(c1300y2);
        this.d = c1300y2;
        this.a = -1;
    }

    private final Iterator a() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        C1300y2 c1300y2 = this.d;
        if (i >= c1300y2.b) {
            return !c1300y2.c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        C1300y2 c1300y2 = this.d;
        return i < c1300y2.b ? (C1275t2) c1300y2.a[i] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        C1300y2 c1300y2 = this.d;
        c1300y2.p();
        int i = this.a;
        if (i >= c1300y2.b) {
            a().remove();
        } else {
            this.a = i - 1;
            c1300y2.n(i);
        }
    }
}
