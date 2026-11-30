package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.app.Application;
import android.net.ParseException;
import android.net.Uri;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class e0 {
    private static final HashSet<String> a = new HashSet<>(Arrays.asList("clientId", "orgId", "sessionId", NotificationUtils.KEY_TOKEN));
    private static final Pattern b = Pattern.compile("(connect)(-)?(.*)(\\.griffon\\.adobe\\.com)");

    static g a(String str) {
        return td.m.a(str) ? g.PROD : g.get(str);
    }

    static g b(Uri uri) {
        if (uri == null || uri.getHost() == null) {
            return g.PROD;
        }
        Matcher matcher = b.matcher(uri.getHost());
        if (matcher.find() && matcher.groupCount() >= 3) {
            return g.get(matcher.group(3));
        }
        return g.PROD;
    }

    static String c(g gVar) {
        return (gVar == null || gVar == g.PROD) ? "" : String.format("-%s", gVar.stringValue);
    }

    static String d(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("adb_validation_sessionid");
        if (td.m.a(queryParameter)) {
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

    private static boolean e(Uri uri) {
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            if (!a.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    static boolean f(Activity activity) {
        return activity instanceof AssuranceActivity;
    }

    static boolean g(Application application) {
        return (application.getApplicationContext().getApplicationInfo().flags & 2) != 0;
    }

    static boolean h(Map<String, Object> map) {
        return map == null || map.isEmpty();
    }

    static boolean i(String str) {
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
        if (!n(scheme) || !l(host, path) || !e(uri)) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("sessionId");
        if (queryParameter != null && !p(queryParameter)) {
            return false;
        }
        String queryParameter2 = uri.getQueryParameter("clientId");
        if (queryParameter2 != null && !p(queryParameter2)) {
            return false;
        }
        String queryParameter3 = uri.getQueryParameter("orgId");
        if (queryParameter3 != null && !m(queryParameter3)) {
            return false;
        }
        String queryParameter4 = uri.getQueryParameter(NotificationUtils.KEY_TOKEN);
        return queryParameter4 == null || o(queryParameter4);
    }

    static boolean j(Map<?, ?> map) {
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

    private static boolean k(String str) {
        if (td.m.a(str)) {
            return true;
        }
        return g.get(str).stringValue.equalsIgnoreCase(str);
    }

    private static boolean l(String str, String str2) {
        Matcher matcher = b.matcher(str);
        if (matcher.find() && k(matcher.group(3))) {
            return "/client/v1".equalsIgnoreCase(str2);
        }
        return false;
    }

    private static boolean m(String str) {
        return str.endsWith("@AdobeOrg");
    }

    private static boolean n(String str) {
        return "wss".equalsIgnoreCase(str);
    }

    private static boolean o(String str) {
        try {
            return str.length() == 4 && Integer.parseInt(str) > 0;
        } catch (ParseException unused) {
        }
    }

    private static boolean p(String str) {
        try {
            UUID.fromString(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
