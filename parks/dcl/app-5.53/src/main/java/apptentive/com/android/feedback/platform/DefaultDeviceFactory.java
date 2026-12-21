package apptentive.com.android.feedback.platform;

import android.content.Context;
import android.os.Build;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.util.Factory;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultDeviceFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/platform/DefaultDeviceFactory;", "Lapptentive/com/android/util/Factory;", "Lapptentive/com/android/feedback/model/Device;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultDeviceFactory implements Factory<Device> {
    private final Context context;

    public DefaultDeviceFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // apptentive.com.android.util.Factory
    public Device create() {
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(str, "RELEASE");
        String str2 = Build.VERSION.INCREMENTAL;
        Intrinsics.checkNotNullExpressionValue(str2, "INCREMENTAL");
        int i = Build.VERSION.SDK_INT;
        String str3 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str3, "MANUFACTURER");
        String str4 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str4, "MODEL");
        String str5 = Build.BOARD;
        Intrinsics.checkNotNullExpressionValue(str5, "BOARD");
        String str6 = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(str6, "PRODUCT");
        String str7 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str7, "BRAND");
        String[] strArr = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
        String str8 = (String) ArraysKt.firstOrNull(strArr);
        if (str8 == null) {
            str8 = "";
        }
        String str9 = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(str9, "DEVICE");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        String str10 = Build.TYPE;
        Intrinsics.checkNotNullExpressionValue(str10, "TYPE");
        String str11 = Build.ID;
        Intrinsics.checkNotNullExpressionValue(str11, AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID);
        AndroidUtils androidUtils = AndroidUtils.INSTANCE;
        return new Device("Android", str, str2, i, str3, str4, str5, str6, str7, str8, str9, string, str10, str11, androidUtils.getSimOperatorName(this.context), androidUtils.getNetworkOperatorName(this.context), androidUtils.getNetworkType(this.context), androidUtils.getBootloaderVersion(), androidUtils.getRadioVersion(), androidUtils.getLocaleCountryCode(), androidUtils.getLocaleLanguageCode(), androidUtils.getLocaleRaw(), androidUtils.getUtcOffset(), null, null, 25165824, null);
    }
}
