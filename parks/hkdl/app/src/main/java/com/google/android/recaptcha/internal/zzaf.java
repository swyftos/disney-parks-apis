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
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzaf extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaf(zzaj zzajVar, String str, zzhk zzhkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, continuation);
        zzafVar.zze = obj;
        return zzafVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            p0 p0Var = (p0) this.zze;
            ArrayList arrayList = new ArrayList();
            zzaj zzajVar = this.zzb;
            String str = this.zzc;
            zzajVar.zzn().put(str, arrayList);
            ArrayList arrayList2 = new ArrayList();
            List list = zzajVar.zza;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzar) obj2).zzi()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(i.d(p0Var, (CoroutineContext) null, (r0) null, new zzae(this.zzd, (zzar) it.next(), str, arrayList, null), 3, (Object) null));
                arrayList = arrayList;
                str = str;
            }
            f2[] f2VarArr = (f2[]) arrayList2.toArray(new f2[0]);
            f2[] f2VarArr2 = (f2[]) Arrays.copyOf(f2VarArr, f2VarArr.length);
            this.zza = 1;
            if (f.d(f2VarArr2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.Companion companion = Result.Companion;
        return Result.box-impl(Result.constructor-impl(this.zzb.zzp(this.zzc)));
    }
}
