package com.disney.myaulanimobile_goo;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.Html;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpr_digital_key_plugin.WdprDigitalKeyPlugin;
import com.disney.wdpro.analytics.PerformanceTrackingConstants;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OreFirebaseMessagingService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002¨\u0006\u0018"}, d2 = {"Lcom/disney/myaulanimobile_goo/OreFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "onNewToken", "", "token", "", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "trackIncomingNotification", "messageData", "", "preparePayload", "Lorg/json/JSONObject;", MessagingConstants.Inbox.UIKeys.MESSAGE, "sendNotification", "getBitmapFromURL", "Landroid/graphics/Bitmap;", "url", "getId", "", "Companion", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OreFirebaseMessagingService extends FirebaseMessagingService {
    public static final String BODY_TEXT = "bodyText";
    public static final String BUTTON_TEXT = "buttonText";
    public static final String CMP_TEXT = "CMP";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DESTINATION = "destination";
    public static final String DIGITAL_KEY_ACTIVATION = "DIGITAL_KEY_NEW_KEY";
    public static final String DIGITAL_KEY_DEACTIVATION = "DIGITAL_KEY_DEACTIVATED";
    public static final String NOTIFICATION_BODY = "body";
    public static final String NOTIFICATION_BODY_ADB = "adb_body";
    public static final String NOTIFICATION_PAYLOAD = "notification_payload";
    public static final String ORE_ROUTING = "oreRouting";
    public static final String SILENT_FEATURE = "SILENT";
    private static final String TAG;
    public static final String URI = "uri";

    private final Bitmap getBitmapFromURL(String url) {
        return null;
    }

    /* JADX INFO: compiled from: OreFirebaseMessagingService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/myaulanimobile_goo/OreFirebaseMessagingService$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "SILENT_FEATURE", "DIGITAL_KEY_ACTIVATION", "DIGITAL_KEY_DEACTIVATION", "NOTIFICATION_PAYLOAD", "ORE_ROUTING", "URI", "DESTINATION", "BODY_TEXT", "BUTTON_TEXT", "NOTIFICATION_BODY", "NOTIFICATION_BODY_ADB", "CMP_TEXT", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTAG() {
            return OreFirebaseMessagingService.TAG;
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("OreFirebaseMessagingService", "getSimpleName(...)");
        TAG = "OreFirebaseMessagingService";
    }

    public void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Log.d(TAG, "Adobe - FCM push identifier: " + token);
        MobileCore.setPushIdentifier(token);
    }

    public void onMessageReceived(RemoteMessage remoteMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        String str = TAG;
        Log.d(str, "Push notification received: adobe - From: " + remoteMessage.getFrom());
        Map data = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        if (data.isEmpty()) {
            return;
        }
        Log.d("Remote Message", "RemoteMessage: " + remoteMessage.getData());
        Log.d(str, "RemoteMessage data keys: " + remoteMessage.getData().keySet());
        Map data2 = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
        for (Map.Entry entry : data2.entrySet()) {
            Log.d(TAG, "  " + ((String) entry.getKey()) + " = " + ((String) entry.getValue()));
        }
        sendNotification(remoteMessage);
    }

    private final void trackIncomingNotification(Map<String, String> messageData) {
        String str = messageData.get("_dId");
        String str2 = messageData.get("_mId");
        String str3 = messageData.get("campaignId");
        String str4 = messageData.get("sendingSystem");
        boolean z = str4 != null && Intrinsics.areEqual(str4, "ACC");
        HashMap map = new HashMap();
        if (str == null || str2 == null) {
            return;
        }
        if (str3 != null) {
            map.put("campaignId", str3);
        }
        HashMap map2 = map;
        map2.put("deliveryId", str);
        map2.put("broadlogId", str2);
        map2.put("action", AdobeNotificationTrackingHelper.ACTION_IMPRESSION);
        MobileCore.trackAction(z ? "tracking" : "trackingACC", map2);
        if (z) {
            map2.put("_dId", str);
            map2.put("_mId", str2);
            CampaignClassic.trackNotificationClick(map2);
            CampaignClassic.trackNotificationReceive(map2);
        }
    }

    private final JSONObject preparePayload(RemoteMessage message) throws JSONException {
        JSONObject jSONObjectPut;
        CharSequence charSequence;
        try {
            Object obj = "Accept";
            if (message.getData().get(ORE_ROUTING) != null && (charSequence = (CharSequence) message.getData().get(ORE_ROUTING)) != null && charSequence.length() != 0) {
                JSONObject jSONObject = new JSONObject(Html.fromHtml((String) message.getData().get(ORE_ROUTING), 0).toString());
                JSONObject jSONObjectPut2 = new JSONObject().put(DESTINATION, jSONObject.get(DESTINATION));
                String str = (String) message.getData().get("body");
                if (str == null) {
                    str = (String) message.getData().get("adb_body");
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put(BODY_TEXT, str);
                Object obj2 = jSONObject.get(BUTTON_TEXT);
                if (obj2 != null) {
                    obj = obj2;
                }
                jSONObjectPut = jSONObjectPut3.put(BUTTON_TEXT, obj).put(CMP_TEXT, message.getData().get(CMP_TEXT));
            } else {
                if (message.getData().get("uri") == null) {
                    throw new Exception("IllegalJSONFormat");
                }
                JSONObject jSONObject2 = new JSONObject(Html.fromHtml("{'buttonText':'Accept', 'destination': {'destinationType': 'inapprouting', 'url': '" + StringsKt.replace$default(String.valueOf(message.getData().get("uri")), "\\/", "/", false, 4, (Object) null) + "'}}", 0).toString());
                JSONObject jSONObjectPut4 = new JSONObject().put(DESTINATION, jSONObject2.get(DESTINATION));
                String str2 = (String) message.getData().get("body");
                if (str2 == null) {
                    str2 = (String) message.getData().get("adb_body");
                }
                JSONObject jSONObjectPut5 = jSONObjectPut4.put(BODY_TEXT, str2);
                Object obj3 = jSONObject2.get(BUTTON_TEXT);
                if (obj3 != null) {
                    obj = obj3;
                }
                jSONObjectPut = jSONObjectPut5.put(BUTTON_TEXT, obj).put(CMP_TEXT, message.getData().get(CMP_TEXT));
            }
            Intrinsics.checkNotNull(jSONObjectPut);
            return jSONObjectPut;
        } catch (Exception unused) {
            JSONObject jSONObject3 = new JSONObject();
            String str3 = (String) message.getData().get("body");
            if (str3 == null && (str3 = (String) message.getData().get("adb_body")) == null) {
                str3 = "";
            }
            JSONObject jSONObjectPut6 = jSONObject3.put(BODY_TEXT, str3).put(BUTTON_TEXT, "Ok");
            String str4 = (String) message.getData().get(CMP_TEXT);
            JSONObject jSONObjectPut7 = jSONObjectPut6.put(CMP_TEXT, str4 != null ? str4 : "");
            Intrinsics.checkNotNull(jSONObjectPut7);
            return jSONObjectPut7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendNotification(RemoteMessage message) throws JSONException {
        String title;
        Map data = message.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        trackIncomingNotification(data);
        if (Intrinsics.areEqual(message.getData().get(PerformanceTrackingConstants.Companion.TimeTrackingAnalytics.ContextData.Key.FEATURE), SILENT_FEATURE)) {
            HashMap map = new HashMap();
            HashMap map2 = map;
            map2.put("swid", String.valueOf(message.getData().get("swid")));
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String packageName = getApplicationContext().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            map2.put("isFromBackground", Boolean.valueOf(!UtilsKt.isAppOnForeground(applicationContext, packageName)));
            map2.put("dateTimeReceivedUtc", OffsetDateTime.now(ZoneOffset.UTC).format(DateTimeFormatter.ISO_DATE_TIME).toString());
            try {
                String string = StringsKt.trim(String.valueOf(message.getData().get("type"))).toString();
                String str = (String) message.getData().get("notificationType");
                if (str == null) {
                    str = (String) message.getData().get("notificationtype");
                }
                String string2 = StringsKt.trim(String.valueOf(str)).toString();
                String string3 = StringsKt.trim(String.valueOf(message.getData().get("adb_a_type"))).toString();
                if (Intrinsics.areEqual(string, DIGITAL_KEY_ACTIVATION) || Intrinsics.areEqual(string2, DIGITAL_KEY_ACTIVATION) || Intrinsics.areEqual(string3, DIGITAL_KEY_ACTIVATION)) {
                    map.put("notificationType", DIGITAL_KEY_ACTIVATION);
                    WdprDigitalKeyPlugin.INSTANCE.getInstance().activateKeysBySilentPush();
                } else if (Intrinsics.areEqual(string, DIGITAL_KEY_DEACTIVATION) || Intrinsics.areEqual(string2, DIGITAL_KEY_DEACTIVATION) || Intrinsics.areEqual(string3, DIGITAL_KEY_DEACTIVATION)) {
                    map.put("notificationType", DIGITAL_KEY_DEACTIVATION);
                    WdprDigitalKeyPlugin.INSTANCE.getInstance().deactivateKeysBySilentPush();
                }
                NewRelic.recordCustomEvent("Mobile_ORE", "PushNotificationReceived", map);
                return;
            } catch (Exception e) {
                String message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "Unknown error";
                }
                Log.e("OreFirebaseMessaging", message2);
                return;
            }
        }
        JSONObject jSONObjectPreparePayload = preparePayload(message);
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        String packageName2 = getApplicationContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        if (UtilsKt.isAppOnForeground(applicationContext2, packageName2)) {
            Intent intent = new Intent("disney.flutter.app.notifications");
            intent.putExtra(NOTIFICATION_PAYLOAD, !(jSONObjectPreparePayload instanceof JSONObject) ? jSONObjectPreparePayload.toString() : JSONObjectInstrumentation.toString(jSONObjectPreparePayload));
            sendBroadcast(intent);
            return;
        }
        Context context = (Context) this;
        Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
        intent2.addFlags(67108864);
        intent2.putExtra(NOTIFICATION_PAYLOAD, !(jSONObjectPreparePayload instanceof JSONObject) ? jSONObjectPreparePayload.toString() : JSONObjectInstrumentation.toString(jSONObjectPreparePayload));
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent2, 201326592);
        PendingIntent broadcast = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent(context, (Class<?>) NotificationDismissedReceiver.class), 67108864);
        String string4 = getString(R.string.default_notification_channel_id);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(context, string4).setSmallIcon(R.mipmap.ic_launcher_notifications);
        RemoteMessage.Notification notification = message.getNotification();
        if ((notification == null || (title = notification.getTitle()) == null) && (title = (String) message.getData().get("title")) == null && (title = (String) message.getData().get("adb_title")) == null) {
            title = "";
        }
        NotificationCompat.Builder contentTitle = smallIcon.setContentTitle(title);
        String str2 = (String) message.getData().get("body");
        if (str2 == null) {
            str2 = (String) message.getData().get("adb_body");
        }
        NotificationCompat.Builder contentIntent = contentTitle.setContentText(str2).setAutoCancel(true).setSound(defaultUri).setContentIntent(activity);
        NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
        String str3 = (String) message.getData().get("body");
        if (str3 == null) {
            str3 = (String) message.getData().get("adb_body");
        }
        NotificationCompat.Builder style = contentIntent.setStyle(bigTextStyle.bigText(str3));
        NotificationCompat.BigTextStyle bigTextStyle2 = new NotificationCompat.BigTextStyle();
        String str4 = (String) message.getData().get("body");
        if (str4 == null) {
            str4 = (String) message.getData().get("adb_body");
        }
        NotificationCompat.Builder deleteIntent = style.setStyle(bigTextStyle2.bigText(str4)).setDeleteIntent(broadcast);
        Intrinsics.checkNotNullExpressionValue(deleteIntent, "setDeleteIntent(...)");
        Bitmap bitmapFromURL = getBitmapFromURL((String) message.getData().get("attachment-url"));
        if (bitmapFromURL != null) {
            deleteIntent.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmapFromURL));
        }
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.createNotificationChannel(new NotificationChannel(string4, "Aulani Notifications", 4));
        notificationManager.notify(getId(), deleteIntent.build());
    }

    private final int getId() {
        return (int) System.currentTimeMillis();
    }
}
