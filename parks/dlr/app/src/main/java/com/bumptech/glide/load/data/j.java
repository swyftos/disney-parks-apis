package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class j implements d<InputStream> {
    static final b g = new a();
    private final dh.g a;
    private final int b;
    private final b c;
    private HttpURLConnection d;
    private InputStream e;
    private volatile boolean f;

    @Instrumented
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
        }
    }

    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(dh.g gVar, int i) {
        this(gVar, i, g);
    }

    private HttpURLConnection e(URL url, Map<String, String> map) throws xg.e {
        try {
            HttpURLConnection httpURLConnectionA = this.c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.b);
            httpURLConnectionA.setReadTimeout(this.b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e) {
            throw new xg.e("URL.openConnection threw", 0, e);
        }
    }

    private static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            LogInstrumentation.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws xg.e {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.e = sh.c.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    LogInstrumentation.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.e = httpURLConnection.getInputStream();
            }
            return this.e;
        } catch (IOException e) {
            throw new xg.e("Failed to obtain InputStream", f(httpURLConnection), e);
        }
    }

    private static boolean h(int i) {
        return i / 100 == 2;
    }

    private static boolean i(int i) {
        return i / 100 == 3;
    }

    private InputStream j(URL url, int i, URL url2, Map<String, String> map) throws xg.e {
        if (i >= 5) {
            throw new xg.e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new xg.e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionE = e(url, map);
        this.d = httpURLConnectionE;
        try {
            httpURLConnectionE.connect();
            this.e = this.d.getInputStream();
            if (this.f) {
                return null;
            }
            int iF = f(this.d);
            if (h(iF)) {
                return g(this.d);
            }
            if (!i(iF)) {
                if (iF == -1) {
                    throw new xg.e(iF);
                }
                try {
                    throw new xg.e(this.d.getResponseMessage(), iF);
                } catch (IOException e) {
                    throw new xg.e("Failed to get a response message", iF, e);
                }
            }
            String headerField = this.d.getHeaderField(com.disney.wdpro.analytics.f.ACTION_TRACK_LOCATION);
            if (TextUtils.isEmpty(headerField)) {
                throw new xg.e("Received empty or null redirect url", iF);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new xg.e("Bad redirect url: " + headerField, iF, e2);
            }
        } catch (IOException e3) {
            throw new xg.e("Failed to connect or obtain data", f(this.d), e3);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public xg.a c() {
        return xg.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public void d(com.bumptech.glide.g gVar, d.a<? super InputStream> aVar) {
        long jB = sh.g.b();
        try {
            aVar.e(j(this.a.i(), 0, null, this.a.e()));
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                LogInstrumentation.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            aVar.f(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                LogInstrumentation.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + sh.g.a(jB));
            }
        }
    }

    j(dh.g gVar, int i, b bVar) {
        this.a = gVar;
        this.b = i;
        this.c = bVar;
    }
}
