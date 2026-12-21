package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzhv extends zzib {
    private final /* synthetic */ zzhq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzhv(zzhq zzhqVar) {
        super(zzhqVar, null);
        this.zza = zzhqVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzib, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzhs(this.zza, null);
    }

    /* synthetic */ zzhv(zzhq zzhqVar, zzht zzhtVar) {
        this(zzhqVar);
    }
}
