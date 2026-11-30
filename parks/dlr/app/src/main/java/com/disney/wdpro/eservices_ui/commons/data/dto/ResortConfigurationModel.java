package com.disney.wdpro.eservices_ui.commons.data.dto;

import com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 \u00182\u00020\u0001:\r\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel;", "", "<init>", "()V", "strings", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortStrings;", "getStrings", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortStrings;", "toggles", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortToggles;", "getToggles", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortToggles;", "ResortStrings", "ResortToggles", "DigitalKeyStrings", "DigitalKeyToggles", "FolioToggles", "DineToggles", "DTRToggles", "ResortUIToggles", "OlciToggles", "CheckoutToggles", "MagicBandsToggles", "DigitalKeyGuestPhoneNumbers", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortConfigurationModel {

    @NotNull
    public static final String ACCEPTANCE_HEADER_KEY = "acceptanceHeader";

    @NotNull
    public static final String ACCEPTANCE_MESSAGE_HYPER_LINK_KEY = "acceptanceMessageHyperlink";

    @NotNull
    public static final String ACCEPTANCE_MESSAGE_KEY = "acceptanceMessage";

    @NotNull
    public static final String ADVICE_TITLE_KEY = "adviceTitle";

    @NotNull
    public static final String ALERT_ACCEPT_BUTTON_KEY = "alertAcceptButton";

    @NotNull
    public static final String ALERT_CANCEL_BUTTON_KEY = "alertCancelButton";

    @NotNull
    public static final String ALERT_SETTINGS_BUTTON_KEY = "alertSettingsButton";

    @NotNull
    public static final String ASSA_UNLOCK_ERROR_KEY = "errorMessagesAssaUnlockError";

    @NotNull
    public static final String BLUETOOTH_DENIED_SUBTITLE_KEY = "bluetoothDeniedSubtitle";

    @NotNull
    public static final String BLUETOOTH_NOT_ALLOWED_HEADLINE_KEY = "bluetoothNotAllowedHeadline";

    @NotNull
    public static final String BLUETOOTH_OFF_ALERT_HEADLINE_KEY = "bluetoothOffAlertHeadline";

    @NotNull
    public static final String BLUETOOTH_OFF_BUTTON_KEY = "bluetoothOffButton";

    @NotNull
    public static final String BLUETOOTH_OFF_HEADLINE_KEY = "bluetoothOffHeadline";

    @NotNull
    public static final String BLUETOOTH_OFF_SUB_LINE_HINT_KEY = "bluetoothOffSublineHint";

    @NotNull
    public static final String BLUETOOTH_OFF_SUB_LINE_KEY = "bluetoothOffSubline";

    @NotNull
    public static final String BLUETOOTH_SETTING_BUTTON_KEY = "bluetoothSettingButton";

    @NotNull
    public static final String BUTTON_TITLE_KEY = "buttonTitle";

    @NotNull
    public static final String CALL_SERVICES_BUTTON_KEY = "callServicesButton";

    @NotNull
    public static final String DEVICE_NOT_SUPPORT_BLE_HEADLINE_KEY = "deviceNotSupportBLEHeadline";

    @NotNull
    public static final String DISCLAIMER_TEXT_KEY = "disclaimerText";

    @NotNull
    public static final String ENABLE_LOCATION_BUTTON_ACCESSIBILITY_KEY = "enableLocationButtonAccessibility";

    @NotNull
    public static final String ENABLE_LOCATION_BUTTON_KEY = "enableLocationButton";

    @NotNull
    public static final String ENABLE_LOCATION_DESCRIPTION_KEY = "enableLocationDescription";

    @NotNull
    public static final String ENABLE_LOCATION_STATUS_KEY = "enableLocationStatus";

    @NotNull
    public static final String ENABLE_NEARBY_DEVICES_BUTTON_ACCESSIBILITY_KEY = "enableNearbyDevicesButtonAccessibility";

    @NotNull
    public static final String ENABLE_NEARBY_DEVICES_BUTTON_KEY = "enableNearbyDevicesButton";

    @NotNull
    public static final String ENABLE_NEARBY_DEVICES_DESCRIPTION_KEY = "enableNearbyDevicesDescription";

    @NotNull
    public static final String ENABLE_NEARBY_DEVICES_STATUS_KEY = "enableNearbyDevicesStatus";

    @NotNull
    public static final String ERROR_DEACTIVATED_KEY = "errorDeactivated";

    @NotNull
    public static final String ERROR_DEAD_BOLT_KEY = "errorDeadBolt";

    @NotNull
    public static final String ERROR_KEY = "error";

    @NotNull
    public static final String ERROR_NO_RETRY_KEY = "errorNoRetry";

    @NotNull
    public static final String ERROR_WRONG_ACCESS_KEY = "errorWrongAccess";

    @NotNull
    public static final String GUEST_NOT_IN_TRAVEL_PARTY = "guestNotInTravelParty";

    @NotNull
    public static final String HARD_STOP_CODE_KEY = "errorMessagesHardStopReference";

    @NotNull
    public static final String HEADER_TITLE_KEY = "headerTitle";

    @NotNull
    public static final String HEADLINE_KEY = "headline";

    @NotNull
    public static final String LEAR_MORE_BUTTON_KEY = "learnMoreButton";

    @NotNull
    public static final String LOADING_ACCESSIBILITY_KEY = "loadingAccessibility";

    @NotNull
    public static final String LOADING_KEY = "loading";

    @NotNull
    public static final String MB_DESC_KEY = "description";

    @NotNull
    public static final String MB_ICON = "icon";

    @NotNull
    public static final String MB_PRIMARY_BTN = "primaryButton";

    @NotNull
    public static final String MB_SECONDARY_BTN = "secondaryButton";

    @NotNull
    public static final String MB_TITLE_KEY = "title";

    @NotNull
    public static final String NON_DTR_ELIGIBLE_ACCESSIBILITY_KEY = "nonDtrEligibleAccessibilityLabel";

    @NotNull
    public static final String NON_DTR_ELIGIBLE_KEY = "nonDtrEligible";

    @NotNull
    public static final String OPT_IN_AGREE_BUTTON_KEY = "optInAgreeButton";

    @NotNull
    public static final String OPT_IN_DISAGREE_BUTTON_KEY = "optInDisagreeButton";

    @NotNull
    public static final String ROOM_CHECK_BACK_LABEL_KEY = "roomCheckBackLabel";

    @NotNull
    public static final String ROOM_NOT_READY_ACCESSIBILITY_KEY = "roomNotReadyAccessibility";

    @NotNull
    public static final String ROOM_NOT_READY_KEY = "roomNotReady";

    @NotNull
    public static final String ROOM_NUMBER_EMPTY_KEY = "roomNumberEmpty";

    @NotNull
    public static final String ROOM_NUMBER_LABEL_KEY = "roomNumberLabel";

    @NotNull
    public static final String ROOM_READY_HEADLINE_KEY = "roomReadyHeadline";

    @NotNull
    public static final String SHOW_ROOM_NUMBER_BUTTON_KEY = "showRoomNumberButton";

    @NotNull
    public static final String START_CHECK_INT_BUTTON_KEY = "startCheckInButton";

    @NotNull
    public static final String SUCCESS_HEADING_KEY = "successHeading";

    @NotNull
    public static final String SUCCESS_KEY = "success";

    @NotNull
    public static final String TITLE_KEY = "title";

    @NotNull
    public static final String TRY_AGAIN_ERROR_BUTTON_KEY = "tryAgainErrorButton";

    @NotNull
    public static final String WAIT_TO_UNLOCK_DOOR_COUNT_DOWN_KEY = "waitToUnlockDoorCountDown";

    @Nullable
    private final ResortStrings strings;

    @Nullable
    private final ResortToggles toggles;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$CheckoutToggles;", "", "<init>", "()V", "minAppVersionForCheckoutCTA", "", "getMinAppVersionForCheckoutCTA", "()Ljava/lang/String;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class CheckoutToggles {

        @Nullable
        private final String minAppVersionForCheckoutCTA;

        @Nullable
        public String getMinAppVersionForCheckoutCTA() {
            return this.minAppVersionForCheckoutCTA;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DTRToggles;", "", "<init>", "()V", "minAppVersionForDTRHub", "", "getMinAppVersionForDTRHub", "()Ljava/lang/String;", "emergencyResortCopyForDTR", "getEmergencyResortCopyForDTR", "learnMoreFacilityIdDTR", "getLearnMoreFacilityIdDTR", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class DTRToggles {

        @Nullable
        private final String emergencyResortCopyForDTR;

        @Nullable
        private final String learnMoreFacilityIdDTR;

        @Nullable
        private final String minAppVersionForDTRHub;

        @Nullable
        public String getEmergencyResortCopyForDTR() {
            return this.emergencyResortCopyForDTR;
        }

        @Nullable
        public String getLearnMoreFacilityIdDTR() {
            return this.learnMoreFacilityIdDTR;
        }

        @Nullable
        public String getMinAppVersionForDTRHub() {
            return this.minAppVersionForDTRHub;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyGuestPhoneNumbers;", "", "<init>", "()V", OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "", "getPhone", "()Ljava/lang/String;", "resortId", "getResortId", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class DigitalKeyGuestPhoneNumbers {

        @Nullable
        private final String phone;

        @Nullable
        private final String resortId;

        @Nullable
        public String getPhone() {
            return this.phone;
        }

        @Nullable
        public String getResortId() {
            return this.resortId;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\"\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\"\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\"\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyStrings;", "", "<init>", "()V", "commons", "", "", "getCommons", "()Ljava/util/Map;", "registering", "getRegistering", "registered", "getRegistered", "activation", "getActivation", "activating", "getActivating", "bluetooth", "getBluetooth", "location", "getLocation", "unlock", "getUnlock", "magicBandReminder", "getMagicBandReminder", "multiRoom", "getMultiRoom", "nearbyDevices", "getNearbyDevices", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class DigitalKeyStrings {

        @Nullable
        private final Map<String, String> activating;

        @Nullable
        private final Map<String, String> activation;

        @Nullable
        private final Map<String, String> bluetooth;

        @Nullable
        private final Map<String, String> commons;

        @Nullable
        private final Map<String, String> location;

        @Nullable
        private final Map<String, String> magicBandReminder;

        @Nullable
        private final Map<String, String> multiRoom;

        @Nullable
        private final Map<String, String> nearbyDevices;

        @Nullable
        private final Map<String, String> registered;

        @Nullable
        private final Map<String, String> registering;

        @Nullable
        private final Map<String, String> unlock;

        @Nullable
        public Map<String, String> getActivating() {
            return this.activating;
        }

        @Nullable
        public Map<String, String> getActivation() {
            return this.activation;
        }

        @Nullable
        public Map<String, String> getBluetooth() {
            return this.bluetooth;
        }

        @Nullable
        public Map<String, String> getCommons() {
            return this.commons;
        }

        @Nullable
        public Map<String, String> getLocation() {
            return this.location;
        }

        @Nullable
        public Map<String, String> getMagicBandReminder() {
            return this.magicBandReminder;
        }

        @Nullable
        public Map<String, String> getMultiRoom() {
            return this.multiRoom;
        }

        @Nullable
        public Map<String, String> getNearbyDevices() {
            return this.nearbyDevices;
        }

        @Nullable
        public Map<String, String> getRegistered() {
            return this.registered;
        }

        @Nullable
        public Map<String, String> getRegistering() {
            return this.registering;
        }

        @Nullable
        public Map<String, String> getUnlock() {
            return this.unlock;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyToggles;", "", "<init>", "()V", "digitalKeyLearnMoreFacilityId", "", "getDigitalKeyLearnMoreFacilityId", "()Ljava/lang/String;", "magicAccessLearnMoreDeeplink", "getMagicAccessLearnMoreDeeplink", "minAppVersionForMBTakeover", "getMinAppVersionForMBTakeover", "minAppVersionForDigitalKey", "getMinAppVersionForDigitalKey", "delayToCallGemActivationInMillis", "getDelayToCallGemActivationInMillis", "digitalKeyResorts", "", "getDigitalKeyResorts", "()Ljava/util/List;", "digitalKeyGuestServicePhoneNumbers", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyGuestPhoneNumbers;", "getDigitalKeyGuestServicePhoneNumbers", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class DigitalKeyToggles {

        @Nullable
        private final String delayToCallGemActivationInMillis;

        @Nullable
        private final List<DigitalKeyGuestPhoneNumbers> digitalKeyGuestServicePhoneNumbers;

        @Nullable
        private final String digitalKeyLearnMoreFacilityId;

        @Nullable
        private final List<String> digitalKeyResorts;

        @Nullable
        private final String magicAccessLearnMoreDeeplink;

        @Nullable
        private final String minAppVersionForDigitalKey;

        @Nullable
        private final String minAppVersionForMBTakeover;

        @Nullable
        public String getDelayToCallGemActivationInMillis() {
            return this.delayToCallGemActivationInMillis;
        }

        @Nullable
        public List<DigitalKeyGuestPhoneNumbers> getDigitalKeyGuestServicePhoneNumbers() {
            return this.digitalKeyGuestServicePhoneNumbers;
        }

        @Nullable
        public String getDigitalKeyLearnMoreFacilityId() {
            return this.digitalKeyLearnMoreFacilityId;
        }

        @Nullable
        public List<String> getDigitalKeyResorts() {
            return this.digitalKeyResorts;
        }

        @Nullable
        public String getMagicAccessLearnMoreDeeplink() {
            return this.magicAccessLearnMoreDeeplink;
        }

        @Nullable
        public String getMinAppVersionForDigitalKey() {
            return this.minAppVersionForDigitalKey;
        }

        @Nullable
        public String getMinAppVersionForMBTakeover() {
            return this.minAppVersionForMBTakeover;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DineToggles;", "", "<init>", "()V", "enableResortDiningPlans", "", "getEnableResortDiningPlans", "()Ljava/lang/String;", "minAppVersionForResortDiningPlanHistory", "getMinAppVersionForResortDiningPlanHistory", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class DineToggles {

        @Nullable
        private final String enableResortDiningPlans;

        @Nullable
        private final String minAppVersionForResortDiningPlanHistory;

        @Nullable
        public String getEnableResortDiningPlans() {
            return this.enableResortDiningPlans;
        }

        @Nullable
        public String getMinAppVersionForResortDiningPlanHistory() {
            return this.minAppVersionForResortDiningPlanHistory;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$FolioToggles;", "", "<init>", "()V", "enableResortFolio", "", "getEnableResortFolio", "()Ljava/lang/String;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class FolioToggles {

        @Nullable
        private final String enableResortFolio;

        @Nullable
        public String getEnableResortFolio() {
            return this.enableResortFolio;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$MagicBandsToggles;", "", "<init>", "()V", "minAppVersionForMBOptOut", "", "getMinAppVersionForMBOptOut", "()Ljava/lang/String;", "resortMBOptOutMinDays", "getResortMBOptOutMinDays", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class MagicBandsToggles {

        @Nullable
        private final String minAppVersionForMBOptOut;

        @Nullable
        private final String resortMBOptOutMinDays;

        @Nullable
        public String getMinAppVersionForMBOptOut() {
            return this.minAppVersionForMBOptOut;
        }

        @Nullable
        public String getResortMBOptOutMinDays() {
            return this.resortMBOptOutMinDays;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$OlciToggles;", "", "<init>", "()V", "enableResortOLCI", "", "getEnableResortOLCI", "()Ljava/lang/String;", "resortOlciGate", "getResortOlciGate", "minAppVersionForSYW", "getMinAppVersionForSYW", "learnMoreFacilityDetailForSYW", "getLearnMoreFacilityDetailForSYW", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class OlciToggles {

        @Nullable
        private final String enableResortOLCI;

        @Nullable
        private final String learnMoreFacilityDetailForSYW;

        @Nullable
        private final String minAppVersionForSYW;

        @Nullable
        private final String resortOlciGate;

        @Nullable
        public String getEnableResortOLCI() {
            return this.enableResortOLCI;
        }

        @Nullable
        public String getLearnMoreFacilityDetailForSYW() {
            return this.learnMoreFacilityDetailForSYW;
        }

        @Nullable
        public String getMinAppVersionForSYW() {
            return this.minAppVersionForSYW;
        }

        @Nullable
        public String getResortOlciGate() {
            return this.resortOlciGate;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortStrings;", "", "<init>", "()V", CommonAnalyticsUtils.DIGITAL_KEY, "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyStrings;", "getDigitalKey", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyStrings;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ResortStrings {

        @Nullable
        private final DigitalKeyStrings digitalKey;

        @Nullable
        public DigitalKeyStrings getDigitalKey() {
            return this.digitalKey;
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortToggles;", "", "<init>", "()V", CommonAnalyticsUtils.DIGITAL_KEY, "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyToggles;", "getDigitalKey", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DigitalKeyToggles;", CheckOutView.SCREEN_TITLE_FOLIO, "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$FolioToggles;", "getFolio", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$FolioToggles;", "resort", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortUIToggles;", "getResort", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortUIToggles;", DeepLinkUriParserUtils.CHECK_IN_FLAG, "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$OlciToggles;", "getOlci", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$OlciToggles;", "dine", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DineToggles;", "getDine", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DineToggles;", "dtrhub", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DTRToggles;", "getDtrhub", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$DTRToggles;", "checkout", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$CheckoutToggles;", "getCheckout", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$CheckoutToggles;", "magicband", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$MagicBandsToggles;", "getMagicband", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$MagicBandsToggles;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ResortToggles {

        @Nullable
        private final CheckoutToggles checkout;

        @Nullable
        private final DigitalKeyToggles digitalKey;

        @Nullable
        private final DineToggles dine;

        @Nullable
        private final DTRToggles dtrhub;

        @Nullable
        private final FolioToggles folio;

        @Nullable
        private final MagicBandsToggles magicband;

        @Nullable
        private final OlciToggles olci;

        @Nullable
        private final ResortUIToggles resort;

        @Nullable
        public CheckoutToggles getCheckout() {
            return this.checkout;
        }

        @Nullable
        public DigitalKeyToggles getDigitalKey() {
            return this.digitalKey;
        }

        @Nullable
        public DineToggles getDine() {
            return this.dine;
        }

        @Nullable
        public DTRToggles getDtrhub() {
            return this.dtrhub;
        }

        @Nullable
        public FolioToggles getFolio() {
            return this.folio;
        }

        @Nullable
        public MagicBandsToggles getMagicband() {
            return this.magicband;
        }

        @Nullable
        public OlciToggles getOlci() {
            return this.olci;
        }

        @Nullable
        public ResortUIToggles getResort() {
            return this.resort;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ResortConfigurationModel$ResortUIToggles;", "", "<init>", "()V", "resortStaticContentSyncPeriodMin", "", "getResortStaticContentSyncPeriodMin", "()Ljava/lang/String;", "minAppVersionForNextBusSchedules", "getMinAppVersionForNextBusSchedules", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ResortUIToggles {

        @Nullable
        private final String minAppVersionForNextBusSchedules;

        @Nullable
        private final String resortStaticContentSyncPeriodMin;

        @Nullable
        public String getMinAppVersionForNextBusSchedules() {
            return this.minAppVersionForNextBusSchedules;
        }

        @Nullable
        public String getResortStaticContentSyncPeriodMin() {
            return this.resortStaticContentSyncPeriodMin;
        }
    }

    @Nullable
    public ResortStrings getStrings() {
        return this.strings;
    }

    @Nullable
    public ResortToggles getToggles() {
        return this.toggles;
    }
}
