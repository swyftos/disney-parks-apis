package hd;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.MobileCore;
import ed.e;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\u00020\t*\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aK\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001aG\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0015\u0018\u00010\u00142\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/core/app/NotificationCompat$Builder;", "Landroid/content/Context;", "context", "", "smallIcon", "iconColor", "f", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder;", "iconColorHex", "", "g", "(Landroidx/core/app/NotificationCompat$Builder;Ljava/lang/String;)V", "customSound", "h", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder;", "imageUrl", NotificationUtils.TITLE_DEFAULT, "bodyText", "c", "(Landroidx/core/app/NotificationCompat$Builder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder;", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "actionUri", "Led/e;", "actionType", "Landroid/os/Bundle;", "intentExtras", "d", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Led/e;Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Builder;", "e", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;Ljava/lang/Class;)Landroidx/core/app/NotificationCompat$Builder;", "", "Lid/c$a;", "actionButtons", "a", "(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;Ljava/lang/Class;Ljava/util/List;Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Builder;", "", "icon", "", "b", "(I)Z", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class b {
    @NotNull
    public static final NotificationCompat.Builder a(@NotNull NotificationCompat.Builder builder, @NotNull Context context, @Nullable Class<? extends Activity> cls, @Nullable List<id.c.a> list, @Nullable Bundle bundle) {
        Context context2;
        Class<? extends Activity> cls2;
        Bundle bundle2;
        PendingIntent pendingIntentB;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        List<id.c.a> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            for (id.c.a aVar : list) {
                if (aVar.getType() == e.DEEPLINK || aVar.getType() == e.WEBURL) {
                    context2 = context;
                    cls2 = cls;
                    bundle2 = bundle;
                    pendingIntentB = fd.a.a.b(context2, cls2, aVar.getLink(), aVar.getLabel(), aVar.getType(), bundle2);
                } else {
                    Context context3 = context;
                    Class<? extends Activity> cls3 = cls;
                    Bundle bundle3 = bundle;
                    pendingIntentB = fd.a.a.b(context3, cls3, null, aVar.getLabel(), aVar.getType(), bundle3);
                    context2 = context3;
                    cls2 = cls3;
                    bundle2 = bundle3;
                }
                builder.addAction(0, aVar.getLabel(), pendingIntentB);
                context = context2;
                cls = cls2;
                bundle = bundle2;
            }
        }
        return builder;
    }

    private static final boolean b(int i) {
        return i > 0;
    }

    @NotNull
    public static final NotificationCompat.Builder c(@NotNull NotificationCompat.Builder builder, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (str != null && str.length() != 0) {
            fd.c cVar = fd.c.a;
            if (cVar.h(CollectionsKt.listOf(str)) == 0) {
                return builder;
            }
            Bitmap bitmapL = cVar.l(str);
            builder.setLargeIcon(bitmapL);
            NotificationCompat.BigPictureStyle bigPictureStyle = new NotificationCompat.BigPictureStyle();
            bigPictureStyle.bigPicture(bitmapL);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            bigPictureStyle.setBigContentTitle(str2);
            bigPictureStyle.setSummaryText(str3);
            builder.setStyle(bigPictureStyle);
        }
        return builder;
    }

    @NotNull
    public static final NotificationCompat.Builder d(@NotNull NotificationCompat.Builder builder, @NotNull Context context, @Nullable Class<? extends Activity> cls, @Nullable String str, @Nullable e eVar, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        builder.setContentIntent(fd.a.a.b(context, cls, str, null, eVar, bundle));
        return builder;
    }

    @NotNull
    public static final NotificationCompat.Builder e(@NotNull NotificationCompat.Builder builder, @NotNull Context context, @Nullable Class<? extends Activity> cls) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("Notification Dismissed");
        if (cls != null) {
            intent.setClass(context.getApplicationContext(), cls);
        }
        intent.setFlags(536870912);
        builder.setDeleteIntent(PendingIntent.getActivity(context, new Random().nextInt(), intent, 201326592));
        return builder;
    }

    @NotNull
    public static final NotificationCompat.Builder f(@NotNull NotificationCompat.Builder builder, @NotNull Context context, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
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
                    return builder;
                }
            }
        }
        builder.setSmallIcon(iB);
        g(builder, str2);
        return builder;
    }

    private static final void g(NotificationCompat.Builder builder, String str) {
        if (str == null || str.length() == 0) {
            t.e("PushTemplates", "RemoteViewExtensions", "Empty icon color hex string found, custom color will not be applied to the notification icon.", new Object[0]);
            return;
        }
        try {
            builder.setColorized(true).setColor(Color.parseColor('#' + str));
        } catch (IllegalArgumentException unused) {
            t.f("PushTemplates", "RemoteViewExtensions", "Unrecognized hex string passed to Color.parseColor(), custom color will not be applied to the notification icon.", new Object[0]);
        }
    }

    @NotNull
    public static final NotificationCompat.Builder h(@NotNull NotificationCompat.Builder builder, @NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            t.e("PushTemplates", "RemoteViewExtensions", "No custom sound found in the push template, using the default notification sound.", new Object[0]);
            builder.setSound(RingtoneManager.getDefaultUri(2));
            return builder;
        }
        t.e("PushTemplates", "RemoteViewExtensions", "Setting sound from bundle named " + str + '.', new Object[0]);
        builder.setSound(a.c(context, str));
        return builder;
    }
}
