package com.disney.wdpro.virtualqueue.core.manager.dashboard;

import com.disney.wdpro.virtualqueue.themer.VQImageUrlType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VQUrlType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\"\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR\u0016\u0010 \u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000fR\u0016\u0010\"\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000fR\"\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0016\u0010&\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000fR\u0016\u0010(\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000fR\"\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001d¨\u0006,"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataModelImpl;", "Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataModel;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "<init>", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "hasValidData", "", "getHasValidData", "()Z", "dashboardBannerImageURL", "", "getDashboardBannerImageURL", "()Ljava/lang/String;", "dashboardTitle", "getDashboardTitle", "dashboardDetails", "getDashboardDetails", "dashboardPrimaryCtaTitle", "getDashboardPrimaryCtaTitle", "dashboardPrimaryCtaDeeplinkURL", "getDashboardPrimaryCtaDeeplinkURL", "dashboardPrimaryCtaAnalyticsActionName", "getDashboardPrimaryCtaAnalyticsActionName", "dashboardPrimaryCtaExtraAnalytics", "", "getDashboardPrimaryCtaExtraAnalytics", "()Ljava/util/Map;", "dashboardSecondaryCtaTitle", "getDashboardSecondaryCtaTitle", "dashboardSecondaryCtaDeeplinkURL", "getDashboardSecondaryCtaDeeplinkURL", "dashboardSecondaryCtaAnalyticsActionName", "getDashboardSecondaryCtaAnalyticsActionName", "dashboardSecondaryCtaExtraAnalytics", "getDashboardSecondaryCtaExtraAnalytics", "dashboardCtaDeeplinkURL", "getDashboardCtaDeeplinkURL", "dashboardCtaAnalyticsActionName", "getDashboardCtaAnalyticsActionName", "dashboardCtaExtraAnalytics", "getDashboardCtaExtraAnalytics", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueDashboardDataModelImpl implements VirtualQueueDashboardDataModel {
    public static final int $stable = 8;

    @Nullable
    private final String dashboardBannerImageURL;

    @Nullable
    private final String dashboardCtaAnalyticsActionName;

    @Nullable
    private final String dashboardCtaDeeplinkURL;

    @Nullable
    private final Map<String, String> dashboardCtaExtraAnalytics;

    @Nullable
    private final String dashboardDetails;

    @Nullable
    private final String dashboardPrimaryCtaAnalyticsActionName;

    @Nullable
    private final String dashboardPrimaryCtaDeeplinkURL;

    @Nullable
    private final Map<String, String> dashboardPrimaryCtaExtraAnalytics;

    @Nullable
    private final String dashboardPrimaryCtaTitle;

    @Nullable
    private final String dashboardSecondaryCtaAnalyticsActionName;

    @Nullable
    private final String dashboardSecondaryCtaDeeplinkURL;

    @Nullable
    private final Map<String, String> dashboardSecondaryCtaExtraAnalytics;

    @Nullable
    private final String dashboardSecondaryCtaTitle;

    @Nullable
    private final String dashboardTitle;
    private final boolean hasValidData;

    @Nullable
    private final VirtualQueueThemer vqThemer;

    /* JADX WARN: Illegal instructions before constructor call */
    public VirtualQueueDashboardDataModelImpl() {
        VirtualQueueThemer virtualQueueThemer = null;
        this(virtualQueueThemer, 1, virtualQueueThemer);
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardBannerImageURL() {
        return this.dashboardBannerImageURL;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardCtaAnalyticsActionName() {
        return this.dashboardCtaAnalyticsActionName;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardCtaDeeplinkURL() {
        return this.dashboardCtaDeeplinkURL;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public Map<String, String> getDashboardCtaExtraAnalytics() {
        return this.dashboardCtaExtraAnalytics;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardDetails() {
        return this.dashboardDetails;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardPrimaryCtaAnalyticsActionName() {
        return this.dashboardPrimaryCtaAnalyticsActionName;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardPrimaryCtaDeeplinkURL() {
        return this.dashboardPrimaryCtaDeeplinkURL;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public Map<String, String> getDashboardPrimaryCtaExtraAnalytics() {
        return this.dashboardPrimaryCtaExtraAnalytics;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardPrimaryCtaTitle() {
        return this.dashboardPrimaryCtaTitle;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardSecondaryCtaAnalyticsActionName() {
        return this.dashboardSecondaryCtaAnalyticsActionName;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardSecondaryCtaDeeplinkURL() {
        return this.dashboardSecondaryCtaDeeplinkURL;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public Map<String, String> getDashboardSecondaryCtaExtraAnalytics() {
        return this.dashboardSecondaryCtaExtraAnalytics;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardSecondaryCtaTitle() {
        return this.dashboardSecondaryCtaTitle;
    }

    @Override // com.disney.wdpro.virtualqueue.core.manager.dashboard.VirtualQueueDashboardDataModel
    @Nullable
    public String getDashboardTitle() {
        return this.dashboardTitle;
    }

    public final boolean getHasValidData() {
        return this.hasValidData;
    }

    @Nullable
    public final VirtualQueueThemer getVqThemer() {
        return this.vqThemer;
    }

    public VirtualQueueDashboardDataModelImpl(@Nullable VirtualQueueThemer virtualQueueThemer) {
        String dashboardDetails;
        String dashboardBannerImageURL;
        this.vqThemer = virtualQueueThemer;
        boolean z = false;
        if (virtualQueueThemer == null) {
            this.hasValidData = false;
            this.dashboardBannerImageURL = null;
            this.dashboardTitle = null;
            this.dashboardDetails = null;
            this.dashboardPrimaryCtaTitle = null;
            this.dashboardPrimaryCtaAnalyticsActionName = null;
            this.dashboardPrimaryCtaDeeplinkURL = null;
            this.dashboardPrimaryCtaExtraAnalytics = null;
            this.dashboardSecondaryCtaTitle = null;
            this.dashboardSecondaryCtaAnalyticsActionName = null;
            this.dashboardSecondaryCtaDeeplinkURL = null;
            this.dashboardSecondaryCtaExtraAnalytics = null;
            this.dashboardCtaAnalyticsActionName = null;
            this.dashboardCtaDeeplinkURL = null;
            this.dashboardCtaExtraAnalytics = null;
            return;
        }
        this.dashboardBannerImageURL = VirtualQueueThemer.getImageUrl$default(virtualQueueThemer, VQImageUrlType.DashboardBannerImageUrl, null, 2, null);
        this.dashboardTitle = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardTitle, null, false, 6, null);
        this.dashboardDetails = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardDetails, null, false, 6, null);
        String dashboardTitle = getDashboardTitle();
        if (dashboardTitle != null && dashboardTitle.length() != 0 && (dashboardDetails = getDashboardDetails()) != null && dashboardDetails.length() != 0 && (dashboardBannerImageURL = getDashboardBannerImageURL()) != null && dashboardBannerImageURL.length() != 0) {
            z = true;
        }
        this.hasValidData = z;
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "Dashboard"), TuplesKt.to("link.type", "Button | Content"), TuplesKt.to("page.detailname", getDashboardTitle())});
        this.dashboardPrimaryCtaTitle = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardPrimaryCtaTitle, null, false, 6, null);
        this.dashboardPrimaryCtaAnalyticsActionName = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardPrimaryCtaAnalyticsActionName, null, false, 6, null);
        this.dashboardPrimaryCtaDeeplinkURL = VirtualQueueThemer.getUrl$default(virtualQueueThemer, VQUrlType.DashboardPrimaryCtaDeeplinkUrl, null, 2, null);
        this.dashboardPrimaryCtaExtraAnalytics = mapMapOf;
        this.dashboardSecondaryCtaTitle = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardSecondaryCtaTitle, null, false, 6, null);
        this.dashboardSecondaryCtaAnalyticsActionName = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardSecondaryCtaAnalyticsActionName, null, false, 6, null);
        this.dashboardSecondaryCtaDeeplinkURL = VirtualQueueThemer.getUrl$default(virtualQueueThemer, VQUrlType.DashboardSecondaryCtaDeeplinkUrl, null, 2, null);
        this.dashboardSecondaryCtaExtraAnalytics = mapMapOf;
        Map<String, String> mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "Dashboard"), TuplesKt.to("link.type", "Content"), TuplesKt.to("page.detailname", getDashboardTitle())});
        this.dashboardCtaAnalyticsActionName = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.DashboardCtaAnalyticsActionName, null, false, 6, null);
        this.dashboardCtaDeeplinkURL = VirtualQueueThemer.getUrl$default(virtualQueueThemer, VQUrlType.DashboardCtaDeeplinkUrl, null, 2, null);
        this.dashboardCtaExtraAnalytics = mapMapOf2;
    }

    public /* synthetic */ VirtualQueueDashboardDataModelImpl(VirtualQueueThemer virtualQueueThemer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : virtualQueueThemer);
    }
}
