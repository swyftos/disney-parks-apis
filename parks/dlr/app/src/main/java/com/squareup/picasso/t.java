package com.squareup.picasso;

import android.net.NetworkInfo;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import okhttp3.CacheControl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.q0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class t extends d0 {
    private final j a;
    private final f0 b;

    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    static final class b extends IOException {
        final int a;
        final int b;

        b(int i, int i2) {
            super("HTTP " + i);
            this.a = i;
            this.b = i2;
        }
    }

    t(j jVar, f0 f0Var) {
        this.a = jVar;
        this.b = f0Var;
    }

    private static Request a(b0 b0Var, int i) {
        CacheControl cacheControlBuild;
        if (i == 0) {
            cacheControlBuild = null;
        } else if (s.isOfflineOnly(i)) {
            cacheControlBuild = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!s.shouldReadFromDiskCache(i)) {
                builder.noCache();
            }
            if (!s.shouldWriteToDiskCache(i)) {
                builder.noStore();
            }
            cacheControlBuild = builder.build();
        }
        Request.Builder builderUrl = new Request.Builder().url(b0Var.d.toString());
        if (cacheControlBuild != null) {
            builderUrl.cacheControl(cacheControlBuild);
        }
        return builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
    }

    @Override // com.squareup.picasso.d0
    public boolean canHandleRequest(b0 b0Var) {
        String scheme = b0Var.d.getScheme();
        return Constants.HTTP_SCHEME.equals(scheme) || Constants.HTTPS_SCHEME.equals(scheme);
    }

    @Override // com.squareup.picasso.d0
    int getRetryCount() {
        return 2;
    }

    @Override // com.squareup.picasso.d0
    public d0.a load(b0 b0Var, int i) throws IOException {
        Response responseA = this.a.a(a(b0Var, i));
        ResponseBody responseBodyBody = responseA.body();
        if (!responseA.isSuccessful()) {
            responseBodyBody.close();
            throw new b(responseA.code(), b0Var.c);
        }
        v.e eVar = responseA.cacheResponse() == null ? v.e.NETWORK : v.e.DISK;
        if (eVar == v.e.DISK && responseBodyBody.contentLength() == 0) {
            responseBodyBody.close();
            throw new a("Received response with 0 content-length header.");
        }
        if (eVar == v.e.NETWORK && responseBodyBody.contentLength() > 0) {
            this.b.f(responseBodyBody.contentLength());
        }
        return new d0.a((q0) responseBodyBody.source(), eVar);
    }

    @Override // com.squareup.picasso.d0
    boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.d0
    boolean supportsReplay() {
        return true;
    }
}
