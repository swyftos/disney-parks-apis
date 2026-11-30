package com.google.android.recaptcha.internal;

import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.RecaptchaBase;
import com.google.android.gms.recaptchabase.RecaptchaBaseClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzr extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzr(zzu zzuVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzr(this.zzb, this.zzc, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    public final Object invokeSuspend(Object obj) {
        String payload;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0 w0Var = this.zzb.zzc;
                    if (w0Var == null) {
                        w0Var = null;
                    }
                    this.zza = 1;
                    obj = w0Var.await(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                payload = ((ExecuteResult) obj).getPayload();
                if (payload != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String str = this.zzc;
                zzxw zzxwVarZzf = zzxx.zzf();
                zzxwVarZzf.zze(str);
                zzxi zzxiVarZzf = zzxj.zzf();
                zzxiVarZzf.zze(payload);
                zzxwVarZzf.zzf((zzxj) zzxiVarZzf.zzk());
                return Result.box-impl(Result.constructor-impl((zzxx) zzxwVarZzf.zzk()));
                ExecuteRequest.Builder builder = new ExecuteRequest.Builder();
                zzu zzuVar = this.zzb;
                String str2 = zzuVar.zzb;
                ExecuteRequest executeRequestBuild = builder.setNonce(str2 != null ? str2 : null).setExecuteId(this.zzc).build();
                RecaptchaBaseClient client = RecaptchaBase.getClient(zzu.zzl(zzuVar));
                Intrinsics.checkNotNull(executeRequestBuild);
                w0 w0VarZza = zzdf.zza(client.execute(executeRequestBuild));
                this.zza = 2;
                obj = w0VarZza.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                payload = ((ExecuteResult) obj).getPayload();
                if (payload != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String str3 = this.zzc;
                zzxw zzxwVarZzf2 = zzxx.zzf();
                zzxwVarZzf2.zze(str3);
                zzxi zzxiVarZzf2 = zzxj.zzf();
                zzxiVarZzf2.zze(payload);
                zzxwVarZzf2.zzf((zzxj) zzxiVarZzf2.zzk());
                return Result.box-impl(Result.constructor-impl((zzxx) zzxwVarZzf2.zzk()));
            } catch (Exception unused) {
                Result.Companion companion = Result.Companion;
                return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null))));
            }
        } catch (Exception unused2) {
            Result.Companion companion2 = Result.Companion;
            return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null))));
        }
    }
}
