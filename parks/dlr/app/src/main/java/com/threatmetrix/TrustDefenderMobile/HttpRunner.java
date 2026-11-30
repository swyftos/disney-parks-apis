package com.threatmetrix.TrustDefenderMobile;

import android.net.http.AndroidHttpClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class HttpRunner implements Runnable {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.HttpRunner";
    final URLConnection m_connection;
    final HttpParameterMap m_params;
    private final TrustDefenderMobile m_sdk;
    private final HttpRunnerType m_type;
    final String m_url;

    enum HttpRunnerType {
        GET,
        GET_CONSUME,
        POST,
        POST_CONSUME
    }

    private HttpRunner(AndroidHttpClient androidHttpClient, HttpRunnerType httpRunnerType, String str) {
        this.m_connection = new URLConnection(androidHttpClient);
        this.m_type = httpRunnerType;
        this.m_url = str;
        this.m_params = new HttpParameterMap();
        this.m_sdk = null;
    }

    public final void abort() {
        this.m_connection.abort();
    }

    final URLConnection getConnection() {
        return this.m_connection;
    }

    public final int getHttpStatusCode() {
        if (this.m_connection.getResponse() != null) {
            return this.m_connection.getResponse().getStatusLine().getStatusCode();
        }
        return 0;
    }

    public TrustDefenderMobile.THMStatusCode getStatusCode() {
        return this.m_connection.getStatus();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jPost;
        String str = this.m_url;
        HttpRunnerType httpRunnerType = this.m_type;
        if (httpRunnerType == HttpRunnerType.GET || httpRunnerType == HttpRunnerType.GET_CONSUME) {
            jPost = this.m_connection.get(this.m_url + "?" + this.m_params.getUrlEncodedParamString());
        } else {
            jPost = (httpRunnerType == HttpRunnerType.POST || httpRunnerType == HttpRunnerType.POST_CONSUME) ? this.m_connection.post(str, this.m_params.getEntity()) : -1L;
        }
        if (jPost < 0) {
            LogInstrumentation.w(TAG, "failed to retrieve from " + this.m_connection.getHost());
            TrustDefenderMobile trustDefenderMobile = this.m_sdk;
            if (trustDefenderMobile != null) {
                trustDefenderMobile.setStatus(this.m_connection.getStatus());
                return;
            }
            return;
        }
        this.m_connection.getURL();
        if (jPost == 200) {
            HttpRunnerType httpRunnerType2 = this.m_type;
            if (httpRunnerType2 == HttpRunnerType.GET_CONSUME || httpRunnerType2 == HttpRunnerType.POST_CONSUME) {
                this.m_connection.consumeContent();
                return;
            }
            return;
        }
        LogInstrumentation.w(TAG, "error (" + jPost + ") status on request to " + this.m_connection.getHost());
    }

    public HttpRunner(AndroidHttpClient androidHttpClient, HttpRunnerType httpRunnerType, String str, HttpParameterMap httpParameterMap, Map<String, String> map, TrustDefenderMobile trustDefenderMobile) {
        URLConnection uRLConnection = new URLConnection(androidHttpClient);
        this.m_connection = uRLConnection;
        uRLConnection.addHeaders(map);
        this.m_type = httpRunnerType;
        this.m_url = str;
        this.m_params = httpParameterMap;
        this.m_sdk = trustDefenderMobile;
    }
}
