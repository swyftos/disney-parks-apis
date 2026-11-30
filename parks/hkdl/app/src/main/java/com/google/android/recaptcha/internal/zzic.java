package com.google.android.recaptcha.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzic extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzif zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzic(zzif zzifVar, Continuation continuation) {
        super(continuation);
        this.zzb = zzifVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return zzif.zzc(this.zzb, null, null, this);
    }
}
