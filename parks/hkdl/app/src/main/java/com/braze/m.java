package com.braze;

import com.braze.managers.e1;
import com.braze.models.FeatureFlag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m extends SuspendLambda implements Function2 {
    public final /* synthetic */ Braze a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Braze braze, String str, Continuation continuation) {
        super(2, continuation);
        this.a = braze;
        this.b = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.a, this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new m(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (((e1) this.a.getUdm$android_sdk_base_release()).n.G()) {
            return (FeatureFlag) CollectionsKt.firstOrNull(((e1) this.a.getUdm$android_sdk_base_release()).A.c(this.b));
        }
        return null;
    }
}
