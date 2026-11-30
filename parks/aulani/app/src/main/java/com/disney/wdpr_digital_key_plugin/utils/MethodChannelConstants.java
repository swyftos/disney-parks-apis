package com.disney.wdpr_digital_key_plugin.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/utils/MethodChannelConstants;", "", "<init>", "()V", "METHOD_CHANNEL_NAME", "", "EVENT_CHANNEL_NAME", "START_DEVICE_REGISTRATION", "START_BACKGROUND_DEVICE_REGISTRATION", "CONTINUE_DEVICE_REGISTRATION_SUCCESS", "CONTINUE_DEVICE_REGISTRATION_FAILURE", "CONTINUE_DEVICE_ACTIVATION_SUCCCESS", "CONTINUE_DEVICE_ACTIVATION_FAILURE", "LEARN_MORE", "ENABLE_LOCATION_PERMISSION", "RETRY_REGISTRATION", "RETRY_ACTIVATION", "RETRY_UNLOCK_DOOR", "CALL_GUEST_SERVICES", "OPT_IN_APPROVED", "OPT_IN_DENIED", "BLUETOOTH_TURN_ON", "UNLOCK_ANIMATION_END", "ON_USER_LOGGED_IN", "ON_USER_LOGGED_OUT", "RETRY_UNLOCK_WRONG_DOOR", "ON_CLOSE_VIEW", "IS_DEVICE_ACTIVATED", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MethodChannelConstants {
    public static final String BLUETOOTH_TURN_ON = "turnOnBluetooth";
    public static final String CALL_GUEST_SERVICES = "callGuestServices";
    public static final String CONTINUE_DEVICE_ACTIVATION_FAILURE = "continueDeviceActivationFailure";
    public static final String CONTINUE_DEVICE_ACTIVATION_SUCCCESS = "continueDeviceActivationSuccess";
    public static final String CONTINUE_DEVICE_REGISTRATION_FAILURE = "continueDeviceRegistrationFailure";
    public static final String CONTINUE_DEVICE_REGISTRATION_SUCCESS = "continueDeviceRegistrationSuccess";
    public static final String ENABLE_LOCATION_PERMISSION = "enableLocationPermission";
    public static final String EVENT_CHANNEL_NAME = "digitalKeyCoreStateStream";
    public static final MethodChannelConstants INSTANCE = new MethodChannelConstants();
    public static final String IS_DEVICE_ACTIVATED = "isDeviceActivated";
    public static final String LEARN_MORE = "learnMore";
    public static final String METHOD_CHANNEL_NAME = "digitalKeyMethodChannel";
    public static final String ON_CLOSE_VIEW = "onCloseView";
    public static final String ON_USER_LOGGED_IN = "onUserLoggedIn";
    public static final String ON_USER_LOGGED_OUT = "onUserLoggedOut";
    public static final String OPT_IN_APPROVED = "optInApproved";
    public static final String OPT_IN_DENIED = "optInDenied";
    public static final String RETRY_ACTIVATION = "retryActivation";
    public static final String RETRY_REGISTRATION = "retryRegistration";
    public static final String RETRY_UNLOCK_DOOR = "retryUnlockDoor";
    public static final String RETRY_UNLOCK_WRONG_DOOR = "retryUnlockWrongDoor";
    public static final String START_BACKGROUND_DEVICE_REGISTRATION = "startBackgroundDeviceRegistration";
    public static final String START_DEVICE_REGISTRATION = "startDeviceRegistration";
    public static final String UNLOCK_ANIMATION_END = "didFinishUnlockAnimation";

    private MethodChannelConstants() {
    }
}
