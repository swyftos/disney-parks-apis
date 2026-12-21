package com.adobe.marketing.mobile.assurance.internal.ui.pin;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.lifecycle.ViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceComponentRegistry;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener;
import com.adobe.marketing.mobile.assurance.internal.SessionAuthorizingPresentationType;
import com.adobe.marketing.mobile.assurance.internal.SessionUIOperationHandler;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PinScreenViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0017R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenViewModel;", "Landroidx/lifecycle/ViewModel;", AssuranceConstants.SocketURLKeys.SESSION_ID, "", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenState;", "assuranceStatusListener", "com/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenViewModel$assuranceStatusListener$1", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenViewModel$assuranceStatusListener$1;", "state", "Landroidx/compose/runtime/State;", "getState$assurance_phoneRelease", "()Landroidx/compose/runtime/State;", "connect", "", "pin", "onAction", "action", "Lcom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenAction;", "onAction$assurance_phoneRelease", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PinScreenViewModel extends ViewModel {
    private final MutableState<PinScreenState> _state;
    private final PinScreenViewModel$assuranceStatusListener$1 assuranceStatusListener;
    private final AssuranceConstants.AssuranceEnvironment environment;
    private final String sessionId;
    private final State<PinScreenState> state;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenViewModel$assuranceStatusListener$1] */
    public PinScreenViewModel(String str, AssuranceConstants.AssuranceEnvironment assuranceEnvironment) {
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.SocketURLKeys.SESSION_ID);
        Intrinsics.checkNotNullParameter(assuranceEnvironment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        this.sessionId = str;
        this.environment = assuranceEnvironment;
        MutableState<PinScreenState> mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(new PinScreenState(null, null, 3, null), (SnapshotMutationPolicy) null, 2, (Object) null);
        this._state = mutableStateMutableStateOf$default;
        this.state = mutableStateMutableStateOf$default;
        this.assuranceStatusListener = new AssuranceSessionStatusListener() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenViewModel$assuranceStatusListener$1
            @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener
            public void onSessionConnected() {
                this.this$0._state.setValue(PinScreenState.copy$default((PinScreenState) this.this$0.getState$assurance_phoneRelease().getValue(), null, ConnectionState.Connected.INSTANCE, 1, null));
            }

            @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener
            public void onSessionDisconnected(AssuranceConstants.AssuranceConnectionError error) {
                this.this$0._state.setValue(PinScreenState.copy$default((PinScreenState) this.this$0.getState$assurance_phoneRelease().getValue(), null, new ConnectionState.Disconnected(error), 1, null));
            }

            @Override // com.adobe.marketing.mobile.assurance.internal.AssuranceSessionStatusListener
            public void onSessionTerminated(AssuranceConstants.AssuranceConnectionError error) {
                this.this$0._state.setValue(PinScreenState.copy$default((PinScreenState) this.this$0.getState$assurance_phoneRelease().getValue(), null, new ConnectionState.Disconnected(error), 1, null));
            }
        };
    }

    public final State<PinScreenState> getState$assurance_phoneRelease() {
        return this.state;
    }

    public final void onAction$assurance_phoneRelease(PinScreenAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        String pin = ((PinScreenState) this.state.getValue()).getPin();
        if (action instanceof PinScreenAction.Number) {
            if (pin.length() >= 4) {
                return;
            }
            this._state.setValue(PinScreenState.copy$default((PinScreenState) this.state.getValue(), pin + ((PinScreenAction.Number) action).getNumber(), null, 2, null));
            return;
        }
        if (action instanceof PinScreenAction.Delete) {
            if (StringsKt.isBlank(pin)) {
                return;
            }
            this._state.setValue(PinScreenState.copy$default((PinScreenState) this.state.getValue(), StringsKt.dropLast(pin, 1), null, 2, null));
        } else {
            if (action instanceof PinScreenAction.Connect) {
                connect(((PinScreenAction.Connect) action).getNumber());
                return;
            }
            if (action instanceof PinScreenAction.Cancel) {
                SessionUIOperationHandler sessionUIOperationHandler$assurance_phoneRelease = AssuranceComponentRegistry.INSTANCE.getSessionUIOperationHandler$assurance_phoneRelease();
                if (sessionUIOperationHandler$assurance_phoneRelease != null) {
                    sessionUIOperationHandler$assurance_phoneRelease.onCancel$assurance_phoneRelease();
                    return;
                }
                return;
            }
            if (action instanceof PinScreenAction.Retry) {
                this._state.setValue(new PinScreenState(null, null, 3, null));
            }
        }
    }

    private final void connect(String pin) {
        SessionUIOperationHandler sessionUIOperationHandler$assurance_phoneRelease = AssuranceComponentRegistry.INSTANCE.getSessionUIOperationHandler$assurance_phoneRelease();
        if (StringsKt.isBlank(this.sessionId)) {
            this._state.setValue(PinScreenState.copy$default((PinScreenState) this.state.getValue(), null, new ConnectionState.Disconnected(AssuranceConstants.AssuranceConnectionError.UNEXPECTED_ERROR), 1, null));
            return;
        }
        if (sessionUIOperationHandler$assurance_phoneRelease != null) {
            sessionUIOperationHandler$assurance_phoneRelease.onConnect$assurance_phoneRelease(this.sessionId, pin, this.environment, this.assuranceStatusListener, SessionAuthorizingPresentationType.PIN);
        }
        this._state.setValue(PinScreenState.copy$default((PinScreenState) this.state.getValue(), null, ConnectionState.Connecting.INSTANCE, 1, null));
    }
}
