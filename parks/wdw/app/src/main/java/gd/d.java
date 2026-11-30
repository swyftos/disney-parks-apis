package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.RemoteInput;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgd/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroidx/core/app/NotificationCompat$Builder;", "builder", "", "channelId", "Lid/e;", "pushTemplate", "", "a", "(Landroid/content/Context;Ljava/lang/Class;Landroidx/core/app/NotificationCompat$Builder;Ljava/lang/String;Lid/e;)V", "Landroid/app/PendingIntent;", "c", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Lid/e;)Landroid/app/PendingIntent;", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "b", "(Landroid/content/Context;Lid/e;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d {

    @NotNull
    public static final d a = new d();

    private d() {
    }

    private final void a(Context context, Class<? extends Activity> trackerActivityClass, NotificationCompat.Builder builder, String channelId, id.e pushTemplate) {
        String inputTextHint = pushTemplate.getInputTextHint();
        String inputTextHint2 = (inputTextHint == null || inputTextHint.length() == 0) ? "Reply" : pushTemplate.getInputTextHint();
        RemoteInput remoteInputBuild = new RemoteInput.Builder(pushTemplate.getInputBoxReceiverName()).setLabel(inputTextHint2).build();
        Intrinsics.checkNotNullExpressionValue(remoteInputBuild, "Builder(pushTemplate.inp…int)\n            .build()");
        NotificationCompat.Action actionBuild = new NotificationCompat.Action.Builder((IconCompat) null, inputTextHint2, c(context, trackerActivityClass, channelId, pushTemplate)).addRemoteInput(remoteInputBuild).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "Builder(null, inputHint,…\n                .build()");
        builder.addAction(actionBuild);
    }

    private final PendingIntent c(Context context, Class<? extends Activity> trackerActivityClass, String channelId, id.e pushTemplate) {
        Bundle extras = pushTemplate.getData().getExtras();
        extras.putString("adb_channel_id", channelId);
        Intent intent = new Intent("Input Received");
        if (trackerActivityClass != null) {
            intent.setClass(context.getApplicationContext(), trackerActivityClass);
        }
        intent.setFlags(603979776);
        intent.putExtras(extras);
        PendingIntent activity = PendingIntent.getActivity(context, new Random().nextInt(), intent, 167772160);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(\n           …nt.FLAG_MUTABLE\n        )");
        return activity;
    }

    @NotNull
    public final NotificationCompat.Builder b(@NotNull Context context, @NotNull id.e pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass, @Nullable Class<? extends BroadcastReceiver> broadcastReceiverClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "InputBoxNotificationBuilder", "Building an input box template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_collapsed);
        RemoteViews remoteViews2 = new RemoteViews(packageName, ed.h.push_template_expanded);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = hd.c.a((NotificationManager) systemService, context, pushTemplate);
        NotificationCompat.Builder builderA = a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews2, ed.g.basic_expanded_layout);
        hd.d.h(remoteViews2, pushTemplate.getIsFromIntent() ? pushTemplate.getFeedbackImage() : pushTemplate.getImageUrl(), ed.g.expanded_template_image);
        String feedbackText = pushTemplate.getIsFromIntent() ? pushTemplate.getFeedbackText() : pushTemplate.getExpandedBodyText();
        String feedbackText2 = pushTemplate.getIsFromIntent() ? pushTemplate.getFeedbackText() : pushTemplate.e();
        remoteViews.setTextViewText(ed.g.notification_title, pushTemplate.r());
        remoteViews.setTextViewText(ed.g.notification_body, feedbackText2);
        remoteViews2.setTextViewText(ed.g.notification_title, pushTemplate.r());
        remoteViews2.setTextViewText(ed.g.notification_body_expanded, feedbackText);
        if (pushTemplate.getIsFromIntent()) {
            return builderA;
        }
        t.e("PushTemplates", "InputBoxNotificationBuilder", "Adding an input box to capture text input. The input box receiver name is " + pushTemplate.getInputBoxReceiverName() + '.', new Object[0]);
        a(context, trackerActivityClass, builderA, strA, pushTemplate);
        return builderA;
    }
}
