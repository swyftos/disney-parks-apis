package com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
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
@DebugMetadata(c = "com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentDAO", f = "RecommenderLLBundleBannerContentDAO.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_RESORT, 66, 74}, m = "getLLBundleBannerData-yxL6bBk", n = {RecommenderThemerConstants.TYPE, "facilityId", "productContentId", "$this$getLLBundleBannerData_yxL6bBk_u24lambda_u240", "isDayOf", "$i$a$-runCatching-RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$2", RecommenderThemerConstants.TYPE, "facilityId", "productContentId", "$this$getLLBundleBannerData_yxL6bBk_u24lambda_u240", "multiPass", "bannerData", "banners", "halfStack", "cta", "bannerHeader", "rearrangedBanners", "rearrangedHalfStack", "rearrangedBannerHeader", "facilityObjects", "isDayOf", "$i$a$-runCatching-RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$2", RecommenderThemerConstants.TYPE, "facilityId", "productContentId", "$this$getLLBundleBannerData_yxL6bBk_u24lambda_u240", "multiPass", "bannerData", "banners", "halfStack", "cta", "bannerHeader", "rearrangedBanners", "rearrangedHalfStack", "rearrangedBannerHeader", "facilityObjects", "isDayOf", "$i$a$-runCatching-RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$2"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "Z$0", "I$0"}, v = 1)
final class RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderLLBundleBannerContentDAO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1(RecommenderLLBundleBannerContentDAO recommenderLLBundleBannerContentDAO, Continuation<? super RecommenderLLBundleBannerContentDAO$getLLBundleBannerData$1> continuation) {
        super(continuation);
        this.this$0 = recommenderLLBundleBannerContentDAO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo13getLLBundleBannerDatayxL6bBk = this.this$0.mo13getLLBundleBannerDatayxL6bBk(null, null, null, false, this);
        return objMo13getLLBundleBannerDatayxL6bBk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo13getLLBundleBannerDatayxL6bBk : Result.box-impl(objMo13getLLBundleBannerDatayxL6bBk);
    }
}
