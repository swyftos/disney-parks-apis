package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.content.Intent;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import com.adobe.marketing.mobile.assurance.internal.ui.floatingbutton.AssuranceFloatingButton;
import com.adobe.marketing.mobile.services.AppContextService;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: compiled from: AssuranceSessionPresentationManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0001J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0001J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0001J\b\u0010\u0014\u001a\u00020\fH\u0001J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0001J\b\u0010\u0018\u001a\u00020\fH\u0001J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0001J\u0012\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceSessionPresentationManager;", "", "authorizingPresentationType", "Lcom/adobe/marketing/mobile/assurance/internal/SessionAuthorizingPresentationType;", "(Lcom/adobe/marketing/mobile/assurance/internal/SessionAuthorizingPresentationType;)V", "assuranceFloatingButton", "Lcom/adobe/marketing/mobile/assurance/internal/ui/floatingbutton/AssuranceFloatingButton;", "(Lcom/adobe/marketing/mobile/assurance/internal/SessionAuthorizingPresentationType;Lcom/adobe/marketing/mobile/assurance/internal/ui/floatingbutton/AssuranceFloatingButton;)V", "button", "isAuthorizingPresentationActive", "", "logLocalUI", "", "visibility", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$UILogColorVisibility;", "message", "", "onActivityResumed", "activity", "Landroid/app/Activity;", "onSessionConnected", "onSessionDisconnected", "closeCode", "", "onSessionReconnecting", "onSessionStateChange", "newState", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceWebViewSocket$SocketReadyState;", "showAssuranceActivity", "currentActivity", "Companion", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AssuranceSessionPresentationManager {
    private static final String LOG_TAG = "AssuranceSessionPresentationManager";
    private final SessionAuthorizingPresentationType authorizingPresentationType;
    private final AssuranceFloatingButton button;

    /* JADX WARN: Illegal instructions before constructor call */
    public AssuranceSessionPresentationManager(SessionAuthorizingPresentationType authorizingPresentationType) {
        Intrinsics.checkNotNullParameter(authorizingPresentationType, "authorizingPresentationType");
        AppContextService appContextService = ServiceProvider.getInstance().getAppContextService();
        Intrinsics.checkNotNullExpressionValue(appContextService, "getInstance().appContextService");
        this(authorizingPresentationType, new AssuranceFloatingButton(appContextService));
    }

    public AssuranceSessionPresentationManager(SessionAuthorizingPresentationType authorizingPresentationType, AssuranceFloatingButton assuranceFloatingButton) {
        Intrinsics.checkNotNullParameter(authorizingPresentationType, "authorizingPresentationType");
        Intrinsics.checkNotNullParameter(assuranceFloatingButton, "assuranceFloatingButton");
        this.authorizingPresentationType = authorizingPresentationType;
        this.button = assuranceFloatingButton;
    }

    @JvmName(name = "onSessionConnected")
    public final void onSessionConnected() {
        AssuranceComponentRegistry.appState.onSessionPhaseChange(AssuranceAppState.SessionPhase.Connected.INSTANCE);
        AssuranceFloatingButton assuranceFloatingButton = this.button;
        assuranceFloatingButton.show$assurance_phoneRelease();
        assuranceFloatingButton.updateGraphic$assurance_phoneRelease(true);
        logLocalUI(AssuranceConstants.UILogColorVisibility.LOW, "Assurance connection established.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmName(name = "onSessionDisconnected")
    public final void onSessionDisconnected(int closeCode) {
        this.button.remove$assurance_phoneRelease();
        AssuranceConstants.AssuranceConnectionError assuranceConnectionError = AssuranceConstants.SocketCloseCode.toAssuranceConnectionError(closeCode);
        boolean z = false;
        if (assuranceConnectionError == null) {
            AssuranceComponentRegistry.appState.onSessionPhaseChange(new AssuranceAppState.SessionPhase.Disconnected(null, z, 3, 0 == true ? 1 : 0));
            logLocalUI(AssuranceConstants.UILogColorVisibility.LOW, "Assurance disconnected.");
        } else {
            if (isAuthorizingPresentationActive()) {
                return;
            }
            AssuranceComponentRegistry.appState.onSessionPhaseChange(new AssuranceAppState.SessionPhase.Disconnected(assuranceConnectionError, false));
            showAssuranceActivity(ServiceProvider.getInstance().getAppContextService().getCurrentActivity());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmName(name = "onSessionReconnecting")
    public final void onSessionReconnecting() {
        AssuranceFloatingButton assuranceFloatingButton = this.button;
        assuranceFloatingButton.show$assurance_phoneRelease();
        assuranceFloatingButton.updateGraphic$assurance_phoneRelease(false);
        logLocalUI(AssuranceConstants.UILogColorVisibility.HIGH, "Assurance disconnected, attempting to reconnect ...");
        AssuranceComponentRegistry.appState.onSessionPhaseChange(new AssuranceAppState.SessionPhase.Disconnected(null, true, 1 == true ? 1 : 0, 0 == true ? 1 : 0));
    }

    @JvmName(name = "onSessionStateChange")
    public final void onSessionStateChange(AssuranceWebViewSocket.SocketReadyState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.button.updateGraphic$assurance_phoneRelease(newState == AssuranceWebViewSocket.SocketReadyState.OPEN);
    }

    @JvmName(name = "onActivityResumed")
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (AssuranceUtil.isAssuranceActivity(activity)) {
            if (this.button.isActive$assurance_phoneRelease()) {
                this.button.hide$assurance_phoneRelease();
            }
        } else if (this.button.isActive$assurance_phoneRelease()) {
            this.button.show$assurance_phoneRelease();
        }
        if (isAuthorizingPresentationActive()) {
            showAssuranceActivity(activity);
        }
    }

    @JvmName(name = "isAuthorizingPresentationActive")
    public final boolean isAuthorizingPresentationActive() {
        AssuranceAppState.SessionPhase value = AssuranceComponentRegistry.appState.getSessionPhase().getValue();
        if (value instanceof AssuranceAppState.SessionPhase.Authorizing) {
            return (this.authorizingPresentationType == SessionAuthorizingPresentationType.PIN && (((AssuranceAppState.SessionPhase.Authorizing) value).getAssuranceAuthorization() instanceof AssuranceAppState.AssuranceAuthorization.PinConnect)) || (this.authorizingPresentationType == SessionAuthorizingPresentationType.QUICK_CONNECT && (((AssuranceAppState.SessionPhase.Authorizing) value).getAssuranceAuthorization() instanceof AssuranceAppState.AssuranceAuthorization.QuickConnect));
        }
        return false;
    }

    @JvmName(name = "logLocalUI")
    public final void logLocalUI(AssuranceConstants.UILogColorVisibility visibility, String message) {
        if (visibility == null || message == null) {
            return;
        }
        AssuranceComponentRegistry.appState.logStatus(visibility, message);
    }

    private final void showAssuranceActivity(Activity currentActivity) {
        if (currentActivity == null) {
            return;
        }
        Intent intent = new Intent(currentActivity, (Class<?>) AssuranceActivity.class);
        intent.addFlags(65536);
        intent.addFlags(PKIFailureInfo.unsupportedVersion);
        currentActivity.startActivity(intent);
    }
}
