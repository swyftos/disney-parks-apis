package com.baidu.mapapi.http;

import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class AsyncHttpClient {
    private int a = androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
    private int b = androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
    private ExecutorService c = Executors.newCachedThreadPool();

    class a extends b {
        final /* synthetic */ HttpClient.ProtoResultCallback a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HttpClient.ProtoResultCallback protoResultCallback, String str) {
            super(null);
            this.a = protoResultCallback;
            this.b = str;
        }

        @Override // com.baidu.mapapi.http.AsyncHttpClient.b
        public void a() throws Throwable {
            HttpClient httpClient = new HttpClient(HttpManager.HTTP_GET, this.a);
            httpClient.setMaxTimeOut(AsyncHttpClient.this.a);
            httpClient.setReadTimeOut(AsyncHttpClient.this.b);
            httpClient.request(this.b);
        }
    }

    private static abstract class b implements Runnable {
        private b() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public void run() {
            a();
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public void get(String str, HttpClient.ProtoResultCallback protoResultCallback) {
        if (str == null) {
            throw new IllegalArgumentException("URI cannot be null");
        }
        this.c.submit(new a(protoResultCallback, str));
    }

    protected boolean isAuthorized() {
        int iPermissionCheck = PermissionCheck.permissionCheck();
        return iPermissionCheck == 0 || iPermissionCheck == 602 || iPermissionCheck == 601;
    }
}
