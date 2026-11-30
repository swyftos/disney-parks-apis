package com.disney.wdpro.recommender.domain.home_banner;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.services.model.GetMultiPassHomeBannerRequestV3;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1", f = "RecommenderMultiPassHomeBannerRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super RecommenderMultiPassHomeBannerDisplayData>, Object> {
    final /* synthetic */ GetMultiPassHomeBannerRequestV3 $request;
    int label;
    final /* synthetic */ RecommenderMultiPassHomeBannerRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1(RecommenderMultiPassHomeBannerRepositoryImpl recommenderMultiPassHomeBannerRepositoryImpl, GetMultiPassHomeBannerRequestV3 getMultiPassHomeBannerRequestV3, Continuation<? super RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderMultiPassHomeBannerRepositoryImpl;
        this.$request = getMultiPassHomeBannerRequestV3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderMultiPassHomeBannerRepositoryImpl$getMultiPassHomeBanner$2$1(this.this$0, this.$request, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.j0 */
    public final Object invokeSuspend(Object obj) throws j0 {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f0 f0VarMultiPassHomeBannerV3 = this.this$0.recommenderGenieVASServiceApi.multiPassHomeBannerV3(this.$request);
        if (com.disney.wdpro.ma.support.core.result.ResultKt.isSuccess2XX(f0VarMultiPassHomeBannerV3.d())) {
            ModelMapper modelMapper = this.this$0.mapper;
            Object objC = f0VarMultiPassHomeBannerV3.c();
            Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
            return modelMapper.map(objC);
        }
        throw new j0(f0VarMultiPassHomeBannerV3.d(), "multi pass homeBanner service failed. StatusCode: " + f0VarMultiPassHomeBannerV3.d(), (Object) null);
    }

    public final Object invoke(p0 p0Var, Continuation<? super RecommenderMultiPassHomeBannerDisplayData> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
