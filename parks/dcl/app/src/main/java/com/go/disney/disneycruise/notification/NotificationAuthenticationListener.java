package com.go.disney.disneycruise.notification;

import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationAuthenticationListener.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/notification/NotificationAuthenticationListener;", "Lcom/go/disney/disneycruise/authentication/AuthenticationListener;", "notificationsWrapper", "Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "<init>", "(Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;)V", "onLogin", "", AnalyticsAttribute.USER_ID_ATTRIBUTE, "", "onLogout", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationAuthenticationListener implements AuthenticationListener {
    private final UniversalNotificationWrapper notificationsWrapper;

    public NotificationAuthenticationListener(UniversalNotificationWrapper notificationsWrapper) {
        Intrinsics.checkNotNullParameter(notificationsWrapper, "notificationsWrapper");
        this.notificationsWrapper = notificationsWrapper;
    }

    @Override // com.go.disney.disneycruise.authentication.AuthenticationListener
    public void onLogin(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.notificationsWrapper.onLogin(userId);
    }

    @Override // com.go.disney.disneycruise.authentication.AuthenticationListener
    public void onLogout() {
        this.notificationsWrapper.onLogout();
    }
}
