package yj;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m3 {
    public static final Lazy a = LazyKt.lazy(a.a);

    public static final class a extends Lambda implements Function0<aj.c> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        public final Object invoke() {
            return new aj.c("AutoStartHelper");
        }
    }

    public static boolean a(Context context) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L)) : context.getPackageManager().getApplicationInfo(context.getPackageName(), BmTrackAnimation.TRACK_MOVE_FORWARD);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "if (Build.VERSION.SDK_IN…_META_DATA)\n            }");
            Bundle bundle = applicationInfo.metaData;
            boolean zContainsKey = bundle != null ? bundle.containsKey("com.contentsquare.android.autostart") : false;
            Lazy lazy = a;
            ((aj.c) lazy.getValue()).j("Is Contentsquare meta-data present in the manifest: " + zContainsKey);
            if (zContainsKey) {
                Bundle bundle2 = applicationInfo.metaData;
                boolValueOf = bundle2 != null ? Boolean.valueOf(bundle2.getBoolean("com.contentsquare.android.autostart")) : null;
                ((aj.c) lazy.getValue()).j("Contentsquare meta-data value in the manifest is: " + boolValueOf);
            } else {
                boolValueOf = Boolean.TRUE;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            return true;
        } catch (Exception e) {
            ((aj.c) a.getValue()).j("Failed to get meta-data in the manifest: " + e);
            return true;
        }
    }
}
