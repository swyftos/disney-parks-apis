package tg;

import ah.h;
import android.util.Log;
import com.bumptech.glide.j;
import com.bumptech.glide.load.data.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import ph.c;
import ph.k;
import ug.e;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a implements d<InputStream>, Callback {
    private final Call.Factory a;
    private final h b;
    private InputStream c;
    private ResponseBody d;
    private d.a<? super InputStream> e;
    private volatile Call f;

    public a(Call.Factory factory, h hVar) {
        this.a = factory;
        this.b = hVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        try {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        ResponseBody responseBody = this.d;
        if (responseBody != null) {
            responseBody.close();
        }
        this.e = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public ug.a c() {
        return ug.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        Call call = this.f;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void d(j jVar, d.a<? super InputStream> aVar) {
        Request.Builder builderUrl = new Request.Builder().url(this.b.h());
        for (Map.Entry<String, String> entry : this.b.e().entrySet()) {
            builderUrl.addHeader(entry.getKey(), entry.getValue());
        }
        Request requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
        this.e = aVar;
        OkHttpClient okHttpClient = this.a;
        this.f = !(okHttpClient instanceof OkHttpClient) ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
        this.f.enqueue(this);
    }

    public void onFailure(Call call, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            LogInstrumentation.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.e.f(iOException);
    }

    public void onResponse(Call call, Response response) {
        this.d = response.body();
        if (!response.isSuccessful()) {
            this.e.f(new e(response.message(), response.code()));
            return;
        }
        InputStream inputStreamB = c.b(this.d.byteStream(), ((ResponseBody) k.e(this.d)).contentLength());
        this.c = inputStreamB;
        this.e.e(inputStreamB);
    }
}
