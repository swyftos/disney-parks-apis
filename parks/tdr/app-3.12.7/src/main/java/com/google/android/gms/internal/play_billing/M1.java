package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f28824a;

    public M1(Iterator it) {
        this.f28824a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28824a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f28824a.next();
        return entry.getValue() instanceof O1 ? new L1(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f28824a.remove();
    }
}
