package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.support.views.h0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b?\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0004R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0004R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0004R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0004R\u0016\u0010!\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0004R\u0016\u0010#\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0004R\u0016\u0010%\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0004R\u0016\u0010'\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0004R\u0016\u0010)\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0004R\u0016\u0010+\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0004R\u0016\u0010-\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0004R\u0016\u0010/\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0004R\u0016\u00101\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0004R\u0016\u00103\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0004R\u0016\u00105\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0004R\u0016\u00107\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0004R\u0016\u00109\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0004R\u0016\u0010;\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0004R\u0016\u0010=\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0004R\u0016\u0010?\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0004R\u0016\u0010A\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0004R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010G\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0004R\u0016\u0010I\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0004R\u0016\u0010K\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0004R\u0014\u0010O\u001a\u00020L8&X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0004R\u0016\u0010S\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0004R\u0014\u0010U\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0004¨\u0006VÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModel;", "", "", "getHeader", "()Ljava/lang/String;", "header", "getTitle", "title", "getSubtitle", "subtitle", "getDescription", RecommenderThemerConstants.DESCRIPTION, "getFirstLineDescription", "firstLineDescription", "getFirstLineBoldDescription", "firstLineBoldDescription", "getFirstLineDescriptionAccessibility", "firstLineDescriptionAccessibility", "getSecondLineDescription", "secondLineDescription", "getSecondLineBoldDescription", "secondLineBoldDescription", "getSecondLineDescriptionAccessibility", "secondLineDescriptionAccessibility", "getHeaderIconId", "headerIconId", "getHeaderIconAccessibility", "headerIconAccessibility", "getDescriptionIconId", "descriptionIconId", "getDescriptionIconAccessibility", "descriptionIconAccessibility", "getDisclaimerIconId", "disclaimerIconId", "getDisclaimerIconAccessbility", "disclaimerIconAccessbility", "getDiscaimer", "discaimer", "getDisclaimerBold", "disclaimerBold", "getImageBannerUrl", "imageBannerUrl", "getTitleImageUrl", "titleImageUrl", "getBackgroundGradientStart", "backgroundGradientStart", "getBackgroundGradientEnd", "backgroundGradientEnd", "getBackgroundImageUrl", "backgroundImageUrl", "getPrimaryCTATitle", "primaryCTATitle", "getPrimaryCTADeeplink", "primaryCTADeeplink", "getPrimaryCTAAccessibility", "primaryCTAAccessibility", "getPrimaryCTAAnalytics", "primaryCTAAnalytics", "getSecondaryCTATitle", "secondaryCTATitle", "getSecondaryCTADeeplink", "secondaryCTADeeplink", "getSecondaryCTAAccessibility", "secondaryCTAAccessibility", "getSecondaryCTAAnalytics", "secondaryCTAAnalytics", "Lcom/disney/wdpro/support/views/h0;", "getSecondaryCTAStyle", "()Lcom/disney/wdpro/support/views/h0;", "secondaryCTAStyle", "getModuleAnalytics", "moduleAnalytics", "getProgressBarLottieURL", "progressBarLottieURL", "getProgressBarLottieAccessibility", "progressBarLottieAccessibility", "Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardRecommenderVirtualQueueTemplateId;", "getTemplateId", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardRecommenderVirtualQueueTemplateId;", "templateId", "getCardStateAnalytics", "cardStateAnalytics", "getModuleContextAnalytics", "moduleContextAnalytics", "getAnalyticsListValue", "analyticsListValue", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderVirtualQueueDashboardDataModel {
    @NotNull
    String getAnalyticsListValue();

    @Nullable
    String getBackgroundGradientEnd();

    @Nullable
    String getBackgroundGradientStart();

    @Nullable
    String getBackgroundImageUrl();

    @NotNull
    String getCardStateAnalytics();

    @Nullable
    String getDescription();

    @Nullable
    String getDescriptionIconAccessibility();

    @Nullable
    String getDescriptionIconId();

    @Nullable
    String getDiscaimer();

    @Nullable
    String getDisclaimerBold();

    @Nullable
    String getDisclaimerIconAccessbility();

    @Nullable
    String getDisclaimerIconId();

    @Nullable
    String getFirstLineBoldDescription();

    @Nullable
    String getFirstLineDescription();

    @Nullable
    String getFirstLineDescriptionAccessibility();

    @Nullable
    String getHeader();

    @Nullable
    String getHeaderIconAccessibility();

    @Nullable
    String getHeaderIconId();

    @Nullable
    String getImageBannerUrl();

    @Nullable
    String getModuleAnalytics();

    @Nullable
    String getModuleContextAnalytics();

    @Nullable
    String getPrimaryCTAAccessibility();

    @Nullable
    String getPrimaryCTAAnalytics();

    @Nullable
    String getPrimaryCTADeeplink();

    @Nullable
    String getPrimaryCTATitle();

    @Nullable
    String getProgressBarLottieAccessibility();

    @Nullable
    String getProgressBarLottieURL();

    @Nullable
    String getSecondLineBoldDescription();

    @Nullable
    String getSecondLineDescription();

    @Nullable
    String getSecondLineDescriptionAccessibility();

    @Nullable
    String getSecondaryCTAAccessibility();

    @Nullable
    String getSecondaryCTAAnalytics();

    @Nullable
    String getSecondaryCTADeeplink();

    @NotNull
    h0 getSecondaryCTAStyle();

    @Nullable
    String getSecondaryCTATitle();

    @Nullable
    String getSubtitle();

    @NotNull
    DashboardRecommenderVirtualQueueTemplateId getTemplateId();

    @NotNull
    String getTitle();

    @Nullable
    String getTitleImageUrl();
}
