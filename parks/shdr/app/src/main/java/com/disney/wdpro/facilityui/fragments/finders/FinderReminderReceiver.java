package com.disney.wdpro.facilityui.fragments.finders;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.disney.shdr.geo_location.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J*\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J.\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finders/FinderReminderReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "notificationTitleKey", "", "notificationContextKey", "facilityIdKey", "notificationChannelId", "notificationChannelName", "messagePosition", "", "isRegistered", "", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "registerReceiver", ActionFloatingViewItem.a, "Landroid/app/Activity;", "unregisterReceiver", "sendBroadcast", "facilityId", "notificationTitle", "notificationContext", "showNotification", "title", "content", "ReminderReceiverAction", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderReminderReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String facilityIdKey;
    private boolean isRegistered;
    private int messagePosition;
    private final String notificationChannelId;
    private final String notificationChannelName;
    private final String notificationContextKey;
    private final String notificationTitleKey;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finders/FinderReminderReceiver$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/finders/FinderReminderReceiver;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FinderReminderReceiver newInstance() {
            return new FinderReminderReceiver(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finders/FinderReminderReceiver$ReminderReceiverAction;", "", "<init>", "(Ljava/lang/String;I)V", "FINDER_REMINDER_CANCEL_ACTION", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ReminderReceiverAction {
        FINDER_REMINDER_CANCEL_ACTION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    private FinderReminderReceiver() {
        this.notificationTitleKey = "NOTIFICATION_TITLE";
        this.notificationContextKey = "NOTIFICATION_CONTEXT";
        this.facilityIdKey = "FACILITY_ID";
        this.notificationChannelId = "reminder_service_notification_channel_id";
        this.notificationChannelName = "notificationChannelName";
    }

    public /* synthetic */ FinderReminderReceiver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void showNotification(Context context, String facilityId, String title, String content) {
        Object systemService = context.getSystemService(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Intent intentCreateFacilityDetailActivityIntent = facilityId != null ? FinderDetailsActivity.createFacilityDetailActivityIntent(context, facilityId, null, null, null) : null;
        int i = this.messagePosition;
        PushAutoTrackHelper.hookIntentGetActivity(context, i, intentCreateFacilityDetailActivityIntent, 67108864);
        PendingIntent activity = PendingIntent.getActivity(context, i, intentCreateFacilityDetailActivityIntent, 67108864);
        PushAutoTrackHelper.hookPendingIntentGetActivity(activity, context, i, intentCreateFacilityDetailActivityIntent, 67108864);
        NotificationChannel notificationChannel = new NotificationChannel(this.notificationChannelId, this.notificationChannelName, 4);
        notificationChannel.setShowBadge(true);
        notificationManager.createNotificationChannel(notificationChannel);
        Notification notificationBuild = new NotificationCompat.Builder(context, this.notificationChannelId).setDefaults(-1).setContentTitle(title).setContentText(content).setAutoCancel(true).setSmallIcon(R.drawable.ic_launcher).setContentIntent(activity).setStyle(new NotificationCompat.BigTextStyle()).build();
        int i2 = this.messagePosition + 1;
        this.messagePosition = i2;
        notificationManager.notify(i2, notificationBuild);
        PushAutoTrackHelper.onNotify(notificationManager, i2, notificationBuild);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "FINDER_REMINDER_CANCEL_ACTION")) {
            String stringExtra = intent.getStringExtra(this.notificationTitleKey);
            String stringExtra2 = intent.getStringExtra(this.notificationContextKey);
            String stringExtra3 = intent.getStringExtra(this.facilityIdKey);
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            showNotification(context, stringExtra3, stringExtra, stringExtra2);
        }
    }

    public final void registerReceiver(Activity activity) {
        if (activity == null) {
            return;
        }
        if (AndroidVersionUtil.isTiramisuOrAbove()) {
            activity.registerReceiver(this, new IntentFilter("FINDER_REMINDER_CANCEL_ACTION"), 4);
        } else {
            activity.registerReceiver(this, new IntentFilter("FINDER_REMINDER_CANCEL_ACTION"));
        }
        this.isRegistered = true;
    }

    public final void sendBroadcast(Context context, String facilityId, String notificationTitle, String notificationContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intent intent = new Intent("FINDER_REMINDER_CANCEL_ACTION");
        intent.putExtra(this.notificationTitleKey, notificationTitle);
        intent.putExtra(this.notificationContextKey, notificationContext);
        intent.putExtra(this.facilityIdKey, facilityId);
        context.sendBroadcast(intent);
    }

    public final void unregisterReceiver(Activity activity) {
        if (!this.isRegistered || activity == null) {
            return;
        }
        activity.unregisterReceiver(this);
    }
}
