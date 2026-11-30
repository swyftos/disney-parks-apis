package com.baidu.mapauto.auth.net;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class a implements com.baidu.mapauto.auth.net.base.a {
    public static final String b = "a";
    public static final /* synthetic */ boolean c = true;
    public c a;

    public a() {
    }

    public static String a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[BmLocated.HALF_RIGHT];
                while (true) {
                    int i = bufferedReader.read(cArr);
                    if (i < 0) {
                        String string = stringWriter.toString();
                        bufferedReader.close();
                        return string;
                    }
                    stringWriter.write(cArr, 0, i);
                    return null;
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public a(c cVar) {
        this.a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x017e  */
    public final b a(String str, HashMap map) throws Exception {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        com.baidu.mapauto.auth.net.format.a aVar = new com.baidu.mapauto.auth.net.format.a();
        HttpURLConnection httpURLConnection3 = null;
        try {
            c cVar = this.a;
            if (cVar == null) {
                throw new IllegalArgumentException("net config 不能为空");
            }
            String str2 = cVar.b;
            if (TextUtils.isEmpty(str2) || (!str2.startsWith("https") && !str2.startsWith("HTTPS"))) {
                throw new IllegalArgumentException("net config 检验失败");
            }
            String str3 = cVar.b + str;
            URL url = new URL(str3);
            if (str3.startsWith("https") || str3.startsWith("HTTPS")) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                try {
                    HostnameVerifier hostnameVerifier = cVar.d;
                    httpURLConnection2 = httpsURLConnection;
                    if (hostnameVerifier != null) {
                        httpsURLConnection.setHostnameVerifier(hostnameVerifier);
                        httpURLConnection2 = httpsURLConnection;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpsURLConnection;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } else {
                httpURLConnection2 = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection3 = httpURLConnection2;
            httpURLConnection3.setRequestMethod(HttpManager.HTTP_POST);
            httpURLConnection3.setDoInput(true);
            httpURLConnection3.setDoOutput(true);
            httpURLConnection3.setReadTimeout(cVar.a);
            httpURLConnection3.setConnectTimeout(5000);
            Map<String, Object> map2 = cVar.c;
            if (map2 != null) {
                for (String str4 : map2.keySet()) {
                    Object obj = map2.get(str4);
                    Objects.requireNonNull(obj);
                    httpURLConnection3.setRequestProperty(str4, obj.toString());
                }
            }
            httpURLConnection3.setRequestProperty("content-type", "multipart/form-data; boundary=" + com.baidu.mapauto.auth.net.format.a.a);
            LogUtil logUtil = LogUtil.getInstance();
            String str5 = b;
            logUtil.i(str5, "请求地址: " + str3);
            LogUtil.getInstance().i(str5, "请求方式: " + HttpManager.HTTP_POST);
            LogUtil.getInstance().i(str5, "请求头: " + map2);
            LogUtil.getInstance().i(str5, "请求参数: " + map);
            OutputStream outputStream = httpURLConnection3.getOutputStream();
            String strA = aVar.a(map);
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            try {
                dataOutputStream.writeBytes(strA);
                dataOutputStream.flush();
                dataOutputStream.close();
                httpURLConnection3.connect();
                b bVar = new b();
                int responseCode = httpURLConnection3.getResponseCode();
                bVar.a = Integer.valueOf(responseCode);
                bVar.b = httpURLConnection3.getResponseMessage();
                if (responseCode == 200) {
                    bVar.c = a(httpURLConnection3.getInputStream());
                }
                httpURLConnection3.disconnect();
                return bVar;
            } catch (Throwable th3) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = httpURLConnection3;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }
}
