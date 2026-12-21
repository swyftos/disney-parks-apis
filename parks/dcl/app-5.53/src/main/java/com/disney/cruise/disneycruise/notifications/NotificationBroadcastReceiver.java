package com.disney.cruise.disneycruise.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclBaseApplication;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.um.AtHomePNAnalyticsManager;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import com.go.disney.disneycruise.onboard.feature.notifications.OnBoardPNHelper;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: NotificationBroadcastReceiver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/notifications/NotificationBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "notificationActionManager", "Lcom/disney/cruise/disneycruise/notifications/NotificationActionManager;", "atHomePNAnalyticsManager", "Lcom/go/disney/disneycruise/athome/um/AtHomePNAnalyticsManager;", "onBoardPNAnalyticsManager", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardPNAnalyticsManager;", "onBoardPNHelper", "Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NotificationBroadcastReceiver extends BroadcastReceiver {
    private AtHomeAnalytics atHomeAnalytics;
    private AtHomePNAnalyticsManager atHomePNAnalyticsManager;
    private BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private NotificationActionManager notificationActionManager;
    private OnBoardPNAnalyticsManager onBoardPNAnalyticsManager;
    private OnBoardPNHelper onBoardPNHelper;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AtHomeAnalytics atHomeAnalytics;
        AtHomePNAnalyticsManager atHomePNAnalyticsManager;
        BrazeNewRelicAnalytics brazeNewRelicAnalytics;
        OnBoardPNAnalyticsManager onBoardPNAnalyticsManager;
        OnBoardPNHelper onBoardPNHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclBaseApplication");
        DclBaseApplication dclBaseApplication = (DclBaseApplication) applicationContext;
        this.brazeNewRelicAnalytics = dclBaseApplication.getDclCommonsComponent().provideBrazeNewRelicAnalytics();
        this.atHomeAnalytics = dclBaseApplication.getAtHomeComponent().provideAtHomeAnalytics();
        this.atHomePNAnalyticsManager = dclBaseApplication.getAtHomeComponent().provideAtHomePNAnalyticsManager();
        this.onBoardPNAnalyticsManager = dclBaseApplication.getDclOnBoardCommonsComponent().provideOnBoardPNAnalyticsManager();
        this.onBoardPNHelper = dclBaseApplication.getDclOnBoardComponent().provideOnBoardPNHelper();
        AtHomeAnalytics atHomeAnalytics2 = this.atHomeAnalytics;
        NotificationActionManager notificationActionManager = null;
        NotificationActionManager notificationActionManager2 = null;
        NotificationActionManager notificationActionManager3 = null;
        if (atHomeAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atHomeAnalytics");
            atHomeAnalytics = null;
        } else {
            atHomeAnalytics = atHomeAnalytics2;
        }
        AtHomePNAnalyticsManager atHomePNAnalyticsManager2 = this.atHomePNAnalyticsManager;
        if (atHomePNAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("atHomePNAnalyticsManager");
            atHomePNAnalyticsManager = null;
        } else {
            atHomePNAnalyticsManager = atHomePNAnalyticsManager2;
        }
        BrazeNewRelicAnalytics brazeNewRelicAnalytics2 = this.brazeNewRelicAnalytics;
        if (brazeNewRelicAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brazeNewRelicAnalytics");
            brazeNewRelicAnalytics = null;
        } else {
            brazeNewRelicAnalytics = brazeNewRelicAnalytics2;
        }
        OnBoardPNAnalyticsManager onBoardPNAnalyticsManager2 = this.onBoardPNAnalyticsManager;
        if (onBoardPNAnalyticsManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardPNAnalyticsManager");
            onBoardPNAnalyticsManager = null;
        } else {
            onBoardPNAnalyticsManager = onBoardPNAnalyticsManager2;
        }
        OnBoardPNHelper onBoardPNHelper2 = this.onBoardPNHelper;
        if (onBoardPNHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardPNHelper");
            onBoardPNHelper = null;
        } else {
            onBoardPNHelper = onBoardPNHelper2;
        }
        this.notificationActionManager = new NotificationActionManager(atHomeAnalytics, atHomePNAnalyticsManager, brazeNewRelicAnalytics, onBoardPNAnalyticsManager, onBoardPNHelper);
        String action = intent != null ? intent.getAction() : null;
        if (Intrinsics.areEqual(action, Constants.BRAZE_PUSH_INTENT_NOTIFICATION_RECEIVED)) {
            NotificationActionManager notificationActionManager4 = this.notificationActionManager;
            if (notificationActionManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager4 = null;
            }
            DclPushNotificationData dclNotificationDataForBraze = notificationActionManager4.getDclNotificationDataForBraze(intent);
            NotificationActionManager notificationActionManager5 = this.notificationActionManager;
            if (notificationActionManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
            } else {
                notificationActionManager = notificationActionManager5;
            }
            notificationActionManager.handlePushNotificationStatusReceived(dclNotificationDataForBraze);
            DLog.d("Received Braze push notification.", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(action, "com.go.disney.disneycruise.notification.AJO_NOTIFICATION_RECEIVED")) {
            NotificationActionManager notificationActionManager6 = this.notificationActionManager;
            if (notificationActionManager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager6 = null;
            }
            DclPushNotificationData dclNotificationDataForAdobe = notificationActionManager6.getDclNotificationDataForAdobe(intent);
            NotificationActionManager notificationActionManager7 = this.notificationActionManager;
            if (notificationActionManager7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager7 = null;
            }
            notificationActionManager7.handlePushNotificationStatusReceived(dclNotificationDataForAdobe);
            NotificationActionManager notificationActionManager8 = this.notificationActionManager;
            if (notificationActionManager8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
            } else {
                notificationActionManager2 = notificationActionManager8;
            }
            notificationActionManager2.handleAdobePushTracking(intent, false);
            DLog.d("Received AJO push notification.", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(action, Constants.BRAZE_PUSH_INTENT_NOTIFICATION_OPENED)) {
            NotificationActionManager notificationActionManager9 = this.notificationActionManager;
            if (notificationActionManager9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager9 = null;
            }
            DclPushNotificationData dclNotificationDataForBraze2 = notificationActionManager9.getDclNotificationDataForBraze(intent);
            NotificationActionManager notificationActionManager10 = this.notificationActionManager;
            if (notificationActionManager10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager10 = null;
            }
            notificationActionManager10.handleNewRelicAnalytics(dclNotificationDataForBraze2);
            NotificationActionManager notificationActionManager11 = this.notificationActionManager;
            if (notificationActionManager11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager11 = null;
            }
            notificationActionManager11.handleDeepLink(context, dclNotificationDataForBraze2);
            NotificationActionManager notificationActionManager12 = this.notificationActionManager;
            if (notificationActionManager12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
                notificationActionManager12 = null;
            }
            notificationActionManager12.handlePushNotificationAnalytics(dclNotificationDataForBraze2);
            NotificationActionManager notificationActionManager13 = this.notificationActionManager;
            if (notificationActionManager13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("notificationActionManager");
            } else {
                notificationActionManager3 = notificationActionManager13;
            }
            notificationActionManager3.handlePushNotificationStatusTapped(dclNotificationDataForBraze2);
            DLog.d("Received Braze push notification opened intent.", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(action, Constants.BRAZE_PUSH_INTENT_NOTIFICATION_DELETED) || Intrinsics.areEqual(action, "com.go.disney.disneycruise.notification.AJO_NOTIFICATION_OPENED")) {
            DLog.d("Received push notification deleted intent.", new Object[0]);
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Ignoring intent with unsupported action %s", Arrays.copyOf(new Object[]{intent != null ? intent.getAction() : null}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        DLog.e(str, new Object[0]);
    }
}
