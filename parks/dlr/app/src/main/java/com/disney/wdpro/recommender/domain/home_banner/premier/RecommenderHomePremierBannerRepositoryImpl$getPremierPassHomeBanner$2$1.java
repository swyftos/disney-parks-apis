package com.disney.wdpro.recommender.domain.home_banner.premier;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerRequest;
import com.disney.wdpro.recommender.services.model.GetPremierPassHomeBannerResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1", f = "RecommenderHomePremierBannerRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super RecommenderPremierPassHomeBannerDisplayData>, Object> {
    final /* synthetic */ GetPremierPassHomeBannerRequest $request;
    int label;
    final /* synthetic */ RecommenderHomePremierBannerRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1(RecommenderHomePremierBannerRepositoryImpl recommenderHomePremierBannerRepositoryImpl, GetPremierPassHomeBannerRequest getPremierPassHomeBannerRequest, Continuation<? super RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderHomePremierBannerRepositoryImpl;
        this.$request = getPremierPassHomeBannerRequest;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderHomePremierBannerRepositoryImpl$getPremierPassHomeBanner$2$1(this.this$0, this.$request, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    public final Object invokeSuspend(Object obj) throws j0 {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f0 f0VarPremierPassHomeBanner = this.this$0.recommenderGenieVASServiceApi.premierPassHomeBanner(this.$request);
        if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0VarPremierPassHomeBanner.d())) {
            RecommenderPremierPassHomeBannerServiceToDomainMapper recommenderPremierPassHomeBannerServiceToDomainMapper = this.this$0.premierPassMapper;
            Object objC = f0VarPremierPassHomeBanner.c();
            Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
            return recommenderPremierPassHomeBannerServiceToDomainMapper.map((GetPremierPassHomeBannerResponse) objC);
        }
        throw new j0(f0VarPremierPassHomeBanner.d(), "premier homeBanner service failed. StatusCode: " + f0VarPremierPassHomeBanner.d(), (Object) null);
    }

    public final Object invoke(p0 p0Var, Continuation<? super RecommenderPremierPassHomeBannerDisplayData> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
