package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzbb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbo zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbb(zzbo zzboVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzboVar;
        this.zzc = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzbb zzbbVar = new zzbb(this.zzb, this.zzc, continuation);
        zzbbVar.zzd = obj;
        return zzbbVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r7 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r7 == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        zzhk zzhkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj2 = this.zza;
        try {
            if (obj2 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhk zzhkVar2 = (zzhk) this.zzd;
                zzbo zzboVar = this.zzb;
                String str = this.zzc;
                this.zzd = zzhkVar2;
                this.zza = 1;
                obj = zzboVar.zzm(str, this);
                obj2 = zzhkVar2;
            } else {
                if (obj2 != 1) {
                    if (obj2 == 2) {
                        zzhk zzhkVar3 = (zzhk) this.zzd;
                        ResultKt.throwOnFailure(obj);
                        zzhkVar = zzhkVar3;
                        this.zzd = null;
                        this.zza = 3;
                        if (((zzhg) obj).zza(zzhkVar, this) != coroutine_suspended) {
                            zzbo zzboVar2 = this.zzb;
                            String str2 = this.zzc;
                            this.zza = 4;
                            obj = zzboVar2.zzm(str2, this);
                        }
                        return coroutine_suspended;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (obj2 == 3) {
                        zzbo zzboVar3 = this.zzb;
                        String str3 = this.zzc;
                        this.zza = 4;
                        obj = zzboVar3.zzm(str3, this);
                    }
                    return (String) obj;
                }
                zzhk zzhkVar4 = (zzhk) this.zzd;
                ResultKt.throwOnFailure(obj);
                obj2 = zzhkVar4;
            }
            return (String) obj;
        } catch (Exception unused) {
            zzbo zzboVar4 = this.zzb;
            this.zzd = obj2;
            this.zza = 2;
            obj = zzboVar4.zze(this);
            zzhkVar = obj2;
            if (obj != coroutine_suspended) {
                this.zzd = null;
                this.zza = 3;
                if (((zzhg) obj).zza(zzhkVar, this) != coroutine_suspended) {
                    zzbo zzboVar5 = this.zzb;
                    String str4 = this.zzc;
                    this.zza = 4;
                    obj = zzboVar5.zzm(str4, this);
                }
            }
        }
    }
}
