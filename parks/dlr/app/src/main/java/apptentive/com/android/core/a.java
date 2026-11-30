package apptentive.com.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR \u0010\u0011\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/core/a;", "Lapptentive/com/android/core/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/content/pm/PackageInfo;", "kotlin.jvm.PlatformType", "a", "Landroid/content/pm/PackageInfo;", "packageInfo", "", "b", "J", "()J", "getVersionCode$annotations", "()V", "versionCode", "", "c", "Ljava/lang/String;", "getVersionName", "()Ljava/lang/String;", "versionName", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final PackageInfo packageInfo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long versionCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String versionName;

    public a(@NotNull Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        this.packageInfo = packageInfo;
        this.versionCode = packageInfo.getLongVersionCode();
        this.versionName = String.valueOf(packageInfo.versionName);
    }

    @Override // apptentive.com.android.core.f
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getVersionCode() {
        return this.versionCode;
    }

    @Override // apptentive.com.android.core.f
    @NotNull
    public String getVersionName() {
        return this.versionName;
    }
}
