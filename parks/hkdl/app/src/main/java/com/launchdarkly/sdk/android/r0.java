package com.launchdarkly.sdk.android;

import com.coroutines.MMEConstants;
import com.launchdarkly.sdk.LDContext;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
class r0 implements m0 {
    private final URI a;
    private final boolean b;
    private final boolean c;
    private final nf0.d d;
    private final OkHttpClient e;
    private final ff0.c f;

    class a implements Callback {
        final /* synthetic */ jf0.b a;
        final /* synthetic */ Request b;

        a(jf0.b bVar, Request request) {
            this.a = bVar;
            this.b = request;
        }

        public void onFailure(Call call, IOException iOException) {
            i1.c(r0.this.f, iOException, "Exception when fetching flags", new Object[0]);
            this.a.onError(new LDFailure("Exception while fetching flags", iOException, LDFailure.a.NETWORK_FAILURE));
        }

        public void onResponse(Call call, Response response) {
            String strString = MMEConstants.EMPTY;
            try {
                try {
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody != null) {
                        strString = responseBodyBody.string();
                    }
                    if (response.isSuccessful()) {
                        r0.this.f.a(strString);
                        r0.this.f.c("Cache hit count: {} Cache network Count: {}", Integer.valueOf(r0.this.e.cache().hitCount()), Integer.valueOf(r0.this.e.cache().networkCount()));
                        r0.this.f.b("Cache response: {}", response.cacheResponse());
                        r0.this.f.b("Network response: {}", response.networkResponse());
                        this.a.onSuccess(strString);
                        response.close();
                        return;
                    }
                    if (response.code() == 400) {
                        r0.this.f.e("Received 400 response when fetching flag values. Please check recommended ProGuard settings");
                    }
                    this.a.onError(new LDInvalidResponseCodeFailure("Unexpected response when retrieving Feature Flags: " + response + " using url: " + this.b.url() + " with body: " + strString, response.code(), true));
                    response.close();
                } catch (Exception e) {
                    i1.c(r0.this.f, e, "Exception when handling response for url: {} with body: {}", this.b.url(), MMEConstants.EMPTY);
                    this.a.onError(new LDFailure("Exception while handling flag fetch response", e, LDFailure.a.INVALID_RESPONSE_BODY));
                    if (response != null) {
                        response.close();
                    }
                }
            } catch (Throwable th) {
                if (response != null) {
                    response.close();
                }
                throw th;
            }
        }
    }

    r0(jf0.c cVar) {
        this.a = cVar.i().b();
        this.b = cVar.j();
        this.c = cVar.g().d();
        nf0.d dVarE = i1.e(cVar);
        this.d = dVarE;
        ff0.c cVarA = cVar.a();
        this.f = cVarA;
        File file = new File(s.o(cVar).s().g(), "com.launchdarkly.http-cache");
        cVarA.b("Using cache at: {}", file.getAbsolutePath());
        this.e = dVarE.g().cache(new Cache(file, 500000L)).connectionPool(new ConnectionPool(0, 1L, TimeUnit.MILLISECONDS)).retryOnConnectionFailure(true).build();
    }

    private Request f(LDContext lDContext) throws IOException {
        URI uriA = nf0.c.a(nf0.c.a(this.a, "/msdk/evalx/contexts"), i1.h(lDContext));
        if (this.b) {
            uriA = URI.create(uriA.toString() + "?withReasons=true");
        }
        this.f.b("Attempting to fetch Feature flags using uri: {}", uriA);
        Request.Builder builderHeaders = new Request.Builder().url(uriA.toURL()).headers(this.d.f().build());
        return builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
    }

    private Request i(LDContext lDContext) throws IOException {
        URI uriA = nf0.c.a(this.a, "/msdk/evalx/context");
        if (this.b) {
            uriA = URI.create(uriA.toString() + "?withReasons=true");
        }
        this.f.b("Attempting to report user using uri: {}", uriA);
        Request.Builder builderMethod = new Request.Builder().url(uriA.toURL()).headers(this.d.f().build()).method("REPORT", RequestBody.create(com.launchdarkly.sdk.json.d.b(lDContext), c1.t));
        return builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        nf0.d.e(this.e);
    }

    @Override // com.launchdarkly.sdk.android.m0
    public synchronized void k0(LDContext lDContext, jf0.b<String> bVar) {
        try {
            if (lDContext != null) {
                try {
                    Request requestI = this.c ? i(lDContext) : f(lDContext);
                    this.f.b("Polling for flag data: {}", requestI.url());
                    OkHttpClient okHttpClient = this.e;
                    (okHttpClient == null ? okHttpClient.newCall(requestI) : OkHttp3Instrumentation.newCall(okHttpClient, requestI)).enqueue(new a(bVar, requestI));
                } catch (IOException e) {
                    i1.c(this.f, e, "Unexpected error in constructing request", new Object[0]);
                    bVar.onError(new LDFailure("Exception while fetching flags", e, LDFailure.a.UNKNOWN_ERROR));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
