package com.adobe.marketing.mobile;

import ae.m;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import ld.a0;
import ld.b0;
import ld.o;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
class EdgeNetworkService {
    static final Set<Integer> b = l(b0.a, Arrays.asList(-1, 429, 507, 502));
    private final a0 a;

    public enum RequestType {
        INTERACT("interact"),
        CONSENT("privacy/set-consent");

        public final String type;

        RequestType(String str) {
            this.type = str;
        }
    }

    interface ResponseCallback {
        void a(String str);

        void onComplete();

        void onError(String str);
    }

    public enum Retry {
        YES("YES"),
        NO("NO");

        public final String retryString;

        Retry(String str) {
            this.retryString = str;
        }
    }

    EdgeNetworkService(a0 a0Var) {
        if (a0Var == null) {
            throw new IllegalArgumentException("NetworkService cannot be null.");
        }
        this.a = a0Var;
    }

    public static /* synthetic */ void a(o[] oVarArr, CountDownLatch countDownLatch, o oVar) {
        oVarArr[0] = oVar;
        countDownLatch.countDown();
    }

    private String c(String str) {
        String strTrim = m.a(str) ? "Request to Edge Network failed with an unknown exception" : str.trim();
        String str2 = strTrim.isEmpty() ? "Request to Edge Network failed with an unknown exception" : strTrim;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationUtils.TITLE_DEFAULT, str2);
            jSONObject.put("type", "global");
        } catch (JSONException e) {
            t.a("Edge", "EdgeNetworkService", "Failed to create the generic error json " + e.getLocalizedMessage(), new Object[0]);
        }
        return JSONObjectInstrumentation.toString(jSONObject);
    }

    private int d(o oVar) {
        int i;
        String strB = oVar.b("Retry-After");
        if (strB == null || !strB.matches("\\d+")) {
            i = 5;
        } else {
            try {
                i = Integer.parseInt(strB);
            } catch (NumberFormatException e) {
                t.a("Edge", "EdgeNetworkService", "Failed to parse Retry-After header with value of '%s' to an int with error: %s", strB, e.getLocalizedMessage());
                i = 5;
            }
        }
        if (i > 0) {
            return i;
        }
        return 5;
    }

    private o e(String str, String str2, Map<String, String> map) {
        Map<String, String> mapG = g();
        if (map != null && !map.isEmpty()) {
            mapG.putAll(map);
        }
        t.e("Edge", "EdgeNetworkService", "HTTP Headers: " + mapG, new Object[0]);
        x xVar = new x(str, r.POST, str2.getBytes(), mapG, 5, 5);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final o[] oVarArr = new o[1];
        this.a.a(xVar, new w() { // from class: com.adobe.marketing.mobile.g
            @Override // ld.w
            public final void a(o oVar) {
                EdgeNetworkService.a(oVarArr, countDownLatch, oVar);
            }
        });
        try {
            countDownLatch.await();
            return oVarArr[0];
        } catch (IllegalArgumentException | InterruptedException e) {
            t.f("Edge", "EdgeNetworkService", "Connection failure for url (%s), error: (%s)", str, e);
            return null;
        }
    }

    private Map<String, String> g() {
        HashMap map = new HashMap();
        map.put("accept", "application/json");
        map.put("Content-Type", "application/json");
        return map;
    }

    private void h(InputStream inputStream, String str, String str2, ResponseCallback responseCallback) {
        if (responseCallback == null) {
            t.a("Edge", "EdgeNetworkService", "Callback is null, processing of response content aborted.", new Object[0]);
            return;
        }
        if (inputStream == null) {
            t.a("Edge", "EdgeNetworkService", "Network response contains no data, InputStream is null.", new Object[0]);
        } else if (str == null || str2 == null) {
            j(inputStream, responseCallback);
        } else {
            k(inputStream, str, str2, responseCallback);
        }
    }

    private void i(InputStream inputStream, ResponseCallback responseCallback) {
        if (responseCallback == null) {
            t.a("Edge", "EdgeNetworkService", "Callback is null, processing of error content aborted.", new Object[0]);
            return;
        }
        if (inputStream == null) {
            t.a("Edge", "EdgeNetworkService", "Network response contains no data, error InputStream is null.", new Object[0]);
            responseCallback.onError(c(null));
            return;
        }
        String strM = m(inputStream);
        try {
            if (strM != null) {
                new JSONObject(strM);
            } else {
                strM = c(null);
            }
        } catch (JSONException unused) {
            strM = c(strM);
            t.f("Edge", "EdgeNetworkService", "Network response has Content-Type application/json, but cannot be parsed as JSON, returning generic error", new Object[0]);
        }
        responseCallback.onError(strM);
    }

    private static Set<Integer> l(List<Integer> list, List<Integer> list2) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        hashSet.addAll(list2);
        return hashSet;
    }

    private String m(InputStream inputStream) {
        if (inputStream == null) {
            t.a("Edge", "EdgeNetworkService", "Network response contains no data, InputStream is null.", new Object[0]);
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            String property = System.getProperty("line.separator");
            StringBuilder sb2 = new StringBuilder();
            boolean z = false;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb2.toString();
                }
                sb2.append(z ? property : "");
                sb2.append(line);
                z = true;
            }
        } catch (IOException e) {
            t.f("Edge", "EdgeNetworkService", "Exception reading network error response: " + e.getLocalizedMessage(), new Object[0]);
            return c(e.getMessage());
        }
    }

    public String b(EdgeEndpoint edgeEndpoint, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(edgeEndpoint.a());
        sb2.append("?");
        sb2.append("configId");
        sb2.append("=");
        sb2.append(str);
        if (str2 != null && !str2.isEmpty()) {
            sb2.append("&");
            sb2.append("requestId");
            sb2.append("=");
            sb2.append(str2);
        }
        return sb2.toString();
    }

    RetryResult f(String str, String str2, Map<String, String> map, ResponseCallback responseCallback) {
        boolean z = false;
        if (m.a(str)) {
            t.b("Edge", "EdgeNetworkService", "Could not send request to a null url", new Object[0]);
            if (responseCallback != null) {
                responseCallback.onComplete();
            }
            return new RetryResult(Retry.NO);
        }
        o oVarE = e(str, str2, map);
        if (oVarE == null) {
            RetryResult retryResult = new RetryResult(Retry.YES);
            t.a("Edge", "EdgeNetworkService", "Network request returned null connection. Will retry request in %d seconds.", Integer.valueOf(retryResult.a()));
            return retryResult;
        }
        Retry retry = Retry.NO;
        RetryResult retryResult2 = new RetryResult(retry);
        if (oVarE.getResponseCode() == 200) {
            t.a("Edge", "EdgeNetworkService", "Interact connection to Experience Edge successful. Response message: " + oVarE.c(), new Object[0]);
            KonductorConfig konductorConfigB = KonductorConfig.b(str2);
            if (konductorConfigB != null && konductorConfigB.e()) {
                z = true;
            }
            h(oVarE.getInputStream(), z ? konductorConfigB.d() : null, z ? konductorConfigB.c() : null, responseCallback);
        } else if (oVarE.getResponseCode() == 204) {
            t.a("Edge", "EdgeNetworkService", "Interact connection to Experience Edge successful. Response message: " + oVarE.c(), new Object[0]);
        } else if (b.contains(Integer.valueOf(oVarE.getResponseCode()))) {
            retryResult2 = new RetryResult(Retry.YES, d(oVarE));
            if (oVarE.getResponseCode() == -1) {
                t.a("Edge", "EdgeNetworkService", "Connection to Experience Edge failed. Failed to read message/error code from NetworkService. Will retry request in %d seconds.", Integer.valueOf(retryResult2.a()));
            } else {
                t.a("Edge", "EdgeNetworkService", "Connection to Experience Edge returned recoverable error code (%d). Response message: %s. Will retry request in %d seconds.", Integer.valueOf(oVarE.getResponseCode()), oVarE.c(), Integer.valueOf(retryResult2.a()));
            }
        } else if (oVarE.getResponseCode() == 207) {
            t.a("Edge", "EdgeNetworkService", "Interact connection to Experience Edge successful but encountered non-fatal errors/warnings. Response message: %s", oVarE.c());
            KonductorConfig konductorConfigB2 = KonductorConfig.b(str2);
            if (konductorConfigB2 != null && konductorConfigB2.e()) {
                z = true;
            }
            h(oVarE.getInputStream(), z ? konductorConfigB2.d() : null, z ? konductorConfigB2.c() : null, responseCallback);
        } else {
            t.f("Edge", "EdgeNetworkService", "Connection to Experience Edge returned unrecoverable error code (%d). Response message: %s", Integer.valueOf(oVarE.getResponseCode()), oVarE.c());
            i(oVarE.a(), responseCallback);
        }
        oVarE.close();
        if (retryResult2.b() == retry && responseCallback != null) {
            responseCallback.onComplete();
        }
        return retryResult2;
    }

    void j(InputStream inputStream, ResponseCallback responseCallback) {
        if (responseCallback == null) {
            t.a("Edge", "EdgeNetworkService", "Callback is null, processing of response content aborted.", new Object[0]);
        } else if (inputStream == null) {
            t.a("Edge", "EdgeNetworkService", "Network response contains no data, InputStream is null.", new Object[0]);
        } else {
            responseCallback.a(m(inputStream));
        }
    }

    void k(InputStream inputStream, String str, String str2, ResponseCallback responseCallback) {
        if (inputStream == null) {
            t.a("Edge", "EdgeNetworkService", "Network response contains no data, InputStream is null.", new Object[0]);
            return;
        }
        if (str == null) {
            t.a("Edge", "EdgeNetworkService", "record separator is null, processing of response content aborted.", new Object[0]);
            return;
        }
        if (str2 == null) {
            t.a("Edge", "EdgeNetworkService", "line feed is null, processing of response content aborted.", new Object[0]);
            return;
        }
        if (responseCallback == null) {
            t.a("Edge", "EdgeNetworkService", "Callback is null, processing of response content aborted.", new Object[0]);
            return;
        }
        Scanner scanner = new Scanner(inputStream, "UTF-8");
        scanner.useDelimiter(str2);
        int length = str.length();
        while (scanner.hasNext()) {
            String next = scanner.next();
            if (next.length() - length < 0) {
                t.a("Edge", "EdgeNetworkService", "Unexpected network response chunk is shorter than record separator '%s'. Ignoring response '%s'.", str, next);
            } else {
                responseCallback.a(next.substring(length));
            }
        }
    }
}
