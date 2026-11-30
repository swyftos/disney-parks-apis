package gd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lgd/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lid/a;", "pushTemplate", "", "channelIdToUse", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/widget/RemoteViews;", "smallLayout", "expandedLayout", "", "containerLayoutViewId", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/a;Ljava/lang/String;Ljava/lang/Class;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;I)Landroidx/core/app/NotificationCompat$Builder;", "action", "template", "Landroid/content/Intent;", "b", "(Ljava/lang/String;Lid/a;)Landroid/content/Intent;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    private a() {
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.a pushTemplate, @NotNull String channelIdToUse, @Nullable Class<? extends Activity> trackerActivityClass, @NotNull RemoteViews smallLayout, @NotNull RemoteViews expandedLayout, int containerLayoutViewId) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(channelIdToUse, "channelIdToUse");
        Intrinsics.checkNotNullParameter(smallLayout, "smallLayout");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        String strR = pushTemplate.r();
        String strE = pushTemplate.e();
        String expandedBodyText = pushTemplate.getExpandedBodyText();
        smallLayout.setTextViewText(ed.g.notification_title, strR);
        smallLayout.setTextViewText(ed.g.notification_body, strE);
        expandedLayout.setTextViewText(ed.g.notification_title, strR);
        expandedLayout.setTextViewText(ed.g.notification_body_expanded, expandedBodyText);
        hd.d.c(smallLayout, pushTemplate.getBackgroundColor(), ed.g.basic_small_layout);
        hd.d.c(expandedLayout, pushTemplate.getBackgroundColor(), containerLayoutViewId);
        hd.d.e(smallLayout, pushTemplate.getTitleTextColor(), ed.g.notification_title);
        hd.d.e(expandedLayout, pushTemplate.getTitleTextColor(), ed.g.notification_title);
        hd.d.d(smallLayout, pushTemplate.getBodyTextColor(), ed.g.notification_body);
        hd.d.d(expandedLayout, pushTemplate.getBodyTextColor(), ed.g.notification_body_expanded);
        hd.d.h(smallLayout, pushTemplate.getLargeIcon(), ed.g.large_icon);
        hd.d.h(expandedLayout, pushTemplate.getLargeIcon(), ed.g.large_icon);
        NotificationCompat.Builder customBigContentView = new NotificationCompat.Builder(context, channelIdToUse).setTicker(pushTemplate.getTicker()).setNumber(pushTemplate.getBadgeCount()).setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setCustomContentView(smallLayout).setCustomBigContentView(expandedLayout);
        Intrinsics.checkNotNullExpressionValue(customBigContentView, "Builder(context, channel…ntentView(expandedLayout)");
        NotificationCompat.Builder visibility = hd.b.f(customBigContentView, context, pushTemplate.getSmallIcon(), pushTemplate.getSmallIconColor()).setVisibility(pushTemplate.getVisibility().getValue());
        Intrinsics.checkNotNullExpressionValue(visibility, "Builder(context, channel…emplate.visibility.value)");
        NotificationCompat.Builder builderE = hd.b.e(hd.b.d(visibility, context, trackerActivityClass, pushTemplate.getActionUri(), pushTemplate.getActionType(), pushTemplate.getData().getExtras()), context, trackerActivityClass);
        if (!pushTemplate.getIsFromIntent()) {
            hd.b.h(builderE, context, pushTemplate.getSound());
        }
        return builderE;
    }

    @NotNull
    public final Intent b(@NotNull String action, @NotNull id.a template) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(template, "template");
        Intent intent = new Intent(action);
        intent.setFlags(536870912);
        intent.putExtras(template.getData().getExtras());
        return intent;
    }
}
