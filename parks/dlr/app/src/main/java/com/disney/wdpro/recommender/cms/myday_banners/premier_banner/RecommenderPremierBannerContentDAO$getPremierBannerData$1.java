package com.disney.wdpro.recommender.cms.myday_banners.premier_banner;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentDAO", f = "RecommenderPremierBannerContentDAO.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {18, 19}, m = "getPremierBannerData-0E7RQCE", n = {"productContentId", "$this$getPremierBannerData_0E7RQCE_u24lambda_u240", "isDayOf", "$i$a$-runCatching-RecommenderPremierBannerContentDAO$getPremierBannerData$2", "productContentId", "$this$getPremierBannerData_0E7RQCE_u24lambda_u240", "bannerData", "isDayOf", "$i$a$-runCatching-RecommenderPremierBannerContentDAO$getPremierBannerData$2"}, s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0"}, v = 1)
final class RecommenderPremierBannerContentDAO$getPremierBannerData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderPremierBannerContentDAO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderPremierBannerContentDAO$getPremierBannerData$1(RecommenderPremierBannerContentDAO recommenderPremierBannerContentDAO, Continuation<? super RecommenderPremierBannerContentDAO$getPremierBannerData$1> continuation) {
        super(continuation);
        this.this$0 = recommenderPremierBannerContentDAO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo16getPremierBannerData0E7RQCE = this.this$0.mo16getPremierBannerData0E7RQCE(null, false, this);
        return objMo16getPremierBannerData0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo16getPremierBannerData0E7RQCE : Result.box-impl(objMo16getPremierBannerData0E7RQCE);
    }
}
