package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopass.services.model.DPLConsentEntitlements;
import com.disney.wdpro.photopasscommons.ext.m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/DPLConsentEntitlements;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/photopasscommons/ext/m;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractorImpl$getUserRestrictions$2$bipaConsentCall$1", f = "UserInteractorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class UserInteractorImpl$getUserRestrictions$2$bipaConsentCall$1 extends SuspendLambda implements Function2<p0, Continuation<? super m<? extends DPLConsentEntitlements>>, Object> {
    int label;
    final /* synthetic */ UserInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserInteractorImpl$getUserRestrictions$2$bipaConsentCall$1(UserInteractorImpl userInteractorImpl, Continuation<? super UserInteractorImpl$getUserRestrictions$2$bipaConsentCall$1> continuation) {
        super(2, continuation);
        this.this$0 = userInteractorImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInteractorImpl$getUserRestrictions$2$bipaConsentCall$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.bipaConsentManager.getDPLConsentAndEntitlements();
    }

    public final Object invoke(p0 p0Var, Continuation<? super m<DPLConsentEntitlements>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
