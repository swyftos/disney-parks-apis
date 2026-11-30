package com.google.android.gms.maps;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes30.dex */
public final /* synthetic */ class zzaj {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzaj(Context context, String str) {
        this.zza = context;
        this.zzb = str;
    }

    public final void zza(com.google.android.gms.maps.internal.zzf zzfVar) {
        int i = MapsApiSettings.zza;
        zzfVar.zzk(ObjectWrapper.wrap(this.zza), this.zzb);
    }
}
