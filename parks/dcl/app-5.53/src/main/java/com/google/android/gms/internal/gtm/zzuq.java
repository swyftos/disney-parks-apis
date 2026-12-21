package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zzuq;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class zzuq<M extends zzuq<M>> extends zzuw {
    protected zzus zzbhb;

    @Override // com.google.android.gms.internal.gtm.zzuw
    protected int zzy() {
        if (this.zzbhb == null) {
            return 0;
        }
        int iZzy = 0;
        for (int i = 0; i < this.zzbhb.size(); i++) {
            iZzy += this.zzbhb.zzce(i).zzy();
        }
        return iZzy;
    }

    @Override // com.google.android.gms.internal.gtm.zzuw
    public void zza(zzuo zzuoVar) throws IOException {
        if (this.zzbhb == null) {
            return;
        }
        for (int i = 0; i < this.zzbhb.size(); i++) {
            this.zzbhb.zzce(i).zza(zzuoVar);
        }
    }

    public final <T> T zza(zzur<M, T> zzurVar) {
        zzut zzutVarZzcd;
        zzus zzusVar = this.zzbhb;
        if (zzusVar == null || (zzutVarZzcd = zzusVar.zzcd(zzurVar.tag >>> 3)) == null) {
            return null;
        }
        return (T) zzutVarZzcd.zzb(zzurVar);
    }

    protected final boolean zza(zzun zzunVar, int i) throws IOException {
        zzut zzutVarZzcd;
        int position = zzunVar.getPosition();
        if (!zzunVar.zzao(i)) {
            return false;
        }
        int i2 = i >>> 3;
        zzuy zzuyVar = new zzuy(i, zzunVar.zzt(position, zzunVar.getPosition() - position));
        zzus zzusVar = this.zzbhb;
        if (zzusVar == null) {
            this.zzbhb = new zzus();
            zzutVarZzcd = null;
        } else {
            zzutVarZzcd = zzusVar.zzcd(i2);
        }
        if (zzutVarZzcd == null) {
            zzutVarZzcd = new zzut();
            this.zzbhb.zza(i2, zzutVarZzcd);
        }
        zzutVarZzcd.zza(zzuyVar);
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzuw
    /* JADX INFO: renamed from: zzry */
    public final /* synthetic */ zzuw clone() throws CloneNotSupportedException {
        return (zzuq) clone();
    }

    @Override // com.google.android.gms.internal.gtm.zzuw
    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzuq zzuqVar = (zzuq) super.clone();
        zzuu.zza(this, zzuqVar);
        return zzuqVar;
    }
}
