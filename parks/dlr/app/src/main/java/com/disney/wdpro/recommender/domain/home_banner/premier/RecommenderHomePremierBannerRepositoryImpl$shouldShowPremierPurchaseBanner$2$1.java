package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.recommender.services.model.GetPremierPassAvailabilityDatesResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1", f = "RecommenderHomePremierBannerRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ RecommenderHomePremierBannerRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1(RecommenderHomePremierBannerRepositoryImpl recommenderHomePremierBannerRepositoryImpl, Continuation<? super RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderHomePremierBannerRepositoryImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderHomePremierBannerRepositoryImpl$shouldShowPremierPurchaseBanner$2$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean zIsAvailable;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f0 premierPassAvailability = this.this$0.recommenderGenieVASServiceApi.getPremierPassAvailability();
        if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(premierPassAvailability.d())) {
            RecommenderHomePremierBannerServiceToDomainMapper recommenderHomePremierBannerServiceToDomainMapper = this.this$0.mapper;
            Object objC = premierPassAvailability.c();
            Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
            zIsAvailable = recommenderHomePremierBannerServiceToDomainMapper.map((GetPremierPassAvailabilityDatesResponse) objC).isAvailable();
        } else {
            zIsAvailable = true;
        }
        return Boxing.boxBoolean(zIsAvailable);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
