package com.disney.wdpro.virtualqueue.core.manager.dashboard;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R \u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R \u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R \u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0013¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataModel;", "", "dashboardBannerImageURL", "", "getDashboardBannerImageURL", "()Ljava/lang/String;", "dashboardTitle", "getDashboardTitle", "dashboardDetails", "getDashboardDetails", "dashboardPrimaryCtaTitle", "getDashboardPrimaryCtaTitle", "dashboardPrimaryCtaDeeplinkURL", "getDashboardPrimaryCtaDeeplinkURL", "dashboardPrimaryCtaAnalyticsActionName", "getDashboardPrimaryCtaAnalyticsActionName", "dashboardPrimaryCtaExtraAnalytics", "", "getDashboardPrimaryCtaExtraAnalytics", "()Ljava/util/Map;", "dashboardSecondaryCtaTitle", "getDashboardSecondaryCtaTitle", "dashboardSecondaryCtaDeeplinkURL", "getDashboardSecondaryCtaDeeplinkURL", "dashboardSecondaryCtaAnalyticsActionName", "getDashboardSecondaryCtaAnalyticsActionName", "dashboardSecondaryCtaExtraAnalytics", "getDashboardSecondaryCtaExtraAnalytics", "dashboardCtaDeeplinkURL", "getDashboardCtaDeeplinkURL", "dashboardCtaAnalyticsActionName", "getDashboardCtaAnalyticsActionName", "dashboardCtaExtraAnalytics", "getDashboardCtaExtraAnalytics", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VirtualQueueDashboardDataModel {
    @Nullable
    String getDashboardBannerImageURL();

    @Nullable
    String getDashboardCtaAnalyticsActionName();

    @Nullable
    String getDashboardCtaDeeplinkURL();

    @Nullable
    Map<String, String> getDashboardCtaExtraAnalytics();

    @Nullable
    String getDashboardDetails();

    @Nullable
    String getDashboardPrimaryCtaAnalyticsActionName();

    @Nullable
    String getDashboardPrimaryCtaDeeplinkURL();

    @Nullable
    Map<String, String> getDashboardPrimaryCtaExtraAnalytics();

    @Nullable
    String getDashboardPrimaryCtaTitle();

    @Nullable
    String getDashboardSecondaryCtaAnalyticsActionName();

    @Nullable
    String getDashboardSecondaryCtaDeeplinkURL();

    @Nullable
    Map<String, String> getDashboardSecondaryCtaExtraAnalytics();

    @Nullable
    String getDashboardSecondaryCtaTitle();

    @Nullable
    String getDashboardTitle();
}
