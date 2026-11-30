package com.disney.wdpro.recommender.core.di.genie_day.recommended_activities;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.RecommenderPlanDataData;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes.GeniePassData;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerContentMapper;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerContentMapper;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerSectionContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContentMapper;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseBannerContent;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseMultiPassBannerContentMapper;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.RecommenderPrePurchaseBannerContent;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.RecommenderPrePurchaseBannerContentMapper;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAActivityContent;
import com.disney.wdpro.recommender.cms.recommended_activities.RecommenderRAContentMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH!¢\u0006\u0002\b\nJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH!¢\u0006\u0002\b\u0010J!\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00052\u0006\u0010\u0014\u001a\u00020\u0015H!¢\u0006\u0002\b\u0016J!\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00052\u0006\u0010\u001a\u001a\u00020\u001bH!¢\u0006\u0002\b\u001cJ!\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u00052\u0006\u0010 \u001a\u00020!H!¢\u0006\u0002\b\"J!\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020$0\u00052\u0006\u0010%\u001a\u00020&H!¢\u0006\u0002\b'¨\u0006("}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/recommended_activities/RecommenderGenieDayContentMappersModule;", "", "<init>", "()V", "provideRecommendedActivitiesContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentMapper$InputRecommendedActivities;", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAActivityContent;", "recommenderRAContentMapper", "Lcom/disney/wdpro/recommender/cms/recommended_activities/RecommenderRAContentMapper;", "provideRecommendedActivitiesContentMapper$recommender_lib_release", "provideRecommenderLLBundleBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper$InputLLBundleBanner;", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "recommenderLLBundleBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerContentMapper;", "provideRecommenderLLBundleBannerContentMapper$recommender_lib_release", "provideRecommenderPrePurchaseBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData;", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;", "recommenderMultiNotPurchasedContentMapper", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContentMapper;", "provideRecommenderPrePurchaseBannerContentMapper$recommender_lib_release", "provideRecommenderPremierBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper$InputPremierPassBanner;", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "recommenderPremierBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerContentMapper;", "provideRecommenderPremierBannerContentMapper$recommender_lib_release", "provideRecommenderPlanDataContentMapper", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "recommenderPlanDataContentMapper", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContentMapper;", "provideRecommenderPlanDataContentMapper$recommender_lib_release", "provideRecommenderPostPurchaseMultiPassBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;", "recommenderPostPurchaseMultiPassBannerContentMapper", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseMultiPassBannerContentMapper;", "provideRecommenderPostPurchaseMultiPassBannerContentMapper$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderGenieDayContentMappersModule {
    public static final int $stable = 0;

    @NotNull
    public abstract ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent> provideRecommendedActivitiesContentMapper$recommender_lib_release(@NotNull RecommenderRAContentMapper recommenderRAContentMapper);

    @NotNull
    public abstract ModelMapper<RecommenderLLBundleBannerContentMapper.InputLLBundleBanner, RecommenderLLBundleBannerSectionContent> provideRecommenderLLBundleBannerContentMapper$recommender_lib_release(@NotNull RecommenderLLBundleBannerContentMapper recommenderLLBundleBannerContentMapper);

    @NotNull
    public abstract ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent> provideRecommenderPlanDataContentMapper$recommender_lib_release(@NotNull RecommenderPlanDataContentMapper recommenderPlanDataContentMapper);

    @NotNull
    public abstract ModelMapper<GeniePassData, RecommenderPostPurchaseBannerContent> provideRecommenderPostPurchaseMultiPassBannerContentMapper$recommender_lib_release(@NotNull RecommenderPostPurchaseMultiPassBannerContentMapper recommenderPostPurchaseMultiPassBannerContentMapper);

    @NotNull
    public abstract ModelMapper<GeniePassData, RecommenderPrePurchaseBannerContent> provideRecommenderPrePurchaseBannerContentMapper$recommender_lib_release(@NotNull RecommenderPrePurchaseBannerContentMapper recommenderMultiNotPurchasedContentMapper);

    @NotNull
    public abstract ModelMapper<RecommenderPremierBannerContentMapper.InputPremierPassBanner, RecommenderPremierBannerSectionContent> provideRecommenderPremierBannerContentMapper$recommender_lib_release(@NotNull RecommenderPremierBannerContentMapper recommenderPremierBannerContentMapper);
}
