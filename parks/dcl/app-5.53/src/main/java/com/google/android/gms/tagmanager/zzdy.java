package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
abstract class zzdy extends zzef {
    public zzdy(String str) {
        super(str);
    }

    protected abstract boolean zza(zzgi zzgiVar, zzgi zzgiVar2, Map<String, com.google.android.gms.internal.gtm.zzl> map);

    @Override // com.google.android.gms.tagmanager.zzef
    protected final boolean zza(com.google.android.gms.internal.gtm.zzl zzlVar, com.google.android.gms.internal.gtm.zzl zzlVar2, Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        zzgi zzgiVarZzd = zzgj.zzd(zzlVar);
        zzgi zzgiVarZzd2 = zzgj.zzd(zzlVar2);
        if (zzgiVarZzd == zzgj.zzka() || zzgiVarZzd2 == zzgj.zzka()) {
            return false;
        }
        return zza(zzgiVarZzd, zzgiVarZzd2, map);
    }
}
