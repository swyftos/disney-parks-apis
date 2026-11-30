package com.threatmetrix.TrustDefenderMobile;

import android.net.http.AndroidHttpClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class HttpConfigRunner extends HttpRunner {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.HttpConfigRunner";
    public TDConfiguration m_config;

    public HttpConfigRunner(AndroidHttpClient androidHttpClient, String str, HttpParameterMap httpParameterMap, Map<String, String> map, TrustDefenderMobile trustDefenderMobile) {
        super(androidHttpClient, HttpRunner.HttpRunnerType.GET, str, httpParameterMap, map, trustDefenderMobile);
        this.m_config = null;
    }

    @Override // com.threatmetrix.TrustDefenderMobile.HttpRunner
    public final TrustDefenderMobile.THMStatusCode getStatusCode() {
        TrustDefenderMobile.THMStatusCode status = this.m_connection.getStatus();
        TrustDefenderMobile.THMStatusCode tHMStatusCode = TrustDefenderMobile.THMStatusCode.THM_OK;
        if (status != tHMStatusCode) {
            return super.getStatusCode();
        }
        TDConfiguration tDConfiguration = this.m_config;
        return (tDConfiguration == null || !tDConfiguration.isUsable()) ? TrustDefenderMobile.THMStatusCode.THM_ConfigurationError : tHMStatusCode;
    }

    @Override // com.threatmetrix.TrustDefenderMobile.HttpRunner, java.lang.Runnable
    public void run() {
        this.m_params.getUrlEncodedParamString();
        this.m_config = null;
        super.run();
        if (getHttpStatusCode() == 200) {
            TDConfiguration tDConfiguration = new TDConfiguration();
            this.m_config = tDConfiguration;
            try {
                tDConfiguration.parseConfigFromStream(this.m_connection.getResponse().getEntity().getContent());
            } catch (IOException e) {
                LogInstrumentation.e(TAG, "IO Error", e);
            }
        }
    }
}
