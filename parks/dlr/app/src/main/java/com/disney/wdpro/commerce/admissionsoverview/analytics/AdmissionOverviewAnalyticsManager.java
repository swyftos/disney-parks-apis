package com.disney.wdpro.commerce.admissionsoverview.analytics;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commerce.admissionsoverview.analytics.manager.SpecialEventsBaseAnalyticsManager;
import com.disney.wdpro.commerce.admissionsoverview.utils.TextUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u00020\n2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/analytics/AdmissionOverviewAnalyticsManager;", "Lcom/disney/wdpro/commerce/admissionsoverview/analytics/manager/SpecialEventsBaseAnalyticsManager;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "", "userAffiliationList", "bannerList", "", "trackStateLanding", "(Ljava/util/List;Ljava/util/List;)V", "trackSeeAdditionalPricingAction", "()V", "ticketTitle", "trackSelectedTicketAction", "(Ljava/lang/String;)V", "bannerPromoTitle", "trackPromoBannerAction", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionOverviewAnalyticsManager extends SpecialEventsBaseAnalyticsManager {
    private static final String TAG = AdmissionOverviewAnalyticsManager.class.getSimpleName();

    /* JADX WARN: Illegal instructions before constructor call */
    public AdmissionOverviewAnalyticsManager(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        super(kVar, TrackStates.ADMISSIONS_OVERVIEW_LANDING_STEM, str);
    }

    public final void trackPromoBannerAction(@Nullable String bannerPromoTitle) {
        getAnalyticsHelper().b(TrackActions.SELECT_PROMO_ACTION, new i(false).d(AnalyticsContextData.INSTANCE.getLINK_CATEGORY_ADMISSIONS_OVERVIEW()).c(AnalyticsContextData.PROMO, bannerPromoTitle).f());
    }

    public final void trackSeeAdditionalPricingAction() {
        getAnalyticsHelper().b(TrackActions.SEE_ADDITIONAL_PRICING_ACTION, new i(false).d(AnalyticsContextData.INSTANCE.getLINK_CATEGORY_ADMISSIONS_OVERVIEW()).f());
    }

    public final void trackSelectedTicketAction(@Nullable String ticketTitle) {
        Intrinsics.checkNotNull(ticketTitle);
        String strReplace = new Regex(" ").replace(ticketTitle, "");
        i iVarD = new i(false).d(AnalyticsContextData.INSTANCE.getLINK_CATEGORY_ADMISSIONS_OVERVIEW());
        k analyticsHelper = getAnalyticsHelper();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(TrackActions.SELECT_TICKET_TYPE_ACTION, Arrays.copyOf(new Object[]{strReplace}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        analyticsHelper.b(str, iVarD.f());
    }

    public final void trackStateLanding(@Nullable List<String> userAffiliationList, @NotNull List<String> bannerList) {
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        getAnalyticsHelper().d(getPageStem(), getCallingPageName(), new i(false).d(AnalyticsContextData.INSTANCE.getSTORE_ENTRY()).c(AnalyticsContextData.PROMO, bannerList.isEmpty() ? " " : TextUtils.INSTANCE.appendWithSeparator(bannerList)).c(AnalyticsContextData.AFFILIATIONS, TextUtils.INSTANCE.appendWithSeparator(userAffiliationList)).f());
    }
}
