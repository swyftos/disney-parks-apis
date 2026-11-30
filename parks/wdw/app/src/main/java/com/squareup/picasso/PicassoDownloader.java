package com.squareup.picasso;

import android.content.Context;
import com.disney.wdpro.park.monitor.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.snap.camerakit.internal.n36;
import java.io.File;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/squareup/picasso/PicassoDownloader;", "Lcom/squareup/picasso/Downloader;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/monitor/j;", "speedTracker", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/monitor/j;)V", "", "shutdown", "()V", "Lokhttp3/Request;", "request", "Lokhttp3/Response;", "load", "(Lokhttp3/Request;)Lokhttp3/Response;", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/OkHttpClient;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@Instrumented
public final class PicassoDownloader implements Downloader {
    public static final int $stable = 8;

    @NotNull
    private OkHttpClient client;

    @Inject
    public PicassoDownloader(@NotNull Context context, @NotNull j speedTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(speedTracker, "speedTracker");
        File fileCreateDefaultCacheDir = Utils.createDefaultCacheDir(context);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Intrinsics.checkNotNull(fileCreateDefaultCacheDir);
        this.client = builder.cache(new okhttp3.Cache(fileCreateDefaultCacheDir, Utils.calculateDiskCacheSize(fileCreateDefaultCacheDir))).eventListener(PicassoDownloaderKt.eventListener(speedTracker)).build();
    }

    @Override // com.squareup.picasso.Downloader
    @NotNull
    public Response load(@NotNull okhttp3.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        OkHttpClient okHttpClient = this.client;
        return (okHttpClient == null ? okHttpClient.newCall(request) : OkHttp3Instrumentation.newCall(okHttpClient, request)).execute();
    }

    @Override // com.squareup.picasso.Downloader
    public void shutdown() {
        try {
            okhttp3.Cache cache = this.client.cache();
            if (cache != null) {
                cache.close();
            }
        } catch (IOException unused) {
        }
    }
}
