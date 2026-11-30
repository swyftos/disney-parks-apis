package com.google.android.recaptcha.internal;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzfp {

    @NotNull
    private final String zza;

    @NotNull
    private final Lazy zzb;

    @NotNull
    private final Lazy zzc;

    @NotNull
    private final Lazy zzd;

    @NotNull
    private final Lazy zze;

    @NotNull
    private final Lazy zzf;

    @NotNull
    private final Lazy zzg;

    @NotNull
    private final Lazy zzh;

    @NotNull
    private final Lazy zzi;

    public zzfp(@NotNull String str) {
        this.zza = str;
        int i = zzby.zza;
        this.zzb = LazyKt.lazy(zzff.zza);
        this.zzc = LazyKt.lazy(zzfg.zza);
        this.zzd = LazyKt.lazy(zzfh.zza);
        this.zze = LazyKt.lazy(zzfi.zza);
        this.zzf = LazyKt.lazy(zzfj.zza);
        this.zzg = LazyKt.lazy(zzfk.zza);
        this.zzh = LazyKt.lazy(zzfl.zza);
        this.zzi = LazyKt.lazy(zzfm.zza);
    }

    public static final /* synthetic */ zzq zzb(zzfp zzfpVar) {
        return (zzq) zzfpVar.zzi.getValue();
    }

    public static final /* synthetic */ zzcg zzd(zzfp zzfpVar, Exception exc) {
        if (exc instanceof k3) {
            return zzfpVar.zzt(exc, new zzcg(zzce.zzc, zzcd.zzb, exc.getMessage(), null, 8, null));
        }
        return exc instanceof zzcg ? zzfpVar.zzt(exc, (zzcg) exc) : zzfpVar.zzt(exc, new zzcg(zzce.zzc, zzcd.zzZ, exc.getMessage(), null, 8, null));
    }

    public static final /* synthetic */ zzci zze(zzfp zzfpVar) {
        return (zzci) zzfpVar.zzd.getValue();
    }

    public static final /* synthetic */ zzcr zzf(zzfp zzfpVar) {
        return (zzcr) zzfpVar.zzh.getValue();
    }

    public static final /* synthetic */ zzcy zzg(zzfp zzfpVar) {
        return (zzcy) zzfpVar.zzc.getValue();
    }

    public static final /* synthetic */ zzda zzh(zzfp zzfpVar) {
        return (zzda) zzfpVar.zzg.getValue();
    }

    public static final /* synthetic */ zzht zzi(zzfp zzfpVar) {
        return (zzht) zzfpVar.zzb.getValue();
    }

    public static final /* synthetic */ zzif zzj(zzfp zzfpVar) {
        return (zzif) zzfpVar.zze.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application zzs() {
        return (Application) this.zzf.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzcg zzt(Exception exc, zzcg zzcgVar) {
        return !zzu() ? new zzcg(zzce.zzc, zzcd.zzao, exc.getMessage(), null, 8, null) : zzcgVar;
    }

    private final boolean zzu() {
        NetworkCapabilities networkCapabilities;
        int i = zzby.zza;
        try {
            Object systemService = zzs().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzv(String str) throws zzcg {
        try {
            zzxg zzxgVarZzj = zzxg.zzj(zzdb.zza(str));
            int i = zzby.zza;
            ((zziq) LazyKt.lazy(zzeu.zza).getValue()).zza(zzxgVarZzj);
        } catch (Exception e) {
            throw new zzcg(zzce.zzl, zzcd.zzan, e.getMessage(), null, 8, null);
        }
    }

    @NotNull
    public final zzye zzk(@NotNull RecaptchaAction recaptchaAction, @NotNull zzxx zzxxVar, @NotNull zzxn zzxnVar) {
        zzyd zzydVarZzf = zzye.zzf();
        zzydVarZzf.zzs(this.zza);
        zzydVarZzf.zze(recaptchaAction.getAction());
        zzydVarZzf.zzf(zzxnVar.zzO());
        zzydVarZzf.zzq(zzxnVar.zzN());
        zzydVarZzf.zzr(zzxxVar);
        return (zzye) zzydVarZzf.zzk();
    }

    @Nullable
    public final Object zzl(@NotNull String str, long j, @NotNull Continuation continuation) {
        return new zzhf(27, new zzet(this, str, j, null), null);
    }

    @Nullable
    public final Object zzm(@NotNull zzye zzyeVar, long j, @NotNull Continuation continuation) {
        return new zzhf(28, new zzex(this, j, zzyeVar, null), null);
    }

    @Nullable
    public final Object zzn(@NotNull zzxn zzxnVar, long j, @NotNull Continuation continuation) {
        return new zzhg(new zzfd(j, this, zzxnVar, null));
    }

    @Nullable
    public final Object zzo(@NotNull zzyg zzygVar, @NotNull Continuation continuation) {
        return new zzhf(29, new zzfe(zzygVar, this, null), null);
    }

    @Nullable
    public final Object zzp(long j, @NotNull Continuation continuation) {
        return new zzhf(22, new zzfo(j, this, null), null);
    }
}
