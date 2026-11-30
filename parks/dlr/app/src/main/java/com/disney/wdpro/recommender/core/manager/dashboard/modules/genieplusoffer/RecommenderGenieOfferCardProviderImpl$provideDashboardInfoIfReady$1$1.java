package com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProviderImpl$provideDashboardInfoIfReady$1$1", f = "RecommenderGenieOfferCardProviderImpl.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderGenieOfferCardProviderImpl$provideDashboardInfoIfReady$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecommenderGenieOfferCardListener $this_apply;
    int label;
    final /* synthetic */ RecommenderGenieOfferCardProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderGenieOfferCardProviderImpl$provideDashboardInfoIfReady$1$1(RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl, RecommenderGenieOfferCardListener recommenderGenieOfferCardListener, Continuation<? super RecommenderGenieOfferCardProviderImpl$provideDashboardInfoIfReady$1$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderGenieOfferCardProviderImpl;
        this.$this_apply = recommenderGenieOfferCardListener;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderGenieOfferCardProviderImpl$provideDashboardInfoIfReady$1$1(this.this$0, this.$this_apply, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.retrievedDashboardDocuments = false;
            RecommenderGenieOfferCardProviderImpl recommenderGenieOfferCardProviderImpl = this.this$0;
            RecommenderGenieOfferCardListener recommenderGenieOfferCardListener = this.$this_apply;
            this.label = 1;
            if (recommenderGenieOfferCardProviderImpl.provideDashboardInfo(recommenderGenieOfferCardListener, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
