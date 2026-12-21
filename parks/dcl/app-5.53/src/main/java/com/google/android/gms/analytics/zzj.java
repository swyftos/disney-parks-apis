package com.google.android.gms.analytics;

import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class zzj<T extends zzj> {
    private final zzk zzsn;
    protected final zzg zzso;
    private final List<zzh> zzsp;

    @VisibleForTesting
    protected zzj(zzk zzkVar, Clock clock) {
        Preconditions.checkNotNull(zzkVar);
        this.zzsn = zzkVar;
        this.zzsp = new ArrayList();
        zzg zzgVar = new zzg(this, clock);
        zzgVar.zzar();
        this.zzso = zzgVar;
    }

    protected void zza(zzg zzgVar) {
    }

    public zzg zzac() {
        zzg zzgVarZzai = this.zzso.zzai();
        zzd(zzgVarZzai);
        return zzgVarZzai;
    }

    protected final void zzd(zzg zzgVar) {
        Iterator<zzh> it = this.zzsp.iterator();
        while (it.hasNext()) {
            it.next().zza(this, zzgVar);
        }
    }

    protected final zzk zzas() {
        return this.zzsn;
    }
}
