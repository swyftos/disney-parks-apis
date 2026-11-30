package yj;

import android.content.Context;
import android.provider.Settings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ok {
    public final aj.c a = new aj.c("CanDrawOverlaysWorkAround");
    public final a b = new a();

    public static final class a {
        public static boolean a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Settings.canDrawOverlays(context);
        }
    }

    public final boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b.getClass();
        return a.a(context);
    }
}
