package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final /* synthetic */ class zzfw extends FunctionReferenceImpl implements Function1 {
    zzfw(Object obj) {
        super(1, obj, zzgb.class, "isRetriable", "isRetriable(Ljava/lang/Exception;)Z", 0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(zzgb.zzo((zzgb) ((CallableReference) this).receiver, (Exception) obj));
    }
}
