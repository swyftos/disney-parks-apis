package com.google.android.recaptcha.internal;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzaz implements Function0 {
    public static final zzaz zza = new zzaz();

    public final Object invoke() throws zzcg {
        int i = zzby.zza;
        Object objZzb = zzbx.zza().zzb(Application.class.getName().hashCode());
        if (objZzb != null) {
            return (Application) objZzb;
        }
        throw new zzcg(zzce.zzb, zzcd.zzaA, null, null, 12, null);
    }
}
