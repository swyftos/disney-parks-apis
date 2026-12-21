package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzda extends zzan {
    private String zzaau;
    private String zzaav;
    protected int zzaax;
    private int zzacu;
    protected boolean zzacv;
    private boolean zzacw;
    private boolean zzacx;

    public zzda(zzap zzapVar) {
        super(zzapVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzan
    protected final void zzaw() {
        ApplicationInfo applicationInfo;
        int i;
        zzcc zzccVarZzq;
        int i2;
        Context context = getContext();
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
            zzd("PackageManager doesn't know about the app package", e);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            zzt("Couldn't get ApplicationInfo to load global config");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null || (i = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) <= 0 || (zzccVarZzq = new zzca(zzcm()).zzq(i)) == null) {
            return;
        }
        zzq("Loading global XML config values");
        String str = zzccVarZzq.zzaau;
        if (str != null) {
            this.zzaau = str;
            zzb("XML config - app name", str);
        }
        String str2 = zzccVarZzq.zzaav;
        if (str2 != null) {
            this.zzaav = str2;
            zzb("XML config - app version", str2);
        }
        String str3 = zzccVarZzq.zzaaw;
        if (str3 != null) {
            String lowerCase = str3.toLowerCase(Locale.US);
            if ("verbose".equals(lowerCase)) {
                i2 = 0;
            } else if ("info".equals(lowerCase)) {
                i2 = 1;
            } else if ("warning".equals(lowerCase)) {
                i2 = 2;
            } else {
                i2 = AnalyticsConstants.WEB_FLOW_ERROR.equals(lowerCase) ? 3 : -1;
            }
            if (i2 >= 0) {
                this.zzacu = i2;
                zza("XML config - log level", Integer.valueOf(i2));
            }
        }
        int i3 = zzccVarZzq.zzaax;
        if (i3 >= 0) {
            this.zzaax = i3;
            this.zzacv = true;
            zzb("XML config - dispatch period (sec)", Integer.valueOf(i3));
        }
        int i4 = zzccVarZzq.zzaay;
        if (i4 != -1) {
            boolean z = i4 == 1;
            this.zzacx = z;
            this.zzacw = true;
            zzb("XML config - dry run", Boolean.valueOf(z));
        }
    }

    public final String zzba() {
        zzdb();
        return this.zzaav;
    }

    public final String zzaz() {
        zzdb();
        return this.zzaau;
    }

    public final boolean zzgh() {
        zzdb();
        return false;
    }

    public final boolean zzgi() {
        zzdb();
        return this.zzacw;
    }

    public final boolean zzgj() {
        zzdb();
        return this.zzacx;
    }
}
