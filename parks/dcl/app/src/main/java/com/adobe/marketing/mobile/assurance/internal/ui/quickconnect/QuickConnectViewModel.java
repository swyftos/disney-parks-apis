package com.adobe.marketing.mobile.assurance.internal.ui.quickconnect;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.lifecycle.ViewModel;
import com.adobe.marketing.mobile.assurance.internal.AssuranceComponentRegistry;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceStateManager;
import com.adobe.marketing.mobile.assurance.internal.QuickConnectCallback;
import com.adobe.marketing.mobile.assurance.internal.QuickConnectManager;
import com.adobe.marketing.mobile.assurance.internal.SessionAuthorizingPresentationType;
import com.adobe.marketing.mobile.assurance.internal.SessionUIOperationHandler;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickConnectViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B%\b\u0012\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\nB-\b\u0011\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\rB%\b\u0011\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectViewModel;", "Landroidx/lifecycle/ViewModel;", "assuranceStateManager", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "(Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "state", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/assurance/internal/ui/common/ConnectionState;", "(Landroidx/compose/runtime/MutableState;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "assuranceStatusListenerWrapper", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/AssuranceStatusListenerWrapper;", "(Landroidx/compose/runtime/MutableState;Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/AssuranceStatusListenerWrapper;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "quickConnectManager", "Lcom/adobe/marketing/mobile/assurance/internal/QuickConnectManager;", "(Landroidx/compose/runtime/MutableState;Lcom/adobe/marketing/mobile/assurance/internal/QuickConnectManager;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;)V", "_state", "Landroidx/compose/runtime/State;", "getState$assurance_phoneRelease", "()Landroidx/compose/runtime/State;", "onAction", "", "quickConnectScreenAction", "Lcom/adobe/marketing/mobile/assurance/internal/ui/quickconnect/QuickConnectScreenAction;", "onAction$assurance_phoneRelease", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class QuickConnectViewModel extends ViewModel {
    private final MutableState<ConnectionState> _state;
    private final AssuranceConstants.AssuranceEnvironment environment;
    private final QuickConnectManager quickConnectManager;

    public final State<ConnectionState> getState$assurance_phoneRelease() {
        return this._state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickConnectViewModel(AssuranceStateManager assuranceStateManager, AssuranceConstants.AssuranceEnvironment environment) {
        this((MutableState<ConnectionState>) SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ConnectionState.Disconnected(null), null, 2, null), assuranceStateManager, environment);
        Intrinsics.checkNotNullParameter(assuranceStateManager, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(environment, "environment");
    }

    private QuickConnectViewModel(MutableState<ConnectionState> mutableState, AssuranceStateManager assuranceStateManager, AssuranceConstants.AssuranceEnvironment assuranceEnvironment) {
        this(mutableState, new AssuranceStatusListenerWrapper(mutableState), assuranceStateManager, assuranceEnvironment);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public QuickConnectViewModel(final MutableState<ConnectionState> state, final AssuranceStatusListenerWrapper assuranceStatusListenerWrapper, AssuranceStateManager assuranceStateManager, final AssuranceConstants.AssuranceEnvironment environment) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(assuranceStatusListenerWrapper, "assuranceStatusListenerWrapper");
        Intrinsics.checkNotNullParameter(assuranceStateManager, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(environment, "environment");
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this(state, new QuickConnectManager(assuranceStateManager, scheduledExecutorServiceNewSingleThreadScheduledExecutor, new QuickConnectCallback() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectViewModel.1
            @Override // com.adobe.marketing.mobile.assurance.internal.QuickConnectCallback
            public void onError(AssuranceConstants.AssuranceConnectionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                state.setValue(new ConnectionState.Disconnected(error));
            }

            @Override // com.adobe.marketing.mobile.assurance.internal.QuickConnectCallback
            public void onSuccess(String sessionUUID, String token) {
                Intrinsics.checkNotNullParameter(sessionUUID, "sessionUUID");
                Intrinsics.checkNotNullParameter(token, "token");
                SessionUIOperationHandler sessionUIOperationHandler$assurance_phoneRelease = AssuranceComponentRegistry.INSTANCE.getSessionUIOperationHandler$assurance_phoneRelease();
                if (sessionUIOperationHandler$assurance_phoneRelease != null) {
                    sessionUIOperationHandler$assurance_phoneRelease.onConnect$assurance_phoneRelease(sessionUUID, token, environment, assuranceStatusListenerWrapper, SessionAuthorizingPresentationType.QUICK_CONNECT);
                }
            }
        }), AssuranceConstants.AssuranceEnvironment.PROD);
    }

    public QuickConnectViewModel(MutableState<ConnectionState> state, QuickConnectManager quickConnectManager, AssuranceConstants.AssuranceEnvironment environment) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(quickConnectManager, "quickConnectManager");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this._state = state;
        this.quickConnectManager = quickConnectManager;
        this.environment = environment;
    }

    public final void onAction$assurance_phoneRelease(QuickConnectScreenAction quickConnectScreenAction) {
        Intrinsics.checkNotNullParameter(quickConnectScreenAction, "quickConnectScreenAction");
        if (quickConnectScreenAction instanceof QuickConnectScreenAction.Cancel) {
            this._state.setValue(new ConnectionState.Disconnected(null));
            this.quickConnectManager.cancel$assurance_phoneRelease();
            SessionUIOperationHandler sessionUIOperationHandler$assurance_phoneRelease = AssuranceComponentRegistry.INSTANCE.getSessionUIOperationHandler$assurance_phoneRelease();
            if (sessionUIOperationHandler$assurance_phoneRelease != null) {
                sessionUIOperationHandler$assurance_phoneRelease.onCancel$assurance_phoneRelease();
                return;
            }
            return;
        }
        if (quickConnectScreenAction instanceof QuickConnectScreenAction.Retry) {
            this._state.setValue(ConnectionState.Connecting.INSTANCE);
            this.quickConnectManager.registerDevice$assurance_phoneRelease();
        } else if (quickConnectScreenAction instanceof QuickConnectScreenAction.Connect) {
            this._state.setValue(ConnectionState.Connecting.INSTANCE);
            this.quickConnectManager.registerDevice$assurance_phoneRelease();
        }
    }
}
