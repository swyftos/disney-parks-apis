package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class zzsk extends zzsn implements zztt {
    protected zzsd zzb = zzsd.zzd();

    final zzsd zzi() {
        if (this.zzb.zzj()) {
            this.zzb = this.zzb.clone();
        }
        return this.zzb;
    }
}
