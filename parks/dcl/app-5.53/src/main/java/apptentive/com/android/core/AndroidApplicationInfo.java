package apptentive.com.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/core/AndroidApplicationInfo;", "Lapptentive/com/android/core/ApplicationInfo;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "packageInfo", "Landroid/content/pm/PackageInfo;", "kotlin.jvm.PlatformType", "versionCode", "", "getVersionCode", "()J", "versionName", "", "getVersionName", "()Ljava/lang/String;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidApplicationInfo implements ApplicationInfo {
    private final PackageInfo packageInfo;
    private final long versionCode;
    private final String versionName;

    public AndroidApplicationInfo(Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        this.packageInfo = packageInfo;
        this.versionCode = packageInfo.getLongVersionCode();
        String str = packageInfo.versionName;
        Intrinsics.checkNotNullExpressionValue(str, "packageInfo.versionName");
        this.versionName = str;
    }

    @Override // apptentive.com.android.core.ApplicationInfo
    public long getVersionCode() {
        return this.versionCode;
    }

    @Override // apptentive.com.android.core.ApplicationInfo
    public String getVersionName() {
        return this.versionName;
    }
}
