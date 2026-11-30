package com.disney.wdpro.park.monitor;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.braze.push.BrazeFirebaseMessagingService;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.park.deeplink.b0;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.z6;
import com.google.common.base.y;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Picasso;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes22.dex */
@Instrumented
public class ParkLibMessagingService extends FirebaseMessagingService {
    private static final String CHANNEL_ID = "default";
    private static final String CHANNEL_NAME = "Default";
    private static final String DEEP_LINK_NAME = "uri";
    private static final String KEY_AJO_MESSAGE_ID = "key_ajo_message_id";
    private static final String KEY_BODY = "body";
    private static final String KEY_BROAD_LOG_ID = "_mId";
    private static final String KEY_MEDIA_URL = "media-attachment-url";
    private static final String KEY_TITLE = "title";
    private static final String MOBILE_EVENT_NAME = "mobileEventName";
    public static final String NOTIFICATION_EVENT = "notificationEvent";
    private static final String SILENT_PUSH_TAG = "SILENT";
    private static final String TAG = "ParkLibMessagingService";

    @Inject
    vm.a adobeNotificationTrackingHelper;

    @Inject
    com.disney.wdpro.analytics.k analyticsHelper;

    @Inject
    q campaignHelper;

    @Inject
    fm.c firebaseDelegate;

    @Inject
    com.disney.wdpro.park.adobe.j firebaseTokenHelper;

    @Inject
    com.disney.wdpro.commons.n parkAppConfig;

    @Inject
    t performanceTrackingUtil;

    @Inject
    l60.i refUnifyMessagingConfig;
    private static final int NOTIFICATION_BIG_PICTURE_MIN_WIDTH = (int) (Resources.getSystem().getDisplayMetrics().density * 256.0f);
    private static final int NOTIFICATION_BIG_PICTURE_MIN_HEIGHT = (int) (Resources.getSystem().getDisplayMetrics().density * 128.0f);

    /* JADX WARN: Multi-variable type inference failed */
    private void c(int i, Notification notification) {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3));
        notificationManager.notify(i, notification);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent d(Map<String, String> map) {
        String str = map.get(MOBILE_EVENT_NAME);
        Gson gson = new Gson();
        if (!TextUtils.isEmpty(str)) {
            this.analyticsHelper.b(str, new HashMap());
        }
        String str2 = map.get(DEEP_LINK_NAME);
        Intent intent = new Intent((Context) this, (Class<?>) SplashActivity.class);
        if (TextUtils.isEmpty(str2)) {
            intent.setData(q0.a(this, r.FINDER.getLink()));
        } else {
            intent.setData(Uri.parse(str2));
        }
        this.performanceTrackingUtil.r(true);
        intent.addFlags(268566528);
        intent.putExtra(NOTIFICATION_EVENT, GsonInstrumentation.toJson(gson, map));
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Notification e(Map<String, String> map) {
        String strG = g(map);
        String str = map.get(KEY_BODY);
        String str2 = map.get(KEY_MEDIA_URL);
        Intent intentD = d(map);
        Intent intent = new Intent((Context) this, (Class<?>) NotificationDismissedReceiver.class);
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        intentD.putExtras(bundle);
        intent.putExtras(bundle);
        intentD.putExtra(b0.PUSH_NOTIFICATION_DATA, (Serializable) new com.disney.wdpro.ref_unify_messaging.model.b(strG, str, str2, bundle));
        if (this.adobeNotificationTrackingHelper.e(map)) {
            String str3 = map.get(KEY_AJO_MESSAGE_ID);
            this.adobeNotificationTrackingHelper.a(intentD, str3, map);
            this.adobeNotificationTrackingHelper.a(intent, str3, map);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID);
        NotificationCompat.Builder contentText = builder.setSmallIcon(u6.ic_notification).setContentTitle(strG).setContentText(str);
        com.disney.wdpro.commons.utils.o.a aVar = com.disney.wdpro.commons.utils.o.Companion;
        contentText.setDeleteIntent(PendingIntent.getBroadcast(this, 0, intent, aVar.a())).setContentIntent(PendingIntent.getActivity(this, 0, intentD, aVar.a())).setAutoCancel(true);
        if (y.b(str2)) {
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(str));
        } else {
            Bitmap bitmapH = h(str2);
            if (bitmapH != null) {
                builder.setLargeIcon(bitmapH);
                builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmapH).bigLargeIcon((Bitmap) null).setSummaryText(str).setBigContentTitle(strG));
            }
        }
        return builder.build();
    }

    private Map<String, String> f(RemoteMessage remoteMessage) {
        MessagingPushPayload messagingPushPayload = new MessagingPushPayload(remoteMessage);
        Map<String, String> data = remoteMessage.getData();
        data.put(KEY_TITLE, messagingPushPayload.i());
        data.put(KEY_BODY, messagingPushPayload.e());
        data.put(KEY_MEDIA_URL, messagingPushPayload.f());
        data.put(KEY_AJO_MESSAGE_ID, remoteMessage.getMessageId());
        return data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String g(Map<String, String> map) {
        String str = map.get(KEY_TITLE);
        return y.b(str) ? com.disney.wdpro.commons.utils.m.a(getResources().getString(z6.notificationTitle)) : str;
    }

    private Bitmap h(String str) {
        try {
            Bitmap bitmap = Picasso.get().load(str).get();
            int iMin = Math.min(bitmap.getWidth() / NOTIFICATION_BIG_PICTURE_MIN_WIDTH, bitmap.getHeight() / NOTIFICATION_BIG_PICTURE_MIN_HEIGHT);
            return iMin > 1 ? Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / iMin, bitmap.getHeight() / iMin, true) : bitmap;
        } catch (IOException unused) {
            return null;
        }
    }

    private void i(RemoteMessage remoteMessage) {
        String messageId = remoteMessage.getMessageId();
        if (y.b(messageId)) {
            return;
        }
        Map<String, String> mapF = f(remoteMessage);
        Objects.toString(mapF);
        j(remoteMessage, messageId, mapF);
    }

    private void j(RemoteMessage remoteMessage, String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("Message data payload: ");
        sb.append(map);
        if (k(map)) {
            l(remoteMessage.n().getExtras());
        } else {
            c(str.hashCode(), e(map));
            this.adobeNotificationTrackingHelper.h(map);
        }
    }

    private boolean k(Map<String, String> map) {
        String str = map.get("feature");
        return !y.b(str) && SILENT_PUSH_TAG.equalsIgnoreCase(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(Bundle bundle) {
        l60.i iVar = this.refUnifyMessagingConfig;
        if (iVar != null) {
            iVar.b(this, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        dagger.android.a.b(this);
        super/*android.app.Service*/.onCreate();
        this.firebaseDelegate.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        String from = remoteMessage.getFrom();
        Map data = remoteMessage.getData();
        if (BrazeFirebaseMessagingService.handleBrazeRemoteMessage(this, remoteMessage) || this.firebaseDelegate.b(from, data)) {
            return;
        }
        String str = (String) data.get(KEY_BROAD_LOG_ID);
        if (!y.b(str) && data.size() > 0) {
            j(remoteMessage, str, data);
        } else if (this.adobeNotificationTrackingHelper.e(remoteMessage.getData())) {
            i(remoteMessage);
        }
    }

    public void onNewToken(String str) {
        if (str != null) {
            if (!str.equals(this.firebaseTokenHelper.f())) {
                this.firebaseTokenHelper.g(str);
                this.campaignHelper.w(str);
            }
            this.firebaseDelegate.c(str);
        }
    }
}
