package com.braze;

import com.braze.managers.e1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v extends SuspendLambda implements Function2 {
    public final /* synthetic */ Braze a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Braze braze, String str, Continuation continuation) {
        super(2, continuation);
        this.a = braze;
        this.b = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.a, this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new v(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(((e1) this.a.getUdm$android_sdk_base_release()).v.a(this.b));
    }
}
