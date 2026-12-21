package com.google.android.gms.internal.gtm;

import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zztw implements Iterator<String> {
    private final /* synthetic */ zztu zzber;
    private Iterator<String> zzbes;

    zztw(zztu zztuVar) {
        this.zzber = zztuVar;
        this.zzbes = zztuVar.zzbeo.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzbes.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zzbes.next();
    }
}
