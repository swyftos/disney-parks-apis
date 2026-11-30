package com.disney.wdpr_digital_key_plugin.controller;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.utils.MethodChannelConstants;
import com.disney.wdpro.digital_key_core.domain.DigitalKeyManager;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import io.flutter.Log;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalKeyPluginController.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003:;<B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010+\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u00100\u001a\u00020,J\u0018\u00101\u001a\u00020,2\u0006\u00102\u001a\u0002032\b\b\u0001\u00104\u001a\u000205J\u0006\u00106\u001a\u00020,J\u0006\u00107\u001a\u00020,J\b\u00108\u001a\u00020,H\u0016J\b\u00109\u001a\u00020,H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController;", "Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$LocationPermissionListener;", "Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$BluetoothActivationListener;", "manager", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;", "stateHandler", "Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler;", "methodHandler", "Lcom/disney/wdpr_digital_key_plugin/controller/FlutterMethodHandler;", "<init>", "(Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler;Lcom/disney/wdpr_digital_key_plugin/controller/FlutterMethodHandler;)V", "getManager", "()Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyManager;", "getStateHandler", "()Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler;", "getMethodHandler", "()Lcom/disney/wdpr_digital_key_plugin/controller/FlutterMethodHandler;", "context", "Landroid/content/Context;", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "locationPermissionHandler", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$LocationPermissionHandler;", "getLocationPermissionHandler", "()Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$LocationPermissionHandler;", "setLocationPermissionHandler", "(Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$LocationPermissionHandler;)V", "bluetoothActivationHandler", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$BluetoothActivationHandler;", "getBluetoothActivationHandler", "()Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$BluetoothActivationHandler;", "setBluetoothActivationHandler", "(Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$BluetoothActivationHandler;)V", "callGuestServiceHandler", "Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$CallGuestServiceHandler;", "getCallGuestServiceHandler", "()Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$CallGuestServiceHandler;", "setCallGuestServiceHandler", "(Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$CallGuestServiceHandler;)V", "onPluginAttached", "", "onStateChanged", "state", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "onPluginDetached", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "onAttachedToView", "onDetachedFromView", "onLocationPermissionGranted", "onBluetoothTurnOn", "LocationPermissionHandler", "BluetoothActivationHandler", "CallGuestServiceHandler", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DigitalKeyPluginController implements StateHandler.LocationPermissionListener, StateHandler.BluetoothActivationListener {
    private BluetoothActivationHandler bluetoothActivationHandler;
    private CallGuestServiceHandler callGuestServiceHandler;
    private Context context;
    private EventChannel.EventSink eventSink;
    private LocationPermissionHandler locationPermissionHandler;
    private final DigitalKeyManager manager;
    private final FlutterMethodHandler methodHandler;
    private final StateHandler stateHandler;

    /* JADX INFO: compiled from: DigitalKeyPluginController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$BluetoothActivationHandler;", "", "requestBluetoothEnable", "", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface BluetoothActivationHandler {
        void requestBluetoothEnable();
    }

    /* JADX INFO: compiled from: DigitalKeyPluginController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$CallGuestServiceHandler;", "", "callGuestService", "", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface CallGuestServiceHandler {
        void callGuestService();
    }

    /* JADX INFO: compiled from: DigitalKeyPluginController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/DigitalKeyPluginController$LocationPermissionHandler;", "", "requestLocationPermission", "", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface LocationPermissionHandler {
        void requestLocationPermission();
    }

    @Inject
    public DigitalKeyPluginController(DigitalKeyManager digitalKeyManager, StateHandler stateHandler, FlutterMethodHandler flutterMethodHandler) {
        Intrinsics.checkNotNullParameter(digitalKeyManager, "manager");
        Intrinsics.checkNotNullParameter(stateHandler, "stateHandler");
        Intrinsics.checkNotNullParameter(flutterMethodHandler, "methodHandler");
        this.manager = digitalKeyManager;
        this.stateHandler = stateHandler;
        this.methodHandler = flutterMethodHandler;
    }

    public final DigitalKeyManager getManager() {
        return this.manager;
    }

    public final StateHandler getStateHandler() {
        return this.stateHandler;
    }

    public final FlutterMethodHandler getMethodHandler() {
        return this.methodHandler;
    }

    public final EventChannel.EventSink getEventSink() {
        return this.eventSink;
    }

    public final void setEventSink(EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
    }

    public final LocationPermissionHandler getLocationPermissionHandler() {
        return this.locationPermissionHandler;
    }

    public final void setLocationPermissionHandler(LocationPermissionHandler locationPermissionHandler) {
        this.locationPermissionHandler = locationPermissionHandler;
    }

    public final BluetoothActivationHandler getBluetoothActivationHandler() {
        return this.bluetoothActivationHandler;
    }

    public final void setBluetoothActivationHandler(BluetoothActivationHandler bluetoothActivationHandler) {
        this.bluetoothActivationHandler = bluetoothActivationHandler;
    }

    public final CallGuestServiceHandler getCallGuestServiceHandler() {
        return this.callGuestServiceHandler;
    }

    public final void setCallGuestServiceHandler(CallGuestServiceHandler callGuestServiceHandler) {
        this.callGuestServiceHandler = callGuestServiceHandler;
    }

    public final void onPluginAttached(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.stateHandler.setListener(this);
        this.context = context;
        this.manager.getState().observeForever(new DigitalKeyPluginController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return DigitalKeyPluginController.onPluginAttached$lambda$0(this.f$0, context, (DigitalKeyState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPluginAttached$lambda$0(DigitalKeyPluginController digitalKeyPluginController, Context context, DigitalKeyState digitalKeyState) {
        Intrinsics.checkNotNull(digitalKeyState);
        digitalKeyPluginController.onStateChanged(digitalKeyState, context);
        return Unit.INSTANCE;
    }

    public final void onStateChanged(DigitalKeyState state, Context context) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        Log.d("ON STATE CHANGED", state.toString());
        this.stateHandler.onStateReceived(state, this.eventSink, context);
    }

    public final void onPluginDetached() {
        this.locationPermissionHandler = null;
        this.bluetoothActivationHandler = null;
        this.callGuestServiceHandler = null;
        this.stateHandler.setListener(null);
        this.eventSink = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -2031531880:
                    if (str.equals("callGuestServices")) {
                        this.methodHandler.onCallGuestServicesPressed(result, new Function0() { // from class: com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return DigitalKeyPluginController.onMethodCall$lambda$2(this.f$0);
                            }
                        });
                        return;
                    }
                    break;
                case -1992078928:
                    if (str.equals(MethodChannelConstants.CONTINUE_DEVICE_ACTIVATION_SUCCCESS)) {
                        this.methodHandler.continueDeviceActivation(call, result);
                        return;
                    }
                    break;
                case -1415666815:
                    if (str.equals("retryRegistration")) {
                        this.methodHandler.handleRegistrationRetry(call, result);
                        return;
                    }
                    break;
                case -1211483337:
                    if (str.equals(MethodChannelConstants.CONTINUE_DEVICE_ACTIVATION_FAILURE)) {
                        this.methodHandler.handleActivationFailure(call, result);
                        return;
                    }
                    break;
                case -1074952527:
                    if (str.equals(MethodChannelConstants.ON_USER_LOGGED_IN)) {
                        this.methodHandler.handleOnUserLoggedIn(call, result);
                        return;
                    }
                    break;
                case -999324593:
                    if (str.equals("retryUnlockWrongDoor")) {
                        this.methodHandler.handleWrongDoorRetry(call, result);
                        return;
                    }
                    break;
                case -513208930:
                    if (str.equals(MethodChannelConstants.ON_CLOSE_VIEW)) {
                        this.methodHandler.onCloseView(call, result);
                        return;
                    }
                    break;
                case -385750513:
                    if (str.equals("optInApproved")) {
                        this.methodHandler.handleOptInApproved(call, result);
                        return;
                    }
                    break;
                case -247116322:
                    if (str.equals("retryActivation")) {
                        this.methodHandler.handleActivationRetry(call, result);
                        return;
                    }
                    break;
                case -162988655:
                    if (str.equals(MethodChannelConstants.IS_DEVICE_ACTIVATED)) {
                        this.methodHandler.isDeviceActivated(call, result);
                        return;
                    }
                    break;
                case -21611442:
                    if (str.equals(MethodChannelConstants.UNLOCK_ANIMATION_END)) {
                        this.methodHandler.onUnlockAnimationEnd(result);
                        return;
                    }
                    break;
                case 1036216130:
                    if (str.equals(MethodChannelConstants.ON_USER_LOGGED_OUT)) {
                        this.methodHandler.handleOnUserLoggedOut(call, result);
                        return;
                    }
                    break;
                case 1146749402:
                    if (str.equals("retryUnlockDoor")) {
                        this.methodHandler.handleUnlockRetry(call, result);
                        return;
                    }
                    break;
                case 1296578541:
                    if (str.equals(MethodChannelConstants.CONTINUE_DEVICE_REGISTRATION_SUCCESS)) {
                        this.methodHandler.continueDeviceRegistration(call, result);
                        return;
                    }
                    break;
                case 1298523858:
                    if (str.equals("turnOnBluetooth")) {
                        this.methodHandler.onBluetoothEnableHandler(result, new Function0() { // from class: com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return DigitalKeyPluginController.onMethodCall$lambda$3(this.f$0);
                            }
                        });
                        return;
                    }
                    break;
                case 1554856889:
                    if (str.equals("learnMore")) {
                        this.methodHandler.onLearnMorePressed(call, result);
                        return;
                    }
                    break;
                case 1616985471:
                    if (str.equals(MethodChannelConstants.START_BACKGROUND_DEVICE_REGISTRATION)) {
                        this.methodHandler.startBackgroundDeviceRegistration(call, result, this.context);
                        return;
                    }
                    break;
                case 1722321479:
                    if (str.equals("enableLocationPermission")) {
                        this.methodHandler.onEnableLocationPermission(result, new Function0() { // from class: com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return DigitalKeyPluginController.onMethodCall$lambda$1(this.f$0);
                            }
                        });
                        return;
                    }
                    break;
                case 1876981297:
                    if (str.equals(MethodChannelConstants.START_DEVICE_REGISTRATION)) {
                        this.methodHandler.startDeviceRegistration(call, result, this.context);
                        return;
                    }
                    break;
                case 1916597491:
                    if (str.equals("optInDenied")) {
                        this.methodHandler.handleOptInDenied(call, result);
                        return;
                    }
                    break;
                case 2077174132:
                    if (str.equals(MethodChannelConstants.CONTINUE_DEVICE_REGISTRATION_FAILURE)) {
                        this.methodHandler.handleRegistrationFailure(call, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$1(DigitalKeyPluginController digitalKeyPluginController) {
        LocationPermissionHandler locationPermissionHandler = digitalKeyPluginController.locationPermissionHandler;
        if (locationPermissionHandler != null) {
            locationPermissionHandler.requestLocationPermission();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$2(DigitalKeyPluginController digitalKeyPluginController) {
        CallGuestServiceHandler callGuestServiceHandler = digitalKeyPluginController.callGuestServiceHandler;
        if (callGuestServiceHandler != null) {
            callGuestServiceHandler.callGuestService();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMethodCall$lambda$3(DigitalKeyPluginController digitalKeyPluginController) {
        BluetoothActivationHandler bluetoothActivationHandler = digitalKeyPluginController.bluetoothActivationHandler;
        if (bluetoothActivationHandler != null) {
            bluetoothActivationHandler.requestBluetoothEnable();
        }
        return Unit.INSTANCE;
    }

    public final void onAttachedToView() {
        this.manager.onResumed();
    }

    public final void onDetachedFromView() {
        this.manager.onPaused();
    }

    @Override // com.disney.wdpr_digital_key_plugin.controller.StateHandler.LocationPermissionListener
    public void onLocationPermissionGranted() {
        this.manager.onLocationPermissionGranted();
    }

    @Override // com.disney.wdpr_digital_key_plugin.controller.StateHandler.BluetoothActivationListener
    public void onBluetoothTurnOn() {
        this.manager.onBluetoothTurnOn();
    }
}
