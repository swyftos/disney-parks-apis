package com.google.android.gms.tagmanager;

import android.os.Build;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzbd extends zzbq {
    private static final String ID = com.google.android.gms.internal.gtm.zza.DEVICE_NAME.toString();

    public zzbd() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zzgw() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.gtm.zzl zzb(Map<String, com.google.android.gms.internal.gtm.zzl> map) {
        String str = Build.MANUFACTURER;
        String string = Build.MODEL;
        if (!string.startsWith(str) && !str.equals(AnalyticsConstants.UNKNOWN_SELFSERVICE_TYPE)) {
            StringBuilder sb = new StringBuilder(str.length() + 1 + string.length());
            sb.append(str);
            sb.append(" ");
            sb.append(string);
            string = sb.toString();
        }
        return zzgj.zzi(string);
    }
}
