package com.disney.wdpro.recommender.core.manager.dashboard;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u0000 :2\u00020\u0001:\u0001:R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0005R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0005R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0005R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0005R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0005R\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u0014\u0010!\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0005R\u0014\u0010#\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u0014\u0010%\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0005R\u0014\u0010'\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0005R \u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010*X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0012\u0010-\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0005R\u0014\u0010/\u001a\u0004\u0018\u000100X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0005R\u001a\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u000106X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0010R \u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010*X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010,¨\u0006;À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModel;", "", "title", "", "getTitle", "()Ljava/lang/String;", "titleAccessibility", "getTitleAccessibility", "subtitle", "getSubtitle", "subtitleAccessibility", "getSubtitleAccessibility", "cards", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "getCards", "()Ljava/util/List;", "backgroundGradientStart", "getBackgroundGradientStart", "backgroundGradientEnd", "getBackgroundGradientEnd", "topBackgroundImageUrl", "getTopBackgroundImageUrl", "topBackgroundImageType", "getTopBackgroundImageType", "middleBackgroundImageUrl", "getMiddleBackgroundImageUrl", "middleBackgroundImageType", "getMiddleBackgroundImageType", "bottomBackgroundImageUrl", "getBottomBackgroundImageUrl", "bottomBackgroundImageType", "getBottomBackgroundImageType", "secondaryCTATitle", "getSecondaryCTATitle", "secondaryCTADeeplink", "getSecondaryCTADeeplink", "secondaryCTAAccessibilty", "getSecondaryCTAAccessibilty", "secondardCTAAnalytics", "getSecondardCTAAnalytics", "secondaryCTAAnalyticsData", "", "getSecondaryCTAAnalyticsData", "()Ljava/util/Map;", "minAppVersion", "getMinAppVersion", "darkMode", "", "getDarkMode", "()Ljava/lang/Boolean;", "cardStateAnalytics", "getCardStateAnalytics", "analyticsSListValues", "", "getAnalyticsSListValues", "analyticsListData", "getAnalyticsListData", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGenieNextPlanDataModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String GUEST_ENTITLEMENTS_ANALYTICS_KEY = "entitlements";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModel$Companion;", "", "<init>", "()V", "GUEST_ENTITLEMENTS_ANALYTICS_KEY", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String GUEST_ENTITLEMENTS_ANALYTICS_KEY = "entitlements";

        private Companion() {
        }
    }

    @Nullable
    Map<String, String> getAnalyticsListData();

    @Nullable
    List<String> getAnalyticsSListValues();

    @Nullable
    String getBackgroundGradientEnd();

    @Nullable
    String getBackgroundGradientStart();

    @Nullable
    String getBottomBackgroundImageType();

    @Nullable
    String getBottomBackgroundImageUrl();

    @Nullable
    String getCardStateAnalytics();

    @NotNull
    List<RecommenderGenieCardDataModel> getCards();

    @Nullable
    Boolean getDarkMode();

    @Nullable
    String getMiddleBackgroundImageType();

    @Nullable
    String getMiddleBackgroundImageUrl();

    @NotNull
    String getMinAppVersion();

    @Nullable
    String getSecondardCTAAnalytics();

    @Nullable
    String getSecondaryCTAAccessibilty();

    @Nullable
    Map<String, String> getSecondaryCTAAnalyticsData();

    @Nullable
    String getSecondaryCTADeeplink();

    @Nullable
    String getSecondaryCTATitle();

    @Nullable
    String getSubtitle();

    @Nullable
    String getSubtitleAccessibility();

    @Nullable
    String getTitle();

    @Nullable
    String getTitleAccessibility();

    @Nullable
    String getTopBackgroundImageType();

    @Nullable
    String getTopBackgroundImageUrl();
}
