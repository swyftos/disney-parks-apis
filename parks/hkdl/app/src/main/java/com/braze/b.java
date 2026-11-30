package com.braze;

import com.braze.managers.e1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends SuspendLambda implements Function2 {
    public final /* synthetic */ Braze a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Braze braze, Continuation continuation) {
        super(2, continuation);
        this.a = braze;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.a, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new b(this.a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (((e1) this.a.getUdm$android_sdk_base_release()).n.D()) {
            return ((e1) this.a.getUdm$android_sdk_base_release()).C.a(true);
        }
        return null;
    }
}
