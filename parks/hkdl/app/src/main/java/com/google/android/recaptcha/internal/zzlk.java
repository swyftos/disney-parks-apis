package com.google.android.recaptcha.internal;

import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzlk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlk(zzly zzlyVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzlk zzlkVar = new zzlk(this.zzb, this.zzc, continuation);
        zzlkVar.zzd = obj;
        return zzlkVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        zzhk zzhkVar;
        Object objZza;
        Object objZza2;
        Object objZzu;
        x xVarZzz;
        Object objAwait;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i == 1) {
                    zzhkVar = (zzhk) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    objZza = obj;
                } else if (i == 2) {
                    zzhkVar = (zzhk) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    objZza2 = obj;
                    if (!((Boolean) objZza2).booleanValue()) {
                        zzly zzlyVar = this.zzb;
                        this.zzd = zzhkVar;
                        this.zza = 3;
                        objZzu = zzly.zzu(zzlyVar, this);
                        if (objZzu == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.zzd = null;
                        this.zza = 4;
                        if (((zzhg) objZzu).zza(zzhkVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    xVarZzz = this.zzb.zzz();
                    this.zzd = null;
                    this.zza = 5;
                    if (xVarZzz.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    x xVarB = z.b((f2) null, 1, (Object) null);
                    zzly zzlyVar2 = this.zzb;
                    Map map = zzlyVar2.zzd;
                    String str = this.zzc;
                    map.put(str, xVarB);
                    zzze zzzeVarZzf = zzzf.zzf();
                    zzzeVarZzf.zze(str);
                    byte[] bArrZzd = ((zzzf) zzzeVarZzf.zzk()).zzd();
                    i.d(zzlyVar2.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlj(zzlyVar2, zzpp.zzh().zzi(bArrZzd, 0, bArrZzd.length), null), 3, (Object) null);
                    this.zza = 6;
                    objAwait = xVarB.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    zzhkVar = (zzhk) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    objZzu = obj;
                    this.zzd = null;
                    this.zza = 4;
                    if (((zzhg) objZzu).zza(zzhkVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    xVarZzz = this.zzb.zzz();
                    this.zzd = null;
                    this.zza = 5;
                    if (xVarZzz.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    x xVarB2 = z.b((f2) null, 1, (Object) null);
                    zzly zzlyVar3 = this.zzb;
                    Map map2 = zzlyVar3.zzd;
                    String str2 = this.zzc;
                    map2.put(str2, xVarB2);
                    zzze zzzeVarZzf2 = zzzf.zzf();
                    zzzeVarZzf2.zze(str2);
                    byte[] bArrZzd2 = ((zzzf) zzzeVarZzf2.zzk()).zzd();
                    i.d(zzlyVar3.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlj(zzlyVar3, zzpp.zzh().zzi(bArrZzd2, 0, bArrZzd2.length), null), 3, (Object) null);
                    this.zza = 6;
                    objAwait = xVarB2.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                    xVarZzz = this.zzb.zzz();
                    this.zzd = null;
                    this.zza = 5;
                    if (xVarZzz.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    x xVarB3 = z.b((f2) null, 1, (Object) null);
                    zzly zzlyVar4 = this.zzb;
                    Map map3 = zzlyVar4.zzd;
                    String str3 = this.zzc;
                    map3.put(str3, xVarB3);
                    zzze zzzeVarZzf3 = zzzf.zzf();
                    zzzeVarZzf3.zze(str3);
                    byte[] bArrZzd3 = ((zzzf) zzzeVarZzf3.zzk()).zzd();
                    i.d(zzlyVar4.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlj(zzlyVar4, zzpp.zzh().zzi(bArrZzd3, 0, bArrZzd3.length), null), 3, (Object) null);
                    this.zza = 6;
                    objAwait = xVarB3.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 5) {
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                } else {
                    ResultKt.throwOnFailure(obj);
                    x xVarB4 = z.b((f2) null, 1, (Object) null);
                    zzly zzlyVar5 = this.zzb;
                    Map map4 = zzlyVar5.zzd;
                    String str4 = this.zzc;
                    map4.put(str4, xVarB4);
                    zzze zzzeVarZzf4 = zzzf.zzf();
                    zzzeVarZzf4.zze(str4);
                    byte[] bArrZzd4 = ((zzzf) zzzeVarZzf4.zzk()).zzd();
                    i.d(zzlyVar5.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlj(zzlyVar5, zzpp.zzh().zzi(bArrZzd4, 0, bArrZzd4.length), null), 3, (Object) null);
                    this.zza = 6;
                    objAwait = xVarB4.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                zzxx zzxxVar = (zzxx) objAwait;
                zzxw zzxwVarZzf = zzxx.zzf();
                zzxwVarZzf.zze(this.zzc);
                zzya zzyaVarZzf = zzyb.zzf();
                zzyaVarZzf.zze(zzxxVar.zzl());
                zzxwVarZzf.zzr(zzyaVarZzf);
                zzxy zzxyVarZzf = zzxz.zzf();
                zzxyVarZzf.zze(zzxxVar.zzj());
                zzxyVarZzf.zzf(zzxxVar.zzM());
                zzxwVarZzf.zzs(zzxyVarZzf);
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(zzxwVarZzf.zzk());
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = (zzhk) this.zzd;
            zzdj zzdjVarZzn = this.zzb.zzn();
            zzmc zzmcVar = zzmc.zzd;
            this.zzd = zzhkVar;
            this.zza = 1;
            objZza = zzdjVarZzn.zza(zzmcVar, this);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objZza).booleanValue()) {
                zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null);
                Result.Companion companion2 = Result.Companion;
                return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(zzcgVar)));
            }
            zzdj zzdjVarZzn2 = this.zzb.zzn();
            zzmc zzmcVar2 = zzmc.zzc;
            this.zzd = zzhkVar;
            this.zza = 2;
            objZza2 = zzdjVarZzn2.zza(zzmcVar2, this);
            if (objZza2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (!((Boolean) objZza2).booleanValue()) {
                zzly zzlyVar6 = this.zzb;
                this.zzd = zzhkVar;
                this.zza = 3;
                objZzu = zzly.zzu(zzlyVar6, this);
                if (objZzu == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.zzd = null;
                this.zza = 4;
                if (((zzhg) objZzu).zza(zzhkVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            xVarZzz = this.zzb.zzz();
            this.zzd = null;
            this.zza = 5;
            if (xVarZzz.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            x xVarB5 = z.b((f2) null, 1, (Object) null);
            zzly zzlyVar7 = this.zzb;
            Map map5 = zzlyVar7.zzd;
            String str5 = this.zzc;
            map5.put(str5, xVarB5);
            zzze zzzeVarZzf5 = zzzf.zzf();
            zzzeVarZzf5.zze(str5);
            byte[] bArrZzd5 = ((zzzf) zzzeVarZzf5.zzk()).zzd();
            i.d(zzlyVar7.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlj(zzlyVar7, zzpp.zzh().zzi(bArrZzd5, 0, bArrZzd5.length), null), 3, (Object) null);
            this.zza = 6;
            objAwait = xVarB5.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzxx zzxxVar2 = (zzxx) objAwait;
            zzxw zzxwVarZzf2 = zzxx.zzf();
            zzxwVarZzf2.zze(this.zzc);
            zzya zzyaVarZzf2 = zzyb.zzf();
            zzyaVarZzf2.zze(zzxxVar2.zzl());
            zzxwVarZzf2.zzr(zzyaVarZzf2);
            zzxy zzxyVarZzf2 = zzxz.zzf();
            zzxyVarZzf2.zze(zzxxVar2.zzj());
            zzxyVarZzf2.zzf(zzxxVar2.zzM());
            zzxwVarZzf2.zzs(zzxyVarZzf2);
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(zzxwVarZzf2.zzk());
            return Result.box-impl(obj2);
        } catch (Exception e) {
            zzcg zzcgVarZza = zzh.zza(e, new zzcg(zzce.zzb, zzcd.zzW, e.getMessage(), null, 8, null));
            zzly zzlyVar8 = this.zzb;
            x xVar = (x) zzlyVar8.zzd.remove(this.zzc);
            if (xVar != null) {
                Boxing.boxBoolean(xVar.a(zzcgVarZza));
            }
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(zzcgVarZza));
        }
    }
}
