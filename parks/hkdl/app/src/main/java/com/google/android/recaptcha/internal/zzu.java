package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.recaptchabase.RecaptchaBaseClient;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class zzu extends zzg {
    private final zzcz zza;
    private String zzb;
    private w0 zzc;
    private final Lazy zzd;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzu() {
        zzcz zzczVar = null;
        this(zzczVar, zzczVar, 3, zzczVar);
    }

    public static final /* synthetic */ Application zzl(zzu zzuVar) {
        return (Application) zzuVar.zzd.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zza(String str, Continuation continuation) {
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        return zzxwVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzb(String str, Continuation continuation) {
        return new zzhg(new zzr(this, str, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzd(zzxn zzxnVar, Continuation continuation) {
        return new zzhg(new zzs(this, zzxnVar, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzj() {
        return 40;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzk() {
        return 39;
    }

    public zzu(zzcz zzczVar, RecaptchaBaseClient recaptchaBaseClient) {
        this.zza = zzczVar;
        int i = zzby.zza;
        this.zzd = LazyKt.lazy(zzt.zza);
    }

    public /* synthetic */ zzu(zzcz zzczVar, RecaptchaBaseClient recaptchaBaseClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(new zzcz(GoogleApiAvailabilityLight.getInstance()), null);
    }
}
