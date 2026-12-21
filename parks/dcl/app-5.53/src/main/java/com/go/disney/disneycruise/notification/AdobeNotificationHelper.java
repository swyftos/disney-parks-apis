package com.go.disney.disneycruise.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.braze.support.IntentUtils;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.google.firebase.messaging.RemoteMessage;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AdobeNotificationHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/notification/AdobeNotificationHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/adobe/marketing/mobile/MessagingPushPayload;", "payload", "Landroid/app/PendingIntent;", "createDeeplinkIntent", "(Landroid/content/Context;Lcom/adobe/marketing/mobile/MessagingPushPayload;)Landroid/app/PendingIntent;", "createDeletedIntent", "Landroid/os/Bundle;", "createNotificationBundle", "(Lcom/adobe/marketing/mobile/MessagingPushPayload;)Landroid/os/Bundle;", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "", "handleRemoteMessage", "(Landroid/content/Context;Lcom/google/firebase/messaging/RemoteMessage;)V", "createNotificationChannel", "(Landroid/content/Context;)V", "", "flags", "I", "getFlags", "()I", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Singleton
@SourceDebugExtension({"SMAP\nAdobeNotificationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdobeNotificationHelper.kt\ncom/go/disney/disneycruise/notification/AdobeNotificationHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
public final class AdobeNotificationHelper {
    private final int flags = 1073741824 | IntentUtils.getImmutablePendingIntentFlags();

    @Inject
    public AdobeNotificationHelper() {
    }

    public final void handleRemoteMessage(Context context, RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        MessagingPushPayload messagingPushPayload = new MessagingPushPayload(remoteMessage);
        Intent intent = new Intent("com.go.disney.disneycruise.notification.AJO_NOTIFICATION_RECEIVED");
        intent.setPackage("com.disney.cruise.sept_goo");
        context.sendBroadcast(intent);
        String messageId = remoteMessage.getMessageId();
        if (messageId == null) {
            messageId = "";
        }
        Messaging.addPushTrackingDetails(intent, messageId, remoteMessage.getData());
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "channel_dcl_notifications");
        builder.setContentTitle(messagingPushPayload.getTitle());
        builder.setContentText(messagingPushPayload.getBody());
        builder.setAutoCancel(true);
        builder.setPriority(0);
        builder.setTicker(messagingPushPayload.getTitle());
        builder.setContentIntent(createDeeplinkIntent(context, messagingPushPayload));
        builder.setDeleteIntent(createDeletedIntent(context, messagingPushPayload));
        builder.setSmallIcon(R$drawable.ic_dcl_notification_white);
        Object systemService = ContextCompat.getSystemService(context, NotificationManager.class);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(9001, builder.build());
    }

    public final void createNotificationChannel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationChannel notificationChannel = new NotificationChannel("channel_dcl_notifications", "DCL Notifications", 3);
        notificationChannel.setDescription("Notifications for the DCL application");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    private final PendingIntent createDeeplinkIntent(Context context, MessagingPushPayload payload) {
        Intent intent;
        String str = (String) payload.getData().get("deeplink-url");
        if (str == null) {
            str = "";
        }
        if (StringsKt.startsWith$default(str, "http", false, 2, (Object) null)) {
            intent = new Intent("android.intent.action.VIEW");
        } else {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage("com.disney.cruise.sept_goo");
            String str2 = (String) payload.getData().get("deeplink-url");
            if (str2 == null) {
                str2 = "dcl";
            }
            intent2.setData(Uri.parse(str2));
            intent2.addFlags(268566528);
            intent2.putExtra("push_notification_data", new DclPushNotificationData(createNotificationBundle(payload)));
            intent2.putExtra("is_adobe_notification", true);
            Unit unit = Unit.INSTANCE;
            intent = intent2;
        }
        PendingIntent activity = PendingIntent.getActivity(context, 9002, intent, this.flags);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    private final PendingIntent createDeletedIntent(Context context, MessagingPushPayload payload) {
        Intent intent = new Intent("com.go.disney.disneycruise.notification.AJO_NOTIFICATION_OPENED");
        intent.setPackage("com.disney.cruise.sept_goo");
        intent.putExtras(createNotificationBundle(payload));
        Unit unit = Unit.INSTANCE;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 9003, intent, this.flags);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final Bundle createNotificationBundle(MessagingPushPayload payload) {
        Bundle bundle = new Bundle();
        String str = (String) payload.getData().get("type");
        if (str == null) {
            str = "";
        }
        bundle.putString("type", str);
        String str2 = (String) payload.getData().get("deeplink-url");
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("deeplink-url", str2);
        String str3 = (String) payload.getData().get("mobileEventKey");
        if (str3 == null) {
            str3 = "";
        }
        bundle.putString("mobileEventKey", str3);
        String str4 = (String) payload.getData().get("typeOfAlert");
        bundle.putString("typeOfAlert", str4 != null ? str4 : "");
        return bundle;
    }
}
