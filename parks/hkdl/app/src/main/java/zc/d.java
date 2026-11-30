package zc;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.o;
import androidx.core.app.y;
import androidx.core.graphics.drawable.IconCompat;
import ed.t;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lzc/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroidx/core/app/o$e;", "builder", "", "channelId", "Lbd/e;", "pushTemplate", "", "a", "(Landroid/content/Context;Ljava/lang/Class;Landroidx/core/app/o$e;Ljava/lang/String;Lbd/e;)V", "Landroid/app/PendingIntent;", "c", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Lbd/e;)Landroid/app/PendingIntent;", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "b", "(Landroid/content/Context;Lbd/e;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/o$e;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d {
    public static final d a = new d();

    private d() {
    }

    private final void a(Context context, Class<? extends Activity> trackerActivityClass, o.e builder, String channelId, bd.e pushTemplate) {
        String inputTextHint = pushTemplate.getInputTextHint();
        String inputTextHint2 = (inputTextHint == null || inputTextHint.length() == 0) ? "Reply" : pushTemplate.getInputTextHint();
        y yVarA = new y.d(pushTemplate.getInputBoxReceiverName()).b(inputTextHint2).a();
        Intrinsics.checkNotNullExpressionValue(yVarA, "Builder(pushTemplate.inp…int)\n            .build()");
        o.a aVarC = new o.a.a((IconCompat) null, inputTextHint2, c(context, trackerActivityClass, channelId, pushTemplate)).b(yVarA).c();
        Intrinsics.checkNotNullExpressionValue(aVarC, "Builder(null, inputHint,…\n                .build()");
        builder.b(aVarC);
    }

    private final PendingIntent c(Context context, Class<? extends Activity> trackerActivityClass, String channelId, bd.e pushTemplate) {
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

    public final o.e b(Context context, bd.e pushTemplate, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws xc.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "InputBoxNotificationBuilder", "Building an input box template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, xc.h.e);
        RemoteViews remoteViews2 = new RemoteViews(packageName, xc.h.f);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = ad.c.a((NotificationManager) systemService, context, pushTemplate);
        o.e eVarA = a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews2, xc.g.b);
        ad.d.h(remoteViews2, pushTemplate.getIsFromIntent() ? pushTemplate.getFeedbackImage() : pushTemplate.getImageUrl(), xc.g.j);
        String feedbackText = pushTemplate.getIsFromIntent() ? pushTemplate.getFeedbackText() : pushTemplate.getExpandedBodyText();
        String feedbackText2 = pushTemplate.getIsFromIntent() ? pushTemplate.getFeedbackText() : pushTemplate.e();
        remoteViews.setTextViewText(xc.g.x, pushTemplate.r());
        remoteViews.setTextViewText(xc.g.v, feedbackText2);
        remoteViews2.setTextViewText(xc.g.x, pushTemplate.r());
        remoteViews2.setTextViewText(xc.g.w, feedbackText);
        if (pushTemplate.getIsFromIntent()) {
            return eVarA;
        }
        t.e("PushTemplates", "InputBoxNotificationBuilder", "Adding an input box to capture text input. The input box receiver name is " + pushTemplate.getInputBoxReceiverName() + '.', new Object[0]);
        a(context, trackerActivityClass, eVarA, strA, pushTemplate);
        return eVarA;
    }
}
