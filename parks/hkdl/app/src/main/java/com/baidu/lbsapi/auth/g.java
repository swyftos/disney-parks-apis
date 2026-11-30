package com.baidu.lbsapi.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class g {
    private Context a;
    private String e;
    private String g;
    private String h;
    private String b = null;
    private HashMap<String, String> c = null;
    private String d = null;
    private int f = -1;

    class a extends Authenticator {
        a() {
        }

        @Override // java.net.Authenticator
        protected PasswordAuthentication getPasswordAuthentication() {
            if (!TextUtils.isEmpty(g.this.g) && !TextUtils.isEmpty(g.this.h)) {
                return new PasswordAuthentication(g.this.g, g.this.h.toCharArray());
            }
            com.baidu.lbsapi.auth.b.a("Proxy Username or Password is null");
            return null;
        }
    }

    class b implements HostnameVerifier {
        b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            if ("api.map.baidu.com".equals(str)) {
                return true;
            }
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public g(Context context) {
        this.a = context;
    }

    private String a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "wifi";
            }
            boolean zHasTransport = networkCapabilities.hasTransport(1);
            boolean zHasTransport2 = networkCapabilities.hasTransport(0);
            boolean zHasTransport3 = networkCapabilities.hasTransport(3);
            boolean zHasTransport4 = networkCapabilities.hasTransport(6);
            boolean zHasTransport5 = networkCapabilities.hasTransport(4);
            boolean zHasTransport6 = networkCapabilities.hasTransport(5);
            if (zHasTransport) {
                return "WIFI";
            }
            if (zHasTransport2) {
                return "CELLULAR";
            }
            if (zHasTransport3) {
                return "ETHERNET";
            }
            if (zHasTransport4) {
                return "LoWPAN";
            }
            if (zHasTransport5) {
                return "VPN";
            }
            return zHasTransport6 ? "WifiAware" : "wifi";
        } catch (Exception e) {
            if (com.baidu.lbsapi.auth.b.a) {
                e.printStackTrace();
            }
            return null;
        }
    }

    private static String b(HashMap<String, String> map) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (z) {
                z = false;
            } else {
                sb2.append("&");
            }
            sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
            sb2.append("=");
            sb2.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
        }
        return sb2.toString();
    }

    private HttpsURLConnection b() {
        String str;
        URLConnection uRLConnectionOpenConnection;
        try {
            URL url = new URL(this.b);
            com.baidu.lbsapi.auth.b.a("https URL: " + this.b);
            String strA = a(this.a);
            if (strA != null && !strA.equals("")) {
                if (TextUtils.isEmpty(this.e) || this.f == -1) {
                    com.baidu.lbsapi.auth.b.a("checkNetwork = " + strA);
                    uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
                } else {
                    com.baidu.lbsapi.auth.b.a("Proxy mProxyHost: = " + this.e + " mProxyPort: " + this.f);
                    Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(this.e, this.f));
                    Authenticator.setDefault(new a());
                    uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnectionWithProxy(url.openConnection(proxy));
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setHostnameVerifier(new b());
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setConnectTimeout(50000);
                httpsURLConnection.setReadTimeout(50000);
                return httpsURLConnection;
            }
            com.baidu.lbsapi.auth.b.b("Current network is not available.");
            this.d = ErrorMessage.a(-10, "Current network is not available.");
            return null;
        } catch (MalformedURLException e) {
            if (com.baidu.lbsapi.auth.b.a) {
                e.printStackTrace();
                com.baidu.lbsapi.auth.b.a(e.getMessage());
            }
            str = "Auth server could not be parsed as a URL.";
            this.d = ErrorMessage.a(-11, str);
            return null;
        } catch (Exception e2) {
            if (com.baidu.lbsapi.auth.b.a) {
                e2.printStackTrace();
                com.baidu.lbsapi.auth.b.a(e2.getMessage());
            }
            str = "Init httpsurlconnection failed.";
            this.d = ErrorMessage.a(-11, str);
            return null;
        }
    }

    protected String a(HashMap<String, String> map, String str, int i, String str2, String str3) throws Throwable {
        HashMap<String, String> mapA = a(map);
        this.c = mapA;
        this.b = mapA.get("url");
        this.e = str;
        this.f = i;
        this.g = str2;
        this.h = str3;
        HttpsURLConnection httpsURLConnectionB = b();
        if (httpsURLConnectionB == null) {
            com.baidu.lbsapi.auth.b.b("syncConnect failed,httpsURLConnection is null");
        } else {
            a(httpsURLConnectionB);
        }
        return this.d;
    }

    private HashMap<String, String> a(HashMap<String, String> map) {
        HashMap<String, String> map2 = new HashMap<>();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0193 A[Catch: all -> 0x012c, TryCatch #8 {all -> 0x012c, blocks: (B:7:0x002e, B:81:0x0131, B:83:0x0135, B:84:0x0138, B:94:0x0161, B:96:0x0165, B:97:0x0168, B:107:0x018f, B:109:0x0193, B:110:0x0196), top: B:141:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01bc A[PHI: r5 r9 r13
  0x01bc: PHI (r5v1 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:90:0x015c, B:103:0x018a, B:116:0x01ba, B:64:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x01bc: PHI (r9v6 int) = (r3v2 int), (r3v2 int), (r3v2 int), (r9v22 int) binds: [B:90:0x015c, B:103:0x018a, B:116:0x01ba, B:64:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x01bc: PHI (r13v20 'e' java.io.IOException) = 
  (r13v8 'e' java.io.IOException)
  (r13v13 'e' java.io.IOException)
  (r13v18 'e' java.io.IOException)
  (r13v40 'e' java.io.IOException)
 binds: [B:90:0x015c, B:103:0x018a, B:116:0x01ba, B:64:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:136:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0135 A[Catch: all -> 0x012c, TryCatch #8 {all -> 0x012c, blocks: (B:7:0x002e, B:81:0x0131, B:83:0x0135, B:84:0x0138, B:94:0x0161, B:96:0x0165, B:97:0x0168, B:107:0x018f, B:109:0x0193, B:110:0x0196), top: B:141:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0165 A[Catch: all -> 0x012c, TryCatch #8 {all -> 0x012c, blocks: (B:7:0x002e, B:81:0x0131, B:83:0x0135, B:84:0x0138, B:94:0x0161, B:96:0x0165, B:97:0x0168, B:107:0x018f, B:109:0x0193, B:110:0x0196), top: B:141:0x002e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x01ff, please report this as an issue */
    private void a(HttpsURLConnection httpsURLConnection) throws Throwable {
        InputStream inputStream;
        boolean z;
        com.baidu.lbsapi.auth.b.a("https Post start,url:" + this.b);
        if (this.c == null) {
            this.d = ErrorMessage.a("httpsPost request paramters is null.");
            return;
        }
        int responseCode = -1;
        OutputStream outputStream = null;
        bufferedReader = null;
        BufferedReader bufferedReader = null;
        bufferedReader = null;
        bufferedReader = null;
        BufferedReader bufferedReader2 = null;
        bufferedReader = null;
        BufferedReader bufferedReader3 = null;
        OutputStream outputStream2 = null;
        OutputStream outputStream3 = null;
        OutputStream outputStream4 = null;
        boolean z2 = false;
        try {
            try {
                OutputStream outputStream5 = httpsURLConnection.getOutputStream();
                try {
                    try {
                        try {
                            try {
                                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream5, "UTF-8"));
                                bufferedWriter.write(b(this.c));
                                com.baidu.lbsapi.auth.b.a(b(this.c));
                                bufferedWriter.flush();
                                bufferedWriter.close();
                                httpsURLConnection.connect();
                                try {
                                    inputStream = httpsURLConnection.getInputStream();
                                    try {
                                        responseCode = httpsURLConnection.getResponseCode();
                                        if (200 == responseCode) {
                                            try {
                                                BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                                                try {
                                                    StringBuffer stringBuffer = new StringBuffer();
                                                    while (true) {
                                                        int i = bufferedReader4.read();
                                                        if (i == -1) {
                                                            break;
                                                        } else {
                                                            stringBuffer.append((char) i);
                                                        }
                                                    }
                                                    this.d = stringBuffer.toString();
                                                    bufferedReader = bufferedReader4;
                                                } catch (IOException e) {
                                                    e = e;
                                                    bufferedReader2 = bufferedReader4;
                                                    if (com.baidu.lbsapi.auth.b.a) {
                                                        e.printStackTrace();
                                                        com.baidu.lbsapi.auth.b.a("httpsPost parse failed;" + e.getMessage());
                                                    }
                                                    this.d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                                    if (inputStream != null && bufferedReader2 != null) {
                                                        bufferedReader2.close();
                                                        inputStream.close();
                                                    }
                                                    z = false;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bufferedReader3 = bufferedReader4;
                                                    if (inputStream != null && bufferedReader3 != null) {
                                                        bufferedReader3.close();
                                                        inputStream.close();
                                                    }
                                                    httpsURLConnection.disconnect();
                                                    throw th;
                                                }
                                            } catch (IOException e2) {
                                                e = e2;
                                            }
                                        }
                                        if (inputStream != null && bufferedReader != null) {
                                            bufferedReader.close();
                                            inputStream.close();
                                        }
                                        z = true;
                                    } catch (IOException e3) {
                                        e = e3;
                                        responseCode = -1;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    responseCode = -1;
                                    inputStream = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                }
                                httpsURLConnection.disconnect();
                                if (outputStream5 != null) {
                                    try {
                                        outputStream5.close();
                                    } catch (IOException e5) {
                                        e = e5;
                                        if (com.baidu.lbsapi.auth.b.a) {
                                            z2 = z;
                                            e.printStackTrace();
                                        }
                                        if (z2) {
                                        }
                                        if (this.d == null) {
                                            com.baidu.lbsapi.auth.b.a("httpsPost failed,mResult is null");
                                            this.d = ErrorMessage.a(-1, "httpsPost failed,internal error");
                                            return;
                                        } else {
                                            com.baidu.lbsapi.auth.b.a("httpsPost success end,parse result = " + this.d);
                                            return;
                                        }
                                    }
                                }
                                z2 = z;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            outputStream2 = outputStream5;
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (IOException e6) {
                                    if (com.baidu.lbsapi.auth.b.a) {
                                        e6.printStackTrace();
                                    }
                                }
                            }
                            throw th;
                        }
                    } catch (MalformedURLException e7) {
                        e = e7;
                        outputStream3 = outputStream5;
                        if (com.baidu.lbsapi.auth.b.a) {
                            e.printStackTrace();
                        }
                        this.d = ErrorMessage.a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e8) {
                                e = e8;
                                if (com.baidu.lbsapi.auth.b.a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (IOException e9) {
                        e = e9;
                        outputStream4 = outputStream5;
                        if (com.baidu.lbsapi.auth.b.a) {
                            e.printStackTrace();
                        }
                        this.d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                        if (outputStream4 != null) {
                            try {
                                outputStream4.close();
                            } catch (IOException e10) {
                                e = e10;
                                if (com.baidu.lbsapi.auth.b.a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        outputStream = outputStream5;
                        if (com.baidu.lbsapi.auth.b.a) {
                            e.printStackTrace();
                        }
                        this.d = ErrorMessage.a(-11, "httpsPost failed,Exception:" + e.getMessage());
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e12) {
                                e = e12;
                                if (com.baidu.lbsapi.auth.b.a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (MalformedURLException e13) {
                    e = e13;
                    outputStream3 = outputStream5;
                    if (com.baidu.lbsapi.auth.b.a) {
                        e.printStackTrace();
                    }
                    this.d = ErrorMessage.a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                    if (outputStream3 != null) {
                        outputStream3.close();
                    }
                } catch (IOException e14) {
                    e = e14;
                    outputStream4 = outputStream5;
                    if (com.baidu.lbsapi.auth.b.a) {
                        e.printStackTrace();
                    }
                    this.d = ErrorMessage.a(-11, "httpsPost failed,IOException:" + e.getMessage());
                    if (outputStream4 != null) {
                        outputStream4.close();
                    }
                } catch (Exception e15) {
                    e = e15;
                    outputStream = outputStream5;
                    if (com.baidu.lbsapi.auth.b.a) {
                        e.printStackTrace();
                    }
                    this.d = ErrorMessage.a(-11, "httpsPost failed,Exception:" + e.getMessage());
                    if (outputStream != null) {
                        outputStream.close();
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (MalformedURLException e16) {
            e = e16;
        } catch (IOException e17) {
            e = e17;
        } catch (Exception e18) {
            e = e18;
        }
        if (z2 || 200 == responseCode) {
            if (this.d == null) {
                com.baidu.lbsapi.auth.b.a("httpsPost failed,mResult is null");
                this.d = ErrorMessage.a(-1, "httpsPost failed,internal error");
                return;
            } else {
                com.baidu.lbsapi.auth.b.a("httpsPost success end,parse result = " + this.d);
                return;
            }
        }
        com.baidu.lbsapi.auth.b.a("httpsPost failed,statusCode:" + responseCode);
        this.d = ErrorMessage.a(-11, "httpsPost failed,statusCode:" + responseCode);
    }

    protected boolean a() {
        NetworkCapabilities networkCapabilities;
        com.baidu.lbsapi.auth.b.a("checkNetwork start");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
            return connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        } catch (Exception e) {
            if (com.baidu.lbsapi.auth.b.a) {
                e.printStackTrace();
            }
            return false;
        }
    }
}
