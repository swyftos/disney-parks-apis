package com.disney.wdpro.digital_key_core.domain;

import androidx.lifecycle.LiveData;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpr_digital_key_plugin.utils.MethodChannelConstants;
import com.disney.wdpro.digital_key_core.domain.models.DeviceStatusResponse;
import com.disney.wdpro.digital_key_core.domain.models.ResortReservation;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.utils.Error;
import kotlin.Metadata;

/* JADX INFO: compiled from: DigitalKeyManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H&J\u0012\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010'H&J\u0012\u0010(\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010'H&¨\u0006)"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;", "", "activateKeysBySilentPush", "", "continueDeviceRegistration", "invitationCode", "", "deactivateDevice", "getState", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "initNewRelic", "apiToken", MethodChannelConstants.IS_DEVICE_ACTIVATED, "", "onActivationRetried", "onBluetoothTurnOff", "onBluetoothTurnOn", MethodChannelConstants.ON_CLOSE_VIEW, "onDeviceActivationFailure", "error", "Lcom/disney/wdpro/digital_key_core/utils/Error;", "onDeviceRegistrationFailure", "onLocationPermissionGranted", "onOptInAccepted", "onOptInDenied", "onPaused", "onRegistrationRetried", "onResumed", "onRetryUnlockWrongDoor", "onUnlockAnimationEnded", "onUnlockRetried", MethodChannelConstants.ON_USER_LOGGED_IN, MethodChannelConstants.ON_USER_LOGGED_OUT, "processActivationStatus", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lcom/disney/wdpro/digital_key_core/domain/models/DeviceStatusResponse;", MethodChannelConstants.START_BACKGROUND_DEVICE_REGISTRATION, "resortReservation", "Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", MethodChannelConstants.START_DEVICE_REGISTRATION, "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface DigitalKeyManager {
    void activateKeysBySilentPush();

    void continueDeviceRegistration(String invitationCode);

    void deactivateDevice();

    LiveData<DigitalKeyState> getState();

    void initNewRelic(String apiToken);

    boolean isDeviceActivated();

    void onActivationRetried();

    void onBluetoothTurnOff();

    void onBluetoothTurnOn();

    void onCloseView();

    void onDeviceActivationFailure(Error error);

    void onDeviceRegistrationFailure(Error error);

    void onLocationPermissionGranted();

    void onOptInAccepted();

    void onOptInDenied();

    void onPaused();

    void onRegistrationRetried();

    void onResumed();

    void onRetryUnlockWrongDoor();

    void onUnlockAnimationEnded();

    void onUnlockRetried();

    void onUserLoggedIn();

    void onUserLoggedOut();

    void processActivationStatus(DeviceStatusResponse status);

    void startBackgroundDeviceRegistration(ResortReservation resortReservation);

    void startDeviceRegistration(ResortReservation resortReservation);
}
