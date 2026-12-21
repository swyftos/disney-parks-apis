package com.go.disney.disneycruise.notification;

import android.app.Application;
import android.os.Bundle;
import apptentive.com.android.util.StringUtilsKt;
import com.braze.push.BrazeFirebaseMessagingService;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.braze.BrazeManager;
import com.go.disney.disneycruise.braze.BrazeUserAttribute;
import com.google.firebase.messaging.RemoteMessage;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UniversalNotificationWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "", "application", "Landroid/app/Application;", "brazeManager", "Lcom/go/disney/disneycruise/braze/BrazeManager;", "adobeNotificationHelper", "Lcom/go/disney/disneycruise/notification/AdobeNotificationHelper;", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/braze/BrazeManager;Lcom/go/disney/disneycruise/notification/AdobeNotificationHelper;)V", "handleRemoteMessage", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onLogin", "userId", "", "onLogout", "setUserAttribute", "key", "value", "isRemoteNotification", "", "bundle", "Landroid/os/Bundle;", "isBrazePushNotification", "isAJOPushNotification", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UniversalNotificationWrapper {
    private final AdobeNotificationHelper adobeNotificationHelper;
    private final Application application;
    private final BrazeManager brazeManager;

    @Inject
    public UniversalNotificationWrapper(Application application, BrazeManager brazeManager, AdobeNotificationHelper adobeNotificationHelper) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(brazeManager, "brazeManager");
        Intrinsics.checkNotNullParameter(adobeNotificationHelper, "adobeNotificationHelper");
        this.application = application;
        this.brazeManager = brazeManager;
        this.adobeNotificationHelper = adobeNotificationHelper;
    }

    public final void handleRemoteMessage(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        if (isBrazePushNotification(remoteMessage)) {
            BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage(this.application, remoteMessage);
        } else if (isAJOPushNotification(remoteMessage)) {
            this.adobeNotificationHelper.handleRemoteMessage(this.application, remoteMessage);
        }
    }

    public final void onLogin(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.brazeManager.changeUser(userId);
    }

    public final void onLogout() {
        this.brazeManager.setUserAttribute(BrazeUserAttribute.LOGGED_IN, false);
    }

    public final void setUserAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.brazeManager.setUserAttribute(BrazeUserAttribute.valueOf(key), Boolean.parseBoolean(value));
    }

    public final boolean isRemoteNotification(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("_ab", "false");
        return (string != null ? Boolean.parseBoolean(string) : false) || (StringUtilsKt.isNotNullOrEmpty(bundle.getString("_xdm")) || StringUtilsKt.isNotNullOrEmpty(bundle.getString("adb_title")));
    }

    private final boolean isBrazePushNotification(RemoteMessage remoteMessage) {
        return Intrinsics.areEqual("true", remoteMessage.getData().get("_ab"));
    }

    private final boolean isAJOPushNotification(RemoteMessage remoteMessage) {
        return remoteMessage.getData().containsKey("_xdm") || remoteMessage.getData().containsKey("adb_title");
    }
}
