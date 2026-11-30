package com.disney.wdpro.support.views;

import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class HttpUrlAnimateConnectionClientAdapter extends HttpUrlConnectionClientAdapter {
    private OkHttpClient client;

    public HttpUrlAnimateConnectionClientAdapter(OkHttpClient okHttpClient) {
        this.client = okHttpClient;
    }

    @Override // com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter
    protected HttpURLConnection openUrlConnection(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
        httpURLConnection.setConnectTimeout(this.client.connectTimeoutMillis());
        httpURLConnection.setReadTimeout(this.client.readTimeoutMillis());
        return httpURLConnection;
    }
}
