package com.disney.wdpro.media_player_lib.cache.http;

import android.text.TextUtils;
import com.disney.wdpro.media_player_lib.cache.headers.HeaderInjector;
import com.disney.wdpro.media_player_lib.cache.sourcestorage.SourceInfoStorage;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.common.net.HttpHeaders;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HttpUrlSource implements Source {
    private HttpURLConnection connection;
    private final HeaderInjector headerInjector;
    private InputStream inputStream;
    private SourceInfo sourceInfo;
    private final SourceInfoStorage sourceInfoStorage;

    public HttpUrlSource(HttpUrlSource httpUrlSource) {
        this.sourceInfo = httpUrlSource.sourceInfo;
        this.sourceInfoStorage = httpUrlSource.sourceInfoStorage;
        this.headerInjector = httpUrlSource.headerInjector;
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage, HeaderInjector headerInjector) {
        this.sourceInfoStorage = (SourceInfoStorage) Preconditions.checkNotNull(sourceInfoStorage);
        this.headerInjector = (HeaderInjector) Preconditions.checkNotNull(headerInjector);
        SourceInfo sourceInfo = sourceInfoStorage.get(str);
        this.sourceInfo = sourceInfo == null ? new SourceInfo(str, -2147483648L, ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008b  */
    private void fetchContentInfo() throws Throwable {
        HttpURLConnection httpURLConnectionOpenConnection;
        Logger.debug("Read content info from " + this.sourceInfo.url);
        InputStream inputStream = null;
        try {
            httpURLConnectionOpenConnection = openConnection(0L, 10000);
            try {
                try {
                    long contentLength = getContentLength(httpURLConnectionOpenConnection);
                    String contentType = httpURLConnectionOpenConnection.getContentType();
                    inputStream = httpURLConnectionOpenConnection.getInputStream();
                    SourceInfo sourceInfo = new SourceInfo(this.sourceInfo.url, contentLength, contentType);
                    this.sourceInfo = sourceInfo;
                    this.sourceInfoStorage.put(sourceInfo.url, sourceInfo);
                    Logger.debug("Source info fetched: " + this.sourceInfo);
                    ProxyCacheUtils.close(inputStream);
                    httpURLConnectionOpenConnection.disconnect();
                } catch (IOException unused) {
                    Logger.error("Error fetching info from " + this.sourceInfo.url);
                    ProxyCacheUtils.close(inputStream);
                    if (httpURLConnectionOpenConnection != null) {
                        httpURLConnectionOpenConnection.disconnect();
                    }
                }
            } catch (Throwable th) {
                th = th;
                ProxyCacheUtils.close(inputStream);
                if (httpURLConnectionOpenConnection != null) {
                    httpURLConnectionOpenConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnectionOpenConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionOpenConnection = null;
            ProxyCacheUtils.close(inputStream);
            if (httpURLConnectionOpenConnection != null) {
                httpURLConnectionOpenConnection.disconnect();
            }
            throw th;
        }
    }

    private long getContentLength(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(HttpHeaders.CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    private void injectCustomHeaders(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry entry : this.headerInjector.addHeaders(str).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    private HttpURLConnection openConnection(long j, int i) throws ProxyCacheException, IOException {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.sourceInfo.url;
        int i2 = 0;
        do {
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(headerField);
            Logger.debug(sb.toString());
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(headerField).openConnection());
            injectCustomHeaders(httpURLConnection, headerField);
            if (j > 0) {
                httpURLConnection.setRequestProperty(HttpHeaders.RANGE, "bytes=" + j + Constants.STRIP_LINE);
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    private long readSourceAvailableBytes(HttpURLConnection httpURLConnection, long j, int i) {
        long contentLength = getContentLength(httpURLConnection);
        if (i == 200) {
            return contentLength;
        }
        return i == 206 ? contentLength + j : this.sourceInfo.length;
    }

    @Override // com.disney.wdpro.media_player_lib.cache.http.Source
    public void close() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
                Logger.error("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue.");
            } catch (IllegalArgumentException | NullPointerException e) {
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public synchronized String getMime() {
        try {
            if (TextUtils.isEmpty(this.sourceInfo.mime)) {
                fetchContentInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.sourceInfo.mime;
    }

    public String getUrl() {
        return this.sourceInfo.url;
    }

    @Override // com.disney.wdpro.media_player_lib.cache.http.Source
    public synchronized long length() {
        try {
            if (this.sourceInfo.length == -2147483648L) {
                fetchContentInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.sourceInfo.length;
    }

    @Override // com.disney.wdpro.media_player_lib.cache.http.Source
    public void open(long j) throws ProxyCacheException {
        try {
            HttpURLConnection httpURLConnectionOpenConnection = openConnection(j, -1);
            this.connection = httpURLConnectionOpenConnection;
            String contentType = httpURLConnectionOpenConnection.getContentType();
            this.inputStream = new BufferedInputStream(this.connection.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.connection;
            SourceInfo sourceInfo = new SourceInfo(this.sourceInfo.url, readSourceAvailableBytes(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.sourceInfo = sourceInfo;
            this.sourceInfoStorage.put(sourceInfo.url, sourceInfo);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.sourceInfo.url + " with offset " + j, e);
        }
    }

    @Override // com.disney.wdpro.media_player_lib.cache.http.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.inputStream;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.sourceInfo.url + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url, e2);
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.sourceInfo + "}";
    }
}
