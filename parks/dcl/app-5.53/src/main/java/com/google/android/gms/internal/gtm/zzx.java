package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@ShowFirstParty
public final class zzx extends com.google.android.gms.analytics.zzi<zzx> {
    private String category;
    private String label;
    private long value;
    private String zzup;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("category", this.category);
        map.put(OnBoardMetricsAnalyticsConstants.ACTION, this.zzup);
        map.put("label", this.label);
        map.put("value", Long.valueOf(this.value));
        return com.google.android.gms.analytics.zzi.zza((Object) map);
    }

    public final String zzbr() {
        return this.category;
    }

    public final String getAction() {
        return this.zzup;
    }

    public final String getLabel() {
        return this.label;
    }

    public final long getValue() {
        return this.value;
    }

    @Override // com.google.android.gms.analytics.zzi
    public final /* synthetic */ void zzb(com.google.android.gms.analytics.zzi zziVar) {
        zzx zzxVar = (zzx) zziVar;
        if (!TextUtils.isEmpty(this.category)) {
            zzxVar.category = this.category;
        }
        if (!TextUtils.isEmpty(this.zzup)) {
            zzxVar.zzup = this.zzup;
        }
        if (!TextUtils.isEmpty(this.label)) {
            zzxVar.label = this.label;
        }
        long j = this.value;
        if (j != 0) {
            zzxVar.value = j;
        }
    }
}
