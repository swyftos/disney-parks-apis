package com.adobe.marketing.mobile.messaging;

import android.app.Application;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MessagingService extends FirebaseMessagingService {
    private static final String CONFIG_DATASTORE = "AdobeMobile_ConfigState";
    private static final String CONFIG_KEY_APP_ID = "config.appID";
    private static final String SELF_TAG = "MessagingService";
    private static final String XDM_KEY = "_xdm";
    private static volatile boolean selfInitTried = false;

    public void onNewToken(String str) {
        super.onNewToken(str);
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "onNewToken: received new FCM registration token; forwarding to MobileCore.", new Object[0]);
        MobileCore.setPushIdentifier(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "onMessageReceived: received remote message from FCM; delegating to handleRemoteMessage.", new Object[0]);
        handleRemoteMessage(this, remoteMessage);
    }

    public static boolean handleRemoteMessage(Context context, final RemoteMessage remoteMessage) {
        if (!isAJONotification(remoteMessage)) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "The received push message is not generated from Adobe Journey Optimizer. Messaging extension is ignoring to display the push notification.", new Object[0]);
            return false;
        }
        NotificationManagerCompat.from(context).notify(remoteMessage.getMessageId().hashCode(), MessagingPushBuilder.build(new MessagingPushPayload(remoteMessage), context));
        selfInit(context, new Runnable() { // from class: com.adobe.marketing.mobile.messaging.MessagingService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Messaging.trackPushReceived(remoteMessage);
            }
        });
        return true;
    }

    private static synchronized void selfInit(Context context, final Runnable runnable) {
        if (selfInitTried) {
            runnable.run();
            return;
        }
        selfInitTried = true;
        if (!(context.getApplicationContext() instanceof Application)) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Self-init aborted: ApplicationContext is not an Application instance.", new Object[0]);
            return;
        }
        Application application = (Application) context.getApplicationContext();
        MobileCore.setApplication(application);
        String cachedAppId = readCachedAppId();
        if (StringUtils.isNullOrEmpty(cachedAppId)) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Self-init aborted: no cached appId found in persistence. The host app must configureWithAppID at least once before the SDK can self-init.", new Object[0]);
        } else {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Self-init: cold-start detected, calling MobileCore.initialize.", new Object[0]);
            MobileCore.initialize(application, cachedAppId, (AdobeCallback<?>) new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.MessagingService$$ExternalSyntheticLambda1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(Object obj) {
                    MessagingService.lambda$selfInit$1(runnable, obj);
                }
            });
        }
    }

    static /* synthetic */ void lambda$selfInit$1(Runnable runnable, Object obj) {
        Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Self-init: MobileCore.initialize completed; dispatching push-receive event.", new Object[0]);
        runnable.run();
    }

    private static String readCachedAppId() {
        try {
            NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
            if (namedCollection != null) {
                return namedCollection.getString("config.appID", null);
            }
            return null;
        } catch (RuntimeException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Self-init: failed to read cached appId: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static boolean isAJONotification(RemoteMessage remoteMessage) {
        return remoteMessage.getData().containsKey(XDM_KEY) || remoteMessage.getData().containsKey("adb_title");
    }
}
