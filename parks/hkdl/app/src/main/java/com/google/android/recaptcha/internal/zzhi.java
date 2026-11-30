package com.google.android.recaptcha.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzhi extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;

    zzhi(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return zzhj.zzb(null, null, this);
    }
}
