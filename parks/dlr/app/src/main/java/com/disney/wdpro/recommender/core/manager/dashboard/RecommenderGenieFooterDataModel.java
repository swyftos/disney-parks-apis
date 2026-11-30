package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R \u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R \u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0014\u0010$\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0014\u0010&\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0005R\u0014\u0010(\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0005R \u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0017¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieFooterDataModel;", "", RecommenderThemerConstants.DESCRIPTION, "", "getDescription", "()Ljava/lang/String;", "descriptionIcon", "getDescriptionIcon", "descriptionAccessibility", "getDescriptionAccessibility", "descriptionIconBackgroundColor", "getDescriptionIconBackgroundColor", "descriptionIconColor", "getDescriptionIconColor", "backgroundColor", "getBackgroundColor", "ctaDeeplink", "getCtaDeeplink", "ctaAnalyticsAction", "getCtaAnalyticsAction", "ctaAnalyticsData", "", "getCtaAnalyticsData", "()Ljava/util/Map;", "primaryCtaTitle", "getPrimaryCtaTitle", "primaryCtaDeeplink", "getPrimaryCtaDeeplink", "primaryCtaAccessibility", "getPrimaryCtaAccessibility", "primaryCtaAnalyticsAction", "getPrimaryCtaAnalyticsAction", "primaryCtaAnalyticsData", "getPrimaryCtaAnalyticsData", "secondaryCtaTitle", "getSecondaryCtaTitle", "secondaryCtaDeeplink", "getSecondaryCtaDeeplink", "secondaryCtaAccessibility", "getSecondaryCtaAccessibility", "secondaryCtaAnalyticsAction", "getSecondaryCtaAnalyticsAction", "secondaryCtaAnalyticsData", "getSecondaryCtaAnalyticsData", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGenieFooterDataModel {
    @Nullable
    String getBackgroundColor();

    @Nullable
    String getCtaAnalyticsAction();

    @Nullable
    Map<String, String> getCtaAnalyticsData();

    @Nullable
    String getCtaDeeplink();

    @Nullable
    String getDescription();

    @Nullable
    String getDescriptionAccessibility();

    @Nullable
    String getDescriptionIcon();

    @Nullable
    String getDescriptionIconBackgroundColor();

    @Nullable
    String getDescriptionIconColor();

    @Nullable
    String getPrimaryCtaAccessibility();

    @Nullable
    String getPrimaryCtaAnalyticsAction();

    @Nullable
    Map<String, String> getPrimaryCtaAnalyticsData();

    @Nullable
    String getPrimaryCtaDeeplink();

    @Nullable
    String getPrimaryCtaTitle();

    @Nullable
    String getSecondaryCtaAccessibility();

    @Nullable
    String getSecondaryCtaAnalyticsAction();

    @Nullable
    Map<String, String> getSecondaryCtaAnalyticsData();

    @Nullable
    String getSecondaryCtaDeeplink();

    @Nullable
    String getSecondaryCtaTitle();
}
