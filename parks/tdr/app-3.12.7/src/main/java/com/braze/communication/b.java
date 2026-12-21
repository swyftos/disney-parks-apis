package com.braze.communication;

import Ia.k;
import Ua.C1878d;
import android.net.TrafficStats;
import com.braze.support.BrazeLogger;
import com.braze.support.q;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p144kotlin.collections.M;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f23738b = (int) TimeUnit.SECONDS.toMillis(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23739a;

    public b(int i10) {
        this.f23739a = i10;
    }

    public final d a(final com.braze.requests.util.d requestTarget, HashMap requestHeaders, JSONObject payload) {
        C4448t.f(requestTarget, "requestTarget");
        C4448t.f(requestHeaders, "requestHeaders");
        C4448t.f(payload, "payload");
        TrafficStats.setThreadStatsTag(1337);
        URL url = requestTarget.f24556c;
        Map mapH = M.h();
        int responseCode = -1;
        try {
            HttpURLConnection httpURLConnectionA = a(url, payload, requestHeaders);
            responseCode = httpURLConnectionA.getResponseCode();
            Map<String, List<String>> headerFields = httpURLConnectionA.getHeaderFields();
            C4448t.e(headerFields, "getHeaderFields(...)");
            mapH = q.a(headerFields);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.a(httpURLConnectionA), C1878d.UTF_8), 8192);
            try {
                String strC = k.c(bufferedReader);
                Ia.b.a(bufferedReader, null);
                return new d(responseCode, mapH, new JSONObject(strC));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: C2.a
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.b.a(requestTarget);
                }
            }, 4, (Object) null);
            return new d(responseCode, mapH, 4);
        }
    }

    public static final String a(com.braze.requests.util.d dVar) {
        return "Failed request to [" + dVar + "]";
    }

    public final HttpURLConnection a(URL url, JSONObject payload, HashMap headers) throws IOException {
        C4448t.f(url, "url");
        C4448t.f(payload, "payload");
        C4448t.f(headers, "headers");
        String string = payload.toString();
        C4448t.e(string, "toString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        C4448t.e(charsetForName, "forName(...)");
        byte[] bytes = string.getBytes(charsetForName);
        C4448t.e(bytes, "getBytes(...)");
        HttpURLConnection httpURLConnectionA = g.f23785a.a(url);
        for (Map.Entry entry : headers.entrySet()) {
            httpURLConnectionA.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnectionA.setConnectTimeout(f23738b);
        httpURLConnectionA.setReadTimeout(this.f23739a);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setInstanceFollowRedirects(false);
        httpURLConnectionA.setRequestMethod("POST");
        httpURLConnectionA.setDoOutput(true);
        httpURLConnectionA.setFixedLengthStreamingMode(bytes.length);
        OutputStream outputStream = httpURLConnectionA.getOutputStream();
        try {
            outputStream.write(bytes);
            G g10 = G.f62060a;
            Ia.b.a(outputStream, null);
            return httpURLConnectionA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(outputStream, th);
                throw th2;
            }
        }
    }
}
