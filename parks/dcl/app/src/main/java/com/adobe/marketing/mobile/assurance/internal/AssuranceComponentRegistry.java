package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.services.Log;
import com.go.disney.disneycruise.onboard.model.TransactionalPin;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssuranceComponentRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\fH\u0001J\r\u0010\u0013\u001a\u00020\u0011H\u0001¢\u0006\u0002\b\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/AssuranceComponentRegistry;", "", "()V", "LOG_SOURCE", "", AnalyticsAttribute.APP_EXIT_APP_STATE_ATTRIBUTE, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState;", "<set-?>", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;", "assuranceStateManager", "getAssuranceStateManager$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/AssuranceStateManager;", "Lcom/adobe/marketing/mobile/assurance/internal/SessionUIOperationHandler;", "sessionUIOperationHandler", "getSessionUIOperationHandler$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/SessionUIOperationHandler;", "initialize", "", "uiOperationHandler", TransactionalPin.RESET, "reset$assurance_phoneRelease", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AssuranceComponentRegistry {
    private static final String LOG_SOURCE = "AssuranceComponentRegistry";
    private static AssuranceStateManager assuranceStateManager;
    private static SessionUIOperationHandler sessionUIOperationHandler;
    public static final AssuranceComponentRegistry INSTANCE = new AssuranceComponentRegistry();

    @JvmField
    public static final AssuranceAppState appState = new AssuranceAppState();

    private AssuranceComponentRegistry() {
    }

    public final AssuranceStateManager getAssuranceStateManager$assurance_phoneRelease() {
        return assuranceStateManager;
    }

    public final SessionUIOperationHandler getSessionUIOperationHandler$assurance_phoneRelease() {
        return sessionUIOperationHandler;
    }

    @JvmName(name = "initialize")
    public final synchronized void initialize(AssuranceStateManager assuranceStateManager2, SessionUIOperationHandler uiOperationHandler) {
        Intrinsics.checkNotNullParameter(assuranceStateManager2, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(uiOperationHandler, "uiOperationHandler");
        if (assuranceStateManager == null && sessionUIOperationHandler == null) {
            assuranceStateManager = assuranceStateManager2;
            sessionUIOperationHandler = uiOperationHandler;
            return;
        }
        Log.warning("Assurance", LOG_SOURCE, "Components already initialized.", new Object[0]);
    }

    public final void reset$assurance_phoneRelease() {
        assuranceStateManager = null;
        sessionUIOperationHandler = null;
    }
}
