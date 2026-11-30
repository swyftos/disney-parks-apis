package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzew extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    public final Object invokeSuspend(Object obj) throws zzcg {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object objZzc;
        zzcg zzcgVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            objectRef2 = (Ref.ObjectRef) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
                objZzc = obj;
            } catch (Exception e) {
                e = e;
                zzcgVar = (zzcg) objectRef2.element;
                if (zzcgVar == null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            try {
                long j = this.zzc;
                zzev zzevVar = new zzev(this.zze, this.zzd, this.zzf, objectRef3, null);
                objectRef = objectRef3;
                try {
                    this.zza = objectRef;
                    this.zzb = 1;
                    objZzc = zzcx.zzc(j, 20, 100L, 1000L, 2.0d, zzevVar, this);
                    if (objZzc == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                } catch (Exception e2) {
                    e = e2;
                    objectRef2 = objectRef;
                    zzcgVar = (zzcg) objectRef2.element;
                    if (zzcgVar == null) {
                        throw zzfp.zzd(this.zzd, e);
                    }
                    throw zzcgVar;
                }
            } catch (Exception e3) {
                e = e3;
                objectRef = objectRef3;
            }
        }
        return (zzyg) objZzc;
    }
}
