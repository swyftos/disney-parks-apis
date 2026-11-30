package apptentive.com.android.feedback.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/utils/RuntimeUtils;", "", "()V", "getApplicationInfo", "Lapptentive/com/android/feedback/utils/ApplicationInfo;", "context", "Landroid/content/Context;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RuntimeUtils {

    @NotNull
    public static final RuntimeUtils INSTANCE = new RuntimeUtils();

    private RuntimeUtils() {
    }

    @NotNull
    public final ApplicationInfo getApplicationInfo(@NotNull Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        android.content.pm.ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        boolean z = (applicationInfo == null || (applicationInfo.flags & 2) == 0) ? false : true;
        int i = applicationInfo != null ? applicationInfo.targetSdkVersion : 0;
        int i2 = applicationInfo != null ? applicationInfo.minSdkVersion : 0;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        return new ApplicationInfo(packageName, String.valueOf(packageInfo.versionName), packageInfo.getLongVersionCode(), i, i2, z);
    }
}
