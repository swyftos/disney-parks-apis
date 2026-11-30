package apptentive.com.android.feedback.platform;

import android.content.Context;
import android.content.pm.PackageManager;
import apptentive.com.android.core.p;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.utils.ApplicationInfo;
import apptentive.com.android.feedback.utils.RuntimeUtils;
import fb.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/platform/DefaultAppReleaseFactory;", "Lfb/a;", "Lapptentive/com/android/feedback/model/AppRelease;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "create", "()Lapptentive/com/android/feedback/model/AppRelease;", "Landroid/content/Context;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultAppReleaseFactory implements a<AppRelease> {

    @NotNull
    private final Context context;

    public DefaultAppReleaseFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // fb.a
    @NotNull
    public AppRelease create() throws p, PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo = RuntimeUtils.INSTANCE.getApplicationInfo(this.context);
        cb.a sharedPrefDataStore = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore();
        String strB = sharedPrefDataStore.b("com.apptentive.sdk.customstoreurl", "custom_store_url_key", null);
        boolean zJ = sharedPrefDataStore.j("com.apptentive.sdk.hostapptheme", "host_app_theme_key", true);
        return new AppRelease("android", applicationInfo.getPackageName(), applicationInfo.getVersionCode(), applicationInfo.getVersionName(), String.valueOf(applicationInfo.getTargetSdkVersion()), String.valueOf(applicationInfo.getMinSdkVersion()), applicationInfo.getDebuggable(), zJ, !zJ, strB == null ? "Google" : null, strB);
    }
}
