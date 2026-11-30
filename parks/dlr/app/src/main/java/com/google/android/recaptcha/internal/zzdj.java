package com.google.android.recaptcha.internal;

import gn0.a;
import gn0.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzdj {
    private Object zza;

    @NotNull
    private final a zzb = g.b(false, 1, (Object) null);

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zza(Object obj, @NotNull Continuation continuation) {
        zzdg zzdgVar;
        a aVar;
        if (continuation instanceof zzdg) {
            zzdgVar = (zzdg) continuation;
            int i = zzdgVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdgVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdgVar = new zzdg(this, continuation);
            }
        } else {
            zzdgVar = new zzdg(this, continuation);
        }
        Object obj2 = zzdgVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdgVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            aVar = this.zzb;
            zzdgVar.zze = (zzmc) obj;
            zzdgVar.zza = aVar;
            zzdgVar.zzd = 1;
            if (aVar.q((Object) null, zzdgVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) zzdgVar.zza;
            zzmc zzmcVar = zzdgVar.zze;
            ResultKt.throwOnFailure(obj2);
            aVar = aVar2;
            obj = zzmcVar;
        }
        try {
            return Boxing.boxBoolean(Intrinsics.areEqual(this.zza, obj));
        } finally {
            aVar.u((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zzb(@NotNull Object[] objArr, @NotNull Continuation continuation) {
        zzdh zzdhVar;
        a aVar;
        if (continuation instanceof zzdh) {
            zzdhVar = (zzdh) continuation;
            int i = zzdhVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdhVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdhVar = new zzdh(this, continuation);
            }
        } else {
            zzdhVar = new zzdh(this, continuation);
        }
        Object obj = zzdhVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdhVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.zzb;
            zzdhVar.zze = (zzmc[]) objArr;
            zzdhVar.zza = aVar;
            zzdhVar.zzd = 1;
            if (aVar.q((Object) null, zzdhVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) zzdhVar.zza;
            zzmc[] zzmcVarArr = zzdhVar.zze;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            objArr = zzmcVarArr;
        }
        try {
            return Boxing.boxBoolean(ArraysKt.contains(objArr, this.zza));
        } finally {
            aVar.u((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zzc(Object obj, @NotNull Continuation continuation) {
        zzdi zzdiVar;
        a aVar;
        if (continuation instanceof zzdi) {
            zzdiVar = (zzdi) continuation;
            int i = zzdiVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdiVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzdiVar = new zzdi(this, continuation);
            }
        } else {
            zzdiVar = new zzdi(this, continuation);
        }
        Object obj2 = zzdiVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdiVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            aVar = this.zzb;
            zzdiVar.zze = (zzmc) obj;
            zzdiVar.zza = aVar;
            zzdiVar.zzd = 1;
            if (aVar.q((Object) null, zzdiVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) zzdiVar.zza;
            zzmc zzmcVar = zzdiVar.zze;
            ResultKt.throwOnFailure(obj2);
            aVar = aVar2;
            obj = zzmcVar;
        }
        try {
            this.zza = obj;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }
}
