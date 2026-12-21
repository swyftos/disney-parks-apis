package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.app.Application;
import android.net.ParseException;
import android.net.Uri;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class AssuranceUtil {
    private static final HashSet<String> VALID_CONNECTION_PARAMETER_NAMES = new HashSet<>(Arrays.asList("clientId", "orgId", AssuranceConstants.SocketURLKeys.SESSION_ID, "token"));
    private static final Pattern CONNECTION_ROUTE_REGEX = Pattern.compile("(connect)(-)?(.*)(\\.griffon\\.adobe\\.com)");

    AssuranceUtil() {
    }

    static String getURLFormatForEnvironment(AssuranceConstants.AssuranceEnvironment assuranceEnvironment) {
        if (assuranceEnvironment == null || assuranceEnvironment == AssuranceConstants.AssuranceEnvironment.PROD) {
            return "";
        }
        return String.format("-%s", assuranceEnvironment.stringValue);
    }

    static AssuranceConstants.AssuranceEnvironment getEnvironmentFromQueryValue(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return AssuranceConstants.AssuranceEnvironment.PROD;
        }
        return AssuranceConstants.AssuranceEnvironment.get(str);
    }

    static AssuranceConstants.AssuranceEnvironment getEnvironmentFromSocketUri(Uri uri) {
        if (uri == null || uri.getHost() == null) {
            return AssuranceConstants.AssuranceEnvironment.PROD;
        }
        Matcher matcher = CONNECTION_ROUTE_REGEX.matcher(uri.getHost());
        if (matcher.find() && matcher.groupCount() >= 3) {
            return AssuranceConstants.AssuranceEnvironment.get(matcher.group(3));
        }
        return AssuranceConstants.AssuranceEnvironment.PROD;
    }

    static String getValidSessionIDFromUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter(AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_SESSION_ID);
        if (StringUtils.isNullOrEmpty(queryParameter)) {
            return null;
        }
        try {
            if (UUID.fromString(queryParameter).toString().equals(queryParameter)) {
                return queryParameter;
            }
            return null;
        } catch (IllegalArgumentException unused) {
        }
    }

    static boolean isNullOrEmpty(Map<String, Object> map) {
        return map == null || map.isEmpty();
    }

    static boolean isStringMap(Map<?, ?> map) {
        if (map == null) {
            return false;
        }
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (entry.getKey() == null || !(entry.getKey() instanceof String)) {
                return false;
            }
        }
        return true;
    }

    static boolean isSafe(String str) {
        if (str == null) {
            return true;
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        String scheme = uri.getScheme();
        String path = uri.getPath();
        if (!isValidScheme(scheme) || !isValidHostPath(host, path) || !hasValidQueryParams(uri)) {
            return false;
        }
        String queryParameter = uri.getQueryParameter(AssuranceConstants.SocketURLKeys.SESSION_ID);
        if (queryParameter != null && !isValidUUID(queryParameter)) {
            return false;
        }
        String queryParameter2 = uri.getQueryParameter("clientId");
        if (queryParameter2 != null && !isValidUUID(queryParameter2)) {
            return false;
        }
        String queryParameter3 = uri.getQueryParameter("orgId");
        if (queryParameter3 != null && !isValidOrgId(queryParameter3)) {
            return false;
        }
        String queryParameter4 = uri.getQueryParameter("token");
        return queryParameter4 == null || isValidToken(queryParameter4);
    }

    static boolean isDebugBuild(Application application) {
        return (application.getApplicationContext().getApplicationInfo().flags & 2) != 0;
    }

    static boolean isAssuranceActivity(Activity activity) {
        return activity instanceof AssuranceActivity;
    }

    private static boolean isValidScheme(String str) {
        return "wss".equalsIgnoreCase(str);
    }

    private static boolean isValidHostPath(String str, String str2) {
        Matcher matcher = CONNECTION_ROUTE_REGEX.matcher(str);
        if (matcher.find() && isValidEnvironment(matcher.group(3))) {
            return "/client/v1".equalsIgnoreCase(str2);
        }
        return false;
    }

    private static boolean isValidUUID(String str) {
        try {
            UUID.fromString(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    private static boolean isValidOrgId(String str) {
        return str.endsWith("@AdobeOrg");
    }

    private static boolean isValidEnvironment(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return true;
        }
        return AssuranceConstants.AssuranceEnvironment.get(str).stringValue.equalsIgnoreCase(str);
    }

    private static boolean isValidToken(String str) {
        try {
            return str.length() == 4 && Integer.parseInt(str) > 0;
        } catch (ParseException unused) {
        }
    }

    private static boolean hasValidQueryParams(Uri uri) {
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            if (!VALID_CONNECTION_PARAMETER_NAMES.contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
