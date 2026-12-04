package com.braze.communication;

import Ia.k;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.jvm.internal.t;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f14260b = (int) TimeUnit.SECONDS.toMillis(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14261a;

    public b(int i5) {
        this.f14261a = i5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final d a(final com.braze.requests.util.d dVar, HashMap map, JSONObject jSONObject) throws NoWhenBranchMatchedException {
        t.f(dVar, "requestTarget");
        t.f(map, "requestHeaders");
        t.f(jSONObject, "payload");
        TrafficStats.setThreadStatsTag(1337);
        URL url = dVar.f15078c;
        Map mapH = M.h();
        int responseCode = -1;
        try {
            HttpURLConnection httpURLConnectionA = a(url, jSONObject, map);
            responseCode = httpURLConnectionA.getResponseCode();
            Map<String, List<String>> headerFields = httpURLConnectionA.getHeaderFields();
            t.e(headerFields, "getHeaderFields(...)");
            mapH = q.a(headerFields);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.a(httpURLConnectionA), Ua.d.b), 8192);
            try {
                String strC = k.c(bufferedReader);
                Ia.b.a(bufferedReader, (Throwable) null);
                return new d(responseCode, mapH, new JSONObject(strC));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: D2.a
                public final Object invoke() {
                    return com.braze.communication.b.a(dVar);
                }
            }, 4, (Object) null);
            return new d(responseCode, mapH, 4);
        }
    }

    public static final String a(com.braze.requests.util.d dVar) {
        return "Failed request to [" + dVar + "]";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HttpURLConnection a(URL url, JSONObject jSONObject, HashMap map) throws NoWhenBranchMatchedException, IOException {
        t.f(url, "url");
        t.f(jSONObject, "payload");
        t.f(map, "headers");
        String string = jSONObject.toString();
        t.e(string, "toString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        t.e(charsetForName, "forName(...)");
        byte[] bytes = string.getBytes(charsetForName);
        t.e(bytes, "getBytes(...)");
        HttpURLConnection httpURLConnectionA = g.f14307a.a(url);
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnectionA.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnectionA.setConnectTimeout(f14260b);
        httpURLConnectionA.setReadTimeout(this.f14261a);
        httpURLConnectionA.setUseCaches(false);
        httpURLConnectionA.setInstanceFollowRedirects(false);
        httpURLConnectionA.setRequestMethod("POST");
        httpURLConnectionA.setDoOutput(true);
        httpURLConnectionA.setFixedLengthStreamingMode(bytes.length);
        OutputStream outputStream = httpURLConnectionA.getOutputStream();
        try {
            outputStream.write(bytes);
            G g5 = G.a;
            Ia.b.a(outputStream, (Throwable) null);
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
