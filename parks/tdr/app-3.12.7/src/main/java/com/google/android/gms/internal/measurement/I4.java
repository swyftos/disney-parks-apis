package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27136a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f27138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ M4 f27139d;

    /* synthetic */ I4(M4 m10, H4 h10) {
        this.f27139d = m10;
    }

    private final Iterator a() {
        if (this.f27138c == null) {
            this.f27138c = this.f27139d.f27159c.entrySet().iterator();
        }
        return this.f27138c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f27136a + 1 >= this.f27139d.f27158b.size()) {
            return !this.f27139d.f27159c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f27137b = true;
        int i10 = this.f27136a + 1;
        this.f27136a = i10;
        return i10 < this.f27139d.f27158b.size() ? (Map.Entry) this.f27139d.f27158b.get(this.f27136a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f27137b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f27137b = false;
        this.f27139d.o();
        if (this.f27136a >= this.f27139d.f27158b.size()) {
            a().remove();
            return;
        }
        M4 m10 = this.f27139d;
        int i10 = this.f27136a;
        this.f27136a = i10 - 1;
        m10.l(i10);
    }
}
