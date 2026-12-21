package com.twilio.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: InternalUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.util.InternalUtilsKt", f = "InternalUtils.kt", i = {}, l = {55, 128}, m = "await-8Mi8wO0", n = {}, s = {})
final class InternalUtilsKt$await$1<T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    InternalUtilsKt$await$1(Continuation<? super InternalUtilsKt$await$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return InternalUtilsKt.m2359await8Mi8wO0(null, 0L, this);
    }
}
