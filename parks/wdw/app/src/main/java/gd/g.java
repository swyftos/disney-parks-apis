package gd;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJQ\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lgd/g;", "", "<init>", "()V", "Landroid/widget/RemoteViews;", "notificationLayout", "Lid/g;", "pushTemplate", "", "c", "(Landroid/widget/RemoteViews;Lid/g;)V", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "", "Lid/g$a;", "items", "", "packageName", "b", "(Landroid/content/Context;Ljava/lang/Class;Landroid/widget/RemoteViews;Lid/g;Ljava/util/List;Ljava/lang/String;)V", "Landroidx/core/app/NotificationCompat$Builder;", "a", "(Landroid/content/Context;Lid/g;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class g {

    @NotNull
    public static final g a = new g();

    private g() {
    }

    private final void b(Context context, Class<? extends Activity> trackerActivityClass, RemoteViews notificationLayout, id.g pushTemplate, List<id.g.MultiIconTemplateItem> items, String packageName) throws ed.b {
        Context context2;
        Class<? extends Activity> cls;
        int i = 0;
        for (id.g.MultiIconTemplateItem multiIconTemplateItem : items) {
            RemoteViews remoteViews = new RemoteViews(packageName, ed.h.multi_icon_template_item);
            if (hd.d.h(remoteViews, multiIconTemplateItem.getIconUrl(), ed.g.icon_item_image_view)) {
                i++;
            }
            if (trackerActivityClass != null) {
                context2 = context;
                cls = trackerActivityClass;
                hd.d.g(remoteViews, context2, cls, ed.g.icon_item_image_view, multiIconTemplateItem.getActionUri(), null, multiIconTemplateItem.getActionType(), pushTemplate.getData().getExtras());
            } else {
                context2 = context;
                cls = trackerActivityClass;
            }
            notificationLayout.addView(ed.g.icons_layout_linear, remoteViews);
            context = context2;
            trackerActivityClass = cls;
        }
        if (i < 3) {
            throw new ed.b("Valid icons are less then 3, cannot build a notification.");
        }
    }

    private final void c(RemoteViews notificationLayout, id.g pushTemplate) {
        hd.d.h(notificationLayout, pushTemplate.getCancelIcon(), ed.g.five_icon_close_button);
    }

    @NotNull
    public final NotificationCompat.Builder a(@NotNull Context context, @NotNull id.g pushTemplate, @Nullable Class<? extends Activity> trackerActivityClass) throws ed.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "MultiIconNotificationBuilder", "Building an icon template push notification.", new Object[0]);
        String packageName = context.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, ed.h.push_template_multi_icon);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        String strA = hd.c.a((NotificationManager) systemService, context, pushTemplate);
        b(context, trackerActivityClass, remoteViews, pushTemplate, pushTemplate.C(), packageName);
        c(remoteViews, pushTemplate);
        hd.d.g(remoteViews, context, trackerActivityClass, ed.g.five_icon_close_button, null, null, ed.e.DISMISS, pushTemplate.getData().getExtras());
        return a.a.a(context, pushTemplate, strA, trackerActivityClass, remoteViews, remoteViews, ed.g.carousel_container_layout);
    }
}
