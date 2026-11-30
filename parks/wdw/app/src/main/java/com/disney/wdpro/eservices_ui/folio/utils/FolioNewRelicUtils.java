package com.disney.wdpro.eservices_ui.folio.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.LinkedHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\b8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/utils/FolioNewRelicUtils;", "", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "disneyOwned", "", "logFolioEligibilityCriteria", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Z)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "getAccessManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FolioNewRelicUtils {

    @NotNull
    public static final String FOLIO_IS_DISNEY_OWNED_KEY = "isDisneyOwned";

    @NotNull
    public static final String FOLIO_IS_FOLIO_CTA_VISIBLE_KEY = "isFolioCTAVisible";

    @NotNull
    public static final String FOLIO_IS_OLCI_COMPLETED_KEY = "isOLCICompleted";

    @NotNull
    public static final String FOLIO_IS_PART_TRAVEL_PARTY_KEY = "partOfTravelParty";

    @NotNull
    public static final String FOLIO_IS_RESERVATION_ONGOING_KEY = "isReservationOngoing";

    @NotNull
    public static final String FOLIO_RESERVATION_ID_KEY = "reservationId";

    @NotNull
    public static final String FOLIO_SWID_KEY = "swid";

    @NotNull
    public static final String FOLIO_THEME_EVENT_NAME = "ShouldDisplayFolioCTA";

    @NotNull
    public static final String FOLIO_THEME_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Inject
    public FolioNewRelicUtils(@NotNull AuthenticationManager authenticationManager, @NotNull AccessManager accessManager, @NotNull o oVar, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.authManager = authenticationManager;
        this.accessManager = accessManager;
        this.crashHelper = oVar;
        this.dateTimeUtils = dateTimeUtils;
    }

    @NotNull
    protected AccessManager getAccessManager() {
        return this.accessManager;
    }

    @NotNull
    protected AuthenticationManager getAuthManager() {
        return this.authManager;
    }

    @NotNull
    protected o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    protected DateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    public void logFolioEligibilityCriteria(@Nullable ResortItem resortItem, boolean disneyOwned) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("swid", getAuthManager().getUserSwid());
        linkedHashMap.put("partOfTravelParty", Boolean.valueOf(getAccessManager().isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null)));
        linkedHashMap.put("isDisneyOwned", Boolean.valueOf(disneyOwned));
        linkedHashMap.put(FOLIO_IS_OLCI_COMPLETED_KEY, resortItem != null ? Boolean.valueOf(resortItem.isOlciFlowCompleted(resortItem.getOlciEligibility())) : null);
        linkedHashMap.put(FOLIO_IS_FOLIO_CTA_VISIBLE_KEY, Boolean.valueOf(getAccessManager().currentUserHasFolioAccess(resortItem, disneyOwned)));
        linkedHashMap.put(FOLIO_IS_RESERVATION_ONGOING_KEY, Boolean.valueOf(getDateTimeUtils().isOnGoingReservation(resortItem != null ? resortItem.getStartDateTime() : null, resortItem != null ? resortItem.getEndDateTime() : null)));
        linkedHashMap.put("reservationId", resortItem != null ? resortItem.getId() : null);
        getCrashHelper().recordCustomEvent("Mobile_Eservices", FOLIO_THEME_EVENT_NAME, linkedHashMap);
    }
}
