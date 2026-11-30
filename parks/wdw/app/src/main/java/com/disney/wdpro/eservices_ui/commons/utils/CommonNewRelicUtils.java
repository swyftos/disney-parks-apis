package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckOutDetailsData;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItemKt;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0017\u0018\u0000 y2\u00020\u0001:\u0001yBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0012¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0016H\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0012¢\u0006\u0004\b\u001d\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\u0016H\u0012¢\u0006\u0004\b\u001e\u0010\u001cJ\u0019\u0010!\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0012¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0012¢\u0006\u0004\b#\u0010\u001cJS\u0010+\u001a\u00020*2\b\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u001f2\b\u0010)\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b+\u0010,JA\u0010.\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\u0010-\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b.\u0010/JA\u00103\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u00010\u001f2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\u00102\u001a\u0004\u0018\u00010\u001f2\b\u0010(\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b3\u00104J\u0087\u0001\u0010A\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\u001f2\b\u00107\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001f2\b\u0010:\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010;\u001a\u00020\u00122\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bA\u0010BJ_\u0010F\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001f2\b\u0010:\u001a\u0004\u0018\u00010\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u001f2\u0006\u0010C\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\bF\u0010GJ7\u0010J\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u00010\u001f2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0HH\u0016¢\u0006\u0004\bJ\u0010KJ#\u0010O\u001a\u00020*2\u0006\u0010L\u001a\u00020\u001f2\n\u0010>\u001a\u00060Mj\u0002`NH\u0016¢\u0006\u0004\bO\u0010PJ3\u0010T\u001a\u00020*2\u0006\u0010Q\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u0001052\b\u0010S\u001a\u0004\u0018\u00010R2\u0006\u0010:\u001a\u00020\u001fH\u0016¢\u0006\u0004\bT\u0010UJ\u0019\u0010X\u001a\u00020*2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ7\u0010[\u001a\u00020*2\b\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u00109\u001a\u0004\u0018\u00010\u001f2\b\u0010:\u001a\u0004\u0018\u00010\u001f2\b\u0010Z\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020*2\u0006\u0010>\u001a\u00020]H\u0016¢\u0006\u0004\b^\u0010_J!\u0010b\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bb\u0010cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010d\u001a\u0004\be\u0010fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010p\u001a\u0004\bq\u0010rR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010s\u001a\u0004\bt\u0010uR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010v\u001a\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "", "isLoggedInUserAdult", "()Z", "guestPartOfReservation", "", "isGuestPartOfReservation", "(Ljava/lang/Boolean;)I", "resortIsDisneyOwned", "isResortIsDisneyOwned", "isOlciEnabled", "()I", CommonNewRelicUtils.IS_ANY_ACCOMMODATION_CHECKED_IN_KEY, "isDKToggle", "", "userEmail", "isUserRegistered", "(Ljava/lang/String;)I", CommonNewRelicUtils.IS_DEVICE_DEACTIVATED, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "showDTRHub", "errorCode", "errorMessage", "", "trackReservationDetailsError", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;)V", CommonNewRelicUtils.RESORT_CARD_LAST_SYNC, "trackOlciWidgetEvent", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "swid", CommonNewRelicUtils.CARD_LOCATION_KEY, CommonNewRelicUtils.CARD_STATE_KEY, "trackResortStaticContent", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", ResortConfigurationModel.ERROR_KEY, CheckInServiceConstantsKt.PROPERTY_CODE, "mobileKeyErrorMessage", "doorId", "deviceId", CommonNewRelicUtils.SILENT_PUSH_KEY, CommonNewRelicUtils.INVITATION_CODE_KEY, "", "exception", "keyInfoExternalId", "keyInfoLabel", "trackError", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", CommonNewRelicUtils.IS_VALID_RESERVATION_KEY, "isResortItemNotNull", CommonNewRelicUtils.IS_GETTING_LIST_KEY, "trackErrorInvalidReservation", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/Throwable;)V", "Lkotlin/Pair;", "keyInfo", "trackDigitalKeyDownloadSuccessEvent", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;Ljava/lang/String;Lkotlin/Pair;)V", CommonNewRelicUtils.TYPE_KEY, "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackCountdownConfigurationError", "(Ljava/lang/String;Ljava/lang/Exception;)V", "action", "Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;", "serviceContent", "trackSilentPushEvent", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;Lcom/disney/wdpro/eservices_ui/commons/utils/ServiceContent;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;", "checkOutDetailsData", "trackCheckoutRetrieveInformationSuccess", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;)V", "firsTapDate", "trackFirstTap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/io/IOException;", "trackItineraryException", "(Ljava/io/IOException;)V", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "trackDisplayDigitalKeyCTA", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "getProfileUserInfoManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "getPreferencesUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "getResortConfigurationHelper", "()Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "getResortConfigurationChecker", "()Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CommonNewRelicUtils {

    @NotNull
    public static final String ACTIVATION = "ACTIVATION";

    @NotNull
    private static final String ADULT_KEY = "isAdult";

    @NotNull
    private static final String CARD_LOCATION_KEY = "cardLocation";

    @NotNull
    private static final String CARD_STATE_KEY = "cardState";

    @NotNull
    private static final String CHECKOUT_STATUS_KEY = "checkoutStatus";

    @NotNull
    private static final String CHECKOUT_SUCCESS_RETRIEVE_EVENT = "CheckoutRetrieveInfoSuccess";

    @NotNull
    public static final String CODE_KEY = "errorCode";

    @NotNull
    private static final String COUNTDOWN_CONFIG_EVENT = "CountdownConfigurationError";

    @NotNull
    public static final String CUSTOM_EVENT_TYPE = "Mobile_Eservices";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DATE_KEY = "date";

    @NotNull
    private static final String DEVICE_DEACTIVATED_KEY = "deviceDeactivated";

    @NotNull
    public static final String DEVICE_ID_KEY = "deviceID";

    @NotNull
    private static final String DIGITAL_KEY_CTA_EVENT = "ShouldDisplayDigitalKeyCTA";

    @NotNull
    private static final String DIGITAL_KEY_DOWNLOAD_SUCCESS_EVENT = "DigitalKeyDownloadSuccess";

    @NotNull
    private static final String DIGITAL_KEY_SILENT_PUSH_ARRIVED = "SilentPushArrived";

    @NotNull
    private static final String DK_C0_ERROR_CODE = "C0";

    @NotNull
    public static final String DK_ERROR_MESSAGE = "errorMessage";

    @NotNull
    public static final String DK_IS_GUEST_MANAGER = "isManager";

    @NotNull
    public static final String DK_KEY_ID = "mobileKeyId";

    @NotNull
    public static final String DK_KEY_LABEL = "mobileKeyLabel";

    @NotNull
    private static final String DK_TOGGLE_KEY = "isMinAppVersionForDigitalKey";

    @NotNull
    private static final String DTR_HUB_ENABLED_KEY = "isDTRHubEnabled";

    @NotNull
    public static final String ERROR_CODE_KEY = "errorCode";

    @NotNull
    private static final String ERROR_EVENT_KEY = "DigitalKeyError";

    @NotNull
    public static final String ERROR_EVENT_PROFILE = "ProfileError";

    @NotNull
    public static final String ERROR_MSG = "errorMessage";

    @NotNull
    private static final String ERROR_RES_DETAILS_EVENT = "ReservationDetailsError";

    @NotNull
    public static final String ERROR_TYPE_KEY = "error_type";

    @NotNull
    public static final String EVENT_TYPE_KEY = "event_type";

    @NotNull
    public static final String EXCEPTION_MSG = "exceptionMessage";

    @NotNull
    public static final String FACILITY_ID_KEY = "facilityId";

    @NotNull
    public static final String FIRST_TAP_DATE = "firstTapeDate";

    @NotNull
    private static final String FIRST_TAP_DK_EVENT = "DigitalKeyFirstTap";

    @NotNull
    private static final String HAS_DK_ACCESS = "hasDigitalKeyAccess";

    @NotNull
    public static final String INVALID_RESERVATION = "INVALID_RESERVATION";

    @NotNull
    public static final String INVITATION_CODE_KEY = "invitationCode";

    @NotNull
    private static final String IS_ANY_ACCOMMODATION_CHECKED_IN_KEY = "isAnyAccommodationCheckedIn";

    @NotNull
    private static final String IS_DEVICE_DEACTIVATED = "isDeviceDeactivated";

    @NotNull
    private static final String IS_DISNEY_OWNED_KEY = "isDisneyOwned";

    @NotNull
    public static final String IS_GETTING_LIST_KEY = "isGettingList";

    @NotNull
    public static final String IS_MANAGER = "isManager";

    @NotNull
    public static final String IS_RESORT_ITEM_NULL_KEY = "isResortItemNull";

    @NotNull
    public static final String IS_VALID_RESERVATION_KEY = "isValidReservation";

    @NotNull
    public static final String MISSING_KEYS = "MISSING_KEYS";

    @NotNull
    public static final String NULL_STRING = "null";

    @NotNull
    private static final String OLCI_ELIGIBILITY_KEY = "olciEligibility";

    @NotNull
    private static final String OLCI_ENABLED_KEY = "enableResortOlci";

    @NotNull
    private static final String PART_OF_TRAVEL_PARTY_KEY = "isPartOfTravelParty";

    @NotNull
    private static final String REGISTERED_KEY = "registered";

    @NotNull
    public static final String REGISTRATION = "REGISTRATION";

    @NotNull
    private static final String RESERVATION_END_DATE_KEY = "endDate";

    @NotNull
    public static final String RESERVATION_ID_KEY = "reservationId";

    @NotNull
    private static final String RESERVATION_START_DATE_KEY = "startDate";

    @NotNull
    private static final String RESERVATION_STATUS_KEY = "reservationStatus";

    @NotNull
    private static final String RESORTS_KEY = "isResortInRemoteConfiguration";

    @NotNull
    private static final String RESORT_CARD_LAST_SYNC = "resortCardLastSync";

    @NotNull
    private static final String RESORT_CARD_SYNC_PERIOD_MIN = "resortCardSyncPeriodMin";

    @NotNull
    private static final String RESORT_STATIC_CONTENT_ERROR = "ResortStaticContentError";

    @NotNull
    public static final String RESORT_STATIC_CONTENT_ERROR_TYPE_DB1 = "DB1";

    @NotNull
    public static final String RESORT_STATIC_CONTENT_ERROR_TYPE_DB2 = "DB2";

    @NotNull
    public static final String RESORT_STATIC_CONTENT_ERROR_TYPE_SW = "S";

    @NotNull
    private static final String RESORT_WIDGET_EVENT = "ResortWidgetEvent";

    @NotNull
    public static final String ROOM_NUMBER_KEY = "roomNumber";

    @NotNull
    public static final String SILENT_PUSH_KEY = "comesFromSilentPush";

    @NotNull
    public static final String SWID_KEY = "swid";

    @NotNull
    public static final String TYPE_KEY = "errorType";

    @NotNull
    public static final String UNLOCK = "UNLOCK";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final CommonPreferencesUtils preferencesUtils;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final ResortConfigurationChecker resortConfigurationChecker;

    @NotNull
    private final ResortConfigurationHelper resortConfigurationHelper;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bF\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001JB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010H\u001a\u00020\u00052\b\u0010I\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils$Companion;", "", "<init>", "()V", "CUSTOM_EVENT_TYPE", "", "RESORT_WIDGET_EVENT", "DIGITAL_KEY_DOWNLOAD_SUCCESS_EVENT", "DIGITAL_KEY_SILENT_PUSH_ARRIVED", "COUNTDOWN_CONFIG_EVENT", "RESORT_STATIC_CONTENT_ERROR", "FIRST_TAP_DK_EVENT", "RESERVATION_STATUS_KEY", "ADULT_KEY", "PART_OF_TRAVEL_PARTY_KEY", "IS_DISNEY_OWNED_KEY", "DATE_KEY", "OLCI_ENABLED_KEY", "OLCI_ELIGIBILITY_KEY", "CARD_LOCATION_KEY", "CARD_STATE_KEY", "ERROR_CODE_KEY", "IS_ANY_ACCOMMODATION_CHECKED_IN_KEY", "RESORT_CARD_SYNC_PERIOD_MIN", "RESORT_CARD_LAST_SYNC", "CHECKOUT_SUCCESS_RETRIEVE_EVENT", "CHECKOUT_STATUS_KEY", "DK_C0_ERROR_CODE", "DK_IS_GUEST_MANAGER", "DK_KEY_LABEL", "DK_KEY_ID", "SWID_KEY", "RESERVATION_ID_KEY", "FACILITY_ID_KEY", "ROOM_NUMBER_KEY", "DEVICE_ID_KEY", "FIRST_TAP_DATE", "IS_VALID_RESERVATION_KEY", "IS_RESORT_ITEM_NULL_KEY", "IS_GETTING_LIST_KEY", "EVENT_TYPE_KEY", "ERROR_TYPE_KEY", "ERROR_MSG", "EXCEPTION_MSG", "SILENT_PUSH_KEY", "DK_ERROR_MESSAGE", "INVITATION_CODE_KEY", "IS_MANAGER", "RESORT_STATIC_CONTENT_ERROR_TYPE_DB1", "RESORT_STATIC_CONTENT_ERROR_TYPE_DB2", "RESORT_STATIC_CONTENT_ERROR_TYPE_SW", "REGISTERED_KEY", "DEVICE_DEACTIVATED_KEY", "DK_TOGGLE_KEY", "RESORTS_KEY", "ERROR_EVENT_KEY", "ERROR_EVENT_PROFILE", "NULL_STRING", "TYPE_KEY", "CODE_KEY", CommonNewRelicUtils.REGISTRATION, CommonNewRelicUtils.ACTIVATION, CommonNewRelicUtils.UNLOCK, CommonNewRelicUtils.INVALID_RESERVATION, CommonNewRelicUtils.MISSING_KEYS, "DIGITAL_KEY_CTA_EVENT", "HAS_DK_ACCESS", "IS_DEVICE_DEACTIVATED", "ERROR_RES_DETAILS_EVENT", "RESERVATION_START_DATE_KEY", "RESERVATION_END_DATE_KEY", "DTR_HUB_ENABLED_KEY", "isAValidAttribute", "attribute", "Error", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils$Companion$Error;", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface Error {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String isAValidAttribute(@Nullable String attribute) {
            return (attribute == null || attribute.length() == 0) ? CommonNewRelicUtils.NULL_STRING : attribute;
        }

        private Companion() {
        }
    }

    @Inject
    public CommonNewRelicUtils(@NotNull o oVar, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull CommonPreferencesUtils commonPreferencesUtils, @NotNull x xVar, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull ResortConfigurationChecker resortConfigurationChecker, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.crashHelper = oVar;
        this.profileUserInfoManager = profileUserInfoManager;
        this.preferencesUtils = commonPreferencesUtils;
        this.time = xVar;
        this.resortConfigurationHelper = resortConfigurationHelper;
        this.resortConfigurationChecker = resortConfigurationChecker;
        this.dateTimeUtils = dateTimeUtils;
    }

    @JvmStatic
    @NotNull
    public static final String isAValidAttribute(@Nullable String str) {
        return INSTANCE.isAValidAttribute(str);
    }

    private int isAnyAccommodationCheckedIn(Boolean isAnyAccommodationCheckedIn) {
        return Intrinsics.areEqual(isAnyAccommodationCheckedIn, Boolean.TRUE) ? 1 : 0;
    }

    private int isDKToggle() {
        return getResortConfigurationChecker().isDKEnabled() ? 1 : 0;
    }

    private int isDeviceDeactivated() {
        return getPreferencesUtils().isDeviceDeactivated() ? 1 : 0;
    }

    private int isGuestPartOfReservation(Boolean guestPartOfReservation) {
        return Intrinsics.areEqual(guestPartOfReservation, Boolean.TRUE) ? 1 : 0;
    }

    private boolean isLoggedInUserAdult() {
        return getProfileUserInfoManager().isLoggedInUserAdult();
    }

    private int isOlciEnabled() {
        return getResortConfigurationChecker().isOlciEnabled() ? 1 : 0;
    }

    private int isResortIsDisneyOwned(Boolean resortIsDisneyOwned) {
        return Intrinsics.areEqual(resortIsDisneyOwned, Boolean.TRUE) ? 1 : 0;
    }

    private int isUserRegistered(String userEmail) {
        return getPreferencesUtils().isUserRegistered(userEmail) ? 1 : 0;
    }

    public static /* synthetic */ void trackError$default(CommonNewRelicUtils commonNewRelicUtils, DisneyResortItem disneyResortItem, String str, String str2, String str3, String str4, String str5, boolean z, String str6, Throwable th, String str7, String str8, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackError");
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            z = false;
        }
        if ((i & 128) != 0) {
            str6 = null;
        }
        if ((i & 256) != 0) {
            th = null;
        }
        if ((i & 512) != 0) {
            str7 = null;
        }
        if ((i & 1024) != 0) {
            str8 = null;
        }
        commonNewRelicUtils.trackError(disneyResortItem, str, str2, str3, str4, str5, z, str6, th, str7, str8);
    }

    @NotNull
    public o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    public DateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    @NotNull
    public CommonPreferencesUtils getPreferencesUtils() {
        return this.preferencesUtils;
    }

    @NotNull
    public ProfileUserInfoManager getProfileUserInfoManager() {
        return this.profileUserInfoManager;
    }

    @NotNull
    public ResortConfigurationChecker getResortConfigurationChecker() {
        return this.resortConfigurationChecker;
    }

    @NotNull
    public ResortConfigurationHelper getResortConfigurationHelper() {
        return this.resortConfigurationHelper;
    }

    @NotNull
    public x getTime() {
        return this.time;
    }

    public void trackCheckoutRetrieveInformationSuccess(@Nullable CheckOutDetailsData checkOutDetailsData) {
        CheckoutDetails checkoutDetails;
        ResortItem resortItem;
        ResortItem resortItem2;
        HashMap map = new HashMap();
        Companion companion = INSTANCE;
        map.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        String checkoutSectionStatus = null;
        map.put("reservationId", companion.isAValidAttribute((checkOutDetailsData == null || (resortItem2 = checkOutDetailsData.getResortItem()) == null) ? null : resortItem2.getReservationNumber()));
        map.put("facilityId", companion.isAValidAttribute(FacilityUtilsKt.getFacilityId((checkOutDetailsData == null || (resortItem = checkOutDetailsData.getResortItem()) == null) ? null : resortItem.getFacilityId())));
        map.put(ADULT_KEY, Boolean.valueOf(isLoggedInUserAdult()));
        if (checkOutDetailsData != null && (checkoutDetails = checkOutDetailsData.getCheckoutDetails()) != null) {
            checkoutSectionStatus = checkoutDetails.getCheckoutSectionStatus();
        }
        map.put(CHECKOUT_STATUS_KEY, companion.isAValidAttribute(checkoutSectionStatus));
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, CHECKOUT_SUCCESS_RETRIEVE_EVENT, map);
    }

    public void trackCountdownConfigurationError(@NotNull String errorType, @NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(errorType, TYPE_KEY);
        Intrinsics.checkNotNullParameter(exception, "exception");
        HashMap map = new HashMap();
        map.put("swid", getProfileUserInfoManager().getSwid());
        map.put(ERROR_TYPE_KEY, errorType);
        map.put("errorMessage", exception.getMessage());
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, COUNTDOWN_CONFIG_EVENT, map);
    }

    public void trackDigitalKeyDownloadSuccessEvent(@Nullable DisneyResortItem resortItem, @Nullable String deviceId, @NotNull Pair<String, String> keyInfo) {
        String reservationNumber;
        String facilityId;
        Intrinsics.checkNotNullParameter(keyInfo, "keyInfo");
        HashMap map = new HashMap();
        Companion companion = INSTANCE;
        map.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        String str = NULL_STRING;
        if (resortItem == null || (reservationNumber = resortItem.getReservationNumber()) == null) {
            reservationNumber = NULL_STRING;
        }
        map.put("reservationId", reservationNumber);
        if (resortItem != null && (facilityId = resortItem.getFacilityId()) != null) {
            str = facilityId;
        }
        map.put("facilityId", str);
        map.put(DEVICE_ID_KEY, companion.isAValidAttribute(deviceId));
        map.put(DK_KEY_ID, keyInfo.getFirst());
        map.put(DK_KEY_LABEL, keyInfo.getSecond());
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, DIGITAL_KEY_DOWNLOAD_SUCCESS_EVENT, map);
    }

    public void trackDisplayDigitalKeyCTA(@Nullable ResortItem resortItem, @NotNull AccessManager accessManager) {
        String facilityId;
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        HashMap map = new HashMap();
        Companion companion = INSTANCE;
        map.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        map.put("reservationId", companion.isAValidAttribute(resortItem != null ? resortItem.getReservationNumber() : null));
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = NULL_STRING;
        }
        map.put("facilityId", facilityId);
        map.put(PART_OF_TRAVEL_PARTY_KEY, getProfileUserInfoManager().isGuestPartOfParty(resortItem != null ? DisneyResortItemKt.toDisneyResortItem(resortItem) : null));
        map.put(HAS_DK_ACCESS, Boolean.valueOf(accessManager.currentUserHasDigitalKeyAccess(resortItem)));
        map.put(IS_DEVICE_DEACTIVATED, Integer.valueOf(isDeviceDeactivated()));
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, DIGITAL_KEY_CTA_EVENT, map);
    }

    public void trackError(@Nullable DisneyResortItem resortItem, @NotNull String error, @Nullable String code, @Nullable String mobileKeyErrorMessage, @Nullable String doorId, @Nullable String deviceId, boolean comesFromSilentPush, @Nullable String invitationCode, @Nullable Throwable exception, @Nullable String keyInfoExternalId, @Nullable String keyInfoLabel) {
        String reservationNumber;
        String facilityId;
        Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
        HashMap map = new HashMap();
        Companion companion = INSTANCE;
        map.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        map.put(TYPE_KEY, error);
        map.put("errorCode", code);
        if (Intrinsics.areEqual(code, DK_C0_ERROR_CODE)) {
            map.put("isManager", Boolean.valueOf(getProfileUserInfoManager().isGuestManaged(resortItem != null ? resortItem.getResortItem() : null)));
        }
        map.put("errorMessage", companion.isAValidAttribute(mobileKeyErrorMessage));
        String str = NULL_STRING;
        if (resortItem == null || (reservationNumber = resortItem.getReservationNumber()) == null) {
            reservationNumber = NULL_STRING;
        }
        map.put("reservationId", reservationNumber);
        if (resortItem != null && (facilityId = resortItem.getFacilityId()) != null) {
            str = facilityId;
        }
        map.put("facilityId", str);
        map.put(DEVICE_ID_KEY, companion.isAValidAttribute(deviceId));
        map.put(SILENT_PUSH_KEY, Boolean.valueOf(comesFromSilentPush));
        if (keyInfoExternalId == null) {
            keyInfoExternalId = "-";
        }
        map.put(DK_KEY_ID, keyInfoExternalId);
        if (keyInfoLabel == null) {
            keyInfoLabel = "-";
        }
        map.put(DK_KEY_LABEL, keyInfoLabel);
        if (doorId != null) {
            map.put(ROOM_NUMBER_KEY, companion.isAValidAttribute(doorId));
        }
        if (invitationCode != null) {
            map.put(INVITATION_CODE_KEY, invitationCode);
        }
        if (exception != null && (exception instanceof Exception)) {
            getCrashHelper().recordHandledException((Exception) exception);
        }
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, ERROR_EVENT_KEY, map);
    }

    public void trackErrorInvalidReservation(@Nullable DisneyResortItem resortItem, @NotNull String error, @NotNull String code, @Nullable String deviceId, @Nullable String reservationNumber, boolean isValidReservation, boolean isResortItemNotNull, boolean isGettingList, @Nullable Throwable exception) {
        String reservationNumber2;
        String facilityId;
        Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
        Intrinsics.checkNotNullParameter(code, CheckInServiceConstantsKt.PROPERTY_CODE);
        HashMap map = new HashMap();
        Companion companion = INSTANCE;
        map.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        map.put(TYPE_KEY, error);
        map.put("errorCode", code);
        String str = NULL_STRING;
        if (resortItem == null || (reservationNumber2 = resortItem.getReservationNumber()) == null) {
            reservationNumber2 = NULL_STRING;
        }
        map.put("reservationId", reservationNumber2);
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = NULL_STRING;
        }
        map.put("facilityId", facilityId);
        map.put(DEVICE_ID_KEY, companion.isAValidAttribute(deviceId));
        map.put(IS_VALID_RESERVATION_KEY, Boolean.valueOf(isValidReservation));
        map.put(IS_RESORT_ITEM_NULL_KEY, Boolean.valueOf(isResortItemNotNull));
        map.put(IS_GETTING_LIST_KEY, Boolean.valueOf(isGettingList));
        if (exception != null) {
            String localizedMessage = exception.getLocalizedMessage();
            if (localizedMessage != null) {
                str = localizedMessage;
            }
            map.put("errorMessage", str);
        }
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, ERROR_EVENT_KEY, map);
    }

    public void trackFirstTap(@Nullable String reservationNumber, @Nullable String doorId, @Nullable String deviceId, @Nullable String firsTapDate) {
        HashMap map = new HashMap();
        Companion companion = INSTANCE;
        map.put("swid", companion.isAValidAttribute(getProfileUserInfoManager().getSwid()));
        map.put("reservationId", companion.isAValidAttribute(reservationNumber));
        map.put(DEVICE_ID_KEY, companion.isAValidAttribute(deviceId));
        map.put(ROOM_NUMBER_KEY, companion.isAValidAttribute(doorId));
        map.put(FIRST_TAP_DATE, companion.isAValidAttribute(firsTapDate));
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, FIRST_TAP_DK_EVENT, map);
    }

    public void trackItineraryException(@NotNull IOException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        getCrashHelper().recordHandledException(exception);
    }

    public void trackOlciWidgetEvent(@Nullable ResortItem resortItem, @Nullable Boolean resortIsDisneyOwned, @Nullable Boolean guestPartOfReservation, @Nullable Boolean isAnyAccommodationCheckedIn, @Nullable String resortCardLastSync) {
        String string;
        Object objValueOf;
        List<String> digitalKeyResorts;
        HashMap map = new HashMap();
        map.put("swid", getProfileUserInfoManager().getSwid());
        map.put("reservationId", resortItem != null ? resortItem.getReservationNumber() : null);
        map.put(RESERVATION_STATUS_KEY, resortItem != null ? resortItem.getStatus() : null);
        map.put(ADULT_KEY, Boolean.valueOf(isLoggedInUserAdult()));
        map.put(PART_OF_TRAVEL_PARTY_KEY, Integer.valueOf(isGuestPartOfReservation(guestPartOfReservation)));
        map.put("facilityId", resortItem != null ? resortItem.getFacilityId() : null);
        map.put(IS_DISNEY_OWNED_KEY, Integer.valueOf(isResortIsDisneyOwned(resortIsDisneyOwned)));
        map.put(DATE_KEY, Long.valueOf(getTime().w().getTime()));
        map.put(OLCI_ENABLED_KEY, Integer.valueOf(isOlciEnabled()));
        if ((resortItem != null ? resortItem.getOlciEligibility() : null) != null) {
            map.put(OLCI_ELIGIBILITY_KEY, resortItem.getOlciEligibility().getStatus());
        }
        map.put(REGISTERED_KEY, Integer.valueOf(isUserRegistered(getProfileUserInfoManager().getEmail())));
        map.put(DEVICE_DEACTIVATED_KEY, Integer.valueOf(isDeviceDeactivated()));
        map.put(DK_TOGGLE_KEY, Integer.valueOf(isDKToggle()));
        ResortConfigurationModel.DigitalKeyToggles digitalKeyToggles = getResortConfigurationHelper().getDigitalKeyToggles();
        if (digitalKeyToggles == null || (digitalKeyResorts = digitalKeyToggles.getDigitalKeyResorts()) == null || (string = digitalKeyResorts.toString()) == null) {
            string = NULL_STRING;
        }
        map.put(RESORTS_KEY, string);
        map.put(IS_ANY_ACCOMMODATION_CHECKED_IN_KEY, Integer.valueOf(isAnyAccommodationCheckedIn(isAnyAccommodationCheckedIn)));
        if (resortCardLastSync != null && resortCardLastSync.length() > 0) {
            ResortConfigurationModel.ResortUIToggles resortUIToggles = getResortConfigurationHelper().getResortUIToggles();
            if (resortUIToggles == null || (objValueOf = resortUIToggles.getResortStaticContentSyncPeriodMin()) == null) {
                objValueOf = Integer.valueOf(ResortStaticContentRepositoryImpl.RESORT_STATIC_CONTENT_SYNC_PERIOD_MIN_IN_MINUTES);
            }
            map.put(RESORT_CARD_SYNC_PERIOD_MIN, objValueOf);
            map.put(RESORT_CARD_LAST_SYNC, resortCardLastSync);
        }
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, RESORT_WIDGET_EVENT, map);
    }

    public void trackReservationDetailsError(@Nullable String reservationNumber, @Nullable ResortItem resortItem, @Nullable Boolean resortIsDisneyOwned, @Nullable Boolean guestPartOfReservation, boolean showDTRHub, @Nullable String errorCode, @Nullable String errorMessage) {
        HashMap map = new HashMap();
        map.put("reservationId", reservationNumber);
        map.put("swid", getProfileUserInfoManager().getSwid());
        map.put(ADULT_KEY, Boolean.valueOf(isLoggedInUserAdult()));
        if (resortItem != null) {
            map.put("facilityId", resortItem.getFacilityId());
            map.put(IS_DISNEY_OWNED_KEY, Integer.valueOf(isResortIsDisneyOwned(resortIsDisneyOwned)));
            map.put("isManager", Boolean.valueOf(getProfileUserInfoManager().isGuestManaged(resortItem)));
            map.put(PART_OF_TRAVEL_PARTY_KEY, Integer.valueOf(isGuestPartOfReservation(guestPartOfReservation)));
            map.put(RESERVATION_START_DATE_KEY, resortItem.getStartDateTime());
            map.put(RESERVATION_END_DATE_KEY, resortItem.getEndDateTime());
            map.put(DTR_HUB_ENABLED_KEY, Boolean.valueOf(showDTRHub));
        }
        map.put("errorCode", errorCode);
        map.put("errorMessage", errorMessage);
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, ERROR_RES_DETAILS_EVENT, map);
    }

    public void trackResortStaticContent(@Nullable String swid, @Nullable ResortItem resortItem, @Nullable String cardLocation, @Nullable String cardState, @Nullable String errorCode) {
        HashMap map = new HashMap();
        map.put("swid", swid);
        if (Intrinsics.areEqual(errorCode, RESORT_STATIC_CONTENT_ERROR_TYPE_DB2)) {
            map.put("facilityId", resortItem != null ? resortItem.getFacilityId() : null);
            map.put(CARD_LOCATION_KEY, cardLocation);
            map.put(CARD_STATE_KEY, cardState);
        }
        map.put("errorCode", errorCode);
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, RESORT_STATIC_CONTENT_ERROR, map);
    }

    public void trackSilentPushEvent(@NotNull String action, @Nullable DisneyResortItem resortItem, @Nullable ServiceContent serviceContent, @NotNull String deviceId) {
        String facilityId;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        HashMap map = new HashMap();
        map.put("swid", serviceContent != null ? serviceContent.getUserSwid() : null);
        map.put("reservationId", serviceContent != null ? serviceContent.getReservationNumber() : null);
        if (resortItem == null || (facilityId = resortItem.getFacilityId()) == null) {
            facilityId = NULL_STRING;
        }
        map.put("facilityId", facilityId);
        Companion companion = INSTANCE;
        map.put(DEVICE_ID_KEY, companion.isAValidAttribute(deviceId));
        map.put(EVENT_TYPE_KEY, companion.isAValidAttribute(action));
        getCrashHelper().recordCustomEvent(CUSTOM_EVENT_TYPE, DIGITAL_KEY_SILENT_PUSH_ARRIVED, map);
    }
}
