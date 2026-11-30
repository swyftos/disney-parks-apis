package zc;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.o;
import ed.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lzc/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lbd/c;", "pushTemplate", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroidx/core/app/o$e;", "a", "(Landroid/content/Context;Lbd/c;Ljava/lang/Class;)Landroidx/core/app/o$e;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e {
    public static final e a = new e();

    private e() {
    }

    public final o.e a(Context context, bd.c pushTemplate, Class<? extends Activity> trackerActivityClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        t.e("PushTemplates", "LegacyNotificationBuilder", "Building a legacy style push notification.", new Object[0]);
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        o.e eVarV = new o.e(context, ad.c.a((NotificationManager) systemService, context, pushTemplate)).G(pushTemplate.getTicker()).m(pushTemplate.r()).l(pushTemplate.e()).v(pushTemplate.getBadgeCount());
        Intrinsics.checkNotNullExpressionValue(eVarV, "Builder(context, channel…(pushTemplate.badgeCount)");
        o.e eVarI = ad.b.f(ad.b.c(eVarV, pushTemplate.getImageUrl(), pushTemplate.r(), pushTemplate.getExpandedBodyText()), context, pushTemplate.getSmallIcon(), pushTemplate.getSmallIconColor()).I(pushTemplate.getVisibility().getValue());
        Intrinsics.checkNotNullExpressionValue(eVarI, "Builder(context, channel…emplate.visibility.value)");
        return ad.b.e(ad.b.d(ad.b.h(ad.b.a(eVarI, context, trackerActivityClass, pushTemplate.A(), pushTemplate.getData().getExtras()), context, pushTemplate.getSound()), context, trackerActivityClass, pushTemplate.getActionUri(), pushTemplate.getActionType(), pushTemplate.getData().getExtras()), context, trackerActivityClass);
    }
}
