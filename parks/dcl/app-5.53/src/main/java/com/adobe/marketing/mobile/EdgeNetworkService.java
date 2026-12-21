package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.NetworkingConstants;
import com.adobe.marketing.mobile.util.StringUtils;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class EdgeNetworkService {
    private static final String DEFAULT_GENERIC_ERROR_MESSAGE = "Request to Edge Network failed with an unknown exception";
    private static final String DEFAULT_NAMESPACE = "global";
    private static final String LOG_SOURCE = "EdgeNetworkService";
    static final Set<Integer> recoverableNetworkErrorCodes = mergeUnique(NetworkingConstants.RECOVERABLE_ERROR_CODES, Arrays.asList(-1, 429, 507, 502));
    private final Networking networkService;

    interface ResponseCallback {
        void onComplete();

        void onError(String str);

        void onResponse(String str);
    }

    public enum RequestType {
        INTERACT("interact"),
        CONSENT("privacy/set-consent");

        public final String type;

        RequestType(String str) {
            this.type = str;
        }
    }

    public enum Retry {
        YES("YES"),
        NO("NO");

        public final String retryString;

        Retry(String str) {
            this.retryString = str;
        }
    }

    EdgeNetworkService(Networking networking) {
        if (networking == null) {
            throw new IllegalArgumentException("NetworkService cannot be null.");
        }
        this.networkService = networking;
    }

    RetryResult doRequest(String str, String str2, Map<String, String> map, ResponseCallback responseCallback) {
        boolean z = false;
        if (StringUtils.isNullOrEmpty(str)) {
            Log.error("Edge", LOG_SOURCE, "Could not send request to a null url", new Object[0]);
            if (responseCallback != null) {
                responseCallback.onComplete();
            }
            return new RetryResult(Retry.NO);
        }
        HttpConnecting httpConnectingDoConnect = doConnect(str, str2, map);
        if (httpConnectingDoConnect == null) {
            RetryResult retryResult = new RetryResult(Retry.YES);
            Log.debug("Edge", LOG_SOURCE, "Network request returned null connection. Will retry request in %d seconds.", Integer.valueOf(retryResult.getRetryIntervalSeconds()));
            return retryResult;
        }
        Retry retry = Retry.NO;
        RetryResult retryResult2 = new RetryResult(retry);
        if (httpConnectingDoConnect.getResponseCode() == 200) {
            Log.debug("Edge", LOG_SOURCE, "Interact connection to Experience Edge successful. Response message: " + httpConnectingDoConnect.getResponseMessage(), new Object[0]);
            KonductorConfig konductorConfigFromJsonRequest = KonductorConfig.fromJsonRequest(str2);
            if (konductorConfigFromJsonRequest != null && konductorConfigFromJsonRequest.isStreamingEnabled()) {
                z = true;
            }
            handleContent(httpConnectingDoConnect.getInputStream(), z ? konductorConfigFromJsonRequest.getRecordSeparator() : null, z ? konductorConfigFromJsonRequest.getLineFeed() : null, responseCallback);
        } else if (httpConnectingDoConnect.getResponseCode() == 204) {
            Log.debug("Edge", LOG_SOURCE, "Interact connection to Experience Edge successful. Response message: " + httpConnectingDoConnect.getResponseMessage(), new Object[0]);
        } else if (recoverableNetworkErrorCodes.contains(Integer.valueOf(httpConnectingDoConnect.getResponseCode()))) {
            retryResult2 = new RetryResult(Retry.YES, computeRetryInterval(httpConnectingDoConnect));
            if (httpConnectingDoConnect.getResponseCode() == -1) {
                Log.debug("Edge", LOG_SOURCE, "Connection to Experience Edge failed. Failed to read message/error code from NetworkService. Will retry request in %d seconds.", Integer.valueOf(retryResult2.getRetryIntervalSeconds()));
            } else {
                Log.debug("Edge", LOG_SOURCE, "Connection to Experience Edge returned recoverable error code (%d). Response message: %s. Will retry request in %d seconds.", Integer.valueOf(httpConnectingDoConnect.getResponseCode()), httpConnectingDoConnect.getResponseMessage(), Integer.valueOf(retryResult2.getRetryIntervalSeconds()));
            }
        } else if (httpConnectingDoConnect.getResponseCode() == 207) {
            Log.debug("Edge", LOG_SOURCE, "Interact connection to Experience Edge successful but encountered non-fatal errors/warnings. Response message: %s", httpConnectingDoConnect.getResponseMessage());
            KonductorConfig konductorConfigFromJsonRequest2 = KonductorConfig.fromJsonRequest(str2);
            if (konductorConfigFromJsonRequest2 != null && konductorConfigFromJsonRequest2.isStreamingEnabled()) {
                z = true;
            }
            handleContent(httpConnectingDoConnect.getInputStream(), z ? konductorConfigFromJsonRequest2.getRecordSeparator() : null, z ? konductorConfigFromJsonRequest2.getLineFeed() : null, responseCallback);
        } else {
            Log.warning("Edge", LOG_SOURCE, "Connection to Experience Edge returned unrecoverable error code (%d). Response message: %s", Integer.valueOf(httpConnectingDoConnect.getResponseCode()), httpConnectingDoConnect.getResponseMessage());
            handleError(httpConnectingDoConnect.getErrorStream(), responseCallback);
        }
        httpConnectingDoConnect.close();
        if (retryResult2.getShouldRetry() == retry && responseCallback != null) {
            responseCallback.onComplete();
        }
        return retryResult2;
    }

    private int computeRetryInterval(HttpConnecting httpConnecting) {
        int i;
        String responsePropertyValue = httpConnecting.getResponsePropertyValue("Retry-After");
        if (responsePropertyValue == null || !responsePropertyValue.matches("\\d+")) {
            i = 5;
        } else {
            try {
                i = Integer.parseInt(responsePropertyValue);
            } catch (NumberFormatException e) {
                Log.debug("Edge", LOG_SOURCE, "Failed to parse Retry-After header with value of '%s' to an int with error: %s", responsePropertyValue, e.getLocalizedMessage());
                i = 5;
            }
        }
        if (i > 0) {
            return i;
        }
        return 5;
    }

    public String buildUrl(EdgeEndpoint edgeEndpoint, String str, String str2) {
        StringBuilder sb = new StringBuilder(edgeEndpoint.getEndpoint());
        sb.append("?");
        sb.append("configId");
        sb.append("=");
        sb.append(str);
        if (str2 != null && !str2.isEmpty()) {
            sb.append("&");
            sb.append("requestId");
            sb.append("=");
            sb.append(str2);
        }
        return sb.toString();
    }

    private HttpConnecting doConnect(String str, String str2, Map<String, String> map) {
        Map<String, String> defaultHeaders = getDefaultHeaders();
        if (map != null && !map.isEmpty()) {
            defaultHeaders.putAll(map);
        }
        Log.trace("Edge", LOG_SOURCE, "HTTP Headers: " + defaultHeaders, new Object[0]);
        NetworkRequest networkRequest = new NetworkRequest(str, HttpMethod.POST, str2.getBytes(), defaultHeaders, 5, 5);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final HttpConnecting[] httpConnectingArr = new HttpConnecting[1];
        this.networkService.connectAsync(networkRequest, new NetworkCallback() { // from class: com.adobe.marketing.mobile.EdgeNetworkService$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                EdgeNetworkService.m267$r8$lambda$xN5noxovQjcYrQgHeNYXiymtWs(httpConnectingArr, countDownLatch, httpConnecting);
            }
        });
        try {
            countDownLatch.await();
            return httpConnectingArr[0];
        } catch (IllegalArgumentException | InterruptedException e) {
            Log.warning("Edge", LOG_SOURCE, "Connection failure for url (%s), error: (%s)", str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$xN5noxovQj-cYrQgHeNYXiymtWs, reason: not valid java name */
    public static /* synthetic */ void m267$r8$lambda$xN5noxovQjcYrQgHeNYXiymtWs(HttpConnecting[] httpConnectingArr, CountDownLatch countDownLatch, HttpConnecting httpConnecting) {
        httpConnectingArr[0] = httpConnecting;
        countDownLatch.countDown();
    }

    private void handleContent(InputStream inputStream, String str, String str2, ResponseCallback responseCallback) {
        if (responseCallback == null) {
            Log.debug("Edge", LOG_SOURCE, "Callback is null, processing of response content aborted.", new Object[0]);
            return;
        }
        if (inputStream == null) {
            Log.debug("Edge", LOG_SOURCE, "Network response contains no data, InputStream is null.", new Object[0]);
        } else if (str != null && str2 != null) {
            handleStreamingResponse(inputStream, str, str2, responseCallback);
        } else {
            handleNonStreamingResponse(inputStream, responseCallback);
        }
    }

    void handleStreamingResponse(InputStream inputStream, String str, String str2, ResponseCallback responseCallback) {
        if (inputStream == null) {
            Log.debug("Edge", LOG_SOURCE, "Network response contains no data, InputStream is null.", new Object[0]);
            return;
        }
        if (str == null) {
            Log.debug("Edge", LOG_SOURCE, "record separator is null, processing of response content aborted.", new Object[0]);
            return;
        }
        if (str2 == null) {
            Log.debug("Edge", LOG_SOURCE, "line feed is null, processing of response content aborted.", new Object[0]);
            return;
        }
        if (responseCallback == null) {
            Log.debug("Edge", LOG_SOURCE, "Callback is null, processing of response content aborted.", new Object[0]);
            return;
        }
        Scanner scanner = new Scanner(inputStream, "UTF-8");
        scanner.useDelimiter(str2);
        int length = str.length();
        while (scanner.hasNext()) {
            String next = scanner.next();
            if (next.length() - length < 0) {
                Log.debug("Edge", LOG_SOURCE, "Unexpected network response chunk is shorter than record separator '%s'. Ignoring response '%s'.", str, next);
            } else {
                responseCallback.onResponse(next.substring(length));
            }
        }
    }

    void handleNonStreamingResponse(InputStream inputStream, ResponseCallback responseCallback) {
        if (responseCallback == null) {
            Log.debug("Edge", LOG_SOURCE, "Callback is null, processing of response content aborted.", new Object[0]);
        } else if (inputStream == null) {
            Log.debug("Edge", LOG_SOURCE, "Network response contains no data, InputStream is null.", new Object[0]);
        } else {
            responseCallback.onResponse(readInputStream(inputStream));
        }
    }

    private void handleError(InputStream inputStream, ResponseCallback responseCallback) {
        if (responseCallback == null) {
            Log.debug("Edge", LOG_SOURCE, "Callback is null, processing of error content aborted.", new Object[0]);
            return;
        }
        if (inputStream == null) {
            Log.debug("Edge", LOG_SOURCE, "Network response contains no data, error InputStream is null.", new Object[0]);
            responseCallback.onError(composeGenericErrorAsJson(null));
            return;
        }
        String inputStream2 = readInputStream(inputStream);
        try {
            if (inputStream2 != null) {
                new JSONObject(inputStream2);
            } else {
                inputStream2 = composeGenericErrorAsJson(null);
            }
        } catch (JSONException unused) {
            inputStream2 = composeGenericErrorAsJson(inputStream2);
            Log.warning("Edge", LOG_SOURCE, "Network response has Content-Type application/json, but cannot be parsed as JSON, returning generic error", new Object[0]);
        }
        responseCallback.onError(inputStream2);
    }

    private Map<String, String> getDefaultHeaders() {
        HashMap map = new HashMap();
        map.put("accept", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION);
        map.put("Content-Type", NetworkingConstants.HeaderValues.CONTENT_TYPE_JSON_APPLICATION);
        return map;
    }

    private String composeGenericErrorAsJson(String str) {
        boolean zIsNullOrEmpty = StringUtils.isNullOrEmpty(str);
        String str2 = DEFAULT_GENERIC_ERROR_MESSAGE;
        String strTrim = zIsNullOrEmpty ? DEFAULT_GENERIC_ERROR_MESSAGE : str.trim();
        if (!strTrim.isEmpty()) {
            str2 = strTrim;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", str2);
            jSONObject.put("type", DEFAULT_NAMESPACE);
        } catch (JSONException e) {
            Log.debug("Edge", LOG_SOURCE, "Failed to create the generic error json " + e.getLocalizedMessage(), new Object[0]);
        }
        return JSONObjectInstrumentation.toString(jSONObject);
    }

    private String readInputStream(InputStream inputStream) {
        if (inputStream == null) {
            Log.debug("Edge", LOG_SOURCE, "Network response contains no data, InputStream is null.", new Object[0]);
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            String property = System.getProperty("line.separator");
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(z ? property : "");
                    sb.append(line);
                    z = true;
                } else {
                    return sb.toString();
                }
            }
        } catch (IOException e) {
            Log.warning("Edge", LOG_SOURCE, "Exception reading network error response: " + e.getLocalizedMessage(), new Object[0]);
            return composeGenericErrorAsJson(e.getMessage());
        }
    }

    private static Set<Integer> mergeUnique(List<Integer> list, List<Integer> list2) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(list);
        hashSet.addAll(list2);
        return hashSet;
    }
}
