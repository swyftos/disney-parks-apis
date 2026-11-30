package com.disney.wdpro.mmdp.partyselection.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.affiliations.MmdpAnalyticsAffiliationsMapper;
import com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTrackerImpl;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpBasePartySelectionAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/partyselection/analytics/MmdpPartySelectionAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/error/MmdpUiErrorsAnalyticsTrackerImpl;", "", "callingClass", "Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;", "mapAnalyticsAffiliations", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "bannerMessagesDataSource", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;Lcom/disney/wdpro/analytics/k;)V", "action", "", "simpleTrackAction", "(Ljava/lang/String;)V", "trackChangeThemeAction", "()V", "trackGuestSelectionAction", "getPageName", "()Ljava/lang/String;", "Ljava/lang/String;", "getCallingClass", "Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;", "getMapAnalyticsAffiliations", "()Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpAnalyticsAffiliationsMapper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;", "getLinkCategory", "()Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;", "linkCategory", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpBasePartySelectionAnalyticsHelper extends MmdpUiErrorsAnalyticsTrackerImpl implements MmdpPartySelectionAnalyticsHelper {

    @NotNull
    private final String callingClass;

    @NotNull
    private final MmdpAnalyticsAffiliationsMapper mapAnalyticsAffiliations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpBasePartySelectionAnalyticsHelper(@NotNull String str, @NotNull MmdpAnalyticsAffiliationsMapper mmdpAnalyticsAffiliationsMapper, @NotNull BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, @NotNull k kVar) {
        super(bannerMessagesDataSource, kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(mmdpAnalyticsAffiliationsMapper, "mapAnalyticsAffiliations");
        Intrinsics.checkNotNullParameter(bannerMessagesDataSource, "bannerMessagesDataSource");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.mapAnalyticsAffiliations = mmdpAnalyticsAffiliationsMapper;
    }

    private final void simpleTrackAction(String action) {
        getAnalyticsHelper().b(action, getDefaultAnalyticsMap(getLinkCategory()));
    }

    @NotNull
    protected final String getCallingClass() {
        return this.callingClass;
    }

    @NotNull
    public abstract MmdpBaseAnalytics.DigitalPassLinkCategory getLinkCategory();

    @NotNull
    protected final MmdpAnalyticsAffiliationsMapper getMapAnalyticsAffiliations() {
        return this.mapAnalyticsAffiliations;
    }

    @Override // com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTrackerImpl
    @NotNull
    protected String getPageName() {
        return "SelectGuests";
    }

    @Override // com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper
    public void trackChangeThemeAction() {
        simpleTrackAction("SelectGuest_ChangeDesign");
    }

    @Override // com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper
    public void trackGuestSelectionAction() {
        simpleTrackAction("SelectGuest_Select");
    }
}
