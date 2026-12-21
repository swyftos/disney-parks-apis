package com.newrelic.agent.android.instrumentation.okhttp2;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.util.Constants;
import com.squareup.okhttp.CacheControl;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.RequestBody;
import java.net.URL;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class RequestBuilderExtension extends Request.Builder {
    private Request.Builder impl;

    public RequestBuilderExtension(Request.Builder builder) {
        this.impl = builder;
        setCrossProcessHeader();
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder url(String str) {
        return this.impl.url(str);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder url(URL url) {
        return this.impl.url(url);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder header(String str, String str2) {
        return this.impl.header(str, str2);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder addHeader(String str, String str2) {
        return this.impl.addHeader(str, str2);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder removeHeader(String str) {
        return this.impl.removeHeader(str);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder headers(Headers headers) {
        return this.impl.headers(headers);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder cacheControl(CacheControl cacheControl) {
        return this.impl.cacheControl(cacheControl);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder get() {
        return this.impl.get();
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder head() {
        return this.impl.head();
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder post(RequestBody requestBody) {
        return this.impl.post(requestBody);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder delete() {
        return this.impl.delete();
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder put(RequestBody requestBody) {
        return this.impl.put(requestBody);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder patch(RequestBody requestBody) {
        return this.impl.patch(requestBody);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder method(String str, RequestBody requestBody) {
        return this.impl.method(str, requestBody);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request.Builder tag(Object obj) {
        return this.impl.tag(obj);
    }

    @Override // com.squareup.okhttp.Request.Builder
    public Request build() {
        return this.impl.build();
    }

    void setCrossProcessHeader() {
        String crossProcessId = Agent.getCrossProcessId();
        if (crossProcessId != null) {
            this.impl.removeHeader(Constants.Network.CROSS_PROCESS_ID_HEADER);
            this.impl.addHeader(Constants.Network.CROSS_PROCESS_ID_HEADER, crossProcessId);
        }
    }
}
