package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzhj {
    @Nullable
    public static final Object zza(@NotNull zzhh zzhhVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return function2.invoke(new zzhk(zzhhVar), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object zzb(@NotNull zzhk zzhkVar, @NotNull zzhf zzhfVar, @NotNull Continuation continuation) {
        zzhi zzhiVar;
        if (continuation instanceof zzhi) {
            zzhiVar = (zzhi) continuation;
            int i = zzhiVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhiVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzhiVar = new zzhi(continuation);
            }
        } else {
            zzhiVar = new zzhi(continuation);
        }
        Object obj = zzhiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhiVar.zzb;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhiVar.zzb = 1;
                if (zzhfVar.zza(zzhkVar, zzhiVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } catch (Exception unused) {
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public static final Object zzc(@NotNull zzgr zzgrVar, @NotNull zzhg zzhgVar, @NotNull Continuation continuation) {
        Object objZza = zzhgVar.zza(zzgrVar.zza(), continuation);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Unit.INSTANCE;
    }

    @Nullable
    public static final Object zzd(@NotNull int i, int i2, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return new zzhf(i, function2, Boxing.boxInt(i2));
    }

    @Nullable
    public static final Object zze(@NotNull zzhk zzhkVar, @NotNull int i, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return new zzhf(i, function2, null).zza(zzhkVar, continuation);
    }
}
