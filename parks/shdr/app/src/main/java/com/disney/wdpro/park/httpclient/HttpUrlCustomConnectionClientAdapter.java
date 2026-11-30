package com.disney.wdpro.park.httpclient;

import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class HttpUrlCustomConnectionClientAdapter extends HttpUrlConnectionClientAdapter {
    @Inject
    public HttpUrlCustomConnectionClientAdapter() {
    }

    @Override // com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter
    protected HttpURLConnection openUrlConnection(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(30000);
        return httpURLConnection;
    }
}
