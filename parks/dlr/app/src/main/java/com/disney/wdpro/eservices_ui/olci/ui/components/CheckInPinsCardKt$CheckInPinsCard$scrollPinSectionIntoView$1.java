package com.disney.wdpro.eservices_ui.olci.ui.components;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardKt$CheckInPinsCard$scrollPinSectionIntoView$1", f = "CheckInPinsCard.kt", i = {}, l = {75, 76}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInPinsCardKt$CheckInPinsCard$scrollPinSectionIntoView$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ m0.a $pinSectionBringIntoViewRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInPinsCardKt$CheckInPinsCard$scrollPinSectionIntoView$1(m0.a aVar, Continuation<? super CheckInPinsCardKt$CheckInPinsCard$scrollPinSectionIntoView$1> continuation) {
        super(2, continuation);
        this.$pinSectionBringIntoViewRequester = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInPinsCardKt$CheckInPinsCard$scrollPinSectionIntoView$1(this.$pinSectionBringIntoViewRequester, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (m0.a.a(r7, (h2.g) null, r6, 1, (java.lang.Object) null) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (kotlinx.coroutines.z0.b(250L, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        m0.a aVar = this.$pinSectionBringIntoViewRequester;
        this.label = 2;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
