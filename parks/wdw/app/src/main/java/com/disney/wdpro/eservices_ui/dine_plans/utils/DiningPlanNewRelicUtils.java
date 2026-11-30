package com.disney.wdpro.eservices_ui.dine_plans.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\b8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningPlanNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "isDisneyOwned", "", "logDineCTAEligibilityCriteria", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Z)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "getProfileUserInfoManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "getAccessManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DiningPlanNewRelicUtils {

    @NotNull
    public static final String CUSTOM_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    public static final String HAS_DINE_ENTITLEMENTS = "hasDineEntitlements";

    @NotNull
    public static final String IS_DINE_CTA_VISIBLE = "isDineCTAVisible";

    @NotNull
    public static final String IS_DISNEY_OWNED = "isDisneyOwned";

    @NotNull
    public static final String IS_RESERVATION_IN_TIME = "isReservationInTime";

    @NotNull
    public static final String PART_OF_TRAVEL_PARTY_KEY = "partOfTravelParty";

    @NotNull
    public static final String RESERVATION_ID_KEY = "reservationId";

    @NotNull
    public static final String SHOULD_DISPLAY_DINE_CTA = "ShouldDisplayDineCTA";

    @NotNull
    public static final String SWID_KEY = "swid";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public DiningPlanNewRelicUtils(@NotNull o oVar, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull AccessManager accessManager, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.crashHelper = oVar;
        this.profileUserInfoManager = profileUserInfoManager;
        this.accessManager = accessManager;
        this.dateTimeUtils = dateTimeUtils;
    }

    @NotNull
    protected AccessManager getAccessManager() {
        return this.accessManager;
    }

    @NotNull
    protected o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    protected DateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    @NotNull
    protected ProfileUserInfoManager getProfileUserInfoManager() {
        return this.profileUserInfoManager;
    }

    public void logDineCTAEligibilityCriteria(@Nullable ResortItem resortItem, boolean isDisneyOwned) {
        boolean zIsExpiredReservation = getDateTimeUtils().isExpiredReservation(resortItem);
        HashMap map = new HashMap();
        boolean zIsGuestManaged = getAccessManager().isGuestManaged(resortItem);
        boolean zIsCurrentGuestPartOfReservation = getAccessManager().isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null);
        map.put("reservationId", resortItem != null ? resortItem.getReservationNumber() : null);
        map.put("swid", getProfileUserInfoManager().getSwid());
        map.put(IS_DINE_CTA_VISIBLE, Boolean.FALSE);
        map.put("isDisneyOwned", Boolean.valueOf(isDisneyOwned));
        if (!isDisneyOwned) {
            getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_DINE_CTA, map);
            return;
        }
        if (!zIsCurrentGuestPartOfReservation && !zIsGuestManaged) {
            map.put("partOfTravelParty", Boolean.valueOf(zIsCurrentGuestPartOfReservation));
            map.put("isManager", Boolean.valueOf(zIsGuestManaged));
            getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_DINE_CTA, map);
            return;
        }
        if (zIsExpiredReservation) {
            map.put("partOfTravelParty", Boolean.valueOf(zIsCurrentGuestPartOfReservation));
            map.put("isManager", Boolean.valueOf(zIsGuestManaged));
            map.put(IS_RESERVATION_IN_TIME, Boolean.valueOf(!zIsExpiredReservation));
            getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_DINE_CTA, map);
            return;
        }
        if (resortItem != null && (!resortItem.hasPurchasedDiningPlans())) {
            map.put("partOfTravelParty", Boolean.valueOf(zIsCurrentGuestPartOfReservation));
            map.put("isManager", Boolean.valueOf(zIsGuestManaged));
            map.put(IS_RESERVATION_IN_TIME, Boolean.valueOf(!zIsExpiredReservation));
            map.put(HAS_DINE_ENTITLEMENTS, Boolean.valueOf(resortItem.hasPurchasedDiningPlans()));
            getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_DINE_CTA, map);
            return;
        }
        if (!getAccessManager().currentUserHasDiningPlanAccess(resortItem, isDisneyOwned)) {
            map.put("partOfTravelParty", Boolean.valueOf(zIsCurrentGuestPartOfReservation));
            map.put("isManager", Boolean.valueOf(zIsGuestManaged));
            map.put(IS_RESERVATION_IN_TIME, Boolean.valueOf(!zIsExpiredReservation));
            map.put(HAS_DINE_ENTITLEMENTS, resortItem != null ? Boolean.valueOf(resortItem.hasPurchasedDiningPlans()) : null);
            getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_DINE_CTA, map);
            return;
        }
        map.put("partOfTravelParty", Boolean.valueOf(zIsCurrentGuestPartOfReservation));
        map.put("isManager", Boolean.valueOf(zIsGuestManaged));
        map.put(IS_RESERVATION_IN_TIME, Boolean.valueOf(!zIsExpiredReservation));
        map.put(HAS_DINE_ENTITLEMENTS, resortItem != null ? Boolean.valueOf(resortItem.hasPurchasedDiningPlans()) : null);
        if (!TextUtils.isEmpty(resortItem != null ? resortItem.getReservationNumber() : null)) {
            map.put(IS_DINE_CTA_VISIBLE, Boolean.TRUE);
        }
        getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_DINE_CTA, map);
    }
}
