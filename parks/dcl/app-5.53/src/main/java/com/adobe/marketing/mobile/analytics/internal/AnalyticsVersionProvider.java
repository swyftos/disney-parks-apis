package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.util.StringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnalyticsVersionProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\tJ\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsVersionProvider;", "", "()V", "FALLBACK_VERSION", "", "OPERATING_SYSTEM", "buildVersionString", "coreExtensionVersion", "analyticsExtensionVersion", "buildVersionString$analytics_phoneRelease", "getFormattedVersion", "versionString", "getVersionString", "mobileCoreVersion", "analyticsVersion", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsVersionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsVersionProvider.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsVersionProvider\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,83:1\n37#2,2:84\n37#2,2:86\n*S KotlinDebug\n*F\n+ 1 AnalyticsVersionProvider.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsVersionProvider\n*L\n52#1:84,2\n73#1:86,2\n*E\n"})
public final class AnalyticsVersionProvider {
    private static final String FALLBACK_VERSION = "unknown";
    public static final AnalyticsVersionProvider INSTANCE = new AnalyticsVersionProvider();
    private static final String OPERATING_SYSTEM = "AND";

    private AnalyticsVersionProvider() {
    }

    public static /* synthetic */ String buildVersionString$analytics_phoneRelease$default(AnalyticsVersionProvider analyticsVersionProvider, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = MobileCore.extensionVersion();
            Intrinsics.checkNotNullExpressionValue(str, "extensionVersion()");
        }
        if ((i & 2) != 0) {
            str2 = Analytics.extensionVersion();
            Intrinsics.checkNotNullExpressionValue(str2, "extensionVersion()");
        }
        return analyticsVersionProvider.buildVersionString$analytics_phoneRelease(str, str2);
    }

    public final String buildVersionString$analytics_phoneRelease(String coreExtensionVersion, String analyticsExtensionVersion) {
        Intrinsics.checkNotNullParameter(coreExtensionVersion, "coreExtensionVersion");
        Intrinsics.checkNotNullParameter(analyticsExtensionVersion, "analyticsExtensionVersion");
        String versionString = getVersionString(coreExtensionVersion, analyticsExtensionVersion);
        return !StringUtils.isNullOrEmpty(versionString) ? versionString : "unknown";
    }

    private final String getVersionString(String mobileCoreVersion, String analyticsVersion) {
        String str;
        String str2;
        String[] strArr = (String[]) StringsKt.split$default(mobileCoreVersion, new String[]{"-"}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length != 2) {
            str = CoreConstants.Wrapper.Type.NONE;
            str2 = mobileCoreVersion;
        } else {
            String str3 = strArr[0];
            str = strArr[1];
            str2 = str3;
        }
        String formattedVersion = getFormattedVersion(str2);
        return OPERATING_SYSTEM + str + getFormattedVersion(analyticsVersion) + formattedVersion;
    }

    private final String getFormattedVersion(String versionString) {
        String str;
        String str2;
        String str3;
        String[] strArr = (String[]) StringsKt.split$default(versionString, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 3) {
            if (strArr[0].length() == 1) {
                str = '0' + strArr[0];
            } else {
                str = strArr[0];
            }
            if (strArr[1].length() == 1) {
                str2 = '0' + strArr[1];
            } else {
                str2 = strArr[1];
            }
            if (strArr[2].length() == 1) {
                str3 = '0' + strArr[2];
            } else {
                str3 = strArr[2];
            }
            return str + str2 + str3;
        }
        return "000000";
    }
}
