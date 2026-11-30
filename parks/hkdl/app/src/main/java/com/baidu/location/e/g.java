package com.baidu.location.e;

import android.os.Looper;
import android.text.TextUtils;
import com.baidu.location.b.n;
import com.baidu.location.b.t;
import com.baidu.mapapi.http.wrapper.HttpManager;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class g {
    public static int a = com.baidu.location.e.b.c;
    protected static int b = 0;
    public String c = null;
    public int d = 1;
    public String e = null;
    public byte[] f = null;
    public Map<String, Object> g = null;
    public String h = null;
    public byte[] i = null;
    public byte[] j = null;
    public String k = null;
    public boolean l = false;
    public String m = null;
    public long n = 0;

    class a implements t.b {
        final /* synthetic */ long a;

        a(long j) {
            this.a = j;
        }

        public void a(int i, String str) {
            g gVar = g.this;
            gVar.e = null;
            gVar.a(false);
        }

        public void a(int i, String str, byte[] bArr) {
            g gVar;
            boolean z;
            if (i == 200) {
                g.this.n = System.currentTimeMillis() - this.a;
                gVar = g.this;
                gVar.e = str;
                gVar.f = bArr;
                z = true;
            } else {
                gVar = g.this;
                gVar.e = null;
                z = false;
            }
            gVar.a(z);
        }
    }

    @Instrumented
    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;

        b(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:114:0x01d7 A[LOOP:0: B:3:0x001a->B:114:0x01d7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:116:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:132:0x020d  */
        /* JADX WARN: Code duplicated, block: B:139:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:141:0x01a5 A[EXC_TOP_SPLITTER, PHI: r11 r13
  0x01a5: PHI (r11v5 javax.net.ssl.HttpsURLConnection) = (r11v4 javax.net.ssl.HttpsURLConnection), (r11v7 javax.net.ssl.HttpsURLConnection) binds: [B:109:0x01cd, B:92:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r13v3 java.io.ByteArrayOutputStream) = (r13v2 java.io.ByteArrayOutputStream), (r13v4 java.io.ByteArrayOutputStream) binds: [B:109:0x01cd, B:92:0x01a3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:143:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:151:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:155:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:157:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:161:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:174:0x01fc A[EDGE_INSN: B:174:0x01fc->B:130:0x01fc BREAK  A[LOOP:0: B:3:0x001a->B:114:0x01d7], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:177:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x018e  */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            OutputStream outputStream;
            OutputStream outputStream2;
            OutputStream outputStream3;
            InputStream inputStream;
            OutputStream outputStream4;
            ByteArrayOutputStream byteArrayOutputStream;
            ByteArrayOutputStream byteArrayOutputStream2;
            boolean z;
            g gVar = g.this;
            gVar.c = com.baidu.location.e.e.b;
            gVar.a();
            HttpsURLConnection httpsURLConnection = null;
            for (int i = g.this.d; i > 0; i--) {
                try {
                    URL url = new URL(g.this.c);
                    StringBuffer stringBuffer = new StringBuffer();
                    for (Map.Entry<String, Object> entry : g.this.g.entrySet()) {
                        stringBuffer.append(entry.getKey());
                        stringBuffer.append("=");
                        stringBuffer.append(entry.getValue());
                        stringBuffer.append("&");
                    }
                    if (stringBuffer.length() > 0) {
                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                    }
                    HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                    try {
                        httpsURLConnection2.setRequestMethod(HttpManager.HTTP_POST);
                        httpsURLConnection2.setDoInput(true);
                        httpsURLConnection2.setDoOutput(true);
                        httpsURLConnection2.setUseCaches(false);
                        httpsURLConnection2.setConnectTimeout(com.baidu.location.e.b.a);
                        httpsURLConnection2.setReadTimeout(com.baidu.location.e.b.a);
                        httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                        httpsURLConnection2.setRequestProperty("Accept-Charset", "UTF-8");
                        httpsURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                        String str = i.J;
                        if (str != null) {
                            httpsURLConnection2.setRequestProperty("bd-loc-android", str);
                        }
                        if (!TextUtils.isEmpty(this.a)) {
                            httpsURLConnection2.setRequestProperty("Host", this.a);
                        }
                        httpsURLConnection2.setHostnameVerifier(new C0084g(httpsURLConnection2));
                        outputStream4 = httpsURLConnection2.getOutputStream();
                        try {
                            outputStream4.write(stringBuffer.toString().getBytes());
                            outputStream4.flush();
                            if (httpsURLConnection2.getResponseCode() == 200) {
                                inputStream = httpsURLConnection2.getInputStream();
                                try {
                                    String contentEncoding = httpsURLConnection2.getContentEncoding();
                                    if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                        inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                    }
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            try {
                                                byte[] bArr = new byte[BmLocated.HALF_TOP];
                                                while (true) {
                                                    int i2 = inputStream.read(bArr);
                                                    if (i2 == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream.write(bArr, 0, i2);
                                                    }
                                                }
                                                g.this.e = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                                if (this.b) {
                                                    g.this.i = byteArrayOutputStream.toByteArray();
                                                }
                                                g.this.a(true);
                                                z = true;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                byteArrayOutputStream2 = byteArrayOutputStream;
                                                if (httpsURLConnection2 != null) {
                                                    httpsURLConnection2.disconnect();
                                                }
                                                if (outputStream4 != null) {
                                                    try {
                                                        outputStream4.close();
                                                    } catch (Exception unused) {
                                                        LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused2) {
                                                        LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (byteArrayOutputStream2 == null) {
                                                    throw th;
                                                }
                                                try {
                                                    byteArrayOutputStream2.close();
                                                    throw th;
                                                } catch (Exception unused3) {
                                                    LogInstrumentation.d("baidu_location_service", "close baos IOException!");
                                                    throw th;
                                                }
                                            }
                                        } catch (Error unused4) {
                                            LogInstrumentation.d("baidu_location_service", "NetworkCommunicationError!");
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream4 != null) {
                                                try {
                                                    outputStream4.close();
                                                } catch (Exception unused5) {
                                                    LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused6) {
                                                    LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                try {
                                                    byteArrayOutputStream.close();
                                                } catch (Exception unused7) {
                                                    z = false;
                                                    LogInstrumentation.d("baidu_location_service", "close baos IOException!");
                                                    httpsURLConnection = httpsURLConnection2;
                                                }
                                            }
                                            httpsURLConnection = httpsURLConnection2;
                                            z = false;
                                        } catch (Exception unused8) {
                                            LogInstrumentation.d("baidu_location_service", "NetworkCommunicationException!");
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream4 != null) {
                                                try {
                                                    outputStream4.close();
                                                } catch (Exception unused9) {
                                                    LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused10) {
                                                    LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                            httpsURLConnection = httpsURLConnection2;
                                            z = false;
                                        }
                                    } catch (Error unused11) {
                                        byteArrayOutputStream = null;
                                    } catch (Exception unused12) {
                                        byteArrayOutputStream = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        byteArrayOutputStream2 = null;
                                        if (httpsURLConnection2 != null) {
                                            httpsURLConnection2.disconnect();
                                        }
                                        if (outputStream4 != null) {
                                            outputStream4.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (byteArrayOutputStream2 == null) {
                                            throw th;
                                        }
                                        byteArrayOutputStream2.close();
                                        throw th;
                                    }
                                } catch (Error unused13) {
                                    outputStream3 = outputStream4;
                                    httpsURLConnection = httpsURLConnection2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                    outputStream4 = outputStream3;
                                    LogInstrumentation.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream4 != null) {
                                        outputStream4.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    httpsURLConnection = httpsURLConnection2;
                                    z = false;
                                    if (z) {
                                        break;
                                        if (i > 0) {
                                            g.b = 0;
                                            return;
                                        }
                                        g.b++;
                                        g gVar2 = g.this;
                                        gVar2.e = null;
                                        gVar2.a(false);
                                    }
                                } catch (Exception unused14) {
                                    outputStream2 = outputStream4;
                                    httpsURLConnection = httpsURLConnection2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    byteArrayOutputStream = null;
                                    outputStream4 = outputStream2;
                                    LogInstrumentation.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream4 != null) {
                                        outputStream4.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    httpsURLConnection = httpsURLConnection2;
                                    z = false;
                                    if (z) {
                                        break;
                                        if (i > 0) {
                                            g.b = 0;
                                            return;
                                        }
                                        g.b++;
                                        g gVar3 = g.this;
                                        gVar3.e = null;
                                        gVar3.a(false);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    outputStream = outputStream4;
                                    httpsURLConnection = httpsURLConnection2;
                                    httpsURLConnection2 = httpsURLConnection;
                                    outputStream4 = outputStream;
                                    byteArrayOutputStream2 = null;
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream4 != null) {
                                        outputStream4.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (byteArrayOutputStream2 == null) {
                                        throw th;
                                    }
                                    byteArrayOutputStream2.close();
                                    throw th;
                                }
                            } else {
                                z = false;
                                inputStream = null;
                                byteArrayOutputStream = null;
                            }
                            httpsURLConnection2.disconnect();
                            try {
                                outputStream4.close();
                            } catch (Exception unused15) {
                                LogInstrumentation.d("baidu_location_service", "close os IOException!");
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused16) {
                                    LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused17) {
                                    LogInstrumentation.d("baidu_location_service", "close baos IOException!");
                                }
                            }
                            httpsURLConnection = httpsURLConnection2;
                        } catch (Error unused18) {
                            outputStream3 = outputStream4;
                            httpsURLConnection = httpsURLConnection2;
                            inputStream = null;
                            httpsURLConnection2 = httpsURLConnection;
                            byteArrayOutputStream = null;
                            outputStream4 = outputStream3;
                            LogInstrumentation.d("baidu_location_service", "NetworkCommunicationError!");
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            httpsURLConnection = httpsURLConnection2;
                            z = false;
                            if (z) {
                                break;
                                if (i > 0) {
                                    g.b = 0;
                                    return;
                                }
                                g.b++;
                                g gVar4 = g.this;
                                gVar4.e = null;
                                gVar4.a(false);
                            }
                        } catch (Exception unused19) {
                            outputStream2 = outputStream4;
                            httpsURLConnection = httpsURLConnection2;
                            inputStream = null;
                            httpsURLConnection2 = httpsURLConnection;
                            byteArrayOutputStream = null;
                            outputStream4 = outputStream2;
                            LogInstrumentation.d("baidu_location_service", "NetworkCommunicationException!");
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            httpsURLConnection = httpsURLConnection2;
                            z = false;
                            if (z) {
                                break;
                                if (i > 0) {
                                    g.b = 0;
                                    return;
                                }
                                g.b++;
                                g gVar5 = g.this;
                                gVar5.e = null;
                                gVar5.a(false);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            outputStream = outputStream4;
                            httpsURLConnection = httpsURLConnection2;
                            inputStream = null;
                            httpsURLConnection2 = httpsURLConnection;
                            outputStream4 = outputStream;
                            byteArrayOutputStream2 = null;
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (byteArrayOutputStream2 == null) {
                                throw th;
                            }
                            byteArrayOutputStream2.close();
                            throw th;
                        }
                    } catch (Error unused20) {
                        httpsURLConnection = httpsURLConnection2;
                        outputStream3 = null;
                        inputStream = null;
                        httpsURLConnection2 = httpsURLConnection;
                        byteArrayOutputStream = null;
                        outputStream4 = outputStream3;
                        LogInstrumentation.d("baidu_location_service", "NetworkCommunicationError!");
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        httpsURLConnection = httpsURLConnection2;
                        z = false;
                        if (z) {
                            break;
                            if (i > 0) {
                                g.b = 0;
                                return;
                            }
                            g.b++;
                            g gVar6 = g.this;
                            gVar6.e = null;
                            gVar6.a(false);
                        }
                    } catch (Exception unused21) {
                        httpsURLConnection = httpsURLConnection2;
                        outputStream2 = null;
                        inputStream = null;
                        httpsURLConnection2 = httpsURLConnection;
                        byteArrayOutputStream = null;
                        outputStream4 = outputStream2;
                        LogInstrumentation.d("baidu_location_service", "NetworkCommunicationException!");
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        httpsURLConnection = httpsURLConnection2;
                        z = false;
                        if (z) {
                            break;
                            if (i > 0) {
                                g.b = 0;
                                return;
                            }
                            g.b++;
                            g gVar7 = g.this;
                            gVar7.e = null;
                            gVar7.a(false);
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        httpsURLConnection = httpsURLConnection2;
                        outputStream = null;
                        inputStream = null;
                        httpsURLConnection2 = httpsURLConnection;
                        outputStream4 = outputStream;
                        byteArrayOutputStream2 = null;
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (byteArrayOutputStream2 == null) {
                            throw th;
                        }
                        byteArrayOutputStream2.close();
                        throw th;
                    }
                } catch (Error unused22) {
                } catch (Exception unused23) {
                } catch (Throwable th7) {
                    th = th7;
                }
                if (z) {
                    break;
                }
            }
            if (i > 0) {
                g.b = 0;
                return;
            }
            g.b++;
            g gVar8 = g.this;
            gVar8.e = null;
            gVar8.a(false);
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.a(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.a(this.a);
        }
    }

    @Instrumented
    class e extends Thread {
        final /* synthetic */ String a;

        class a extends Authenticator {
            final /* synthetic */ String a;
            final /* synthetic */ String b;

            a(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.net.Authenticator
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(this.a, this.b.toCharArray());
            }
        }

        e(String str) {
            this.a = str;
        }

        /* JADX WARN: Code duplicated, block: B:113:0x0219  */
        /* JADX WARN: Code duplicated, block: B:128:0x024b  */
        /* JADX WARN: Code duplicated, block: B:143:0x026b  */
        /* JADX WARN: Code duplicated, block: B:159:0x0227 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:163:0x0270 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:165:0x0259 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:170:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:172:0x0250 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:174:0x0279 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:176:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:194:? A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v4, types: [long] */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r16v1, types: [java.io.ByteArrayOutputStream] */
        /* JADX WARN: Type inference failed for: r16v2 */
        /* JADX WARN: Type inference failed for: r6v1, types: [long] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v2, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r9v20 */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            ?? r10;
            ?? r16;
            HttpsURLConnection httpsURLConnection;
            InputStream inputStream;
            OutputStream outputStream;
            ByteArrayOutputStream byteArrayOutputStream;
            HttpsURLConnection httpsURLConnection2;
            URLConnection uRLConnectionOpenConnection;
            InputStream inputStream2;
            ByteArrayOutputStream byteArrayOutputStream2;
            g.this.a();
            ?? CurrentTimeMillis = System.currentTimeMillis();
            g gVar = g.this;
            gVar.c = this.a;
            try {
                try {
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        boolean zA = n.a().a(g.this.c);
                        URL url = !zA ? new URL(g.this.c) : new URL(n.a().b(g.this.c));
                        try {
                            String str = i.m0;
                            int i = i.n0;
                            if (TextUtils.isEmpty(str) || i == -1) {
                                uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
                            } else {
                                Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(str, i));
                                String str2 = i.o0;
                                String str3 = i.p0;
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                                    Authenticator.setDefault(new a(str2, str3));
                                }
                                uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnectionWithProxy(url.openConnection(proxy));
                            }
                            httpsURLConnection2 = (HttpsURLConnection) uRLConnectionOpenConnection;
                            if (zA) {
                                try {
                                    httpsURLConnection2.setRequestProperty("Host", com.baidu.location.e.e.a);
                                } catch (Error e) {
                                    e = e;
                                    inputStream = null;
                                    outputStream = null;
                                    byteArrayOutputStream = null;
                                    e.printStackTrace();
                                    LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationError!");
                                    g gVar2 = g.this;
                                    gVar2.e = null;
                                    gVar2.a(false);
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused) {
                                            LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused2) {
                                            LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        return;
                                    }
                                    byteArrayOutputStream.close();
                                } catch (Exception e2) {
                                    e = e2;
                                    inputStream = null;
                                    outputStream = null;
                                    byteArrayOutputStream = null;
                                    e.printStackTrace();
                                    LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationException!");
                                    g gVar3 = g.this;
                                    gVar3.e = null;
                                    gVar3.a(false);
                                    if (httpsURLConnection2 != null) {
                                        httpsURLConnection2.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused3) {
                                            LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused4) {
                                            LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        return;
                                    }
                                    byteArrayOutputStream.close();
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = null;
                                    outputStream = null;
                                    httpsURLConnection = httpsURLConnection2;
                                    r16 = 0;
                                    r10 = httpsURLConnection;
                                    if (r10 != 0) {
                                        r10.disconnect();
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused5) {
                                            LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused6) {
                                            LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (r16 != 0) {
                                        throw th;
                                    }
                                    try {
                                        r16.close();
                                        throw th;
                                    } catch (Exception unused7) {
                                        LogInstrumentation.d("baidu_location_service", "close baos IOException!");
                                        throw th;
                                    }
                                }
                            }
                            httpsURLConnection2.setSSLSocketFactory(i.k());
                            httpsURLConnection2.setHostnameVerifier(i.l());
                            httpsURLConnection2.setInstanceFollowRedirects(false);
                            httpsURLConnection2.setDoOutput(true);
                            httpsURLConnection2.setDoInput(true);
                            httpsURLConnection2.setConnectTimeout(com.baidu.location.e.b.a);
                            httpsURLConnection2.setReadTimeout(com.baidu.location.e.b.b);
                            httpsURLConnection2.setRequestMethod(HttpManager.HTTP_POST);
                            httpsURLConnection2.setHostnameVerifier(new C0084g(httpsURLConnection2));
                            httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                            String str4 = g.this.m;
                            if (str4 != null) {
                                httpsURLConnection2.setRequestProperty("alwd", str4);
                            }
                            httpsURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                            String str5 = i.J;
                            if (str5 != null) {
                                httpsURLConnection2.setRequestProperty("bd-loc-android", str5);
                            }
                            for (Map.Entry<String, Object> entry : g.this.g.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append("=");
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            outputStream = httpsURLConnection2.getOutputStream();
                            try {
                                outputStream.write(stringBuffer.toString().getBytes());
                                outputStream.flush();
                                if (httpsURLConnection2.getResponseCode() == 200) {
                                    inputStream = httpsURLConnection2.getInputStream();
                                    try {
                                        g.this.n = System.currentTimeMillis() - CurrentTimeMillis;
                                        String contentEncoding = httpsURLConnection2.getContentEncoding();
                                        if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                            inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                        }
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byte[] bArr = new byte[BmLocated.HALF_TOP];
                                            while (true) {
                                                int i2 = inputStream.read(bArr);
                                                if (i2 == -1) {
                                                    break;
                                                } else {
                                                    byteArrayOutputStream.write(bArr, 0, i2);
                                                }
                                            }
                                            g.this.e = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                            g.this.a(true);
                                            byteArrayOutputStream2 = byteArrayOutputStream;
                                            inputStream2 = inputStream;
                                        } catch (Error e3) {
                                            e = e3;
                                            e.printStackTrace();
                                            LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationError!");
                                            g gVar4 = g.this;
                                            gVar4.e = null;
                                            gVar4.a(false);
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (byteArrayOutputStream == null) {
                                                return;
                                            }
                                            byteArrayOutputStream.close();
                                        } catch (Exception e4) {
                                            e = e4;
                                            e.printStackTrace();
                                            LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationException!");
                                            g gVar5 = g.this;
                                            gVar5.e = null;
                                            gVar5.a(false);
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (byteArrayOutputStream == null) {
                                                return;
                                            }
                                            byteArrayOutputStream.close();
                                        }
                                    } catch (Error e5) {
                                        e = e5;
                                        byteArrayOutputStream = null;
                                        e.printStackTrace();
                                        LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationError!");
                                        g gVar6 = g.this;
                                        gVar6.e = null;
                                        gVar6.a(false);
                                        if (httpsURLConnection2 != null) {
                                            httpsURLConnection2.disconnect();
                                        }
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (byteArrayOutputStream == null) {
                                            return;
                                        }
                                        byteArrayOutputStream.close();
                                    } catch (Exception e6) {
                                        e = e6;
                                        byteArrayOutputStream = null;
                                        e.printStackTrace();
                                        LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationException!");
                                        g gVar7 = g.this;
                                        gVar7.e = null;
                                        gVar7.a(false);
                                        if (httpsURLConnection2 != null) {
                                            httpsURLConnection2.disconnect();
                                        }
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (byteArrayOutputStream == null) {
                                            return;
                                        }
                                        byteArrayOutputStream.close();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        httpsURLConnection = httpsURLConnection2;
                                        r16 = 0;
                                        r10 = httpsURLConnection;
                                        if (r10 != 0) {
                                            r10.disconnect();
                                        }
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (r16 != 0) {
                                            throw th;
                                        }
                                        r16.close();
                                        throw th;
                                    }
                                } else {
                                    g gVar8 = g.this;
                                    gVar8.e = null;
                                    gVar8.a(false);
                                    inputStream2 = null;
                                    byteArrayOutputStream2 = null;
                                }
                                httpsURLConnection2.disconnect();
                                try {
                                    outputStream.close();
                                } catch (Exception unused8) {
                                    LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused9) {
                                        LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream2 != null) {
                                    byteArrayOutputStream2.close();
                                }
                            } catch (Error e10) {
                                e = e10;
                                inputStream = null;
                            } catch (Exception e11) {
                                e = e11;
                                inputStream = null;
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = null;
                            }
                        } catch (Error e12) {
                            e = e12;
                            httpsURLConnection2 = null;
                        } catch (Exception e13) {
                            e = e13;
                            httpsURLConnection2 = null;
                        } catch (Throwable th5) {
                            th = th5;
                            httpsURLConnection2 = null;
                        }
                    } catch (Exception unused10) {
                        LogInstrumentation.d("baidu_location_service", "close baos IOException!");
                    }
                } catch (Error e14) {
                    e = e14;
                    byteArrayOutputStream = null;
                    httpsURLConnection2 = null;
                    inputStream = null;
                    outputStream = null;
                } catch (Exception e15) {
                    e = e15;
                    byteArrayOutputStream = null;
                    httpsURLConnection2 = null;
                    inputStream = null;
                    outputStream = null;
                } catch (Throwable th6) {
                    th = th6;
                    httpsURLConnection = null;
                    inputStream = null;
                    outputStream = null;
                }
            } catch (Throwable th7) {
                th = th7;
                r10 = gVar;
                r16 = CurrentTimeMillis;
            }
        }
    }

    @Instrumented
    class f implements Runnable {
        final /* synthetic */ String a;

        f(String str) {
            this.a = str;
        }

        /* JADX WARN: Code duplicated, block: B:104:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:118:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:132:0x0205  */
        /* JADX WARN: Code duplicated, block: B:146:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:150:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:153:0x020a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:155:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:157:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:163:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:165:0x01be A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:184:? A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.io.ByteArrayOutputStream] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ?? r1;
            InputStream inputStream;
            OutputStream outputStream;
            Exception e;
            ByteArrayOutputStream byteArrayOutputStream;
            HttpsURLConnection httpsURLConnection;
            Error e2;
            String str;
            String str2 = "gzip";
            g.this.a();
            g.this.c = this.a;
            HttpsURLConnection httpsURLConnection2 = null;
            InputStream inputStream2 = null;
            try {
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    boolean zA = n.a().a(g.this.c);
                    try {
                        httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection((!zA ? new URL(g.this.c) : new URL(n.a().b(g.this.c))).openConnection());
                        try {
                            httpsURLConnection.setInstanceFollowRedirects(false);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setConnectTimeout(com.baidu.location.e.b.a);
                            httpsURLConnection.setReadTimeout(com.baidu.location.e.b.b);
                            httpsURLConnection.setRequestMethod(HttpManager.HTTP_POST);
                            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                            httpsURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                            String str3 = i.J;
                            if (str3 != null) {
                                httpsURLConnection.setRequestProperty("bd-loc-android", str3);
                            }
                            if (zA) {
                                httpsURLConnection.setRequestProperty("Host", com.baidu.location.e.e.a);
                            }
                            for (Map.Entry<String, Object> entry : g.this.g.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append("=");
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            outputStream = httpsURLConnection.getOutputStream();
                            try {
                                outputStream.write(stringBuffer.toString().getBytes());
                                outputStream.flush();
                                if (httpsURLConnection.getResponseCode() == 200) {
                                    inputStream = httpsURLConnection.getInputStream();
                                    try {
                                        try {
                                            String contentEncoding = httpsURLConnection.getContentEncoding();
                                            if (contentEncoding != null && contentEncoding.contains("gzip")) {
                                                inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                            }
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byte[] bArr = new byte[BmLocated.HALF_TOP];
                                                    while (true) {
                                                        int i = inputStream.read(bArr);
                                                        if (i == -1) {
                                                            break;
                                                        } else {
                                                            byteArrayOutputStream.write(bArr, 0, i);
                                                        }
                                                    }
                                                    g.this.e = new String(byteArrayOutputStream.toByteArray(), "utf-8");
                                                    g.this.a(true);
                                                    inputStream2 = inputStream;
                                                } catch (Error e3) {
                                                    e2 = e3;
                                                    e2.printStackTrace();
                                                    LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationError!");
                                                    g gVar = g.this;
                                                    gVar.e = null;
                                                    gVar.a(false);
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    if (outputStream != null) {
                                                        try {
                                                            outputStream.close();
                                                        } catch (Exception unused) {
                                                            LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                                        }
                                                    }
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception unused2) {
                                                            LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                                        }
                                                    }
                                                    if (byteArrayOutputStream == null) {
                                                        return;
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    e.printStackTrace();
                                                    LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationException!");
                                                    g gVar2 = g.this;
                                                    gVar2.e = null;
                                                    gVar2.a(false);
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    if (outputStream != null) {
                                                        try {
                                                            outputStream.close();
                                                        } catch (Exception unused3) {
                                                            LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                                        }
                                                    }
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception unused4) {
                                                            LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                                        }
                                                    }
                                                    if (byteArrayOutputStream == null) {
                                                        return;
                                                    }
                                                }
                                            } catch (Error e5) {
                                                e = e5;
                                                e2 = e;
                                                byteArrayOutputStream = null;
                                                e2.printStackTrace();
                                                LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationError!");
                                                g gVar3 = g.this;
                                                gVar3.e = null;
                                                gVar3.a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    outputStream.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (byteArrayOutputStream == null) {
                                                    return;
                                                }
                                                byteArrayOutputStream.close();
                                            } catch (Exception e6) {
                                                e = e6;
                                                e = e;
                                                byteArrayOutputStream = null;
                                                e.printStackTrace();
                                                LogInstrumentation.i("baidu_location_service", "https NetworkCommunicationException!");
                                                g gVar4 = g.this;
                                                gVar4.e = null;
                                                gVar4.a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    outputStream.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (byteArrayOutputStream == null) {
                                                    return;
                                                }
                                                byteArrayOutputStream.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str = null;
                                            httpsURLConnection2 = httpsURLConnection;
                                            r1 = str;
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (Exception unused5) {
                                                    LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused6) {
                                                    LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (r1 != 0) {
                                                throw th;
                                            }
                                            try {
                                                r1.close();
                                                throw th;
                                            } catch (Exception unused7) {
                                                LogInstrumentation.d("baidu_location_service", "close baos IOException!");
                                                throw th;
                                            }
                                        }
                                    } catch (Error e10) {
                                        e = e10;
                                    } catch (Exception e11) {
                                        e = e11;
                                    }
                                } else {
                                    g gVar5 = g.this;
                                    gVar5.e = null;
                                    gVar5.a(false);
                                    byteArrayOutputStream = null;
                                }
                                httpsURLConnection.disconnect();
                                try {
                                    outputStream.close();
                                } catch (Exception unused8) {
                                    LogInstrumentation.d("baidu_location_service", "close os IOException!");
                                }
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception unused9) {
                                        LogInstrumentation.d("baidu_location_service", "close is IOException!");
                                    }
                                }
                                if (byteArrayOutputStream == null) {
                                    return;
                                }
                            } catch (Error e12) {
                                e = e12;
                                inputStream = null;
                            } catch (Exception e13) {
                                e = e13;
                                inputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        } catch (Error e14) {
                            e = e14;
                            inputStream = null;
                            outputStream = null;
                        } catch (Exception e15) {
                            e = e15;
                            inputStream = null;
                            outputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                            outputStream = null;
                        }
                    } catch (Error e16) {
                        e = e16;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                    } catch (Exception e17) {
                        e = e17;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str = str2;
                }
            } catch (Error e18) {
                e2 = e18;
                byteArrayOutputStream = null;
                inputStream = null;
                outputStream = null;
                httpsURLConnection = null;
            } catch (Exception e19) {
                e = e19;
                byteArrayOutputStream = null;
                inputStream = null;
                outputStream = null;
                httpsURLConnection = null;
            } catch (Throwable th7) {
                th = th7;
                r1 = 0;
                inputStream = null;
                outputStream = null;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
            try {
                byteArrayOutputStream.close();
            } catch (Exception unused10) {
                LogInstrumentation.d("baidu_location_service", "close baos IOException!");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.e.g$g, reason: collision with other inner class name */
    private static class C0084g implements HostnameVerifier {
        private HttpsURLConnection a;

        public C0084g(HttpsURLConnection httpsURLConnection) {
            this.a = httpsURLConnection;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            String requestProperty = this.a.getRequestProperty("Host");
            if (requestProperty == null) {
                requestProperty = this.a.getURL().getHost();
            }
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(requestProperty, sSLSession);
        }
    }

    public abstract void a();

    public abstract void a(boolean z);

    public void b(String str) {
        if (com.baidu.location.b.e.b().N3 != 1) {
            try {
                new e(str).start();
            } catch (Throwable unused) {
                a(false);
            }
        } else if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            new Thread(new c(str)).start();
        } else {
            new Thread(new d(str)).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        t tVarA;
        String str2;
        a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.m != null) {
            tVarA = t.a();
            str2 = this.m;
        } else {
            tVarA = t.a();
            str2 = null;
        }
        tVarA.a(str2);
        t.a().a(this.g, str, new a(jCurrentTimeMillis));
    }

    public void a(ExecutorService executorService, String str) {
        try {
            executorService.execute(new f(str));
        } catch (Throwable unused) {
            a(false);
        }
    }

    public void a(ExecutorService executorService, boolean z, String str) {
        try {
            executorService.execute(new b(str, z));
        } catch (Throwable unused) {
            a(false);
        }
    }
}
