package com.newrelic.agent.android.instrumentation.okhttp2;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.squareup.okhttp.Handshake;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ResponseBuilderExtension extends Response.Builder {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private Response.Builder impl;

    public ResponseBuilderExtension(Response.Builder builder) {
        this.impl = builder;
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder request(Request request) {
        return this.impl.request(request);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder protocol(Protocol protocol) {
        return this.impl.protocol(protocol);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder code(int i) {
        return this.impl.code(i);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder message(String str) {
        return this.impl.message(str);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder handshake(Handshake handshake) {
        return this.impl.handshake(handshake);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder header(String str, String str2) {
        return this.impl.header(str, str2);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder addHeader(String str, String str2) {
        return this.impl.addHeader(str, str2);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder removeHeader(String str) {
        return this.impl.removeHeader(str);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder headers(Headers headers) {
        return this.impl.headers(headers);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder body(ResponseBody responseBody) {
        BufferedSource bufferedSourceSource;
        if (responseBody != null) {
            try {
                if (!responseBody.getClass().getName().equalsIgnoreCase("com.squareup.okhttp.Cache$CacheResponseBody") && (bufferedSourceSource = responseBody.source()) != null) {
                    Buffer buffer = new Buffer();
                    bufferedSourceSource.readAll(buffer);
                    return this.impl.body(new PrebufferedResponseBody(responseBody, buffer));
                }
            } catch (IOException e) {
                log.error("IOException reading from source: ", e);
            } catch (IllegalStateException unused) {
            }
        }
        return this.impl.body(responseBody);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder networkResponse(Response response) {
        return this.impl.networkResponse(response);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder cacheResponse(Response response) {
        return this.impl.cacheResponse(response);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response.Builder priorResponse(Response response) {
        return this.impl.priorResponse(response);
    }

    @Override // com.squareup.okhttp.Response.Builder
    public Response build() {
        return this.impl.build();
    }
}
