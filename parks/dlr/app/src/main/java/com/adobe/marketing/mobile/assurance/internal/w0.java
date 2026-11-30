package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/w0;", "", "Lcom/adobe/marketing/mobile/assurance/internal/y;", "orchestrator", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/y;)V", "", "sessionId", NotificationUtils.KEY_TOKEN, "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "Lcom/adobe/marketing/mobile/assurance/internal/a0;", "listener", "Lcom/adobe/marketing/mobile/assurance/internal/v0;", "authorizingPresentationType", "", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/g;Lcom/adobe/marketing/mobile/assurance/internal/a0;Lcom/adobe/marketing/mobile/assurance/internal/v0;)V", "c", "()V", "a", "Lcom/adobe/marketing/mobile/assurance/internal/y;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class w0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final y orchestrator;

    public w0(@NotNull y yVar) {
        Intrinsics.checkNotNullParameter(yVar, "orchestrator");
        this.orchestrator = yVar;
    }

    public final void a() {
        ld.t.a("Assurance", "SessionUIOperationHandler", "On Cancel Clicked. Disconnecting session.", new Object[0]);
        this.orchestrator.g(true);
    }

    public final void b(@NotNull String sessionId, @NotNull String token, @NotNull g environment, @NotNull a0 listener, @NotNull v0 authorizingPresentationType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(authorizingPresentationType, "authorizingPresentationType");
        x xVarD = this.orchestrator.d();
        if (xVarD != null) {
            if (xVarD.m() != authorizingPresentationType) {
                ld.t.f("Assurance", "SessionUIOperationHandler", "Cannot start " + authorizingPresentationType + " session. A " + xVarD.m() + " session exists.", new Object[0]);
                listener.b(f.UNEXPECTED_ERROR);
            } else {
                ld.t.a("Assurance", "SessionUIOperationHandler", "Disconnecting active session of and recreating.", new Object[0]);
                this.orchestrator.g(false);
            }
        }
        this.orchestrator.c(sessionId, environment, token, listener, authorizingPresentationType);
    }

    public final void c() {
        ld.t.a("Assurance", "SessionUIOperationHandler", "On Disconnect clicked. Disconnecting session.", new Object[0]);
        this.orchestrator.g(true);
    }
}
