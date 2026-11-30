package com.disney.wdpro.commerce.admissionsoverview.analytics.manager;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0013\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/analytics/manager/SpecialEventsBaseAnalyticsManager;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "pageStem", CheckoutConstants.ANALYTICS_COMMERCE_CALLING_PAGE_NAME_KEY, "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;Ljava/lang/String;)V", "buildProductStringBasic$admissions_overview_commerce_ui_release", "()Ljava/lang/String;", "buildProductStringBasic", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/analytics/k;)V", "Ljava/lang/String;", "getPageStem$admissions_overview_commerce_ui_release", "getCallingPageName$admissions_overview_commerce_ui_release", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SpecialEventsBaseAnalyticsManager {

    @NotNull
    private k analyticsHelper;

    @NotNull
    private final String callingPageName;

    @NotNull
    private final String pageStem;

    public SpecialEventsBaseAnalyticsManager(@NotNull k kVar, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "pageStem");
        Intrinsics.checkNotNullParameter(str2, CheckoutConstants.ANALYTICS_COMMERCE_CALLING_PAGE_NAME_KEY);
        this.analyticsHelper = kVar;
        this.pageStem = str;
        this.callingPageName = str2;
    }

    @NotNull
    public final String buildProductStringBasic$admissions_overview_commerce_ui_release() {
        String str = AdmissionOverviewConstants.PRODUCT_STRING_JOINER_TIX + AdmissionOverviewConstants.PRODUCT_STRING_SPECIAL_EVENTS_LABEL + ";1;" + BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: getAnalyticsHelper$admissions_overview_commerce_ui_release, reason: from getter */
    public final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    /* JADX INFO: renamed from: getCallingPageName$admissions_overview_commerce_ui_release, reason: from getter */
    public final String getCallingPageName() {
        return this.callingPageName;
    }

    @NotNull
    /* JADX INFO: renamed from: getPageStem$admissions_overview_commerce_ui_release, reason: from getter */
    public final String getPageStem() {
        return this.pageStem;
    }

    public final void setAnalyticsHelper$admissions_overview_commerce_ui_release(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }
}
