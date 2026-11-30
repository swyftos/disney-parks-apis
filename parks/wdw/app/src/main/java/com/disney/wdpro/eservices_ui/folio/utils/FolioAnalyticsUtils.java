package com.disney.wdpro.eservices_ui.folio.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0012¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0012¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "getReservationNights", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/lang/String;", "getReservationStatus", "", "getAssetViewWindow", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)I", "", "trackFolioDetails", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "trackCallGuestServices", "()V", "trackFolioDetailDismissButton", "trackFolioDetailBackButton", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FolioAnalyticsUtils {

    @NotNull
    private static final String ACCOUNT_SUMMARY_ANALYTICS_STATE = "content/myplans/detail/resort/accountsummary";

    @NotNull
    private static final String BACK_ACTION = "Back";

    @NotNull
    private static final String CALL_GUEST_SERVICES_ACTION = "Call";

    @NotNull
    private static final String CONFIRMATION_KEY = "confirmation";

    @NotNull
    private static final String CURRENT_STATUS = "Current";

    @NotNull
    private static final String DISMISS_ACTION = "Dismiss";

    @NotNull
    private static final String LENGTH_OF_STAY_KEY = "lengthofstay";

    @NotNull
    private static final String LINK_CATEGORY_FOLIO_DETAIL = "ResortDetailFolio";

    @NotNull
    private static final String LINK_CATEGORY_KEY = "Link.category";

    @NotNull
    private static final String ONE_SOURCE_ID_KEY = "onesourceid";

    @NotNull
    private static final String PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    private static final String POST_STATUS = "Post";

    @NotNull
    private static final String PRE_STATUS = "Pre";

    @NotNull
    private static final String PRODUCTS_KEY = "&&products";

    @NotNull
    private static final String PRODUCT_TEMPLATE = "res;%s;%s;0.00;;eVar15=%s|eVar16=%s:%sA:%sC:%sI:%sS|eVar17=%s|eVar18=%s|eVar19=%s";

    @NotNull
    private static final String RESERVATION_STATUS = "status";

    @NotNull
    private static final String SEARCH_DATE_KEY = "search.date";

    @NotNull
    private static final String SEARCH_WINDOW_DAYS_KEY = "search.windowdays";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final x time;

    @Inject
    public FolioAnalyticsUtils(@NotNull k kVar, @NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
    }

    private int getAssetViewWindow(ResortItem resortItem) {
        return (int) this.dateTimeUtils.getDifferenceInDays(this.time.w(), resortItem != null ? resortItem.getStartDateTime() : null);
    }

    private String getReservationNights(ResortItem resortItem) {
        return String.valueOf(this.dateTimeUtils.getDifferenceInDays(resortItem != null ? resortItem.getStartDateTime() : null, resortItem != null ? resortItem.getEndDateTime() : null));
    }

    private String getReservationStatus(ResortItem resortItem) {
        if (this.dateTimeUtils.isOnGoingReservation(resortItem.getStartDateTime(), resortItem.getEndDateTime())) {
            return CURRENT_STATUS;
        }
        return this.dateTimeUtils.isExpiredReservation(resortItem) ? POST_STATUS : PRE_STATUS;
    }

    public void trackCallGuestServices() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_FOLIO_DETAIL);
        this.analyticsHelper.b(CALL_GUEST_SERVICES_ACTION, mapR);
    }

    public void trackFolioDetailBackButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_FOLIO_DETAIL);
        this.analyticsHelper.b(BACK_ACTION, mapR);
    }

    public void trackFolioDetailDismissButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_FOLIO_DETAIL);
        this.analyticsHelper.b(DISMISS_ACTION, mapR);
    }

    public void trackFolioDetails(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(RESERVATION_STATUS, getReservationStatus(resortItem));
        mapR.put(SEARCH_DATE_KEY, this.dateTimeUtils.getAnalyticsFormattedDate(resortItem.getStartDateTime()));
        mapR.put(SEARCH_WINDOW_DAYS_KEY, String.valueOf(getAssetViewWindow(resortItem)));
        mapR.put(PAGE_DETAIL_NAME_KEY, resortItem.getName());
        mapR.put(LENGTH_OF_STAY_KEY, getReservationNights(resortItem));
        mapR.put(CONFIRMATION_KEY, resortItem.getConfirmationNumber());
        mapR.put(ONE_SOURCE_ID_KEY, FacilityUtilsKt.getFacilityId(resortItem.getFacilityId()));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String confirmationNumber = resortItem.getConfirmationNumber();
        PartyMix partyMix = resortItem.getPartyMix();
        Integer numValueOf = Integer.valueOf(partyMix != null ? partyMix.getNumberOfGuests() : 0);
        String confirmationNumber2 = resortItem.getConfirmationNumber();
        PartyMix partyMix2 = resortItem.getPartyMix();
        Integer numValueOf2 = Integer.valueOf(partyMix2 != null ? partyMix2.getNumberOfGuests() : 0);
        PartyMix partyMix3 = resortItem.getPartyMix();
        Integer numValueOf3 = Integer.valueOf(partyMix3 != null ? partyMix3.getAdults() : 0);
        PartyMix partyMix4 = resortItem.getPartyMix();
        int children = partyMix4 != null ? partyMix4.getChildren() : 0;
        PartyMix partyMix5 = resortItem.getPartyMix();
        Integer numValueOf4 = Integer.valueOf(children + (partyMix5 != null ? partyMix5.getJunior() : 0));
        PartyMix partyMix6 = resortItem.getPartyMix();
        Integer numValueOf5 = Integer.valueOf(partyMix6 != null ? partyMix6.getInfants() : 0);
        PartyMix partyMix7 = resortItem.getPartyMix();
        String str = String.format(PRODUCT_TEMPLATE, Arrays.copyOf(new Object[]{confirmationNumber, numValueOf, confirmationNumber2, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Integer.valueOf(partyMix7 != null ? partyMix7.getSenior() : 0), String.valueOf(getAssetViewWindow(resortItem)), this.dateTimeUtils.getAnalyticsFormattedDate(resortItem.getStartDateTime()), Long.valueOf(this.dateTimeUtils.getDifferenceInDays(resortItem.getStartDateTime(), resortItem.getEndDateTime()))}, 11));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mapR.put(PRODUCTS_KEY, str);
        this.analyticsHelper.d(ACCOUNT_SUMMARY_ANALYTICS_STATE, getClass().getSimpleName(), mapR);
    }
}
