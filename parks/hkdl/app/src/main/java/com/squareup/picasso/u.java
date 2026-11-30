package com.squareup.picasso;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.File;
import java.io.IOException;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public final class u implements j {
    final Call.Factory a;
    private final Cache b;
    private boolean c;

    public u(Context context) {
        this(k0.f(context));
    }

    @Override // com.squareup.picasso.j
    public Response a(Request request) throws IOException {
        OkHttpClient okHttpClient = this.a;
        return (!(okHttpClient instanceof OkHttpClient) ? okHttpClient.newCall(request) : OkHttp3Instrumentation.newCall(okHttpClient, request)).execute();
    }

    public u(File file) {
        this(file, k0.a(file));
    }

    public u(File file, long j) {
        this(new OkHttpClient.Builder().cache(new Cache(file, j)).build());
        this.c = false;
    }

    public u(OkHttpClient okHttpClient) {
        this.c = true;
        this.a = okHttpClient;
        this.b = okHttpClient.cache();
    }
}
