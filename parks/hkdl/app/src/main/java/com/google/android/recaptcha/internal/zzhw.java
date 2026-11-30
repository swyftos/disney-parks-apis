package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzhw extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzib zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhw(zzib zzibVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzibVar;
        this.zzd = str;
        this.zze = str2;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzhw zzhwVar = new zzhw(this.zzc, this.zzd, this.zze, continuation);
        zzhwVar.zzf = obj;
        return zzhwVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        if (r11 != r0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.google.android.recaptcha.internal.zzhf] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.recaptcha.internal.zzhk] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzhk] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        ?? r4;
        ?? r1;
        ?? r2;
        String str;
        zzhf zzhfVar;
        String str2;
        ?? r3;
        zzhk zzhkVar;
        zzhk zzhkVar2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = this.zzb;
        try {
            if (r5 == 0) {
                ResultKt.throwOnFailure(obj);
                zzhk zzhkVar3 = (zzhk) this.zzf;
                zzib zzibVar = this.zzc;
                String str3 = this.zzd;
                this.zzf = zzhkVar3;
                this.zza = zzhkVar3;
                this.zzb = 1;
                obj = new zzhf(25, new zzhx(zzibVar, str3, null), null);
                if (obj != coroutine_suspended) {
                    zzhkVar = zzhkVar3;
                    zzhkVar2 = zzhkVar3;
                }
                return coroutine_suspended;
            }
            if (r5 == 1) {
                zzhk zzhkVar4 = (zzhk) this.zza;
                zzhk zzhkVar5 = (zzhk) this.zzf;
                try {
                    ResultKt.throwOnFailure(obj);
                    zzhkVar = zzhkVar4;
                    zzhkVar2 = zzhkVar5;
                } catch (Exception unused) {
                    r5 = zzhkVar5;
                    zzib zzibVar2 = this.zzc;
                    zzib.zza(zzibVar2).zzb();
                    String str4 = this.zze;
                    this.zzf = r5;
                    this.zza = r5;
                    this.zzb = 3;
                    obj = new zzhf(23, new zzhu(zzibVar2, str4, null), null);
                    if (obj != coroutine_suspended) {
                        r4 = r5;
                        r1 = r5;
                        this.zzf = r4;
                        this.zza = null;
                        this.zzb = 4;
                        obj = ((zzhf) obj).zza(r1, this);
                        if (obj != coroutine_suspended) {
                            r2 = r4;
                            zzib zzibVar3 = this.zzc;
                            String str5 = this.zzd;
                            str = (String) obj;
                            this.zzf = str;
                            this.zza = r2;
                            this.zzb = 5;
                            zzhfVar = new zzhf(24, new zzhy(zzibVar3, str5, str, null), null);
                            if (zzhfVar != coroutine_suspended) {
                                str2 = str;
                                obj = zzhfVar;
                                r3 = r2;
                                this.zzf = str2;
                                this.zza = null;
                                this.zzb = 6;
                                if (zzhj.zzb(r3, (zzhf) obj, this) != coroutine_suspended) {
                                    return str2;
                                }
                            }
                        }
                    }
                }
            } else {
                if (r5 != 2) {
                    if (r5 == 3) {
                        zzhk zzhkVar6 = (zzhk) this.zza;
                        zzhk zzhkVar7 = (zzhk) this.zzf;
                        ResultKt.throwOnFailure(obj);
                        r1 = zzhkVar6;
                        r4 = zzhkVar7;
                        this.zzf = r4;
                        this.zza = null;
                        this.zzb = 4;
                        obj = ((zzhf) obj).zza(r1, this);
                        if (obj != coroutine_suspended) {
                            r2 = r4;
                            zzib zzibVar4 = this.zzc;
                            String str6 = this.zzd;
                            str = (String) obj;
                            this.zzf = str;
                            this.zza = r2;
                            this.zzb = 5;
                            zzhfVar = new zzhf(24, new zzhy(zzibVar4, str6, str, null), null);
                            if (zzhfVar != coroutine_suspended) {
                                str2 = str;
                                obj = zzhfVar;
                                r3 = r2;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (r5 == 4) {
                        zzhk zzhkVar8 = (zzhk) this.zzf;
                        ResultKt.throwOnFailure(obj);
                        r2 = zzhkVar8;
                        zzib zzibVar5 = this.zzc;
                        String str7 = this.zzd;
                        str = (String) obj;
                        this.zzf = str;
                        this.zza = r2;
                        this.zzb = 5;
                        zzhfVar = new zzhf(24, new zzhy(zzibVar5, str7, str, null), null);
                        if (zzhfVar != coroutine_suspended) {
                            str2 = str;
                            obj = zzhfVar;
                            r3 = r2;
                        }
                        return coroutine_suspended;
                    }
                    if (r5 != 5) {
                        String str8 = (String) this.zzf;
                        ResultKt.throwOnFailure(obj);
                        return str8;
                    }
                    zzhk zzhkVar9 = (zzhk) this.zza;
                    str2 = (String) this.zzf;
                    ResultKt.throwOnFailure(obj);
                    r3 = zzhkVar9;
                    this.zzf = str2;
                    this.zza = null;
                    this.zzb = 6;
                    if (zzhj.zzb(r3, (zzhf) obj, this) != coroutine_suspended) {
                        return str2;
                    }
                    return coroutine_suspended;
                }
                zzhk zzhkVar10 = (zzhk) this.zzf;
                ResultKt.throwOnFailure(obj);
                r5 = zzhkVar10;
            }
            return (String) obj;
            this.zzf = zzhkVar2;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            r5 = zzhkVar2;
        } catch (Exception unused2) {
        }
    }
}
