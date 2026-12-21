package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzte implements Iterator {
    private int pos;
    private Iterator zzbee;
    private final /* synthetic */ zztc zzbef;

    private zzte(zztc zztcVar) {
        this.zzbef = zztcVar;
        this.pos = zztcVar.zzbdz.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.pos;
        return (i > 0 && i <= this.zzbef.zzbdz.size()) || zzrf().hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    private final Iterator zzrf() {
        if (this.zzbee == null) {
            this.zzbee = this.zzbef.zzbec.entrySet().iterator();
        }
        return this.zzbee;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (zzrf().hasNext()) {
            return (Map.Entry) zzrf().next();
        }
        List list = this.zzbef.zzbdz;
        int i = this.pos - 1;
        this.pos = i;
        return (Map.Entry) list.get(i);
    }

    /* synthetic */ zzte(zztc zztcVar, zztd zztdVar) {
        this(zztcVar);
    }
}
