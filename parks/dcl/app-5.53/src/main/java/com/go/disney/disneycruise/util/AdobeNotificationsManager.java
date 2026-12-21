package com.go.disney.disneycruise.util;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.common.base.Strings;
import com.squareup.picasso.Picasso;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: compiled from: AdobeNotificationsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/util/AdobeNotificationsManager;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "createNotificationChannel", "()V", "Lcom/go/disney/disneycruise/util/AdobePushNotificationMessage;", "pushNotificationMessage", "Landroid/app/PendingIntent;", BaseGmsClient.KEY_PENDING_INTENT, "showNotification", "(Lcom/go/disney/disneycruise/util/AdobePushNotificationMessage;Landroid/app/PendingIntent;)V", "", "imageURL", "Landroid/graphics/Bitmap;", "getScaledBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Landroid/os/Bundle;", "data", "handlePushNotification", "(Landroid/os/Bundle;)V", "bundle", "parseAdobePushNotification", "(Landroid/os/Bundle;)Lcom/go/disney/disneycruise/util/AdobePushNotificationMessage;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AdobeNotificationsManager {
    private final Application application;
    public static final int $stable = 8;
    private static final int NOTIFICATION_BIG_PICTURE_MIN_WIDTH = (int) (256 * Resources.getSystem().getDisplayMetrics().density);
    private static final int NOTIFICATION_BIG_PICTURE_MIN_HEIGHT = (int) (128 * Resources.getSystem().getDisplayMetrics().density);

    @Inject
    public AdobeNotificationsManager(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        createNotificationChannel();
    }

    private final void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel("adobe_push_notifications", "Adobe Push Notifications", 4);
        notificationChannel.enableLights(true);
        notificationChannel.enableVibration(true);
        notificationChannel.setShowBadge(true);
        Object systemService = this.application.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    public final void handlePushNotification(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AdobePushNotificationMessage adobePushNotification = parseAdobePushNotification(data);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("dcl://current"));
        intent.putExtra("mobileEventKey", adobePushNotification.getMobileEventKey());
        PendingIntent activity = PendingIntent.getActivity(this.application, 2241348, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        showNotification(adobePushNotification, activity);
    }

    public final AdobePushNotificationMessage parseAdobePushNotification(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("title", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = bundle.getString("body", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = bundle.getString("body", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = bundle.getString("mobileEventKey", "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = bundle.getString("media-attachment-url", "");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return new AdobePushNotificationMessage(string, string2, string3, string4, string5);
    }

    @SuppressLint({"MissingPermission"})
    private final void showNotification(AdobePushNotificationMessage pushNotificationMessage, PendingIntent pendingIntent) {
        Bitmap scaledBitmap;
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.application);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        NotificationCompat.Builder defaults = new NotificationCompat.Builder(this.application, "adobe_push_notifications").setSmallIcon(R$drawable.ic_dcl_notification_white).setContentTitle(pushNotificationMessage.getTitle()).setContentText(pushNotificationMessage.getBody()).setStyle(new NotificationCompat.BigTextStyle().bigText(pushNotificationMessage.getBigStyleText())).setContentIntent(pendingIntent).setPriority(1).setShowWhen(true).setOnlyAlertOnce(false).setBadgeIconType(2).setCategory("msg").setAutoCancel(true).setDefaults(-1);
        Intrinsics.checkNotNullExpressionValue(defaults, "setDefaults(...)");
        if (!Strings.isNullOrEmpty(pushNotificationMessage.getMediaAttachmentUrl()) && (scaledBitmap = getScaledBitmap(pushNotificationMessage.getMediaAttachmentUrl())) != null) {
            defaults.setLargeIcon(scaledBitmap);
            defaults.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(scaledBitmap).bigLargeIcon((Bitmap) null).setSummaryText(pushNotificationMessage.getBody()).setBigContentTitle(pushNotificationMessage.getTitle()));
        }
        notificationManagerCompatFrom.notify(Random.Default.nextInt(), defaults.build());
    }

    private final Bitmap getScaledBitmap(String imageURL) {
        try {
            Bitmap bitmap = Picasso.get().load(imageURL).get();
            int iMin = Math.min(bitmap.getWidth() / NOTIFICATION_BIG_PICTURE_MIN_WIDTH, bitmap.getHeight() / NOTIFICATION_BIG_PICTURE_MIN_HEIGHT);
            return iMin > 1 ? Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / iMin, bitmap.getHeight() / iMin, true) : bitmap;
        } catch (IOException unused) {
            DLog.d("Error loading notification image", new Object[0]);
            return null;
        }
    }
}
