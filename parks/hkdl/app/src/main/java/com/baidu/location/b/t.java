package com.baidu.location.b;

import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Authenticator;
import okhttp3.Credentials;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Instrumented
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Lock f11518a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OkHttpClient f11519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11520c = null;

    @Instrumented
    class a implements Authenticator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11522b;

        a(String str, String str2) {
            this.f11521a = str;
            this.f11522b = str2;
        }

        public Request authenticate(Route route, Response response) {
            Request.Builder builderHeader = response.request().newBuilder().header("Proxy-Authorization", Credentials.basic(this.f11521a, this.f11522b));
            return builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader);
        }
    }

    public interface b {
        void a(int i6, String str);

        void a(int i6, String str, byte[] bArr);
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final t f11524a = new t();
    }

    t() {
        b();
    }

    public static t a() {
        return c.f11524a;
    }

    private synchronized void b() {
        try {
            if (this.f11519b == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                try {
                    String str = com.baidu.location.e.i.m0;
                    int i6 = com.baidu.location.e.i.n0;
                    if (!TextUtils.isEmpty(str) && i6 != -1) {
                        builder.proxy(new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(str, i6)));
                        String str2 = com.baidu.location.e.i.o0;
                        String str3 = com.baidu.location.e.i.p0;
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            builder.authenticator(new a(str2, str3));
                        }
                    }
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    this.f11519b = builder.connectTimeout(12000L, timeUnit).readTimeout(12000L, timeUnit).writeTimeout(12000L, timeUnit).dns(n.a().c()).build();
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Request.Builder c() {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        String str = com.baidu.location.e.i.J;
        if (str != null) {
            builder.addHeader("bd-loc-android", str);
        }
        return builder;
    }

    private RequestBody a(Map<String, Object> map) {
        f11518a.lock();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("&");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        MediaType mediaType = MediaType.parse("application/json;charset=UTF-8");
        String string = sb.toString();
        f11518a.unlock();
        return RequestBody.create(mediaType, string);
    }

    public void a(String str) {
        this.f11520c = str;
    }

    public void a(Map<String, Object> map, String str, b bVar) {
        StringBuilder sb;
        int iCode;
        String strMessage;
        try {
            RequestBody requestBodyA = a(map);
            Request.Builder builderC = c();
            String str2 = this.f11520c;
            if (str2 != null) {
                builderC.addHeader("alwd", str2);
            }
            Request.Builder builderPost = builderC.url(str).post(requestBodyA);
            Request requestBuild = builderPost == null ? builderPost.build() : OkHttp3Instrumentation.build(builderPost);
            OkHttpClient okHttpClient = this.f11519b;
            Response responseExecute = (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
            if (!responseExecute.isSuccessful()) {
                iCode = responseExecute.code();
                strMessage = responseExecute.message();
            } else if (responseExecute.body() != null) {
                bVar.a(200, responseExecute.body().string(), new byte[1]);
                return;
            } else {
                strMessage = responseExecute.message();
                iCode = 400;
            }
            bVar.a(iCode, strMessage);
        } catch (IOException e7) {
            e = e7;
            e.printStackTrace();
            if (bVar != null) {
                sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                bVar.a(-100, sb.toString());
            }
        } catch (Exception e8) {
            e = e8;
            if (bVar != null) {
                sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                bVar.a(-100, sb.toString());
            }
        }
    }
}
