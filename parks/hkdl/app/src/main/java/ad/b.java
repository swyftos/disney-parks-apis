package ad;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.os.Bundle;
import androidx.core.app.o;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.MobileCore;
import ed.t;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import xc.e;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\u00020\t*\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aK\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001aG\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u00142\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/core/app/o$e;", "Landroid/content/Context;", "context", "", "smallIcon", "iconColor", "f", "(Landroidx/core/app/o$e;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/o$e;", "iconColorHex", "", "g", "(Landroidx/core/app/o$e;Ljava/lang/String;)V", "customSound", "h", "(Landroidx/core/app/o$e;Landroid/content/Context;Ljava/lang/String;)Landroidx/core/app/o$e;", "imageUrl", NotificationUtils.TITLE_DEFAULT, "bodyText", "c", "(Landroidx/core/app/o$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/o$e;", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "actionUri", "Lxc/e;", "actionType", "Landroid/os/Bundle;", "intentExtras", "d", "(Landroidx/core/app/o$e;Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Lxc/e;Landroid/os/Bundle;)Landroidx/core/app/o$e;", "e", "(Landroidx/core/app/o$e;Landroid/content/Context;Ljava/lang/Class;)Landroidx/core/app/o$e;", "", "Lbd/c$a;", "actionButtons", "a", "(Landroidx/core/app/o$e;Landroid/content/Context;Ljava/lang/Class;Ljava/util/List;Landroid/os/Bundle;)Landroidx/core/app/o$e;", "", "icon", "", "b", "(I)Z", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class b {
    public static final o.e a(o.e eVar, Context context, Class<? extends Activity> cls, List<bd.c.a> list, Bundle bundle) {
        Context context2;
        Class<? extends Activity> cls2;
        Bundle bundle2;
        PendingIntent pendingIntentB;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        List<bd.c.a> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            for (bd.c.a aVar : list) {
                if (aVar.getType() == e.DEEPLINK || aVar.getType() == e.WEBURL) {
                    context2 = context;
                    cls2 = cls;
                    bundle2 = bundle;
                    pendingIntentB = yc.a.a.b(context2, cls2, aVar.getLink(), aVar.getLabel(), aVar.getType(), bundle2);
                } else {
                    Context context3 = context;
                    Class<? extends Activity> cls3 = cls;
                    Bundle bundle3 = bundle;
                    pendingIntentB = yc.a.a.b(context3, cls3, null, aVar.getLabel(), aVar.getType(), bundle3);
                    context2 = context3;
                    cls2 = cls3;
                    bundle2 = bundle3;
                }
                eVar.a(0, aVar.getLabel(), pendingIntentB);
                context = context2;
                cls = cls2;
                bundle = bundle2;
            }
        }
        return eVar;
    }

    private static final boolean b(int i) {
        return i > 0;
    }

    public static final o.e c(o.e eVar, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (str != null && str.length() != 0) {
            yc.c cVar = yc.c.a;
            if (cVar.h(CollectionsKt.listOf(str)) == 0) {
                return eVar;
            }
            Bitmap bitmapL = cVar.l(str);
            eVar.s(bitmapL);
            o.b bVar = new o.b();
            bVar.b(bitmapL);
            bVar.a((Bitmap) null);
            bVar.c(str2);
            bVar.d(str3);
            eVar.E(bVar);
        }
        return eVar;
    }

    public static final o.e d(o.e eVar, Context context, Class<? extends Activity> cls, String str, e eVar2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        eVar.k(yc.a.a.b(context, cls, str, null, eVar2, bundle));
        return eVar;
    }

    public static final o.e e(o.e eVar, Context context, Class<? extends Activity> cls) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("Notification Dismissed");
        if (cls != null) {
            intent.setClass(context.getApplicationContext(), cls);
        }
        intent.setFlags(536870912);
        eVar.q(PendingIntent.getActivity(context, new Random().nextInt(), intent, 201326592));
        return eVar;
    }

    public static final o.e f(o.e eVar, Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int iB = a.b(context, str);
        int iH = MobileCore.h();
        if (!b(iB)) {
            if (b(iH)) {
                iB = iH;
            } else {
                iB = a.a(context);
                if (!b(iB)) {
                    t.f("PushTemplates", "RemoteViewExtensions", "No valid small icon found. Notification will not be displayed.", new Object[0]);
                    return eVar;
                }
            }
        }
        eVar.C(iB);
        g(eVar, str2);
        return eVar;
    }

    private static final void g(o.e eVar, String str) {
        if (str == null || str.length() == 0) {
            t.e("PushTemplates", "RemoteViewExtensions", "Empty icon color hex string found, custom color will not be applied to the notification icon.", new Object[0]);
            return;
        }
        try {
            eVar.j(true).i(Color.parseColor('#' + str));
        } catch (IllegalArgumentException unused) {
            t.f("PushTemplates", "RemoteViewExtensions", "Unrecognized hex string passed to Color.parseColor(), custom color will not be applied to the notification icon.", new Object[0]);
        }
    }

    public static final o.e h(o.e eVar, Context context, String str) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            t.e("PushTemplates", "RemoteViewExtensions", "No custom sound found in the push template, using the default notification sound.", new Object[0]);
            eVar.D(RingtoneManager.getDefaultUri(2));
            return eVar;
        }
        t.e("PushTemplates", "RemoteViewExtensions", "Setting sound from bundle named " + str + '.', new Object[0]);
        eVar.D(a.c(context, str));
        return eVar;
    }
}
