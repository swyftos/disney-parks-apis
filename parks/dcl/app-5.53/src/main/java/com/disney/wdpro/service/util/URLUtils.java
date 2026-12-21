package com.disney.wdpro.service.util;

import com.couchbase.lite.internal.core.C4Constants;
import java.net.URLEncoder;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: URLUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/util/URLUtils;", "", "<init>", "()V", "", "str", "urlEncode", "(Ljava/lang/String;)Ljava/lang/String;", "site", "getSiteParamValue", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class URLUtils {
    public static final URLUtils INSTANCE = new URLUtils();

    private URLUtils() {
    }

    @JvmStatic
    public static final String urlEncode(String str) {
        if (str != null) {
            return URLEncoder.encode(str, "UTF-8");
        }
        return null;
    }

    @JvmStatic
    public static final String getSiteParamValue(String site) {
        String upperCase;
        if (site != null) {
            upperCase = site.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            return "ALL";
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode == 67501) {
            if (upperCase.equals("DCL")) {
                return "DCL,WDW";
            }
            return "ALL";
        }
        if (iHashCode == 67786) {
            if (upperCase.equals("DLR")) {
                return "DLR";
            }
            return "ALL";
        }
        if (iHashCode == 85802 && upperCase.equals("WDW")) {
            return "WDW,DCL";
        }
        return "ALL";
    }
}
