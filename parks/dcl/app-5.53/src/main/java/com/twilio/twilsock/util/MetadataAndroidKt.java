package com.twilio.twilsock.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.twilio.twilsock.client.ClientMetadata;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MetadataAndroid.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0015*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0006H\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u0015*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0000\u0010\u0002\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0018\u0010\n\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\"\u0018\u0010\f\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t\"\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"isProbablyRunningOnEmulator", "", "()Z", "isProbablyRunningOnEmulator$delegate", "Lkotlin/Lazy;", AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, "", "Landroid/content/Context;", "getDeviceManufacturer", "(Landroid/content/Context;)Ljava/lang/String;", "deviceName", "getDeviceName", "deviceType", "getDeviceType", "packageInfo", "Landroid/content/pm/PackageInfo;", "getPackageInfo", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "capitalize", "s", "toClientMetadata", "Lcom/twilio/twilsock/client/ClientMetadata;", "sdkVersion", "sdkType", "twilsock_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetadataAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataAndroid.kt\ncom/twilio/twilsock/util/MetadataAndroidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class MetadataAndroidKt {
    private static final Lazy isProbablyRunningOnEmulator$delegate = LazyKt.lazy(new Function0<Boolean>() { // from class: com.twilio.twilsock.util.MetadataAndroidKt.isProbablyRunningOnEmulator.2
        /* JADX WARN: Code duplicated, block: B:18:0x006c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0074  */
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m2351invoke() {
            boolean z;
            String str = Build.FINGERPRINT;
            Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
            if (!StringsKt.startsWith$default(str, "generic", false, 2, (Object) null)) {
                Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
                if (!StringsKt.startsWith$default(str, "unknown", false, 2, (Object) null)) {
                    String str2 = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
                    if (!StringsKt.contains$default(str2, "google_sdk", false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
                        if (!StringsKt.contains$default(str2, "Emulator", false, 2, (Object) null)) {
                            Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
                            if (!StringsKt.contains$default(str2, "Android SDK built for x86", false, 2, (Object) null)) {
                                String str3 = Build.MANUFACTURER;
                                Intrinsics.checkNotNullExpressionValue(str3, "MANUFACTURER");
                                if (!StringsKt.contains$default(str3, "Genymotion", false, 2, (Object) null)) {
                                    String str4 = Build.BRAND;
                                    Intrinsics.checkNotNullExpressionValue(str4, "BRAND");
                                    if (StringsKt.startsWith$default(str4, "generic", false, 2, (Object) null)) {
                                        String str5 = Build.DEVICE;
                                        Intrinsics.checkNotNullExpressionValue(str5, "DEVICE");
                                        if (!StringsKt.startsWith$default(str5, "generic", false, 2, (Object) null)) {
                                            z = "google_sdk".equals(Build.PRODUCT);
                                        }
                                    } else if ("google_sdk".equals(Build.PRODUCT)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    });

    @Deprecated(message = "Use toClientMetadata(sdkVersion, sdkType) instead", replaceWith = @ReplaceWith(expression = "toClientMetadata(sdkVersion, \"sync\")", imports = {}))
    public static final ClientMetadata toClientMetadata(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "sdkVersion");
        return toClientMetadata(context, str, "sync");
    }

    public static final ClientMetadata toClientMetadata(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "sdkVersion");
        Intrinsics.checkNotNullParameter(str2, "sdkType");
        ClientMetadata clientMetadata = new ClientMetadata((String) null, (String) null, "Android", Build.VERSION.RELEASE, System.getProperty("os.arch"), getDeviceName(context), getDeviceManufacturer(context), getDeviceType(context), context.getPackageName(), getPackageInfo(context).versionName, str2, "Android", str, 3, (DefaultConstructorMarker) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "BOARD " + Build.BOARD, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "BRAND " + Build.BRAND, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "DEVICE " + Build.DEVICE, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "DISPLAY " + Build.DISPLAY, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "FINGERPRINT " + Build.FINGERPRINT, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "HARDWARE " + Build.HARDWARE, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "MANUFACTURER " + Build.MANUFACTURER, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "MODEL " + Build.MODEL, (Throwable) null, 2, (Object) null);
        TwilioLogger.d$default(TwilioLoggerKt.getLogger(context), "PRODUCT " + Build.PRODUCT, (Throwable) null, 2, (Object) null);
        return clientMetadata;
    }

    private static final PackageInfo getPackageInfo(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
        return packageInfo;
    }

    private static final String getDeviceName(Context context) {
        if (isProbablyRunningOnEmulator()) {
            return "emulator";
        }
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str);
        if (StringsKt.startsWith$default(str2, str, false, 2, (Object) null)) {
            return capitalize(str2);
        }
        return capitalize(str) + SafeJsonPrimitive.NULL_CHAR + str2;
    }

    private static final String getDeviceManufacturer(Context context) {
        if (isProbablyRunningOnEmulator()) {
            return "emulator";
        }
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str, "MANUFACTURER");
        return capitalize(str);
    }

    private static final String getDeviceType(Context context) {
        if (isProbablyRunningOnEmulator()) {
            return "emulator";
        }
        String str = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(str, "DEVICE");
        return str;
    }

    private static final String capitalize(String str) {
        String strValueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            strValueOf = CharsKt.titlecase(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    private static final boolean isProbablyRunningOnEmulator() {
        return ((Boolean) isProbablyRunningOnEmulator$delegate.getValue()).booleanValue();
    }
}
