package com.disney.wdpro.eservices_ui.key.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import java.util.Arrays;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\t\n\u0002\b\u0012\b\u0017\u0018\u0000 I2\u00020\u0001:\u0001IB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0012¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010 J)\u0010%\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010\u001bJ\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u001bJ\u000f\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010\u001bJ\u0019\u0010+\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010\u001bJ\u000f\u0010.\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010\u001bJ\u0017\u0010/\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u0010,J\u000f\u00100\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u0010\u001bJ\u000f\u00101\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u0010\u001bJ\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010,J!\u00105\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0013J\u0019\u00107\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b7\u0010,JG\u0010=\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010<\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b=\u0010>J)\u0010?\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u0002082\u0006\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0011H\u0016¢\u0006\u0004\bA\u0010\u001bJ)\u0010B\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020\f2\u0006\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CJ!\u0010D\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\bD\u0010 J\u0019\u0010E\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bE\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010H¨\u0006J"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/KeyAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "profileUserInfoManager", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "affiliationsCache", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;)V", "", "format", "", "state", "getMessageByState", "(Ljava/lang/String;I)Ljava/lang/String;", "statusMessage", "", "trackErrorState", "(Ljava/lang/String;Ljava/lang/String;)V", "confirmationNumber", "callingName", "", "firstTime", "trackDoorOpening", "(Ljava/lang/String;Ljava/lang/String;Z)V", "trackLanding", "()V", "trackCallGuestServicesButtonPressed", "trackTryAgainButton", "trackDismissButtonPressedOnErrorState", "trackRetryErrorState", "(Ljava/lang/String;I)V", "trackHardStopErrorState", "resortName", "bookingWindow", "currentStatusText", "trackInactiveState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackInactiveLearnMoreAction", "trackErrorLearnMoreAction", "trackAgreeAction", "trackDisagreeAction", "trackActivateState", "(Ljava/lang/String;)V", "trackShowRoomNumberButtonPressed", "trackShowRoomState", "trackBluetoothError", "trackTurnOnBluetoothPressed", "trackBluetoothErrorLearnMorePressed", "message", "trackNonDTR", "action", "trackSilentPushAction", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "trackDeepLinkAction", "", "daysLeft", "reservationNights", "startReservationDate", "facilityId", "trackDigitalKeyFlowStart", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V", "trackNotSupportedState", "(Ljava/lang/String;JLjava/lang/String;)V", "trackNotSupportedLearnMorePressed", "trackStateRegisteringDeviceOnForeground", "(Ljava/lang/String;ILjava/lang/String;)V", "trackStateRegisteringDeviceOnBackground", "trackStartCheckIn", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class KeyAnalyticsUtils {

    @NotNull
    private static final String ACTIVATION = "activation";

    @NotNull
    private static final String AGREE_ACTION = "YesIAgree";

    @NotNull
    private static final String ALERT_MESSAGE_CATEGORY_KEY = "alert.message";

    @NotNull
    private static final String BACKGROUND_CALL_MESSAGE = "itinerary background call";

    @NotNull
    private static final String BOOKING_DATE = "booking.date";

    @NotNull
    private static final String BOOKING_WINDOW = "booking.window";

    @NotNull
    private static final String CALL_GUEST_SERVICES_ACTION = "CallGuestServices";

    @NotNull
    private static final String CONFIRMATION_KEY = "confirmation";

    @NotNull
    private static final String DEEP_LINK_ACTION = "DeepLinkDigitalKey";

    @NotNull
    private static final String DIGITAL_KEY_ACTIVATE_STATE = "content/myplans/detail/resort/key/activate";

    @NotNull
    private static final String DIGITAL_KEY_DEVICE_REGISTRATION_BACKGROUND = "content/myplans/detail/resort/key/registration/silent/itinerarybackground";

    @NotNull
    private static final String DIGITAL_KEY_DEVICE_REGISTRATION_FOREGROUND = "content/myplans/detail/resort/key/registration/pleasewait";

    @NotNull
    private static final String DIGITAL_KEY_ERROR_STATE = "content/myplans/detail/resort/key/error";

    @NotNull
    private static final String DIGITAL_KEY_FLOW_START = "DigitalKeyFlowStart";

    @NotNull
    private static final String DIGITAL_KEY_HARD_STOP_ERROR_STATE = "content/myplans/detail/resort/key/%s/error/hardstop";

    @NotNull
    private static final String DIGITAL_KEY_INACTIVE_STATE = "content/myplans/detail/resort/key/landing/inactive";

    @NotNull
    private static final String DIGITAL_KEY_LANDING_ROOM_STATE = "content/myplans/detail/resort/key/landing/room";

    @NotNull
    private static final String DIGITAL_KEY_LANDING_STATE = "content/myplans/detail/resort/key/landing";

    @NotNull
    private static final String DIGITAL_KEY_NOT_SUPPORTED_STATE = "content/myplans/detail/resort/key/landing/error/devicenotsupported";

    @NotNull
    private static final String DIGITAL_KEY_RETRY_ERROR_STATE = "content/myplans/detail/resort/key/%s/error/retry";

    @NotNull
    private static final String DISAGREE_ACTION = "NoNotNow";

    @NotNull
    private static final String DISMISS_ACTION = "Dismiss";

    @NotNull
    private static final String FIRST_TIME_KEY = "firsttime";

    @NotNull
    private static final String FIRST_TIME_VALUE = "1";

    @NotNull
    private static final String LEARN_MORE_ACTION = "LearnMore";

    @NotNull
    private static final String LENGTH_OF_STAY = "lengthofstay";

    @NotNull
    private static final String LINK_CATEGORY_DIGITAL_KEY = "DigitalKey";

    @NotNull
    private static final String LINK_CATEGORY_DIGITAL_KEY_INACTIVE = "DigitalKeyInactive";

    @NotNull
    private static final String LINK_CATEGORY_DIGITAL_KEY_LANDING = "DigitalKeyLanding";

    @NotNull
    private static final String LINK_CATEGORY_DK_NOT_SUPPORTED = "DigitalKeyDeviceNotSupported";

    @NotNull
    private static final String LINK_CATEGORY_DK_SILENT_PUSH_VALUE = "DigitalKeySilentPush";

    @NotNull
    private static final String LINK_CATEGORY_DK_START_CHECK_IN = "DigitalKeyStartCheckIn";

    @NotNull
    private static final String LINK_CATEGORY_ERROR = "DigitalKeyError";

    @NotNull
    private static final String LINK_CATEGORY_KEY = "link.category";

    @NotNull
    private static final String NOT_FIRST_TIME_VALUE = "0";

    @NotNull
    private static final String ONE_SOURCE_ID = "onesourceid";

    @NotNull
    private static final String OPENING_DOOR_STATE = "content/myplans/detail/resort/key/opening";

    @NotNull
    private static final String PAGE_DETAILNAME = "page.detailname";

    @NotNull
    private static final String REGISTRATION = "registration";

    @NotNull
    private static final String SHOW_ROOM_NUMBER_ACTION = "ShowRoomNumber";

    @NotNull
    private static final String TRY_AGAIN_ACTION = "TryAgain";

    @NotNull
    private static final String TURN_ON_BLUETOOTH = "TurnOnBluetooth";

    @NotNull
    private static final String UNLOCK = "unlock";

    @NotNull
    private final AffiliationsCache affiliationsCache;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @JvmField
    public static final String RESORT_KEY_FRAGMENT = ResortKeyFragment.class.getSimpleName();

    @Inject
    public KeyAnalyticsUtils(@NotNull k kVar, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull AffiliationsCache affiliationsCache) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(affiliationsCache, "affiliationsCache");
        this.analyticsHelper = kVar;
        this.profileUserInfoManager = profileUserInfoManager;
        this.affiliationsCache = affiliationsCache;
    }

    private String getMessageByState(String format, int state) {
        if (state == 7) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(format, Arrays.copyOf(new Object[]{REGISTRATION}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (state == 8) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(format, Arrays.copyOf(new Object[]{ACTIVATION}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (state != 9) {
            return "";
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(format, Arrays.copyOf(new Object[]{UNLOCK}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    private void trackErrorState(String state, String statusMessage) {
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("link.category", LINK_CATEGORY_ERROR);
        mapAddAffiliationsToContext$default.put(ALERT_MESSAGE_CATEGORY_KEY, statusMessage);
        this.analyticsHelper.d(state, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackActivateState(@Nullable String confirmationNumber) {
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("link.category", "DigitalKey");
        if (confirmationNumber == null) {
            confirmationNumber = "";
        }
        mapAddAffiliationsToContext$default.put("confirmation", confirmationNumber);
        this.analyticsHelper.d(DIGITAL_KEY_ACTIVATE_STATE, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackAgreeAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "DigitalKey");
        this.analyticsHelper.b(AGREE_ACTION, mapR);
    }

    public void trackBluetoothError(@NotNull String statusMessage) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("link.category", LINK_CATEGORY_ERROR);
        mapAddAffiliationsToContext$default.put(ALERT_MESSAGE_CATEGORY_KEY, statusMessage);
        this.analyticsHelper.d(DIGITAL_KEY_ERROR_STATE, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackBluetoothErrorLearnMorePressed() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_ERROR);
        this.analyticsHelper.b(LEARN_MORE_ACTION, mapR);
    }

    public void trackCallGuestServicesButtonPressed() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_ERROR);
        this.analyticsHelper.b(CALL_GUEST_SERVICES_ACTION, mapR);
    }

    public void trackDeepLinkAction(@Nullable String reservationNumber) {
        if (reservationNumber == null || reservationNumber.length() == 0) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put("link.category", "DigitalKey");
            this.analyticsHelper.b(DEEP_LINK_ACTION, mapR);
        }
    }

    public void trackDigitalKeyFlowStart(@Nullable String confirmationNumber, @Nullable String resortName, long daysLeft, long reservationNights, @Nullable String startReservationDate, @Nullable String facilityId) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "DigitalKey");
        mapR.put("page.detailname", resortName);
        mapR.put("confirmation", confirmationNumber);
        mapR.put("booking.window", String.valueOf(daysLeft));
        mapR.put(LENGTH_OF_STAY, String.valueOf(reservationNights));
        mapR.put("booking.date", startReservationDate);
        mapR.put("onesourceid", facilityId);
        this.analyticsHelper.b(DIGITAL_KEY_FLOW_START, mapR);
    }

    public void trackDisagreeAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", "DigitalKey");
        this.analyticsHelper.b(DISAGREE_ACTION, mapR);
    }

    public void trackDismissButtonPressedOnErrorState() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_ERROR);
        this.analyticsHelper.b("Dismiss", mapR);
    }

    public void trackDoorOpening(@Nullable String confirmationNumber, @NotNull String callingName, boolean firstTime) {
        Intrinsics.checkNotNullParameter(callingName, "callingName");
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("link.category", "DigitalKey");
        mapAddAffiliationsToContext$default.put("confirmation", confirmationNumber);
        mapAddAffiliationsToContext$default.put(FIRST_TIME_KEY, firstTime ? FIRST_TIME_VALUE : "0");
        this.analyticsHelper.d(OPENING_DOOR_STATE, callingName, mapAddAffiliationsToContext$default);
    }

    public void trackErrorLearnMoreAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_ERROR);
        this.analyticsHelper.b(LEARN_MORE_ACTION, mapR);
    }

    public void trackHardStopErrorState(@NotNull String statusMessage, int state) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        trackErrorState(getMessageByState(DIGITAL_KEY_HARD_STOP_ERROR_STATE, state), statusMessage);
    }

    public void trackInactiveLearnMoreAction() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_DIGITAL_KEY_INACTIVE);
        this.analyticsHelper.b(LEARN_MORE_ACTION, mapR);
    }

    public void trackInactiveState(@Nullable String resortName, @NotNull String bookingWindow, @NotNull String currentStatusText) {
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(currentStatusText, "currentStatusText");
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("page.detailname", resortName);
        mapAddAffiliationsToContext$default.put("booking.window", bookingWindow);
        mapAddAffiliationsToContext$default.put(ALERT_MESSAGE_CATEGORY_KEY, currentStatusText);
        this.analyticsHelper.d(DIGITAL_KEY_INACTIVE_STATE, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackLanding() {
        this.analyticsHelper.d(DIGITAL_KEY_LANDING_STATE, RESORT_KEY_FRAGMENT, KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null));
    }

    public void trackNonDTR(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        trackHardStopErrorState(message, 8);
    }

    public void trackNotSupportedLearnMorePressed() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_DK_NOT_SUPPORTED);
        this.analyticsHelper.b(LEARN_MORE_ACTION, mapR);
    }

    public void trackNotSupportedState(@Nullable String resortName, long bookingWindow, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("page.detailname", resortName);
        mapAddAffiliationsToContext$default.put("booking.window", String.valueOf(bookingWindow));
        mapAddAffiliationsToContext$default.put(ALERT_MESSAGE_CATEGORY_KEY, message);
        this.analyticsHelper.d(DIGITAL_KEY_NOT_SUPPORTED_STATE, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackRetryErrorState(@NotNull String statusMessage, int state) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        trackErrorState(getMessageByState(DIGITAL_KEY_RETRY_ERROR_STATE, state), statusMessage);
    }

    public void trackShowRoomNumberButtonPressed() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_DIGITAL_KEY_LANDING);
        this.analyticsHelper.b(SHOW_ROOM_NUMBER_ACTION, mapR);
    }

    public void trackShowRoomState() {
        this.analyticsHelper.d(DIGITAL_KEY_LANDING_ROOM_STATE, RESORT_KEY_FRAGMENT, KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null));
    }

    public void trackSilentPushAction(@Nullable String resortName, @NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_DK_SILENT_PUSH_VALUE);
        mapR.put("page.detailname", resortName);
        this.analyticsHelper.b(action, mapR);
    }

    public void trackStartCheckIn(@Nullable String confirmationNumber) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_DK_START_CHECK_IN);
        mapR.put("confirmation", confirmationNumber);
        this.analyticsHelper.b(CommonAnalyticsUtils.START_CHECK_IN_ACTION, mapR);
    }

    public void trackStateRegisteringDeviceOnBackground(@Nullable String resortName, int bookingWindow) {
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("page.detailname", resortName);
        mapAddAffiliationsToContext$default.put("booking.window", String.valueOf(bookingWindow));
        mapAddAffiliationsToContext$default.put(ALERT_MESSAGE_CATEGORY_KEY, BACKGROUND_CALL_MESSAGE);
        this.analyticsHelper.d(DIGITAL_KEY_DEVICE_REGISTRATION_BACKGROUND, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackStateRegisteringDeviceOnForeground(@Nullable String resortName, int bookingWindow, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Map mapAddAffiliationsToContext$default = KeyAnalyticsUtilsKt.addAffiliationsToContext$default(this.affiliationsCache, this.profileUserInfoManager, null, null, 12, null);
        mapAddAffiliationsToContext$default.put("page.detailname", resortName);
        mapAddAffiliationsToContext$default.put("booking.window", String.valueOf(bookingWindow));
        mapAddAffiliationsToContext$default.put(ALERT_MESSAGE_CATEGORY_KEY, message);
        this.analyticsHelper.d(DIGITAL_KEY_DEVICE_REGISTRATION_FOREGROUND, RESORT_KEY_FRAGMENT, mapAddAffiliationsToContext$default);
    }

    public void trackTryAgainButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_ERROR);
        this.analyticsHelper.b(TRY_AGAIN_ACTION, mapR);
    }

    public void trackTurnOnBluetoothPressed() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("link.category", LINK_CATEGORY_ERROR);
        this.analyticsHelper.b(TURN_ON_BLUETOOTH, mapR);
    }
}
