package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityManager;
import gn0.a;
import gn0.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzbo {
    public x zza;

    @NotNull
    private final Lazy zzb;

    @NotNull
    private zzbp zzc;

    @NotNull
    private final Lazy zzd;
    private long zze;

    @NotNull
    private final a zzf;
    private boolean zzg;

    public zzbo() {
        this(28800000L);
    }

    public static final /* synthetic */ zzcr zzb(zzbo zzboVar) {
        return (zzcr) zzboVar.zzb.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzl(Continuation continuation) throws Exception {
        zzbc zzbcVar;
        if (continuation instanceof zzbc) {
            zzbcVar = (zzbc) continuation;
            int i = zzbcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbcVar = new zzbc(this, continuation);
            }
        } else {
            zzbcVar = new zzbc(this, continuation);
        }
        Object obj = zzbcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbcVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        w0 w0VarZza = zzdf.zza(((StandardIntegrityManager) this.zzd.getValue()).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zze).build()));
        zzbcVar.zzc = 1;
        Object objAwait = w0VarZza.await(zzbcVar);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r7 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzm(String str, Continuation continuation) throws Exception {
        zzbg zzbgVar;
        if (continuation instanceof zzbg) {
            zzbgVar = (zzbg) continuation;
            int i = zzbgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbgVar = new zzbg(this, continuation);
            }
        } else {
            zzbgVar = new zzbg(this, continuation);
        }
        Object objAwait = zzbgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbgVar.zzc;
        if (i2 != 0) {
            if (i2 == 1) {
                str = zzbgVar.zzd;
                ResultKt.throwOnFailure(objAwait);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            return ((StandardIntegrityManager.StandardIntegrityToken) objAwait).token();
        }
        ResultKt.throwOnFailure(objAwait);
        x xVarZzf = zzf();
        zzbgVar.zzd = str;
        zzbgVar.zzc = 1;
        objAwait = xVarZzf.await(zzbgVar);
        if (objAwait != coroutine_suspended) {
        }
        return coroutine_suspended;
        w0 w0VarZza = zzdf.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) objAwait).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build()));
        zzbgVar.zzd = null;
        zzbgVar.zzc = 2;
        objAwait = w0VarZza.await(zzbgVar);
    }

    @Nullable
    public final Object zze(@NotNull Continuation continuation) {
        return new zzhg(new zzbn(this, null));
    }

    @NotNull
    public final x zzf() {
        x xVar = this.zza;
        if (xVar != null) {
            return xVar;
        }
        return null;
    }

    public final void zzj(long j) {
        this.zze = j;
    }

    public zzbo(long j) {
        int i = zzby.zza;
        this.zzb = LazyKt.lazy(zzbk.zza);
        this.zzc = zzbp.zza;
        this.zzd = LazyKt.lazy(zzbl.zza);
        this.zzf = g.b(false, 1, (Object) null);
    }
}
