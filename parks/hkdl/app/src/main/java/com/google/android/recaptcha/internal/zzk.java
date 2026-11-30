package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, continuation);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object objB;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objB = obj;
        } else {
            p0 p0Var = (p0) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(i.b(p0Var, (CoroutineContext) null, (r0) null, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null), 3, (Object) null));
                }
            }
            w0[] w0VarArr = (w0[]) arrayList.toArray(new w0[0]);
            w0[] w0VarArr2 = (w0[]) Arrays.copyOf(w0VarArr, w0VarArr.length);
            this.zza = 1;
            objB = f.b(w0VarArr2, this);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = this.zzc;
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        Iterator it = ((List) objB).iterator();
        while (it.hasNext()) {
            Object obj2 = ((Result) it.next()).unbox-impl();
            if (Result.isSuccess-impl(obj2)) {
                zzxwVarZzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzxwVarZzf.zzk();
    }
}
