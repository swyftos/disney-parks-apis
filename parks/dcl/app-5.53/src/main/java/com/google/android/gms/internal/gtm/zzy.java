package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@ShowFirstParty
public final class zzy extends com.google.android.gms.analytics.zzi<zzy> {
    public String zzuq;
    public boolean zzur;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("description", this.zzuq);
        map.put("fatal", Boolean.valueOf(this.zzur));
        return com.google.android.gms.analytics.zzi.zza((Object) map);
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzy zzyVar = (zzy) zziVar;
        if (!TextUtils.isEmpty(this.zzuq)) {
            zzyVar.zzuq = this.zzuq;
        }
        boolean z = this.zzur;
        if (z) {
            zzyVar.zzur = z;
        }
    }
}
