package com.disney.wdpro.service.util;

import com.disney.wdpro.service.business.APIConstants;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\u0010\b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/util/URLUtils;", "", "<init>", "()V", "urlEncode", "", "str", "getUrlFromMap", "links", "", "urlKey", "getSiteParamValue", APIConstants.UrlParams.SITE, "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class URLUtils {
    public static final URLUtils INSTANCE = new URLUtils();

    private URLUtils() {
    }

    @JvmStatic
    public static final String getSiteParamValue(String site) {
        String upperCase;
        if (site != null) {
            upperCase = site.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            return APIConstants.UrlParams.ALL;
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode == 67501) {
            return !upperCase.equals(APIConstants.UrlParams.DCL) ? APIConstants.UrlParams.ALL : "DCL,WDW";
        }
        if (iHashCode != 67786) {
            return (iHashCode == 85802 && upperCase.equals("WDW")) ? "WDW,DCL" : APIConstants.UrlParams.ALL;
        }
        return !upperCase.equals("DLR") ? APIConstants.UrlParams.ALL : "DLR";
    }

    @JvmStatic
    public static final String getUrlFromMap(Map<?, ?> links, String urlKey) {
        Map map;
        return (links == null || (map = (Map) links.get(urlKey)) == null) ? "" : (String) map.get(APIConstants.JsonKeys.HREF);
    }

    @JvmStatic
    public static final String urlEncode(String str) {
        if (str != null) {
            return URLEncoder.encode(str, "UTF-8");
        }
        return null;
    }
}
