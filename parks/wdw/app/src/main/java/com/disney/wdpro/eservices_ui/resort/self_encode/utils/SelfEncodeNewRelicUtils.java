package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Date;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 +2\u00020\u0001:\u0001+B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2&\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\r¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010#\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "", "eventName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "data", "", "logSelfEncodeError", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "eligibleResponse", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "trackDisplaySelfEncodeCTA", "(Lcom/disney/wdpro/service/model/resort/ResortItem;ZLcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "resortReservationModel", "trackDisplayMagicBandCTA", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "viewModel", "characterId", "displayName", "trackLinkBandSuccess", "(Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "trackLinkBandError", "(Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfEncodeNewRelicUtils {

    @NotNull
    private static final String CHARACTER_ID_KEY = "characterId";

    @NotNull
    public static final String CUSTOM_EVENT_TYPE = "Mobile_Eservices";

    @NotNull
    private static final String DAYS_UNTIL = "daysUntilStartReservation";

    @NotNull
    private static final String DISPLAY_NAME_KEY = "displayName";

    @NotNull
    private static final String HAS_MB_ACCESS = "hasMagicBandAccess";

    @NotNull
    private static final String LINK_BAND_ERROR_EVENT = "LinkBandError";

    @NotNull
    private static final String LINK_BAND_SUCCESS_EVENT = "LinkBandSuccess";

    @NotNull
    private static final String MAGI_BAND_CTA_EVENT = "ShouldDisplayMagicBandCTA";

    @NotNull
    private static final String ON_GOING_RESERVATION = "isOnGoingReservation";

    @NotNull
    private static final String SELF_ENCODE_CTA_EVENT = "ShouldDisplaySelfEncodeCTA";

    @NotNull
    private static final String SELF_ENCODE_ELIGIBLE = "isSelfEncodeEligible";

    @NotNull
    private static final String WELCOME_MOMENT_ACTIVE = "isWelcomeMomentActive";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public SelfEncodeNewRelicUtils(@NotNull o oVar, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.crashHelper = oVar;
        this.profileUserInfoManager = profileUserInfoManager;
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void logSelfEncodeError(@NotNull String eventName, @NotNull HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        this.crashHelper.recordCustomEvent("Mobile_Eservices", eventName, data);
    }

    public final void trackDisplayMagicBandCTA(@Nullable ResortItem resortItem, @NotNull ResortReservationModel resortReservationModel, @NotNull AccessManager accessManager) {
        String facilityId;
        Intrinsics.checkNotNullParameter(resortReservationModel, "resortReservationModel");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        HashMap map = new HashMap();
        CommonNewRelicUtils.Companion companion = CommonNewRelicUtils.Companion;
        map.put("swid", companion.isAValidAttribute(this.profileUserInfoManager.getSwid()));
        map.put("reservationId", companion.isAValidAttribute(resortItem != null ? resortItem.getReservationNumber() : null));
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = "null";
        }
        map.put("facilityId", facilityId);
        map.put("partOfTravelParty", Boolean.valueOf(accessManager.isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null)));
        map.put("isManager", Boolean.valueOf(this.profileUserInfoManager.isGuestManaged(resortItem)));
        map.put(DAYS_UNTIL, Long.valueOf(this.dateTimeUtils.daysUntil(resortItem != null ? resortItem.getStartDateTime() : null)));
        map.put(WELCOME_MOMENT_ACTIVE, Boolean.valueOf(resortReservationModel.isDTRWelcomeMomentActive()));
        this.crashHelper.recordCustomEvent("Mobile_Eservices", MAGI_BAND_CTA_EVENT, map);
    }

    public final void trackDisplaySelfEncodeCTA(@Nullable ResortItem resortItem, boolean eligibleResponse, @NotNull ResortReservationModel model, @NotNull AccessManager accessManager) {
        String facilityId;
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        HashMap map = new HashMap();
        CommonNewRelicUtils.Companion companion = CommonNewRelicUtils.Companion;
        map.put("swid", companion.isAValidAttribute(this.profileUserInfoManager.getSwid()));
        map.put("reservationId", companion.isAValidAttribute(resortItem != null ? resortItem.getReservationNumber() : null));
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = "null";
        }
        map.put("facilityId", facilityId);
        map.put("partOfTravelParty", Boolean.valueOf(accessManager.isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null)));
        map.put(SELF_ENCODE_ELIGIBLE, Boolean.valueOf(eligibleResponse));
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        ResortItem reservation = model.getReservation();
        Date startDateTime = reservation != null ? reservation.getStartDateTime() : null;
        ResortItem reservation2 = model.getReservation();
        map.put(ON_GOING_RESERVATION, Boolean.valueOf(dateTimeUtils.isOnGoingReservation(startDateTime, reservation2 != null ? reservation2.getEndDateTime() : null)));
        map.put(HAS_MB_ACCESS, Boolean.valueOf(accessManager.currentUserHasMagicBandAccess(resortItem)));
        map.put("isManager", Boolean.valueOf(this.profileUserInfoManager.isGuestManaged(resortItem)));
        this.crashHelper.recordCustomEvent("Mobile_Eservices", SELF_ENCODE_CTA_EVENT, map);
    }

    public final void trackLinkBandError(@NotNull AccessManager accessManager, @NotNull SelfEncodeViewModel viewModel, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        HashMap map = new HashMap();
        CommonNewRelicUtils.Companion companion = CommonNewRelicUtils.Companion;
        map.put("reservationId", companion.isAValidAttribute(viewModel.getReservationId()));
        map.put("swid", companion.isAValidAttribute(this.profileUserInfoManager.getSwid()));
        map.put("facilityId", viewModel.getFacilityId());
        map.put("isManager", Boolean.valueOf(this.profileUserInfoManager.isGuestManaged(viewModel.getResortItem())));
        ResortItem resortItem = viewModel.getResortItem();
        map.put("partOfTravelParty", Boolean.valueOf(accessManager.isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null)));
        map.put("errorMessage", errorMessage);
        this.crashHelper.recordCustomEvent("Mobile_Eservices", LINK_BAND_ERROR_EVENT, map);
    }

    public final void trackLinkBandSuccess(@NotNull AccessManager accessManager, @NotNull SelfEncodeViewModel viewModel, @Nullable String characterId, @Nullable String displayName) {
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        HashMap map = new HashMap();
        CommonNewRelicUtils.Companion companion = CommonNewRelicUtils.Companion;
        map.put("reservationId", companion.isAValidAttribute(viewModel.getReservationId()));
        map.put("swid", companion.isAValidAttribute(this.profileUserInfoManager.getSwid()));
        map.put("facilityId", viewModel.getFacilityId());
        map.put("isManager", Boolean.valueOf(this.profileUserInfoManager.isGuestManaged(viewModel.getResortItem())));
        ResortItem resortItem = viewModel.getResortItem();
        map.put("partOfTravelParty", Boolean.valueOf(accessManager.isCurrentGuestPartOfReservation(resortItem != null ? resortItem.getAccommodations() : null)));
        if (characterId == null) {
            characterId = "null";
        }
        map.put("characterId", characterId);
        if (displayName == null) {
            displayName = "null";
        }
        map.put("displayName", displayName);
        this.crashHelper.recordCustomEvent("Mobile_Eservices", LINK_BAND_SUCCESS_EVENT, map);
    }
}
