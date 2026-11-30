package apptentive.com.android.feedback.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.core.content.a;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import fb.d;
import fb.g;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0015\u001a\u00020\u0016R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/platform/AndroidUtils;", "", "()V", "networkTypeLookup", "", "", "[Ljava/lang/String;", "currentTimeSeconds", "", "getBootloaderVersion", "getLocaleCountryCode", "getLocaleLanguageCode", "getLocaleRaw", "getNetworkOperatorName", "context", "Landroid/content/Context;", "getNetworkType", "getRadioVersion", "getSimOperatorName", "getTelephonyManager", "Landroid/telephony/TelephonyManager;", "getUtcOffset", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidUtils {

    @NotNull
    public static final AndroidUtils INSTANCE = new AndroidUtils();

    @SuppressLint({"HardwareIds"})
    @NotNull
    private static final String[] networkTypeLookup = {"UNKNOWN", "GPRS", "EDGE", "UMTS", "CDMA", "EVDO_0", "EVDO_A", "1xRTT", "HSDPA", "HSUPA", "HSPA", "IDEN", "EVDO_B", "LTE", "EHRPD", "HSPAP", "GSM", "TD_SCDMA", "IWLAN", "LTE_CA", "5G"};

    private AndroidUtils() {
    }

    private final TelephonyManager getTelephonyManager(Context context) {
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return (TelephonyManager) systemService;
    }

    public final double currentTimeSeconds() {
        return System.currentTimeMillis() / ((double) TextModalViewModel.MAX_IMAGE_WIDTH);
    }

    @Nullable
    public final String getBootloaderVersion() {
        return Build.BOOTLOADER;
    }

    @NotNull
    public final String getLocaleCountryCode() {
        String country = Locale.getDefault().getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getDefault().country");
        return country;
    }

    @NotNull
    public final String getLocaleLanguageCode() {
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getDefault().language");
        return language;
    }

    @NotNull
    public final String getLocaleRaw() {
        String string = Locale.getDefault().toString();
        Intrinsics.checkNotNullExpressionValue(string, "getDefault().toString()");
        return string;
    }

    @Nullable
    public final String getNetworkOperatorName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return getTelephonyManager(context).getNetworkOperatorName();
        } catch (Exception e) {
            d.e(g.a.C(), "Exception while resolving network operator name", e);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    @NotNull
    public final String getNetworkType(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int dataNetworkType = a.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0 ? getTelephonyManager(context).getDataNetworkType() : 0;
        if (dataNetworkType < 0) {
            return "UNKNOWN";
        }
        String[] strArr = networkTypeLookup;
        return dataNetworkType < strArr.length ? strArr[dataNetworkType] : "UNKNOWN";
    }

    @Nullable
    public final String getRadioVersion() {
        return Build.getRadioVersion();
    }

    @Nullable
    public final String getSimOperatorName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return getTelephonyManager(context).getSimOperatorName();
        } catch (Exception e) {
            d.e(g.a.C(), "Exception while resolving SIM operator name", e);
            return null;
        }
    }

    public final int getUtcOffset() {
        return TimeZone.getDefault().getRawOffset() / TextModalViewModel.MAX_IMAGE_WIDTH;
    }
}
