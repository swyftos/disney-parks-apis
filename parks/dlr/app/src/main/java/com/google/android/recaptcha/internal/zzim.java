package com.google.android.recaptcha.internal;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class zzim extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzim(zziz zzizVar, List list, zzip zzipVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, continuation);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            p0 p0Var = (p0) this.zzf;
            while (true) {
                zziz zzizVar = this.zzb;
                if (zzizVar.zza() < 0) {
                    break;
                }
                List list = this.zzc;
                if (zzizVar.zza() >= list.size() || !q0.i(p0Var)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    Boxing.boxInt(zzzuVar.zzg());
                    List listZzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    CollectionsKt.joinToString$default(listZzj, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        public final Object invoke(Object obj2) {
                            Intrinsics.checkNotNull((zzzt) obj2);
                            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                        }
                    }, 31, (Object) null);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    if (zzipVar.zzh(e, zzizVar2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
