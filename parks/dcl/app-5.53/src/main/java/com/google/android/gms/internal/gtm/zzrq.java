package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzrq<K> implements Iterator<Map.Entry<K, Object>> {
    private Iterator<Map.Entry<K, Object>> zzbca;

    public zzrq(Iterator<Map.Entry<K, Object>> it) {
        this.zzbca = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzbca.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzbca.remove();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.zzbca.next();
        return next.getValue() instanceof zzrn ? new zzrp(next) : next;
    }
}
