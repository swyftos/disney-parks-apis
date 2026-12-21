package com.disney.wdpro.photopassdownloads.notifications;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.TaskStackBuilder;
import androidx.work.ForegroundInfo;
import com.disney.wdpro.photopassdownloads.R$color;
import com.disney.wdpro.photopassdownloads.R$drawable;
import com.disney.wdpro.photopassdownloads.R$id;
import com.disney.wdpro.photopassdownloads.R$layout;
import com.disney.wdpro.photopassdownloads.interfaces.NavigationProvider;
import com.disney.wdpro.photopassdownloads.models.ProgressState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NotificationManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J!\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002J \u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002J\u001c\u0010+\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0,2\u0006\u0010\u001c\u001a\u00020 H\u0002J \u0010-\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010.\u001a\u00020/H\u0002J \u00100\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u00101\u001a\u00020/H\u0002J\u0018\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020 H\u0002J3\u00104\u001a\u0002052\u0006\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u00108\u001a\u000209H\u0002¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\u000bH\u0002J\b\u0010<\u001a\u00020%H\u0002J\b\u0010=\u001a\u00020%H\u0002J\b\u0010>\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;", "", "context", "Landroid/content/Context;", "navigationProvider", "Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/photopassdownloads/interfaces/NavigationProvider;)V", "notificationManager", "Landroid/app/NotificationManager;", "pendingIntent", "Landroid/app/PendingIntent;", "getPendingIntent", "()Landroid/app/PendingIntent;", "pendingIntent$delegate", "Lkotlin/Lazy;", "lastNotificationUpdate", "", "lastProgressPercentage", "", "getForegroundInfo", "Landroidx/work/ForegroundInfo;", "cancelNotification", "", "updateNotification", "progressState", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState;", "handleInProgress", "state", "Lcom/disney/wdpro/photopassdownloads/models/ProgressState$InProgress;", "resetThrottling", "postTerminalNotification", "Lcom/disney/wdpro/photopassdownloads/notifications/NotificationState;", "total", "(Lcom/disney/wdpro/photopassdownloads/notifications/NotificationState;Ljava/lang/Integer;)V", "setColorForLargeAndSmall", "small", "Landroid/widget/RemoteViews;", "large", "updateProgressNotification", "progress", "allItemsCount", "completedCount", "createRemoteViewsPair", "Lkotlin/Pair;", "setTitleForLargeAndSmall", "title", "", "setSubtitleForLargeAndSmall", "subtitle", "getRemoteViewsWithVisibility", "remoteViews", "getNotification", "Landroid/app/Notification;", "remoteViewsSmall", "remoteViewsLarge", "isTerminal", "", "(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;Ljava/lang/Integer;Z)Landroid/app/Notification;", "getDownloadActivityIntent", "getContentViewNotification", "getContentViewNotificationLarge", "createChannel", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationManager.kt\ncom/disney/wdpro/photopassdownloads/notifications/NotificationManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n1#2:271\n*E\n"})
public final class NotificationManager {
    private final Context context;
    private long lastNotificationUpdate;
    private int lastProgressPercentage;
    private final NavigationProvider navigationProvider;
    private final android.app.NotificationManager notificationManager;

    /* JADX INFO: renamed from: pendingIntent$delegate, reason: from kotlin metadata */
    private final Lazy pendingIntent;

    public NotificationManager(Context context, NavigationProvider navigationProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        this.context = context;
        this.navigationProvider = navigationProvider;
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.notificationManager = (android.app.NotificationManager) systemService;
        this.pendingIntent = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopassdownloads.notifications.NotificationManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getDownloadActivityIntent();
            }
        });
        this.lastProgressPercentage = -1;
    }

    private final PendingIntent getPendingIntent() {
        return (PendingIntent) this.pendingIntent.getValue();
    }

    public final ForegroundInfo getForegroundInfo() {
        createChannel();
        cancelNotification();
        Pair<RemoteViews, RemoteViews> pairCreateRemoteViewsPair = createRemoteViewsPair(NotificationState.IN_PROGRESS);
        RemoteViews remoteViews = (RemoteViews) pairCreateRemoteViewsPair.component1();
        Notification notificationBuild = new NotificationCompat.Builder(this.context, "455214").setContentTitle("Bulk Photo Download").setContentIntent(getPendingIntent()).setCustomContentView(remoteViews).setCustomBigContentView((RemoteViews) pairCreateRemoteViewsPair.component2()).setTicker("Bulk Photo Download").setOngoing(false).setAutoCancel(true).setOnlyAlertOnce(true).setSmallIcon(R$drawable.dcl_notification_icon).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return new ForegroundInfo(787, notificationBuild, 1);
    }

    public final void cancelNotification() {
        this.notificationManager.cancel(787);
        this.notificationManager.cancel(789);
    }

    public final void updateNotification(ProgressState progressState) {
        Intrinsics.checkNotNullParameter(progressState, "progressState");
        if (progressState instanceof ProgressState.InProgress) {
            handleInProgress((ProgressState.InProgress) progressState);
            return;
        }
        if (progressState instanceof ProgressState.AllCompleted) {
            resetThrottling();
            postTerminalNotification(NotificationState.COMPLETED, Integer.valueOf(((ProgressState.AllCompleted) progressState).getTotal()));
        } else if ((progressState instanceof ProgressState.AllFailed) || (progressState instanceof ProgressState.PartialFailed)) {
            resetThrottling();
            postTerminalNotification$default(this, NotificationState.FAILED, null, 2, null);
        } else {
            if (!(progressState instanceof ProgressState.Idle)) {
                throw new NoWhenBranchMatchedException();
            }
            resetThrottling();
        }
    }

    private final void handleInProgress(ProgressState.InProgress state) {
        int completed = state.getCompleted();
        int total = state.getTotal();
        int i = (completed * 100) / (total == 0 ? 1 : total);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(i - this.lastProgressPercentage) > 3 || jCurrentTimeMillis - this.lastNotificationUpdate > 1000) {
            updateProgressNotification(i, total, completed);
            this.lastNotificationUpdate = jCurrentTimeMillis;
            this.lastProgressPercentage = i;
        }
    }

    private final void resetThrottling() {
        this.lastNotificationUpdate = 0L;
        this.lastProgressPercentage = -1;
    }

    static /* synthetic */ void postTerminalNotification$default(NotificationManager notificationManager, NotificationState notificationState, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        notificationManager.postTerminalNotification(notificationState, num);
    }

    private final void postTerminalNotification(NotificationState state, Integer total) {
        Pair<RemoteViews, RemoteViews> pairCreateRemoteViewsPair = createRemoteViewsPair(state);
        RemoteViews remoteViews = (RemoteViews) pairCreateRemoteViewsPair.component1();
        RemoteViews remoteViews2 = (RemoteViews) pairCreateRemoteViewsPair.component2();
        if (state == NotificationState.COMPLETED && total != null) {
            setTitleForLargeAndSmall(remoteViews, remoteViews2, total + " of " + total + " Photos");
            setSubtitleForLargeAndSmall(remoteViews, remoteViews2, "Download Complete");
        } else if (state == NotificationState.FAILED) {
            setSubtitleForLargeAndSmall(remoteViews, remoteViews2, "Download Failed");
        }
        setColorForLargeAndSmall(remoteViews, remoteViews2);
        this.notificationManager.cancel(787);
        this.notificationManager.notify(789, getNotification$default(this, remoteViews, remoteViews2, null, true, 4, null));
    }

    private final void setColorForLargeAndSmall(RemoteViews small, RemoteViews large) {
        large.setTextColor(R$id.notificationDownloadSubtitle, this.context.getResources().getColor(R$color.dcl_notification_title_color));
        small.setTextColor(R$id.notificationDownloadSubtitle, this.context.getResources().getColor(R$color.dcl_notification_title_color, null));
    }

    private final void updateProgressNotification(int progress, int allItemsCount, int completedCount) {
        Pair<RemoteViews, RemoteViews> pairCreateRemoteViewsPair = createRemoteViewsPair(NotificationState.IN_PROGRESS);
        RemoteViews remoteViews = (RemoteViews) pairCreateRemoteViewsPair.component1();
        RemoteViews remoteViews2 = (RemoteViews) pairCreateRemoteViewsPair.component2();
        String str = completedCount + " of " + allItemsCount + " Photos";
        remoteViews.setProgressBar(R$id.notificationDownloadProgress, 100, progress, false);
        remoteViews2.setProgressBar(R$id.notificationDownloadProgress, 100, progress, false);
        remoteViews.setTextViewText(R$id.notificationDownloadTitle, str);
        remoteViews2.setTextViewText(R$id.notificationDownloadTitle, str);
        remoteViews2.setTextColor(R$id.notificationDownloadSubtitle, this.context.getResources().getColor(R$color.dcl_notification_progress_title_color, null));
        remoteViews.setTextColor(R$id.notificationDownloadSubtitle, this.context.getResources().getColor(R$color.dcl_notification_progress_title_color, null));
        this.notificationManager.cancel(789);
        this.notificationManager.notify(787, getNotification$default(this, remoteViews, remoteViews2, Integer.valueOf(progress), false, 8, null));
    }

    private final Pair<RemoteViews, RemoteViews> createRemoteViewsPair(NotificationState state) {
        RemoteViews contentViewNotification = getContentViewNotification();
        RemoteViews contentViewNotificationLarge = getContentViewNotificationLarge();
        getRemoteViewsWithVisibility(contentViewNotification, state);
        getRemoteViewsWithVisibility(contentViewNotificationLarge, state);
        return TuplesKt.to(contentViewNotification, contentViewNotificationLarge);
    }

    private final void setTitleForLargeAndSmall(RemoteViews small, RemoteViews large, String title) {
        small.setTextViewText(R$id.notificationDownloadTitle, title);
        large.setTextViewText(R$id.notificationDownloadTitle, title);
    }

    private final void setSubtitleForLargeAndSmall(RemoteViews small, RemoteViews large, String subtitle) {
        small.setTextViewText(R$id.notificationDownloadSubtitle, subtitle);
        large.setTextViewText(R$id.notificationDownloadSubtitle, subtitle);
    }

    private final RemoteViews getRemoteViewsWithVisibility(RemoteViews remoteViews, NotificationState state) {
        int i = R$id.progressContainer;
        NotificationState notificationState = NotificationState.IN_PROGRESS;
        NotificationManagerKt.setVisibilityValue(remoteViews, i, state == notificationState);
        NotificationManagerKt.setVisibilityValue(remoteViews, R$id.notificationDownloadTitle, state == notificationState || state == NotificationState.COMPLETED);
        NotificationManagerKt.setVisibilityValue(remoteViews, R$id.notificationErrorIcon, state == NotificationState.FAILED);
        NotificationManagerKt.setVisibilityValue(remoteViews, R$id.completedIcon, state == NotificationState.COMPLETED);
        return remoteViews;
    }

    static /* synthetic */ Notification getNotification$default(NotificationManager notificationManager, RemoteViews remoteViews, RemoteViews remoteViews2, Integer num, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        return notificationManager.getNotification(remoteViews, remoteViews2, num, z);
    }

    private final Notification getNotification(RemoteViews remoteViewsSmall, RemoteViews remoteViewsLarge, Integer progress, boolean isTerminal) {
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.context, "455214").setContentTitle("Bulk Photo Download").setContentIntent(getPendingIntent()).setCustomContentView(remoteViewsSmall).setCustomBigContentView(remoteViewsLarge).setTicker("Bulk Photo Download").setOngoing(!isTerminal).setAutoCancel(isTerminal).setOnlyAlertOnce(true).setSmallIcon(R$drawable.dcl_notification_icon);
        Intrinsics.checkNotNullExpressionValue(smallIcon, "setSmallIcon(...)");
        if (progress != null) {
            smallIcon.setProgress(100, progress.intValue(), false);
        }
        Notification notificationBuild = smallIcon.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PendingIntent getDownloadActivityIntent() {
        Intent downloadScreenIntent = this.navigationProvider.getDownloadScreenIntent(this.context, false);
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(this.context);
        taskStackBuilderCreate.addNextIntent(this.navigationProvider.getHomeIntent(this.context));
        taskStackBuilderCreate.addNextIntent(downloadScreenIntent);
        Intrinsics.checkNotNullExpressionValue(taskStackBuilderCreate, "apply(...)");
        PendingIntent pendingIntent = taskStackBuilderCreate.getPendingIntent(0, 201326592);
        if (pendingIntent != null) {
            return pendingIntent;
        }
        PendingIntent activity = PendingIntent.getActivity(this.context, 0, downloadScreenIntent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    private final RemoteViews getContentViewNotification() {
        return new RemoteViews(this.context.getPackageName(), R$layout.notification_download_small);
    }

    private final RemoteViews getContentViewNotificationLarge() {
        return new RemoteViews(this.context.getPackageName(), R$layout.notification_download_large);
    }

    private final void createChannel() {
        NotificationChannel notificationChannel = new NotificationChannel("455214", "Bulk Photo Download Channel", 3);
        notificationChannel.setDescription("Channel for bulk photo download notifications");
        this.notificationManager.createNotificationChannel(notificationChannel);
    }
}
