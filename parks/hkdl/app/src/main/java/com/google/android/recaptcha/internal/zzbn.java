package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z;
import rn0.a;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzbn extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbn(zzbo zzboVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzboVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzbn zzbnVar = new zzbn(this.zzd, continuation);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r13).zza(r1, r12) == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        a aVar;
        zzhk zzhkVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                aVar = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = aVar;
                this.zzb = zzboVar;
                this.zzc = 1;
                if (aVar.i((Object) null, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                zzboVar = (zzbo) this.zzb;
                aVar = (a) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                ResultKt.throwOnFailure(obj);
                zzhkVar = zzhkVar3;
            } else if (i != 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                zzhkVar2 = (zzhk) this.zze;
                ResultKt.throwOnFailure(obj);
                this.zze = null;
                this.zzc = 3;
            }
            return Unit.INSTANCE;
            if (!Intrinsics.areEqual(zzboVar.zzc, zzbp.zza)) {
                Unit unit = Unit.INSTANCE;
                aVar.k((Object) null);
                return unit;
            }
            zzboVar.zzc = zzbp.zzb;
            Unit unit2 = Unit.INSTANCE;
            aVar.k((Object) null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = z.b((f2) null, 1, (Object) null);
            i.d(zzbo.zzb(zzboVar2).zzc(), (CoroutineContext) null, (r0) null, new zzbm(zzhkVar, zzboVar2, null), 3, (Object) null);
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != coroutine_suspended) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            aVar.k((Object) null);
            throw th;
        }
    }
}
