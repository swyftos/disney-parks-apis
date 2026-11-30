package com.disney.wdpro.eservices_ui.resort.utils;

import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtilsKt;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.eservices_ui.resort.dto.DTRError;
import com.disney.wdpro.eservices_ui.resort.dto.NextStep;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.x;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u001a\b\u0017\u0018\u0000 N2\u00020\u0001:\u0001NB9\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0017\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0012¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"2\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0012¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\"2\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0012¢\u0006\u0004\b%\u0010$J!\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010*J-\u00100\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u001d2\b\u0010.\u001a\u0004\u0018\u00010\u00142\b\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0016H\u0016¢\u0006\u0004\b2\u0010*J\u000f\u00103\u001a\u00020\u0016H\u0016¢\u0006\u0004\b3\u0010*J+\u00107\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00142\b\u00104\u001a\u0004\u0018\u00010\u00142\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u00020\u00162\b\u00104\u001a\u0004\u0018\u00010\u00142\b\u00109\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b:\u0010;J-\u0010<\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u001d2\b\u0010.\u001a\u0004\u0018\u00010\u00142\b\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b<\u00101J\u000f\u0010=\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010*J#\u0010?\u001a\u00020\u00162\b\u0010>\u001a\u0004\u0018\u00010\u00142\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b?\u0010(J\u0019\u0010@\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bB\u0010AJ\u0019\u0010C\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bC\u0010AJ\u0019\u0010D\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bD\u0010AJ!\u0010F\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bF\u0010(J!\u0010G\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bG\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\t\u0010KR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010M¨\u0006O"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "commonAnalyticsUtils", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;)V", "Ljava/util/Date;", "arrivalDate", "departureDate", "", "", "context", "", "setArrivalDate", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/Map;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "setOnSourceIdKey", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Ljava/util/Map;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortReservation", "setStringBuilderListOne", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Ljava/util/Map;)V", MMEConstants.ML_MODEL, "", "getDTRActionEntries", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/Map;", "getDTRErrorStateEntries", "analyticsPageName", "trackReservationState", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "trackShowRoomNumberCTAButtonClicked", "()V", "trackDiningPlanCTAButton", "trackFolioChargesCTAButton", "resortItem", c.CATEGORY, "action", "trackDigitalKeyCTAButton", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "trackMagicBandClickedAction", "trackCallClickedAction", "facilityType", "", "facilitiesAmount", "trackFacilitiesListState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "pageDetailName", "trackFacilitiesListClickedAction", "(Ljava/lang/String;Ljava/lang/String;)V", "trackOlciCtaAnalytics", "trackDeepLinkAction", "analyticsAction", "trackDTRAction", "trackDTRHubStatusAction", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "trackDTRViewWelcomeMomentAction", "trackDTRViewWelcomeMomentLinkAction", "trackDTRTryAgainErrorAction", "pageName", "trackDTRHardErrorState", "trackDTRRetryErrorState", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortAnalyticsUtils {

    @NotNull
    private static final String ALERT_MESSAGE_KEY = "alert.message";

    @NotNull
    private static final String CHECK_DINING_PLAN_TRACK_ACTION = "CheckDiningPlan";

    @NotNull
    private static final String COMMA_SEPARATE = ", ";

    @NotNull
    private static final String CONFIRMATION_NUMBER_KEY = "confirmation.number";

    @NotNull
    private static final String DEEP_LINK_ACTION = "DeepLinkMyResort";

    @NotNull
    private static final String DINING_PLAN = "DinePlan";

    @NotNull
    private static final String DTR_ERROR_HARD_STATE = "content/myplans/detail/resort/hub/error/hardstop";

    @NotNull
    private static final String DTR_ERROR_RETRY_STATE = "content/myplans/detail/resort/hub/error/retry";

    @NotNull
    private static final String DTR_ERROR_VALUE = "ResortDetailHubLoadError";

    @NotNull
    private static final String ENTITY_TYPE_KEY = "entity.type";

    @NotNull
    private static final String ERROR_RETRY_ACTION = "PleaseTryAgain";

    @NotNull
    private static final String FACILITY_DETAIL_TRACK_ACTION = "Choose_%s";

    @NotNull
    private static final String FOLIO = "Folio";

    @NotNull
    private static final String HUB_ACTION = "HubStatus";

    @NotNull
    private static final String LENGTH_OF_STAY_KEY = "booking.lengthofstay";

    @NotNull
    private static final String LINK_CATEGORY_KEY = "link.category";

    @NotNull
    private static final String LINK_CATEGORY_VALUE = "ResortDetail";

    @NotNull
    private static final String MODULE_VIEW_WELCOME_MOMENT_ACTION = "ModuleView_WelcomeMoment";

    @NotNull
    private static final String MODULE_VIEW_WELCOME_MOMENT_LINK_ACTION = "SaveTimewithExpressArrival";

    @NotNull
    private static final String NO_APPLICABLE = "NA";

    @NotNull
    private static final String NULL_STRING = "null";

    @NotNull
    private static final String ONE_SOURCE_ID_KEY = "onesourceid";

    @NotNull
    private static final String PARTY_SIZE_KEY = "party.size";

    @NotNull
    private static final String PLAN_TYPE_KEY = "plan.type";

    @NotNull
    private static final String PLAN_TYPE_VALUE = "resortres";

    @NotNull
    private static final String PRODUCTS_KEY = "&&products";

    @NotNull
    private static final String PRODUCT_NO_APPLICABLE = "na";

    @NotNull
    private static final String PRODUCT_TEMPLATE = "res:%s:na:na10.00";

    @NotNull
    private static final String RESERVATION_ANALYTICS_ACTION = "ChooseMagicBands";

    @NotNull
    private static final String RESERVATION_ANALYTICS_CALL_ACTION = "Call";

    @NotNull
    private static final String RESERVATION_ANALYTICS_STATE = "content/myplans/detail/resort";

    @NotNull
    private static final String RESERVATION_DETAIL_ENTITY_TYPE_VALUE = "My Resort Stay";

    @NotNull
    public static final String RESORT_DETAIL_LINK_CATEGORY = "ResortDetail";

    @NotNull
    private static final String RESULTS_NUMBER_KEY = "results.number";

    @NotNull
    private static final String ROOM_NUMBER_KEY = "room.number";

    @NotNull
    private static final String SHOW_ROOM_INFO_TRACK_ACTION = "ShowRoomInfo";

    @NotNull
    private static final String S_LIST_TWO = "s.list2";

    @NotNull
    private static final String USER_ALERT_KEY = "user.alert";

    @NotNull
    private static final String VIEW_CHARGES_TRACK_ACTION = "ViewCharges";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final AffiliationsCache affiliationsCache;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final CommonAnalyticsUtils commonAnalyticsUtils;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @Inject
    public ResortAnalyticsUtils(@NotNull k kVar, @NotNull DateTimeUtils dateTimeUtils, @NotNull AccessManager accessManager, @NotNull CommonAnalyticsUtils commonAnalyticsUtils, @NotNull AffiliationsCache affiliationsCache, @NotNull ProfileUserInfoManager profileUserInfoManager) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(commonAnalyticsUtils, "commonAnalyticsUtils");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        this.analyticsHelper = kVar;
        this.dateTimeUtils = dateTimeUtils;
        this.accessManager = accessManager;
        this.commonAnalyticsUtils = commonAnalyticsUtils;
        this.affiliationsCache = affiliationsCache;
        this.profileUserInfoManager = profileUserInfoManager;
    }

    private Map<String, String> getDTRActionEntries(ResortReservationModel model) {
        String name;
        ResortItem reservation;
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        int iCalculateBookingWindow = this.dateTimeUtils.calculateBookingWindow((model == null || (reservation = model.getReservation()) == null) ? null : reservation.getStartDateTime());
        if ((model != null ? model.getFinderItem() : null) != null) {
            x finderItem = model.getFinderItem();
            if (finderItem == null || (name = finderItem.getName()) == null) {
                name = "";
            }
        } else {
            name = PRODUCT_NO_APPLICABLE;
        }
        mapR.put(OlciAnalyticsUtils.BOOKING_WINDOW_KEY, String.valueOf(iCalculateBookingWindow));
        mapR.put(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, name);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(PRODUCT_TEMPLATE, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mapR.put(PRODUCTS_KEY, str);
        return mapR;
    }

    private Map<String, String> getDTRErrorStateEntries(ResortReservationModel model) {
        String message;
        DTRError dtrError;
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", DTR_ERROR_VALUE);
        if (model == null || (dtrError = model.getDtrError()) == null || (message = dtrError.getMessage()) == null) {
            message = "";
        }
        mapR.put(ALERT_MESSAGE_KEY, message);
        return mapR;
    }

    private void setArrivalDate(Date arrivalDate, Date departureDate, Map<String, String> context) {
        if (arrivalDate != null) {
            String analyticsFormattedDate = this.dateTimeUtils.getAnalyticsFormattedDate(arrivalDate);
            if (analyticsFormattedDate == null) {
                analyticsFormattedDate = "";
            }
            context.put("search.date", analyticsFormattedDate);
            context.put("search.window", String.valueOf(this.dateTimeUtils.calculateBookingWindow(arrivalDate)));
        }
        if (arrivalDate == null || departureDate == null) {
            return;
        }
        context.put("booking.lengthofstay", String.valueOf(this.dateTimeUtils.getDifferenceInDays(arrivalDate, departureDate)));
    }

    private void setOnSourceIdKey(ResortReservationModel resortReservationModel, Map<String, String> context) {
        String name;
        String id;
        String id2;
        List listSplit$default;
        String str;
        if (resortReservationModel.getFinderItem() != null) {
            x finderItem = resortReservationModel.getFinderItem();
            String str2 = "";
            if (finderItem == null || (name = finderItem.getName()) == null) {
                name = "";
            }
            context.put(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, name);
            x finderItem2 = resortReservationModel.getFinderItem();
            if (finderItem2 == null || (id = finderItem2.getId()) == null || id.length() <= 0) {
                context.put("onesourceid", NO_APPLICABLE);
                return;
            }
            x finderItem3 = resortReservationModel.getFinderItem();
            if (finderItem3 != null && (id2 = finderItem3.getId()) != null && (listSplit$default = StringsKt.split$default(id2, new String[]{";"}, false, 0, 6, (Object) null)) != null && (str = (String) listSplit$default.get(0)) != null) {
                str2 = str;
            }
            context.put("onesourceid", str2);
        }
    }

    private void setStringBuilderListOne(ResortItem resortReservation, ResortReservationModel resortReservationModel, Map<String, String> context) {
        StringBuilder sb = new StringBuilder();
        if (this.accessManager.currentUserHasFolioAccess(resortReservation, resortReservationModel.isResortIsDisneyOwned())) {
            sb.append(FOLIO);
        }
        if (this.accessManager.currentUserHasDiningPlanAccess(resortReservation, resortReservationModel.isResortIsDisneyOwned())) {
            if (sb.length() > 0) {
                sb.append(COMMA_SEPARATE);
            }
            sb.append(DINING_PLAN);
        }
        if (this.accessManager.currentUserHasDigitalKeyAccess(resortReservation)) {
            if (sb.length() > 0) {
                sb.append(COMMA_SEPARATE);
            }
            sb.append("digitalKey");
        } else {
            context.put(S_LIST_TWO, "digitalKey");
        }
        if (sb.length() > 0) {
            context.put("link.category", "ResortDetail");
            context.put("s.list1", sb.toString());
        }
    }

    public void trackCallClickedAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        this.analyticsHelper.b(RESERVATION_ANALYTICS_CALL_ACTION, mapR);
    }

    public void trackDTRAction(@Nullable String analyticsAction, @Nullable ResortReservationModel model) {
        if (analyticsAction == null || analyticsAction.length() <= 0) {
            return;
        }
        this.analyticsHelper.b(analyticsAction, getDTRActionEntries(model));
    }

    public void trackDTRHardErrorState(@NotNull String pageName, @Nullable ResortReservationModel model) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.analyticsHelper.d(DTR_ERROR_HARD_STATE, pageName, getDTRErrorStateEntries(model));
    }

    public void trackDTRHubStatusAction(@Nullable ResortReservationModel model) {
        DTRDetails dtrDetails;
        Map mutableMap = MapsKt.toMutableMap(getDTRActionEntries(model));
        NextStep nextStep = (model == null || (dtrDetails = model.getDtrDetails()) == null) ? null : dtrDetails.getNextStep();
        mutableMap.put(USER_ALERT_KEY, nextStep != null ? nextStep.getTitle() : NULL_STRING);
        this.analyticsHelper.b(HUB_ACTION, mutableMap);
    }

    public void trackDTRRetryErrorState(@NotNull String pageName, @Nullable ResortReservationModel model) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.analyticsHelper.d(DTR_ERROR_RETRY_STATE, pageName, getDTRErrorStateEntries(model));
    }

    public void trackDTRTryAgainErrorAction(@Nullable ResortReservationModel model) {
        Map mutableMap = MapsKt.toMutableMap(getDTRActionEntries(model));
        mutableMap.put("link.category", DTR_ERROR_VALUE);
        this.analyticsHelper.b(ERROR_RETRY_ACTION, mutableMap);
    }

    public void trackDTRViewWelcomeMomentAction(@Nullable ResortReservationModel model) {
        ResortItem reservation;
        Map mutableMap = MapsKt.toMutableMap(getDTRActionEntries(model));
        mutableMap.put(CONFIRMATION_NUMBER_KEY, (model == null || (reservation = model.getReservation()) == null) ? null : reservation.getConfirmationNumber());
        this.analyticsHelper.b(MODULE_VIEW_WELCOME_MOMENT_ACTION, mutableMap);
    }

    public void trackDTRViewWelcomeMomentLinkAction(@Nullable ResortReservationModel model) {
        this.analyticsHelper.b(MODULE_VIEW_WELCOME_MOMENT_LINK_ACTION, getDTRActionEntries(model));
    }

    public void trackDeepLinkAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        this.analyticsHelper.b(DEEP_LINK_ACTION, mapR);
    }

    public void trackDigitalKeyCTAButton(@Nullable ResortItem resortItem, @Nullable String category, @Nullable String action) {
        this.analyticsHelper.b(action, this.commonAnalyticsUtils.createUnlockDoorCtaContext(resortItem, category));
    }

    public void trackDiningPlanCTAButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        mapR.put("s.list1", DINING_PLAN);
        this.analyticsHelper.b(CHECK_DINING_PLAN_TRACK_ACTION, mapR);
    }

    public void trackFacilitiesListClickedAction(@Nullable String facilityType, @Nullable String pageDetailName) {
        try {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(ENTITY_TYPE_KEY, facilityType == null ? "" : facilityType);
            if (pageDetailName == null) {
                pageDetailName = "";
            }
            mapR.put(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, pageDetailName);
            mapR.put("link.category", "ResortDetail");
            k kVar = this.analyticsHelper;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(FACILITY_DETAIL_TRACK_ACTION, Arrays.copyOf(new Object[]{facilityType}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            kVar.b(str, mapR);
        } catch (Exception unused) {
        }
    }

    public void trackFacilitiesListState(@NotNull String analyticsPageName, @Nullable String facilityType, @Nullable Integer facilitiesAmount) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        try {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            String str = "";
            if (facilityType == null) {
                facilityType = "";
            }
            mapR.put(ENTITY_TYPE_KEY, facilityType);
            if (facilitiesAmount != null && (strValueOf = String.valueOf(facilitiesAmount.intValue())) != null) {
                str = strValueOf;
            }
            mapR.put(RESULTS_NUMBER_KEY, str);
            this.analyticsHelper.d(RESERVATION_ANALYTICS_STATE, analyticsPageName, mapR);
        } catch (Exception unused) {
        }
    }

    public void trackFolioChargesCTAButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        mapR.put("s.list1", FOLIO);
        this.analyticsHelper.b(VIEW_CHARGES_TRACK_ACTION, mapR);
    }

    public void trackMagicBandClickedAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        this.analyticsHelper.b(RESERVATION_ANALYTICS_ACTION, mapR);
    }

    public void trackOlciCtaAnalytics(@Nullable ResortItem resortItem, @Nullable String category, @Nullable String action) {
        this.analyticsHelper.b(action, this.commonAnalyticsUtils.createOlciCTAAnalyticsContext(resortItem, category, action));
    }

    public void trackReservationState(@NotNull String analyticsPageName, @Nullable ResortReservationModel resortReservationModel) {
        ResortItem reservation;
        String confirmationNumber;
        String title;
        String name;
        NextStep nextStep;
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        if (resortReservationModel != null) {
            try {
                reservation = resortReservationModel.getReservation();
            } catch (Exception unused) {
                return;
            }
        } else {
            reservation = null;
        }
        if (reservation != null) {
            AffiliationsCache affiliationsCache = this.affiliationsCache;
            ProfileUserInfoManager profileUserInfoManager = this.profileUserInfoManager;
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNullExpressionValue(mapR, "getDefaultContext(...)");
            Map<String, String> mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(affiliationsCache, profileUserInfoManager, mapR, (String) null, 8, (Object) null);
            ResortItem reservation2 = resortReservationModel.getReservation();
            Date startDateTime = reservation2 != null ? reservation2.getStartDateTime() : null;
            Date endDateTime = reservation2 != null ? reservation2.getEndDateTime() : null;
            mapAddAffiliationsToContext$default.put(ENTITY_TYPE_KEY, RESERVATION_DETAIL_ENTITY_TYPE_VALUE);
            setArrivalDate(startDateTime, endDateTime, mapAddAffiliationsToContext$default);
            mapAddAffiliationsToContext$default.put(PLAN_TYPE_KEY, PLAN_TYPE_VALUE);
            String str = "";
            if (reservation2 == null || (confirmationNumber = reservation2.getConfirmationNumber()) == null) {
                confirmationNumber = "";
            }
            mapAddAffiliationsToContext$default.put(CONFIRMATION_NUMBER_KEY, confirmationNumber);
            setOnSourceIdKey(resortReservationModel, mapAddAffiliationsToContext$default);
            DTRDetails dtrDetails = resortReservationModel.getDtrDetails();
            if (dtrDetails == null || (nextStep = dtrDetails.getNextStep()) == null || (title = nextStep.getTitle()) == null) {
                title = NULL_STRING;
            }
            mapAddAffiliationsToContext$default.put(USER_ALERT_KEY, title);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            x finderItem = resortReservationModel.getFinderItem();
            if (finderItem != null && (name = finderItem.getName()) != null) {
                str = name;
            }
            String str2 = String.format(PRODUCT_TEMPLATE, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            mapAddAffiliationsToContext$default.put(PRODUCTS_KEY, str2);
            List accommodations = reservation2 != null ? reservation2.getAccommodations() : null;
            if (accommodations != null) {
                mapAddAffiliationsToContext$default.put(ROOM_NUMBER_KEY, String.valueOf(accommodations.size()));
                setStringBuilderListOne(reservation2, resortReservationModel, mapAddAffiliationsToContext$default);
                for (Object obj : accommodations) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    PartyMix partyMix = ((Accommodation) obj).getPartyMix();
                    if (partyMix != null) {
                        mapAddAffiliationsToContext$default.put("party.size", String.valueOf(partyMix.getNumberOfGuests()));
                    }
                    this.analyticsHelper.d(RESERVATION_ANALYTICS_STATE, analyticsPageName, mapAddAffiliationsToContext$default);
                }
            }
        }
    }

    public void trackShowRoomNumberCTAButtonClicked() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "ResortDetail");
        this.analyticsHelper.b(SHOW_ROOM_INFO_TRACK_ACTION, mapR);
    }
}
