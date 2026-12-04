package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: HttpUrlFetcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements d<InputStream> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f15653g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D3.h f15654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f15656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HttpURLConnection f15657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f15658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f15659f;

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(D3.h hVar, int i5) {
        this(hVar, i5, f15653g);
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionA = this.f15656c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f15655b);
            httpURLConnectionA.setReadTimeout(this.f15655b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e5) {
            throw new HttpException("URL.openConnection threw", 0, e5);
        }
    }

    private static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e5) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e5);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f15658e = R3.c.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f15658e = httpURLConnection.getInputStream();
            }
            return this.f15658e;
        } catch (IOException e5) {
            throw new HttpException("Failed to obtain InputStream", f(httpURLConnection), e5);
        }
    }

    private static boolean h(int i5) {
        return i5 / 100 == 2;
    }

    private static boolean i(int i5) {
        return i5 / 100 == 3;
    }

    private InputStream j(URL url, int i5, URL url2, Map<String, String> map) throws HttpException {
        if (i5 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.f15657d = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.f15658e = this.f15657d.getInputStream();
            if (this.f15659f) {
                return null;
            }
            int iF = f(this.f15657d);
            if (h(iF)) {
                return g(this.f15657d);
            }
            if (!i(iF)) {
                if (iF == -1) {
                    throw new HttpException(iF);
                }
                try {
                    throw new HttpException(this.f15657d.getResponseMessage(), iF);
                } catch (IOException e5) {
                    throw new HttpException("Failed to get a response message", iF, e5);
                }
            }
            String headerField = this.f15657d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iF);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i5 + 1, url, map);
            } catch (MalformedURLException e6) {
                throw new HttpException("Bad redirect url: " + headerField, iF, e6);
            }
        } catch (IOException e7) {
            throw new HttpException("Failed to connect or obtain data", f(this.f15657d), e7);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f15658e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f15657d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f15657d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f15659f = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public p116x3.a d() {
        return p116x3.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(com.bumptech.glide.h hVar, d.a<? super InputStream> aVar) {
        long jB = R3.g.b();
        try {
            aVar.f(j(this.f15654a.h(), 0, null, this.f15654a.e()));
        } catch (IOException e5) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e5);
            }
            aVar.c(e5);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + R3.g.a(jB));
            }
        }
    }

    j(D3.h hVar, int i5, b bVar) {
        this.f15654a = hVar;
        this.f15655b = i5;
        this.f15656c = bVar;
    }
}
