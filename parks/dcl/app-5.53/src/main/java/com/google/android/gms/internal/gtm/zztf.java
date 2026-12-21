package com.google.android.gms.internal.gtm;

import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zztf extends zztl {
    private final /* synthetic */ zztc zzbef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zztf(zztc zztcVar) {
        super(zztcVar, null);
        this.zzbef = zztcVar;
    }

    @Override // com.google.android.gms.internal.gtm.zztl, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzte(this.zzbef, null);
    }

    /* synthetic */ zztf(zztc zztcVar, zztd zztdVar) {
        this(zztcVar);
    }
}
