package com.disney.wdpro.park.monitor;

import a10.g;
import a10.n;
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
import bp.m;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.braze.push.BrazeFirebaseMessagingService;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.commons.deeplink.o;
import com.disney.wdpro.park.activities.SplashActivity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import ep.v;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import n60.f;
import qm.j;
import w00.j6;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class ParkLibMessagingService extends FirebaseMessagingService {

    @Inject
    ko.a adobeNotificationTrackingHelper;

    @Inject
    j analyticsHelper;

    @Inject
    n campaignHelper;

    @Inject
    xm.a firebaseDelegate;

    @Inject
    g firebaseTokenHelper;

    @Inject
    com.disney.wdpro.commons.n parkAppConfig;

    @Inject
    v performanceTrackingUtil;

    @Inject
    f refUnifyMessagingConfig;
    private static final int NOTIFICATION_BIG_PICTURE_MIN_WIDTH = (int) (Resources.getSystem().getDisplayMetrics().density * 256.0f);
    private static final int NOTIFICATION_BIG_PICTURE_MIN_HEIGHT = (int) (Resources.getSystem().getDisplayMetrics().density * 128.0f);

    /* JADX WARN: Multi-variable type inference failed */
    private void c(int i, Notification notification) {
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("default", "Default", 3));
        notificationManager.notify(i, notification);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Intent d(Map<String, String> map) {
        String str = map.get("mobileEventName");
        Gson gson = new Gson();
        if (!TextUtils.isEmpty(str)) {
            this.analyticsHelper.b(str, new HashMap());
        }
        String str2 = map.get("uri");
        Intent intent = new Intent((Context) this, (Class<?>) SplashActivity.class);
        if (TextUtils.isEmpty(str2)) {
            intent.setData(g0.a(this, o.FINDER.getLink()));
        } else {
            intent.setData(Uri.parse(str2));
        }
        this.performanceTrackingUtil.r(true);
        intent.addFlags(268566528);
        intent.putExtra("notificationEvent", GsonInstrumentation.toJson(gson, map));
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Notification e(Map<String, String> map) {
        String strG = g(map);
        String str = map.get("body");
        String str2 = map.get("media-attachment-url");
        Intent intentD = d(map);
        Intent intent = new Intent((Context) this, (Class<?>) NotificationDismissedReceiver.class);
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        intentD.putExtras(bundle);
        intent.putExtras(bundle);
        intentD.putExtra("push_notification_data", (Serializable) new s60.b(strG, str, str2, bundle));
        if (this.adobeNotificationTrackingHelper.e(map)) {
            String str3 = map.get("key_ajo_message_id");
            this.adobeNotificationTrackingHelper.a(intentD, str3, map);
            this.adobeNotificationTrackingHelper.a(intent, str3, map);
        }
        androidx.core.app.o.e eVar = new androidx.core.app.o.e(this, "default");
        androidx.core.app.o.e eVarL = eVar.C(j6.ic_notification).m(strG).l(str);
        bp.o.a aVar = bp.o.Companion;
        eVarL.q(PendingIntent.getBroadcast(this, 0, intent, aVar.a())).k(PendingIntent.getActivity(this, 0, intentD, aVar.a())).f(true);
        if (com.google.common.base.v.b(str2)) {
            eVar.E(new androidx.core.app.o.c().a(str));
        } else {
            Bitmap bitmapH = h(str2);
            if (bitmapH != null) {
                eVar.s(bitmapH);
                eVar.E(new androidx.core.app.o.b().b(bitmapH).a((Bitmap) null).d(str).c(strG));
            }
        }
        return eVar.c();
    }

    private Map<String, String> f(RemoteMessage remoteMessage) {
        MessagingPushPayload messagingPushPayload = new MessagingPushPayload(remoteMessage);
        Map<String, String> data = remoteMessage.getData();
        data.put("title", messagingPushPayload.i());
        data.put("body", messagingPushPayload.e());
        data.put("media-attachment-url", messagingPushPayload.f());
        data.put("key_ajo_message_id", remoteMessage.getMessageId());
        return data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String g(Map<String, String> map) {
        String str = map.get("title");
        return com.google.common.base.v.b(str) ? m.a(getResources().getString(o6.notificationTitle)) : str;
    }

    private Bitmap h(String str) {
        try {
            Bitmap bitmapG = com.squareup.picasso.v.h().l(str).g();
            int iMin = Math.min(bitmapG.getWidth() / NOTIFICATION_BIG_PICTURE_MIN_WIDTH, bitmapG.getHeight() / NOTIFICATION_BIG_PICTURE_MIN_HEIGHT);
            return iMin > 1 ? Bitmap.createScaledBitmap(bitmapG, bitmapG.getWidth() / iMin, bitmapG.getHeight() / iMin, true) : bitmapG;
        } catch (IOException unused) {
            return null;
        }
    }

    private void i(RemoteMessage remoteMessage) {
        String messageId = remoteMessage.getMessageId();
        if (com.google.common.base.v.b(messageId)) {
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
            l(remoteMessage.l().getExtras());
        } else {
            c(str.hashCode(), e(map));
            this.adobeNotificationTrackingHelper.h(map);
        }
    }

    private boolean k(Map<String, String> map) {
        String str = map.get("feature");
        return !com.google.common.base.v.b(str) && "SILENT".equalsIgnoreCase(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(Bundle bundle) {
        f fVar = this.refUnifyMessagingConfig;
        if (fVar != null) {
            fVar.b(this, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        cl0.a.b(this);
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
        String str = (String) data.get("_mId");
        if (!com.google.common.base.v.b(str) && data.size() > 0) {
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
