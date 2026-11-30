package org.chromium.net.impl;

import android.net.Network;
import android.net.http.HttpEngine;
import android.net.http.UrlRequest;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
class i extends f0 {
    private final HttpEngine a;
    private final Map<org.chromium.net.f0.a, d2> b = Collections.synchronizedMap(new HashMap());

    public i(HttpEngine httpEngine) {
        this.a = httpEngine;
    }

    public static /* synthetic */ void h(d2 d2Var, org.chromium.net.f0 f0Var) {
        try {
            d2Var.b(f0Var);
        } catch (Exception e) {
            LogInstrumentation.e("HttpEngineWrapper", "Exception thrown from observation task", e);
        }
    }

    private Network i(long j) {
        if (j == -1) {
            return null;
        }
        return Network.fromNetworkHandle(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ URLConnection j(URL url) throws IOException {
        return this.a.openConnection(url);
    }

    @Override // org.chromium.net.e
    public URLStreamHandlerFactory a() {
        return this.a.createUrlStreamHandlerFactory();
    }

    @Override // org.chromium.net.i, org.chromium.net.e
    public /* bridge */ /* synthetic */ org.chromium.net.j0.a b(String str, org.chromium.net.j0.b bVar, Executor executor) {
        return super.b(str, bVar, executor);
    }

    @Override // org.chromium.net.e
    public URLConnection c(final URL url) throws IOException {
        return (URLConnection) q0.a(new q0.a() { // from class: org.chromium.net.impl.h
            @Override // org.chromium.net.impl.q0.a
            public final Object run() {
                return this.a.j(url);
            }
        }, IOException.class);
    }

    @Override // org.chromium.net.i
    public URLConnection e(URL url, Proxy proxy) throws IOException {
        if (proxy.type() != Proxy.Type.DIRECT) {
            throw new UnsupportedOperationException();
        }
        String protocol = url.getProtocol();
        if (Constants.HTTP_SCHEME.equals(protocol) || Constants.HTTPS_SCHEME.equals(protocol)) {
            return c(url);
        }
        throw new UnsupportedOperationException("Unexpected protocol:" + protocol);
    }

    @Override // org.chromium.net.impl.f0
    public org.chromium.net.k f(String str, org.chromium.net.j0.b bVar, Executor executor, int i, Collection<Object> collection, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5, int i3, org.chromium.net.f0.a aVar, int i4, long j, String str2, ArrayList<Map.Entry<String, String>> arrayList, org.chromium.net.h0 h0Var, Executor executor2, byte[] bArr, ByteBuffer byteBuffer, String str3) {
        v vVar = new v(bVar);
        UrlRequest.Builder builderNewUrlRequestBuilder = this.a.newUrlRequestBuilder(str, executor, vVar);
        builderNewUrlRequestBuilder.setPriority(i);
        if (z) {
            builderNewUrlRequestBuilder.setCacheDisabled(z);
        }
        if (z3) {
            builderNewUrlRequestBuilder.setDirectExecutorAllowed(z3);
        }
        if (z4) {
            builderNewUrlRequestBuilder.setTrafficStatsTag(i2);
        }
        if (z5) {
            builderNewUrlRequestBuilder.setTrafficStatsTag(i3);
        }
        builderNewUrlRequestBuilder.bindToNetwork(i(j));
        builderNewUrlRequestBuilder.setHttpMethod(str2);
        for (Map.Entry<String, String> entry : arrayList) {
            builderNewUrlRequestBuilder.addHeader(entry.getKey(), entry.getValue());
        }
        if (h0Var != null) {
            builderNewUrlRequestBuilder.setUploadDataProvider(new q(h0Var), executor2);
        }
        return w.e(builderNewUrlRequestBuilder.build(), vVar, this, str, collection, aVar);
    }

    void k(final org.chromium.net.f0 f0Var, d2 d2Var) {
        ArrayList<d2> arrayList = new ArrayList();
        synchronized (this.b) {
            arrayList.addAll(this.b.values());
        }
        if (d2Var != null) {
            arrayList.add(d2Var);
        }
        for (final d2 d2Var2 : arrayList) {
            try {
                d2Var2.a().execute(new Runnable() { // from class: org.chromium.net.impl.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        i.h(d2Var2, f0Var);
                    }
                });
            } catch (RejectedExecutionException e) {
                LogInstrumentation.e("HttpEngineWrapper", "Exception posting task to executor", e);
            }
        }
    }
}
