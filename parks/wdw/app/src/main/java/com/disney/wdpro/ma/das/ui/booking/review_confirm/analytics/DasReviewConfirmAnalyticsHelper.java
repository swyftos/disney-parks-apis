package com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.maps.DasReviewConfirmActionContextMap;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.maps.DasReviewConfirmImportantDetailsContextMap;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.maps.DasReviewConfirmScreenLoadContextMap;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.maps.DasReviewConfirmStateLoadContextMap;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.analytics.maps.DasReviewConfirmViewPartyContextMap;
import com.disney.wdpro.ma.das.ui.common.analytics.DasCommonAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0010J-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/analytics/DasReviewConfirmAnalyticsHelper;", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "attractionName", _UrlKt.FRAGMENT_ENCODE_SET, "partySize", "entityType", "onesourceId", DasCommonAnalyticsConstants.KEY_LOCATION, _UrlKt.FRAGMENT_ENCODE_SET, "trackStateScreenLoad", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionSeeImportantDetails", "(Ljava/lang/String;Ljava/lang/String;)V", _UrlKt.FRAGMENT_ENCODE_SET, "isExpanded", "trackActionPartyExpandCollapse", "(ZLjava/lang/String;Ljava/lang/String;)V", DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, "trackActionConfirm", "trackStateConfirmStateLoad", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "trackActionViewMyPlans", "()V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasReviewConfirmAnalyticsHelper {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Inject
    public DasReviewConfirmAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    public final void trackActionConfirm(@NotNull String attractionName, int partySize, @NotNull String entityType, @NotNull String onesourceid, @NotNull String location) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(onesourceid, DasCommonAnalyticsConstants.KEY_ONE_SOURCE_ID);
        Intrinsics.checkNotNullParameter(location, DasCommonAnalyticsConstants.KEY_LOCATION);
        this.analyticsHelper.b(DasReviewConfirmAnalyticsConstants.ACTION_REVIEW_CONFIRM, new DasReviewConfirmActionContextMap(partySize, attractionName, entityType, onesourceid, location).build());
    }

    public final void trackActionPartyExpandCollapse(boolean isExpanded, @NotNull String attractionName, @NotNull String onesourceId) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(onesourceId, "onesourceId");
        this.analyticsHelper.b(isExpanded ? DasReviewConfirmAnalyticsConstants.ACTION_REVIEW_CONFIRM_VIEW_PARTY_EXPAND : DasReviewConfirmAnalyticsConstants.ACTION_REVIEW_CONFIRM_VIEW_PARTY_COLLAPSE, new DasReviewConfirmViewPartyContextMap(attractionName, onesourceId).build());
    }

    public final void trackActionSeeImportantDetails(@NotNull String attractionName, @NotNull String onesourceId) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(onesourceId, "onesourceId");
        this.analyticsHelper.b(DasReviewConfirmAnalyticsConstants.ACTION_REVIEW_CONFIRM_IMPORTANT_DETAILS, new DasReviewConfirmImportantDetailsContextMap(attractionName, onesourceId).build());
    }

    public final void trackActionViewMyPlans() {
        this.analyticsHelper.b(DasReviewConfirmAnalyticsConstants.ACTION_VIEW_MY_PLANS, MapsKt.mapOf(TuplesKt.to(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY)));
    }

    public final void trackStateConfirmStateLoad(@NotNull String attractionName, int partySize, @NotNull String entityType, @NotNull String location) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(location, DasCommonAnalyticsConstants.KEY_LOCATION);
        this.analyticsHelper.d(DasReviewConfirmAnalyticsConstants.VALUE_REVIEW_CONFIRMATION_STATE_NAME, this.callingClass, new DasReviewConfirmStateLoadContextMap(partySize, attractionName, entityType, location).build());
    }

    public final void trackStateScreenLoad(@NotNull String attractionName, int partySize, @NotNull String entityType, @NotNull String onesourceId, @NotNull String location) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(onesourceId, "onesourceId");
        Intrinsics.checkNotNullParameter(location, DasCommonAnalyticsConstants.KEY_LOCATION);
        this.analyticsHelper.d(DasReviewConfirmAnalyticsConstants.VALUE_REVIEW_CONFIRM_PAGE_NAME, this.callingClass, new DasReviewConfirmScreenLoadContextMap(partySize, attractionName, entityType, onesourceId, location).build());
    }
}
