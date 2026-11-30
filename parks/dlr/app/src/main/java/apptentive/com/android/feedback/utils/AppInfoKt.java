package apptentive.com.android.feedback.utils;

import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001b\u0010\u0000\u001a\u00020\u00018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\u0006\u001a\u00020\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"appVersionCode", "", "getAppVersionCode", "()J", "appVersionCode$delegate", "Lkotlin/Lazy;", "appVersionName", "", "getAppVersionName", "()Ljava/lang/String;", "appVersionName$delegate", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AppInfoKt {

    @NotNull
    private static final Lazy appVersionCode$delegate = LazyKt.lazy(new Function0<Long>() { // from class: apptentive.com.android.feedback.utils.AppInfoKt$appVersionCode$2
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m200invoke() {
            return Long.valueOf(ApptentiveKitSDKState.INSTANCE.getApplicationInfo().a());
        }
    });

    @NotNull
    private static final Lazy appVersionName$delegate = LazyKt.lazy(new Function0<String>() { // from class: apptentive.com.android.feedback.utils.AppInfoKt$appVersionName$2
        @NotNull
        public final String invoke() {
            return ApptentiveKitSDKState.INSTANCE.getApplicationInfo().getVersionName();
        }
    });

    public static final long getAppVersionCode() {
        return ((Number) appVersionCode$delegate.getValue()).longValue();
    }

    @NotNull
    public static final String getAppVersionName() {
        return (String) appVersionName$delegate.getValue();
    }
}
