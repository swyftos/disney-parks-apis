package com.braze.models.inappmessage;

import com.braze.events.internal.f0;
import com.braze.managers.h0;
import com.braze.managers.q;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends SuspendLambda implements Function2 {
    public final /* synthetic */ InAppMessageBase a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InAppMessageBase inAppMessageBase, Continuation continuation) {
        super(2, continuation);
        this.a = inAppMessageBase;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.a, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d(this.a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        h0 brazeManager;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.a.clickLogged.get() && (brazeManager = this.a.getBrazeManager()) != null) {
            com.braze.triggers.events.d dVar = new com.braze.triggers.events.d(this.a.getTriggerId());
            Intrinsics.checkNotNullParameter(dVar, "triggerEvent");
            ((q) brazeManager).d.b(new f0(dVar), f0.class);
        }
        return Unit.INSTANCE;
    }
}
