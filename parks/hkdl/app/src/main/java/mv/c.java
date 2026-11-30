package mv;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u0013\u0010\u000b\u001a\u00020\u0003*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Landroid/content/Context;", "", "permission", "", "c", "(Landroid/content/Context;Ljava/lang/String;)Z", "a", "(Landroid/content/Context;)Z", "e", "b", "d", "f", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExt.kt\ncom/disney/wdpro/fnb/commons/util/ContextExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class c {
    public static final boolean a(Context context) {
        return c(context, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static final boolean b(Context context) {
        return c(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static final boolean c(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "permission");
        return context != null && androidx.core.content.a.checkSelfPermission(context, str) == 0;
    }

    public static final boolean d(Context context) {
        return Build.VERSION.SDK_INT >= 31 && e(context) && a(context);
    }

    public static final boolean e(Context context) {
        return !c(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static final boolean f(Context context) {
        if (context != null) {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        }
        return false;
    }
}
