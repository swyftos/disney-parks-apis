package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: appInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001b\u0010\u0000\u001a\u00020\u00018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\u0006\u001a\u00020\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"appVersionCode", "", "getAppVersionCode", "()J", "appVersionCode$delegate", "Lkotlin/Lazy;", "appVersionName", "", "getAppVersionName", "()Ljava/lang/String;", "appVersionName$delegate", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AppInfoKt {
    private static final Lazy appVersionCode$delegate = LazyKt.lazy(new Function0<Long>() { // from class: apptentive.com.android.feedback.utils.AppInfoKt$appVersionCode$2
        /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m214invoke() throws MissingProviderException {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(apptentive.com.android.core.ApplicationInfo.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + apptentive.com.android.core.ApplicationInfo.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj != null) {
                return Long.valueOf(((apptentive.com.android.core.ApplicationInfo) obj).getVersionCode());
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ApplicationInfo");
        }
    });
    private static final Lazy appVersionName$delegate = LazyKt.lazy(new Function0<String>() { // from class: apptentive.com.android.feedback.utils.AppInfoKt$appVersionName$2
        /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
        public final String invoke() throws MissingProviderException {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(apptentive.com.android.core.ApplicationInfo.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + apptentive.com.android.core.ApplicationInfo.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj != null) {
                return ((apptentive.com.android.core.ApplicationInfo) obj).getVersionName();
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.ApplicationInfo");
        }
    });

    public static final long getAppVersionCode() {
        return ((Number) appVersionCode$delegate.getValue()).longValue();
    }

    public static final String getAppVersionName() {
        return (String) appVersionName$delegate.getValue();
    }
}
