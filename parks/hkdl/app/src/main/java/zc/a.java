package zc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.core.app.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lzc/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lbd/a;", "pushTemplate", "", "channelIdToUse", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/widget/RemoteViews;", "smallLayout", "expandedLayout", "", "containerLayoutViewId", "Landroidx/core/app/o$e;", "a", "(Landroid/content/Context;Lbd/a;Ljava/lang/String;Ljava/lang/Class;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;I)Landroidx/core/app/o$e;", "action", "template", "Landroid/content/Intent;", "b", "(Ljava/lang/String;Lbd/a;)Landroid/content/Intent;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {
    public static final a a = new a();

    private a() {
    }

    public final o.e a(Context context, bd.a pushTemplate, String channelIdToUse, Class<? extends Activity> trackerActivityClass, RemoteViews smallLayout, RemoteViews expandedLayout, int containerLayoutViewId) throws xc.b {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushTemplate, "pushTemplate");
        Intrinsics.checkNotNullParameter(channelIdToUse, "channelIdToUse");
        Intrinsics.checkNotNullParameter(smallLayout, "smallLayout");
        Intrinsics.checkNotNullParameter(expandedLayout, "expandedLayout");
        String strR = pushTemplate.r();
        String strE = pushTemplate.e();
        String expandedBodyText = pushTemplate.getExpandedBodyText();
        smallLayout.setTextViewText(xc.g.x, strR);
        smallLayout.setTextViewText(xc.g.v, strE);
        expandedLayout.setTextViewText(xc.g.x, strR);
        expandedLayout.setTextViewText(xc.g.w, expandedBodyText);
        ad.d.c(smallLayout, pushTemplate.getBackgroundColor(), xc.g.c);
        ad.d.c(expandedLayout, pushTemplate.getBackgroundColor(), containerLayoutViewId);
        ad.d.e(smallLayout, pushTemplate.getTitleTextColor(), xc.g.x);
        ad.d.e(expandedLayout, pushTemplate.getTitleTextColor(), xc.g.x);
        ad.d.d(smallLayout, pushTemplate.getBodyTextColor(), xc.g.v);
        ad.d.d(expandedLayout, pushTemplate.getBodyTextColor(), xc.g.w);
        ad.d.h(smallLayout, pushTemplate.getLargeIcon(), xc.g.o);
        ad.d.h(expandedLayout, pushTemplate.getLargeIcon(), xc.g.o);
        o.e eVarN = new o.e(context, channelIdToUse).G(pushTemplate.getTicker()).v(pushTemplate.getBadgeCount()).E(new o.g()).o(smallLayout).n(expandedLayout);
        Intrinsics.checkNotNullExpressionValue(eVarN, "Builder(context, channel…ntentView(expandedLayout)");
        o.e eVarI = ad.b.f(eVarN, context, pushTemplate.getSmallIcon(), pushTemplate.getSmallIconColor()).I(pushTemplate.getVisibility().getValue());
        Intrinsics.checkNotNullExpressionValue(eVarI, "Builder(context, channel…emplate.visibility.value)");
        o.e eVarE = ad.b.e(ad.b.d(eVarI, context, trackerActivityClass, pushTemplate.getActionUri(), pushTemplate.getActionType(), pushTemplate.getData().getExtras()), context, trackerActivityClass);
        if (!pushTemplate.getIsFromIntent()) {
            ad.b.h(eVarE, context, pushTemplate.getSound());
        }
        return eVarE;
    }

    public final Intent b(String action, bd.a template) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(template, "template");
        Intent intent = new Intent(action);
        intent.setFlags(536870912);
        intent.putExtras(template.getData().getExtras());
        return intent;
    }
}
