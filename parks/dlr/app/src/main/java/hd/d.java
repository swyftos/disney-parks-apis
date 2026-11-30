package hd;

import ae.p;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.RemoteViews;
import ed.e;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ld.k0;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\f\u001a\u00020\u0007*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u000f\u001a\u00020\u0007*\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\r\u001a%\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\r\u001a%\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a]\u0010$\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u00032\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b$\u0010%\u001a%\u0010'\u001a\u00020\u0015*\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b'\u0010\u0017\u001a%\u0010(\u001a\u00020\u0015*\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b(\u0010\u0017¨\u0006)"}, d2 = {"Landroid/widget/RemoteViews;", "", "elementId", "", "colorHex", "methodName", "viewFriendlyName", "", "b", "(Landroid/widget/RemoteViews;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "backgroundColor", "containerViewId", "c", "(Landroid/widget/RemoteViews;Ljava/lang/String;I)V", "timerTextColor", "i", "titleTextColor", "e", "expandedBodyTextColor", "d", "image", "", "h", "(Landroid/widget/RemoteViews;Ljava/lang/String;I)Z", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "targetViewResourceId", "actionUri", "actionId", "Led/e;", "actionType", "Landroid/os/Bundle;", "intentExtra", "g", "(Landroid/widget/RemoteViews;Landroid/content/Context;Ljava/lang/Class;ILjava/lang/String;Ljava/lang/String;Led/e;Landroid/os/Bundle;)V", "imageUrl", "f", "a", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class d {
    public static final boolean a(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        Context applicationContext = k0.f().a().getApplicationContext();
        Integer numValueOf = applicationContext != null ? Integer.valueOf(a.b(applicationContext, str)) : null;
        if (numValueOf != null && numValueOf.intValue() != 0) {
            remoteViews.setImageViewResource(i, numValueOf.intValue());
            return true;
        }
        t.f("PushTemplates", "RemoteViewExtensions", "Unable to find a bundled image with name " + str + ", image will not be applied.", new Object[0]);
        remoteViews.setViewVisibility(i, 8);
        return false;
    }

    public static final void b(@NotNull RemoteViews remoteViews, int i, @Nullable String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        Intrinsics.checkNotNullParameter(str2, "methodName");
        Intrinsics.checkNotNullParameter(str3, "viewFriendlyName");
        if (str == null || str.length() == 0) {
            t.a("PushTemplates", "RemoteViewExtensions", "Empty color hex string found, custom color will not be applied to " + str3 + '.', new Object[0]);
            return;
        }
        try {
            remoteViews.setInt(i, str2, Color.parseColor(str));
        } catch (IllegalArgumentException unused) {
            t.f("PushTemplates", "RemoteViewExtensions", "Unrecognized hex string passed to Color.parseColor(), custom color will not be applied to " + str3 + '.', new Object[0]);
        }
    }

    public static final void c(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        b(remoteViews, i, '#' + str, "setBackgroundColor", "notification background");
    }

    public static final void d(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        b(remoteViews, i, '#' + str, "setTextColor", "notification body text");
    }

    public static final void e(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        b(remoteViews, i, '#' + str, "setTextColor", "notification title");
    }

    public static final boolean f(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        if (!p.a(str)) {
            return false;
        }
        fd.c cVar = fd.c.a;
        if (cVar.h(CollectionsKt.listOf(str)) != 0) {
            remoteViews.setImageViewBitmap(i, cVar.l(str));
            return true;
        }
        t.f("PushTemplates", "RemoteViewExtensions", "Unable to download an image from URL " + str + ", image will not be applied.", new Object[0]);
        remoteViews.setViewVisibility(i, 8);
        return false;
    }

    public static final void g(@NotNull RemoteViews remoteViews, @NotNull Context context, @Nullable Class<? extends Activity> cls, int i, @Nullable String str, @Nullable String str2, @Nullable e eVar, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        t.e("PushTemplates", "RemoteViewExtensions", "Setting remote view click action uri: " + str + '.', new Object[0]);
        if (eVar != null) {
            t.e("PushTemplates", "RemoteViewExtensions", "Setting remote view click action type: " + eVar.name() + '.', new Object[0]);
        }
        remoteViews.setOnClickPendingIntent(i, fd.a.a.b(context, cls, str, str2, eVar, bundle));
    }

    public static final boolean h(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        if (str != null && str.length() != 0) {
            return f(remoteViews, str, i) || a(remoteViews, str, i);
        }
        t.f("PushTemplates", "RemoteViewExtensions", "Null or empty image string found, image will not be applied.", new Object[0]);
        remoteViews.setViewVisibility(i, 8);
        return false;
    }

    public static final void i(@NotNull RemoteViews remoteViews, @Nullable String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        b(remoteViews, i, '#' + str, "setTextColor", "Timer Text");
    }
}
