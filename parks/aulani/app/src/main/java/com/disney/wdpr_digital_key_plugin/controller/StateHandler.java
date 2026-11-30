package com.disney.wdpr_digital_key_plugin.controller;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpr_digital_key_plugin.utils.PermissionUtilKt;
import com.disney.wdpr_digital_key_plugin.utils.StateMapperKt;
import com.disney.wdpro.digital_key_core.domain.states.DigitalKeyState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivatingState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivationHardStopState;
import com.disney.wdpro.digital_key_core.domain.states.activation.ActivationStatusPendingState;
import com.disney.wdpro.digital_key_core.domain.states.activation.DeactivatedDeviceState;
import com.disney.wdpro.digital_key_core.domain.states.activation.NonDTRState;
import com.disney.wdpro.digital_key_core.domain.states.activation.OptInState;
import com.disney.wdpro.digital_key_core.domain.states.activation.RetryActivationState;
import com.disney.wdpro.digital_key_core.domain.states.common.BluetoothOffInactiveState;
import com.disney.wdpro.digital_key_core.domain.states.common.LoadingInactiveState;
import com.disney.wdpro.digital_key_core.domain.states.common.LocationPermissionNotGrantedState;
import com.disney.wdpro.digital_key_core.domain.states.registration.DeviceNotSupportedState;
import com.disney.wdpro.digital_key_core.domain.states.registration.InvitationCodePendingState;
import com.disney.wdpro.digital_key_core.domain.states.registration.PostRegistrationState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RegisteringState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RegistrationHardStopState;
import com.disney.wdpro.digital_key_core.domain.states.registration.RetryRegistrationState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.AtWrongDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.DeadBoltDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopDeadBoltState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopUnlockState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.HardStopWrongDoorState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.RetryUnlockState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.RoomReadyState;
import com.disney.wdpro.digital_key_core.domain.states.unlock.UnlockSuccessState;
import io.flutter.plugin.common.EventChannel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002FGB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020!J\u000e\u0010\"\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020'J\u0016\u0010(\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010*\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020+J\u000e\u0010,\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020-J\u000e\u0010.\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020/J\u000e\u00100\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u000201J\u000e\u00102\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u000203J\u000e\u00104\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u000205J\u000e\u00106\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u000207J\u000e\u00108\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u000209J\u000e\u0010:\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020;J\u000e\u0010<\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020=J\u000e\u0010>\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020?J\u000e\u0010@\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020AJ\u000e\u0010B\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020CJ\u000e\u0010D\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020ER\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006H"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler;", "", "<init>", "()V", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "listener", "Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$LocationPermissionListener;", "getListener", "()Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$LocationPermissionListener;", "setListener", "(Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$LocationPermissionListener;)V", "onStateReceived", "", "state", "Lcom/disney/wdpro/digital_key_core/domain/states/DigitalKeyState;", "context", "Landroid/content/Context;", "handleDeactivateDeviceState", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/DeactivatedDeviceState;", "handleNonDTRState", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/NonDTRState;", "handlePostRegistrationState", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/PostRegistrationState;", "handleRetriableRegistrationError", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/RetryRegistrationState;", "handleHardStopRegistrationError", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/RegistrationHardStopState;", "handleRetriableActivationError", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/RetryActivationState;", "handleHardStopActivationError", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivationHardStopState;", "handleRoomReadyState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/RoomReadyState;", "handleActivatingState", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivatingState;", "handleLocationPermissionNotGrantedState", "Lcom/disney/wdpro/digital_key_core/domain/states/common/LocationPermissionNotGrantedState;", "handleActivationStatusPendingState", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/ActivationStatusPendingState;", "handleDeviceNotSupportedState", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/DeviceNotSupportedState;", "handleRegisteringState", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/RegisteringState;", "handleLoadingState", "Lcom/disney/wdpro/digital_key_core/domain/states/common/LoadingInactiveState;", "handleInvitationPendingState", "Lcom/disney/wdpro/digital_key_core/domain/states/registration/InvitationCodePendingState;", "handleOptInState", "Lcom/disney/wdpro/digital_key_core/domain/states/activation/OptInState;", "handleBluetoothOffInactiveState", "Lcom/disney/wdpro/digital_key_core/domain/states/common/BluetoothOffInactiveState;", "handleUnlockSuccessState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/UnlockSuccessState;", "handleRetryUnlockState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/RetryUnlockState;", "handleHardStopUnlockState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/HardStopUnlockState;", "handleWrongDoorState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/AtWrongDoorState;", "handleHardStopWrongDoorState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/HardStopWrongDoorState;", "handleDeadboltDoorState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/DeadBoltDoorState;", "handleDeadboltHardStopState", "Lcom/disney/wdpro/digital_key_core/domain/states/unlock/HardStopDeadBoltState;", "LocationPermissionListener", "BluetoothActivationListener", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class StateHandler {
    private EventChannel.EventSink eventSink;
    private LocationPermissionListener listener;

    /* JADX INFO: compiled from: StateHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$BluetoothActivationListener;", "", "onBluetoothTurnOn", "", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface BluetoothActivationListener {
        void onBluetoothTurnOn();
    }

    /* JADX INFO: compiled from: StateHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpr_digital_key_plugin/controller/StateHandler$LocationPermissionListener;", "", "onLocationPermissionGranted", "", "wdpr_digital_key_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public interface LocationPermissionListener {
        void onLocationPermissionGranted();
    }

    @Inject
    public StateHandler() {
    }

    public final EventChannel.EventSink getEventSink() {
        return this.eventSink;
    }

    public final void setEventSink(EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
    }

    public final LocationPermissionListener getListener() {
        return this.listener;
    }

    public final void setListener(LocationPermissionListener locationPermissionListener) {
        this.listener = locationPermissionListener;
    }

    public final void onStateReceived(DigitalKeyState state, EventChannel.EventSink eventSink, Context context) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eventSink = eventSink;
        if (state instanceof LoadingInactiveState) {
            handleLoadingState((LoadingInactiveState) state);
            return;
        }
        if (state instanceof RegisteringState) {
            handleRegisteringState((RegisteringState) state);
            return;
        }
        if (state instanceof InvitationCodePendingState) {
            handleInvitationPendingState((InvitationCodePendingState) state);
            return;
        }
        if (state instanceof DeviceNotSupportedState) {
            handleDeviceNotSupportedState((DeviceNotSupportedState) state);
            return;
        }
        if (state instanceof ActivationStatusPendingState) {
            handleActivationStatusPendingState((ActivationStatusPendingState) state);
            return;
        }
        if (state instanceof LocationPermissionNotGrantedState) {
            handleLocationPermissionNotGrantedState((LocationPermissionNotGrantedState) state, context);
            return;
        }
        if (state instanceof ActivatingState) {
            handleActivatingState((ActivatingState) state);
            return;
        }
        if (state instanceof RoomReadyState) {
            handleRoomReadyState((RoomReadyState) state);
            return;
        }
        if (state instanceof PostRegistrationState) {
            handlePostRegistrationState((PostRegistrationState) state);
            return;
        }
        if (state instanceof RegistrationHardStopState) {
            handleHardStopRegistrationError((RegistrationHardStopState) state);
            return;
        }
        if (state instanceof RetryRegistrationState) {
            handleRetriableRegistrationError((RetryRegistrationState) state);
            return;
        }
        if (state instanceof ActivationHardStopState) {
            handleHardStopActivationError((ActivationHardStopState) state);
            return;
        }
        if (state instanceof RetryActivationState) {
            handleRetriableActivationError((RetryActivationState) state);
            return;
        }
        if (state instanceof NonDTRState) {
            handleNonDTRState((NonDTRState) state);
            return;
        }
        if (state instanceof OptInState) {
            handleOptInState((OptInState) state);
            return;
        }
        if (state instanceof BluetoothOffInactiveState) {
            handleBluetoothOffInactiveState((BluetoothOffInactiveState) state);
            return;
        }
        if (state instanceof UnlockSuccessState) {
            handleUnlockSuccessState((UnlockSuccessState) state);
            return;
        }
        if (state instanceof RetryUnlockState) {
            handleRetryUnlockState((RetryUnlockState) state);
            return;
        }
        if (state instanceof HardStopUnlockState) {
            handleHardStopUnlockState((HardStopUnlockState) state);
            return;
        }
        if (state instanceof AtWrongDoorState) {
            handleWrongDoorState((AtWrongDoorState) state);
            return;
        }
        if (state instanceof HardStopWrongDoorState) {
            handleHardStopWrongDoorState((HardStopWrongDoorState) state);
            return;
        }
        if (state instanceof DeadBoltDoorState) {
            handleDeadboltDoorState((DeadBoltDoorState) state);
        } else if (state instanceof HardStopDeadBoltState) {
            handleDeadboltHardStopState((HardStopDeadBoltState) state);
        } else if (state instanceof DeactivatedDeviceState) {
            handleDeactivateDeviceState((DeactivatedDeviceState) state);
        }
    }

    private final void handleDeactivateDeviceState(DeactivatedDeviceState state) {
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleNonDTRState(NonDTRState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handlePostRegistrationState(PostRegistrationState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleRetriableRegistrationError(RetryRegistrationState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleHardStopRegistrationError(RegistrationHardStopState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state, state.getError().getCode()));
        }
    }

    public final void handleRetriableActivationError(RetryActivationState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleHardStopActivationError(ActivationHardStopState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state, state.getError().getCode()));
        }
    }

    public final void handleRoomReadyState(RoomReadyState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleActivatingState(ActivatingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleLocationPermissionNotGrantedState(LocationPermissionNotGrantedState state, Context context) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        if (PermissionUtilKt.isLocationPermissionGranted(context)) {
            LocationPermissionListener locationPermissionListener = this.listener;
            if (locationPermissionListener != null) {
                locationPermissionListener.onLocationPermissionGranted();
                return;
            }
            return;
        }
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleActivationStatusPendingState(ActivationStatusPendingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleDeviceNotSupportedState(DeviceNotSupportedState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleRegisteringState(RegisteringState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleLoadingState(LoadingInactiveState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleInvitationPendingState(InvitationCodePendingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleOptInState(OptInState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleBluetoothOffInactiveState(BluetoothOffInactiveState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleUnlockSuccessState(UnlockSuccessState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleRetryUnlockState(RetryUnlockState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleHardStopUnlockState(HardStopUnlockState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleWrongDoorState(AtWrongDoorState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleHardStopWrongDoorState(HardStopWrongDoorState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleDeadboltDoorState(DeadBoltDoorState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }

    public final void handleDeadboltHardStopState(HardStopDeadBoltState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventChannel.EventSink eventSink = this.eventSink;
        if (eventSink != null) {
            eventSink.success(StateMapperKt.toMap(state));
        }
    }
}
