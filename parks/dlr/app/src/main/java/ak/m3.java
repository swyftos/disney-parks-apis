package ak;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class m3 {

    @NotNull
    public static final Lazy a = LazyKt.lazy(a.l);

    public static final class a extends Lambda implements Function0<cj.c> {
        public static final a l = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            return new cj.c("AutoStartHelper");
        }
    }

    public static boolean a(@NotNull Context context) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L)) : context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "if (Build.VERSION.SDK_IN…_META_DATA)\n            }");
            Bundle bundle = applicationInfo.metaData;
            boolean zContainsKey = bundle != null ? bundle.containsKey("com.contentsquare.android.autostart") : false;
            Lazy lazy = a;
            ((cj.c) lazy.getValue()).j("Is Contentsquare meta-data present in the manifest: " + zContainsKey);
            if (zContainsKey) {
                Bundle bundle2 = applicationInfo.metaData;
                boolValueOf = bundle2 != null ? Boolean.valueOf(bundle2.getBoolean("com.contentsquare.android.autostart")) : null;
                ((cj.c) lazy.getValue()).j("Contentsquare meta-data value in the manifest is: " + boolValueOf);
            } else {
                boolValueOf = Boolean.TRUE;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return true;
        } catch (Exception e) {
            ((cj.c) a.getValue()).j("Failed to get meta-data in the manifest: " + e);
            return true;
        }
    }
}
