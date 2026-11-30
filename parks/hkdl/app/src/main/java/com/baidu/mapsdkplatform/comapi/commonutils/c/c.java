package com.baidu.mapsdkplatform.comapi.commonutils.c;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class c {
    private d d;
    private int b = 1;
    private List<com.baidu.mapsdkplatform.comapi.commonutils.c.b> c = new LinkedList();
    private ExecutorService a = Executors.newCachedThreadPool();

    private class b implements InterfaceC0096c {
        private File a;

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.c.c.InterfaceC0096c
        public void a(com.baidu.mapsdkplatform.comapi.commonutils.c.b bVar) {
            if (c.this.c == null || c.this.c.size() == 0 || bVar == null || !bVar.a() || c.this.c == null) {
                return;
            }
            c.this.c.remove(bVar);
            if (c.this.c.size() == 0) {
                c.this.d.a(this.a);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.c.c.InterfaceC0096c
        public void b(com.baidu.mapsdkplatform.comapi.commonutils.c.b bVar) {
            if (c.this.c == null || c.this.c.size() == 0 || bVar == null) {
                return;
            }
            c.this.c.clear();
            if (c.this.d != null) {
                c.this.d.a();
            }
        }

        private b(File file) {
            this.a = file;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.c.c$c, reason: collision with other inner class name */
    public interface InterfaceC0096c {
        void a(com.baidu.mapsdkplatform.comapi.commonutils.c.b bVar);

        void b(com.baidu.mapsdkplatform.comapi.commonutils.c.b bVar);
    }

    public interface d {
        void a();

        void a(File file);
    }

    static class e implements HostnameVerifier {
        e() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public void a(String str, String str2, String str3, int i, d dVar) {
        if (i <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        this.b = i;
        this.d = dVar;
        a(str, str2, str3);
    }

    private void a(String str, String str2, String str3) {
        String headerField;
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            HttpURLConnection httpURLConnectionA = a(str);
            if (httpURLConnectionA != null) {
                try {
                    if (httpURLConnectionA.getResponseCode() == 200) {
                        int contentLength = httpURLConnectionA.getContentLength();
                        if (contentLength > 0) {
                            if (str3 != null || ((headerField = httpURLConnectionA.getHeaderField("Content-Disposition")) != null && headerField.length() != 0 && (str3 = URLDecoder.decode(headerField.substring(headerField.indexOf("filename=") + 9), "UTF-8")) != null && str3.length() != 0)) {
                                File file2 = new File(file, str3);
                                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                                randomAccessFile.setLength(contentLength);
                                randomAccessFile.close();
                                httpURLConnectionA.disconnect();
                                int i = this.b;
                                int i2 = contentLength % i;
                                int i3 = contentLength / i;
                                if (i2 != 0) {
                                    i3++;
                                }
                                a(str, file2, i3, contentLength);
                                return;
                            }
                            return;
                        }
                        throw new RuntimeException("unKnow file length");
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            throw new RuntimeException("server no response.");
        }
    }

    private void a(String str, File file, int i, int i2) {
        if (TextUtils.isEmpty(str) || file == null || i <= 0 || i2 <= 0) {
            return;
        }
        int i3 = 0;
        while (i3 < this.b) {
            int i4 = i3 + 1;
            com.baidu.mapsdkplatform.comapi.commonutils.c.a aVar = new com.baidu.mapsdkplatform.comapi.commonutils.c.a(i3, i3 * i, (i4 * i) - 1);
            if (i3 == this.b - 1) {
                aVar.a(i2);
            }
            com.baidu.mapsdkplatform.comapi.commonutils.c.b bVar = new com.baidu.mapsdkplatform.comapi.commonutils.c.b(str, file, aVar, new b(file));
            List<com.baidu.mapsdkplatform.comapi.commonutils.c.b> list = this.c;
            if (list != null) {
                list.add(bVar);
            }
            ExecutorService executorService = this.a;
            if (executorService != null && !executorService.isShutdown()) {
                this.a.submit(bVar);
            }
            i3 = i4;
        }
    }

    private HttpURLConnection a(String str) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setHostnameVerifier(new e());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod(HttpManager.HTTP_GET);
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
