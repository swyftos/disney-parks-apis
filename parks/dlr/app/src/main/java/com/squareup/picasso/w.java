package com.squareup.picasso;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.snap.camerakit.internal.n36;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/squareup/picasso/w;", "Lcom/squareup/picasso/j;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/monitor/j;", "speedTracker", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/monitor/j;)V", "Lokhttp3/Request;", "request", "Lokhttp3/Response;", "a", "(Lokhttp3/Request;)Lokhttp3/Response;", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "client", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@Instrumented
public final class w implements j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private OkHttpClient client;

    @Inject
    public w(@NotNull Context context, @NotNull com.disney.wdpro.park.monitor.j speedTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(speedTracker, "speedTracker");
        File fileF = k0.f(context);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Intrinsics.checkNotNull(fileF);
        this.client = builder.cache(new Cache(fileF, k0.a(fileF))).eventListener(x.b(speedTracker)).build();
    }

    @Override // com.squareup.picasso.j
    @NotNull
    public Response a(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        OkHttpClient okHttpClient = this.client;
        return (okHttpClient == null ? okHttpClient.newCall(request) : OkHttp3Instrumentation.newCall(okHttpClient, request)).execute();
    }
}
