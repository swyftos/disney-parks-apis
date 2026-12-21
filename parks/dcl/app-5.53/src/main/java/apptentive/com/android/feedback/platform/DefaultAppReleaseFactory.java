package apptentive.com.android.feedback.platform;

import android.content.Context;
import android.content.pm.PackageManager;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.utils.ApplicationInfo;
import apptentive.com.android.feedback.utils.RuntimeUtils;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.util.Factory;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultAppReleaseFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/platform/DefaultAppReleaseFactory;", "Lapptentive/com/android/util/Factory;", "Lapptentive/com/android/feedback/model/AppRelease;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultAppReleaseFactory implements Factory<AppRelease> {
    private final Context context;

    public DefaultAppReleaseFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.util.Factory
    public AppRelease create() throws PackageManager.NameNotFoundException, MissingProviderException {
        ApplicationInfo applicationInfo = RuntimeUtils.INSTANCE.getApplicationInfo(this.context);
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj != null) {
            AndroidSharedPrefDataStore androidSharedPrefDataStore = (AndroidSharedPrefDataStore) obj;
            String nullableString = androidSharedPrefDataStore.getNullableString("com.apptentive.sdk.customstoreurl", "custom_store_url_key", null);
            boolean z = androidSharedPrefDataStore.getBoolean("com.apptentive.sdk.hostapptheme", "host_app_theme_key", true);
            return new AppRelease("android", applicationInfo.getPackageName(), applicationInfo.getVersionCode(), applicationInfo.getVersionName(), String.valueOf(applicationInfo.getTargetSdkVersion()), String.valueOf(applicationInfo.getMinSdkVersion()), applicationInfo.getDebuggable(), z, !z, nullableString == null ? "Google" : null, nullableString);
        }
        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
    }
}
