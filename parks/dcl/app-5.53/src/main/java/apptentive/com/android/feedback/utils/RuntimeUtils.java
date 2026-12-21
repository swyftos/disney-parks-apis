package apptentive.com.android.feedback.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RuntimeUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/utils/RuntimeUtils;", "", "()V", "getApplicationInfo", "Lapptentive/com/android/feedback/utils/ApplicationInfo;", "context", "Landroid/content/Context;", "getMinSdkVersion", "", "ai", "Landroid/content/pm/ApplicationInfo;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RuntimeUtils {
    public static final RuntimeUtils INSTANCE = new RuntimeUtils();

    private RuntimeUtils() {
    }

    public final ApplicationInfo getApplicationInfo(Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        android.content.pm.ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        boolean z = (applicationInfo == null || (applicationInfo.flags & 2) == 0) ? false : true;
        int i = applicationInfo != null ? applicationInfo.targetSdkVersion : 0;
        int minSdkVersion = getMinSdkVersion(applicationInfo);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        String str = packageInfo.versionName;
        Intrinsics.checkNotNullExpressionValue(str, "packageInfo.versionName");
        return new ApplicationInfo(packageName, str, packageInfo.getLongVersionCode(), i, minSdkVersion, z);
    }

    public final int getMinSdkVersion(android.content.pm.ApplicationInfo ai) {
        if (ai != null) {
            return ai.minSdkVersion;
        }
        return 0;
    }
}
