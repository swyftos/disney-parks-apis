package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u001a\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0005R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0005R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0005R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0005R\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u0014\u0010!\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005R\u0014\u0010#\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u0012\u0010%\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0005R\u0014\u0010'\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0005R\u0014\u0010)\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0005R\u0014\u0010+\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0005R\u0014\u0010-\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0005R\u001a\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0010R\u0014\u00101\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0005R\u0014\u00103\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0005R\u0014\u00105\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0005R\u0014\u00107\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0005R\u0014\u00109\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0005R\u0014\u0010;\u001a\u0004\u0018\u00010<X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010?\u001a\u0004\u0018\u00010@X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001a\u0010C\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010DX¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0010R\u0014\u0010G\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0005R\u0014\u0010I\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0005R\u0014\u0010K\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0005R\u0014\u0010M\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0005R \u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010PX¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010S\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0005R\u0014\u0010U\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010\u0005R\u0014\u0010W\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010\u0005R\u0014\u0010Y\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010\u0005R \u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010PX¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010RR\u0014\u0010]\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\u0005R\u0014\u0010_\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u0005R\u0014\u0010a\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010\u0005R\u0014\u0010c\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0005R \u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010PX¦\u0004¢\u0006\u0006\u001a\u0004\bf\u0010RR\u0014\u0010g\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u0005R\u0014\u0010i\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u0005R\u0014\u0010k\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u0005R\u0014\u0010m\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u0005R\u0014\u0010o\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0005R \u0010q\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010PX¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010RR\u0012\u0010s\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0005R\u0012\u0010u\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0005R\u0014\u0010w\u001a\u0004\u0018\u00010xX¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0012\u0010{\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u0005R\u0012\u0010}\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u0005R\u0015\u0010\u007f\u001a\u00030\u0080\u0001X¦\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001X¦\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0087\u0001À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "", "header", "", "getHeader", "()Ljava/lang/String;", "headerIcon", "getHeaderIcon", "title", "getTitle", "subtitle", "getSubtitle", RecommenderThemerConstants.DESCRIPTION, "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieDashboardCellCardItemDescription;", "getDescription", "()Ljava/util/List;", "rABullets", "getRABullets", "footerDescription", "getFooterDescription", "footerDescriptionIcon", "getFooterDescriptionIcon", "sectionTitle", "getSectionTitle", "sectionTitleAccessibility", "getSectionTitleAccessibility", "sectionFooterText", "getSectionFooterText", "sectionFooterIcon", "getSectionFooterIcon", "sectionFooterIconColor", "getSectionFooterIconColor", "sectionFooterIconBackgroundColor", "getSectionFooterIconBackgroundColor", "sectionFooterAccessibility", "getSectionFooterAccessibility", "planAccessibility", "getPlanAccessibility", "backgroundImageUrl", "getBackgroundImageUrl", "backgroundImageType", "getBackgroundImageType", "backgroundGradientStart", "getBackgroundGradientStart", "backgroundGradientEnd", "getBackgroundGradientEnd", "barGradientColors", "getBarGradientColors", "thumbnailUrl", "getThumbnailUrl", "thumbnailType", "getThumbnailType", "bigMediaUrl", "getBigMediaUrl", "bigMediaUrlAccessibility", "getBigMediaUrlAccessibility", "bigMediaType", "getBigMediaType", "bigMediaPosition", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieBigMediaPosition;", "getBigMediaPosition", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieBigMediaPosition;", "bigMediaRatio", "", "getBigMediaRatio", "()Ljava/lang/Float;", "footers", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieFooterDataModel;", "getFooters", "footerDescriptionIconBackgroundColor", "getFooterDescriptionIconBackgroundColor", "footerDescriptionIconColor", "getFooterDescriptionIconColor", "moduleDeepLink", "getModuleDeepLink", "moduleDeeplinkAnalyticsAction", "getModuleDeeplinkAnalyticsAction", "moduleDeeplinkAnalyticsData", "", "getModuleDeeplinkAnalyticsData", "()Ljava/util/Map;", "primaryCTATitle", "getPrimaryCTATitle", "primaryCTADeeplink", "getPrimaryCTADeeplink", "primaryCTAAccessibility", "getPrimaryCTAAccessibility", "primaryCTAAnalyticsAction", "getPrimaryCTAAnalyticsAction", "primaryCTAAnalyticsData", "getPrimaryCTAAnalyticsData", "secondaryCTATitle", "getSecondaryCTATitle", "secondaryCTADeeplink", "getSecondaryCTADeeplink", "secondaryCTAAccessibility", "getSecondaryCTAAccessibility", "secondaryCTAAnalyticsAction", "getSecondaryCTAAnalyticsAction", "secondaryCTAAnalyticsData", "getSecondaryCTAAnalyticsData", "footerCTABackgroundColor", "getFooterCTABackgroundColor", "footerCTATitle", "getFooterCTATitle", "footerCTADeeplink", "getFooterCTADeeplink", "footerCTAAccessibility", "getFooterCTAAccessibility", "footerCTAAnalyticsAction", "getFooterCTAAnalyticsAction", "footerCTAAnalyticsData", "getFooterCTAAnalyticsData", "cardId", "getCardId", "minAppVersion", "getMinAppVersion", "darkMode", "", "getDarkMode", "()Ljava/lang/Boolean;", "analyticsListValue", "getAnalyticsListValue", "dynamicModuleId", "getDynamicModuleId", "cardType", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieCardType;", "getCardType", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieCardType;", "uiRecommenderItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getUiRecommenderItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGenieCardDataModel {
    @NotNull
    String getAnalyticsListValue();

    @Nullable
    String getBackgroundGradientEnd();

    @Nullable
    String getBackgroundGradientStart();

    @Nullable
    String getBackgroundImageType();

    @Nullable
    String getBackgroundImageUrl();

    @Nullable
    List<String> getBarGradientColors();

    @Nullable
    GenieBigMediaPosition getBigMediaPosition();

    @Nullable
    Float getBigMediaRatio();

    @Nullable
    String getBigMediaType();

    @Nullable
    String getBigMediaUrl();

    @Nullable
    String getBigMediaUrlAccessibility();

    @NotNull
    String getCardId();

    @NotNull
    GenieCardType getCardType();

    @Nullable
    Boolean getDarkMode();

    @Nullable
    List<GenieDashboardCellCardItemDescription> getDescription();

    @NotNull
    String getDynamicModuleId();

    @Nullable
    String getFooterCTAAccessibility();

    @Nullable
    String getFooterCTAAnalyticsAction();

    @Nullable
    Map<String, String> getFooterCTAAnalyticsData();

    @Nullable
    String getFooterCTABackgroundColor();

    @Nullable
    String getFooterCTADeeplink();

    @Nullable
    String getFooterCTATitle();

    @Nullable
    String getFooterDescription();

    @Nullable
    String getFooterDescriptionIcon();

    @Nullable
    String getFooterDescriptionIconBackgroundColor();

    @Nullable
    String getFooterDescriptionIconColor();

    @Nullable
    List<RecommenderGenieFooterDataModel> getFooters();

    @Nullable
    String getHeader();

    @Nullable
    String getHeaderIcon();

    @NotNull
    String getMinAppVersion();

    @Nullable
    String getModuleDeepLink();

    @Nullable
    String getModuleDeeplinkAnalyticsAction();

    @Nullable
    Map<String, String> getModuleDeeplinkAnalyticsData();

    @NotNull
    String getPlanAccessibility();

    @Nullable
    String getPrimaryCTAAccessibility();

    @Nullable
    String getPrimaryCTAAnalyticsAction();

    @Nullable
    Map<String, String> getPrimaryCTAAnalyticsData();

    @Nullable
    String getPrimaryCTADeeplink();

    @Nullable
    String getPrimaryCTATitle();

    @Nullable
    List<String> getRABullets();

    @Nullable
    String getSecondaryCTAAccessibility();

    @Nullable
    String getSecondaryCTAAnalyticsAction();

    @Nullable
    Map<String, String> getSecondaryCTAAnalyticsData();

    @Nullable
    String getSecondaryCTADeeplink();

    @Nullable
    String getSecondaryCTATitle();

    @Nullable
    String getSectionFooterAccessibility();

    @Nullable
    String getSectionFooterIcon();

    @Nullable
    String getSectionFooterIconBackgroundColor();

    @Nullable
    String getSectionFooterIconColor();

    @Nullable
    String getSectionFooterText();

    @Nullable
    String getSectionTitle();

    @Nullable
    String getSectionTitleAccessibility();

    @Nullable
    String getSubtitle();

    @Nullable
    String getThumbnailType();

    @Nullable
    String getThumbnailUrl();

    @Nullable
    String getTitle();

    @Nullable
    UIRecommenderItem getUiRecommenderItem();
}
