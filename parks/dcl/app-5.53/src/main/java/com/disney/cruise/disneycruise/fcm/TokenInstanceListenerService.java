package com.disney.cruise.disneycruise.fcm;

import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.id.android.Guest;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.um.AtHomeNotificationsManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.notification.UniversalNotificationWrapper;
import com.go.disney.disneycruise.util.AdobeNotificationsManager;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenInstanceListenerService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/fcm/TokenInstanceListenerService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "Lcom/disney/cruise/disneycruise/fcm/JobFcmInterface;", "<init>", "()V", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "chatNotificationsManager", "Lcom/go/disney/disneycruise/chat/presentation/ui/notifications/ChatNotificationsManager;", "atHomeNotificationsManager", "Lcom/go/disney/disneycruise/athome/um/AtHomeNotificationsManager;", "adobeNotificationsManager", "Lcom/go/disney/disneycruise/util/AdobeNotificationsManager;", "universalNotificationWrapper", "Lcom/go/disney/disneycruise/notification/UniversalNotificationWrapper;", "onCreate", "", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "handleDclMessageReceived", Guest.DATA, "Landroid/os/Bundle;", "onNewToken", C4Replicator.REPLICATOR_AUTH_TOKEN, "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TokenInstanceListenerService extends FirebaseMessagingService implements JobFcmInterface {
    private AdobeNotificationsManager adobeNotificationsManager;
    private AtHomeNotificationsManager atHomeNotificationsManager;
    private ChatNotificationsManager chatNotificationsManager;
    private GuestData guestData;
    private UniversalNotificationWrapper universalNotificationWrapper;

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        ChatComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        ChatComponent chatComponent = application.getChatComponent();
        this.chatNotificationsManager = chatComponent.provideChatNotificationManager();
        this.guestData = chatComponent.provideGuestData();
        AtHomeComponentProvider application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        this.atHomeNotificationsManager = application2.getAtHomeComponent().provideAtHomeNotificationsManager();
        DclCommonsComponentProvider application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.adobeNotificationsManager = application3.getDclCommonsComponent().provideAdobeNotificationsManager();
        DclCommonsComponentProvider application4 = getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.universalNotificationWrapper = application4.getDclCommonsComponent().provideUniversalNotificationWrapper();
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        DLog.d("payload: " + remoteMessage.getData(), new Object[0]);
        UniversalNotificationWrapper universalNotificationWrapper = this.universalNotificationWrapper;
        if (universalNotificationWrapper != null) {
            universalNotificationWrapper.handleRemoteMessage(remoteMessage);
        }
        Map data = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        if (data.isEmpty()) {
            return;
        }
        Bundle bundle = new Bundle();
        Map data2 = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
        for (Map.Entry entry : data2.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        handleDclMessageReceived(bundle);
    }

    private final void handleDclMessageReceived(Bundle data) {
        GuestData guestData;
        ChatNotificationsManager chatNotificationsManager;
        UniversalNotificationWrapper universalNotificationWrapper = this.universalNotificationWrapper;
        if (universalNotificationWrapper != null && universalNotificationWrapper.isRemoteNotification(data)) {
            ChatNotificationsManager chatNotificationsManager2 = this.chatNotificationsManager;
            if (chatNotificationsManager2 == null || !chatNotificationsManager2.canHandleNotificationPayload(data) || (guestData = this.guestData) == null || !guestData.isAuthenticated() || (chatNotificationsManager = this.chatNotificationsManager) == null) {
                return;
            }
            chatNotificationsManager.handlePushNotification(data);
            return;
        }
        AtHomeNotificationsManager atHomeNotificationsManager = this.atHomeNotificationsManager;
        if (atHomeNotificationsManager != null && atHomeNotificationsManager.canHandleNotificationPayload(data)) {
            AtHomeNotificationsManager atHomeNotificationsManager2 = this.atHomeNotificationsManager;
            if (atHomeNotificationsManager2 != null) {
                atHomeNotificationsManager2.handlePushNotification(data);
                return;
            }
            return;
        }
        AdobeNotificationsManager adobeNotificationsManager = this.adobeNotificationsManager;
        if (adobeNotificationsManager != null) {
            adobeNotificationsManager.handlePushNotification(data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, C4Replicator.REPLICATOR_AUTH_TOKEN);
        prepareSaveFcmToken(this, token, "");
    }
}
