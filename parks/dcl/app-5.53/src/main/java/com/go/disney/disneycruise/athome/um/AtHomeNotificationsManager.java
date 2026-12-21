package com.go.disney.disneycruise.athome.um;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.common.base.Strings;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeNotificationsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/um/AtHomeNotificationsManager;", "", "application", "Landroid/app/Application;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "notificationId", "", "canHandleNotificationPayload", "", "data", "Landroid/os/Bundle;", "handlePushNotification", "", "parseAtHomePushNotificationMessage", "Lcom/go/disney/disneycruise/athome/um/AtHomePushNotificationMessage;", "createNotificationChannel", "showNotification", "notification", "intent", "Landroid/app/PendingIntent;", "addTrackInfo", "Landroid/content/Intent;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeNotificationsManager {
    private static final String NOTIFICATION_CHANNEL_ID = "dcl_at_home_messages";
    private static final String NOTIFICATION_CHANNEL_NAME = "DCL At Home Messages";
    private static final String NOTIFICATION_TYPE_AT_HOME = "atHome";
    private static final int REQUEST_CODE = 2241348;
    private final Application application;
    private AtHomeConfigPreference atHomeConfigPreference;
    private final AuthenticationManager authenticationManager;
    private int notificationId;
    public static final int $stable = 8;

    @Inject
    public AtHomeNotificationsManager(Application application, AtHomeConfigPreference atHomeConfigPreference, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.application = application;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.authenticationManager = authenticationManager;
        this.notificationId = REQUEST_CODE;
        createNotificationChannel();
    }

    public final boolean canHandleNotificationPayload(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Intrinsics.areEqual(NOTIFICATION_TYPE_AT_HOME, data.getString("NOTIFICATION_TYPE_KEY", ""));
    }

    public final void handlePushNotification(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
        AtHomePushNotificationMessage atHomePushNotificationMessage = parseAtHomePushNotificationMessage(data);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(atHomePushNotificationMessage.getDeeplink()));
        addTrackInfo(atHomePushNotificationMessage, intent);
        PendingIntent activity = PendingIntent.getActivity(this.application, REQUEST_CODE, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        showNotification(atHomePushNotificationMessage, activity);
    }

    private final AtHomePushNotificationMessage parseAtHomePushNotificationMessage(Bundle data) {
        String string = data.getString("messageId", "NO MESSAGE ID");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = data.getString(OnBoardMetricsAnalyticsConstants.ACTION, "NO ACTION");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = data.getString("priority", "NO PRIORITY");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = data.getString("typeOfAlert", "NO TYPE OF ALERT");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = data.getString("type", "NO TYPE");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = data.getString("alert", "NO ALERT");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = data.getString("sound", "NO SOUND");
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = data.getString("title", "NO TITLE");
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String string9 = data.getString(OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "dcl://current");
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        return new AtHomePushNotificationMessage(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    private final void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(NOTIFICATION_CHANNEL_ID, NOTIFICATION_CHANNEL_NAME, 4);
        notificationChannel.enableLights(true);
        notificationChannel.enableVibration(true);
        notificationChannel.setShowBadge(true);
        Object systemService = this.application.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    private final void showNotification(AtHomePushNotificationMessage notification, PendingIntent intent) {
        if (this.authenticationManager.isUserAuthenticated() || this.atHomeConfigPreference.isInLowTrustMode()) {
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.application);
            Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
            this.notificationId++;
            Notification notificationBuild = new NotificationCompat.Builder(this.application, NOTIFICATION_CHANNEL_ID).setStyle(new NotificationCompat.BigTextStyle().bigText(notification.getAlert())).setSmallIcon(R$drawable.ic_dcl_notification_white).setContentTitle(notification.getTitle()).setContentText(notification.getAlert()).setContentIntent(intent).setPriority(1).setShowWhen(true).setOnlyAlertOnce(false).setBadgeIconType(2).setCategory("msg").setAutoCancel(true).setDefaults(-1).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManagerCompatFrom.notify(this.notificationId, notificationBuild);
        }
    }

    private final void addTrackInfo(AtHomePushNotificationMessage notification, Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("trackAction", notification.getTypeOfAlert() + AnalyticsConstants.ALERT_AT_HOME_ACTION);
        if (!Strings.isNullOrEmpty(notification.getTitle())) {
            bundle.putString(AnalyticsConstants.TRACK_MESSAGE, notification.getTitle());
        }
        intent.putExtra(AnalyticsConstants.PUSH_TRACK, true);
        intent.putExtra(AnalyticsConstants.TRACK_INFO, bundle);
    }
}
