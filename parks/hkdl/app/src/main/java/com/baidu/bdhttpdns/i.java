package com.baidu.bdhttpdns;

import apptentive.com.android.feedback.utils.StreamSearcher;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class i {
    private static volatile i a = null;
    private static boolean b = true;
    private static c c;
    private String e;
    private String g;
    private int q;
    private int r;
    private String d = "180.76.76.200";
    private String f = "[240c:4006::6666]";
    private boolean h = true;
    private long i = 0;
    private final Object l = new Object();
    private ArrayList<String> m = new ArrayList<>();
    private String n = "";
    private String o = "";
    private boolean p = false;
    private int s = 10;
    private final Object k = new Object();
    private final HashSet<String> j = new HashSet<>();

    interface a {
        void a(int i, d dVar, Map<String, e> map, String str);
    }

    @Instrumented
    private class b implements Runnable {
        private String a;
        private d b;
        private a c;
        public boolean d = false;
        private boolean e = false;

        public b(String str, d dVar, a aVar) {
            this.a = str;
            this.b = dVar;
            this.c = aVar;
        }

        private String a(String str, int i) {
            if (str == null || i >= 3) {
                return null;
            }
            this.e = true;
            l.a("Using IDCServerIP(%s)", str);
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            a();
            if (this.d) {
                l.a("Retry for %s(%s).", this.b.toString(), this.a);
                a();
            }
            synchronized (i.this.k) {
                try {
                    if (!this.b.equals(d.TAG_OF_HOSTS)) {
                        for (String str : this.a.split(",")) {
                            i.this.j.remove(str);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (i.this.l) {
                try {
                    if (this.b.equals(d.DNLIST_HOSTS)) {
                        for (String str2 : this.a.split(",")) {
                            i.this.m.remove(str2);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        private String a(String str, d dVar) {
            String strA;
            String str2;
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 300 + i.this.i;
            String strA2 = i.this.a(str, jCurrentTimeMillis);
            if (strA2 == null) {
                return null;
            }
            if (BDNetworkStateChangeReceiver.isIPv4Reachable()) {
                strA = a(i.this.e, i.this.q);
                if (strA == null) {
                    strA = i.this.d;
                    this.e = false;
                    l.a("Using BGPServerIp(%s)", i.this.d);
                }
                str2 = BDNetworkStateChangeReceiver.isIPv6Reachable() ? "dual_stack" : "ipv4";
            } else {
                if (!BDNetworkStateChangeReceiver.isIPv6Reachable()) {
                    return null;
                }
                strA = a(i.this.g, i.this.r);
                if (strA == null) {
                    strA = i.this.f;
                    this.e = false;
                    l.a("Using BGPServerIp(%s)", i.this.f);
                }
                str2 = "ipv6";
            }
            String str3 = str2;
            String str4 = strA;
            String str5 = dVar.equals(d.TAG_OF_HOSTS) ? String.format("%s/v4/resolve?account_id=%s&tag=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true&type=%s", str4, i.this.n, str, strA2, Long.valueOf(jCurrentTimeMillis), "1.3", "android", str3) : String.format("%s/v4/resolve?account_id=%s&dn=%s&sign=%s&t=%d&sdk_ver=%s&os_type=%s&alt_server_ip=true&type=%s", str4, i.this.n, str, strA2, Long.valueOf(jCurrentTimeMillis), "1.3", "android", str3);
            return i.this.h ? String.format("https://%s", str5) : String.format("http://%s", str5);
        }

        private void a() {
            String strA = a(this.a, this.b);
            l.a("Request url is :%s", strA);
            if (strA != null) {
                a(strA);
            } else {
                this.c.a(-1, this.b, null, this.a);
                l.a("Httpdns request failed for  %s(%s), get url error", this.b.toString(), this.a);
            }
        }

        /* JADX WARN: Code duplicated, block: B:64:0x0149  */
        /* JADX WARN: Code duplicated, block: B:65:0x0150  */
        /* JADX WARN: Code duplicated, block: B:67:0x0156  */
        /* JADX WARN: Code duplicated, block: B:93:0x0202  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [com.baidu.bdhttpdns.i$b] */
        /* JADX WARN: Type inference failed for: r10v1, types: [com.baidu.bdhttpdns.i$b] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v40 */
        /* JADX WARN: Type inference failed for: r11v41 */
        /* JADX WARN: Type inference failed for: r11v7, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r5v29, types: [com.baidu.bdhttpdns.i] */
        /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void a(String str) {
            Throwable th;
            HttpURLConnection httpURLConnection;
            ArrayIndexOutOfBoundsException e;
            HttpURLConnection httpURLConnection2;
            IOException e2;
            HttpURLConnection httpURLConnection3;
            HttpURLConnection httpURLConnection4;
            Boolean bool;
            ?? r1;
            HttpURLConnection httpURLConnection5;
            a aVar;
            ?? r2;
            ?? r3;
            boolean zBooleanValue;
            Map<String, e> map = new HashMap<>();
            ?? r4 = Boolean.TRUE;
            try {
                try {
                    URL url = new URL(str);
                    if (i.this.h) {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                        httpsURLConnection.setRequestProperty("Host", "httpdns.baidubce.com");
                        httpsURLConnection.setHostnameVerifier(i.c);
                        httpURLConnection5 = httpsURLConnection;
                    } else {
                        httpURLConnection5 = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
                    }
                    try {
                        httpURLConnection5.setRequestMethod("GET");
                        httpURLConnection5.setReadTimeout(30000);
                        httpURLConnection5.setConnectTimeout(30000);
                        httpURLConnection5.setRequestProperty("connection", "Keep-Alive");
                        httpURLConnection5.setRequestProperty("Accept-Encoding", "gzip, deflate");
                        httpURLConnection5.connect();
                        int responseCode = httpURLConnection5.getResponseCode();
                        InputStream errorStream = responseCode >= 400 ? httpURLConnection5.getErrorStream() : httpURLConnection5.getInputStream();
                        if (errorStream != null) {
                            String strA = i.this.a(errorStream, httpURLConnection5);
                            l.a("Response data is : %s", strA);
                            if (strA == null) {
                                Boolean bool2 = Boolean.FALSE;
                                i.this.a(Boolean.valueOf(this.e));
                                l.a("Httpdns request failed for %s(%s), get empty response data", this.b.toString(), this.a);
                                this.c.a(-1, this.b, null, this.a);
                                httpURLConnection5.disconnect();
                                return;
                            }
                            Map mapA = i.this.a(strA, this.a, this.b);
                            if (mapA.get("isSignExpired").equals(r4)) {
                                this.d = true;
                                httpURLConnection5.disconnect();
                                if (this.e) {
                                    if (BDNetworkStateChangeReceiver.isIPv4Reachable()) {
                                        i.this.q = 0;
                                        return;
                                    } else {
                                        if (BDNetworkStateChangeReceiver.isIPv6Reachable()) {
                                            i.this.r = 0;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            if (mapA.get("isMsgOK").equals(r4) && responseCode == 200) {
                                map = i.this.a(strA, this.a);
                                r3 = r4;
                            } else {
                                aVar = this.c;
                                r2 = r4;
                            }
                            httpURLConnection5.disconnect();
                            zBooleanValue = r3.booleanValue();
                            r1 = r3;
                            if (zBooleanValue && this.e) {
                                if (BDNetworkStateChangeReceiver.isIPv4Reachable()) {
                                    r1 = r3;
                                    i.this.q = 0;
                                    r1 = r3;
                                } else if (BDNetworkStateChangeReceiver.isIPv6Reachable()) {
                                    r1 = r3;
                                    r1 = r3;
                                    i.this.r = 0;
                                    r1 = r3;
                                }
                            }
                            if (map != null || map.isEmpty()) {
                                a aVar2 = this.c;
                                d dVar = this.b;
                                String str2 = this.a;
                                aVar2.a(-1, dVar, null, str2);
                                r4 = r1;
                                this = str2;
                                str = aVar2;
                            } else {
                                a aVar3 = this.c;
                                d dVar2 = this.b;
                                String str3 = this.a;
                                aVar3.a(0, dVar2, map, str3);
                                r4 = dVar2;
                                this = str3;
                                str = aVar3;
                            }
                        }
                        Boolean bool3 = Boolean.FALSE;
                        i.this.a(Boolean.valueOf(this.e));
                        l.a("Httpdns request failed for %s(%s), get null response stream", this.b.toString(), this.a);
                        aVar = this.c;
                        r2 = bool3;
                        aVar.a(-1, this.b, null, this.a);
                        r3 = r2;
                        httpURLConnection5.disconnect();
                        zBooleanValue = r3.booleanValue();
                        r1 = r3;
                        if (zBooleanValue) {
                            if (BDNetworkStateChangeReceiver.isIPv4Reachable()) {
                                r1 = r3;
                                i.this.q = 0;
                                r1 = r3;
                            } else if (BDNetworkStateChangeReceiver.isIPv6Reachable()) {
                                r1 = r3;
                                r1 = r3;
                                i.this.r = 0;
                                r1 = r3;
                            }
                        }
                    } catch (IOException e3) {
                        e2 = e3;
                        httpURLConnection3 = httpURLConnection5;
                        e2.printStackTrace();
                        Boolean bool4 = Boolean.FALSE;
                        i.this.a(Boolean.valueOf(this.e));
                        l.a("Httpdns request failed for %s(%s), caught network IOException", this.b.toString(), this.a);
                        this.c.a(-1, this.b, null, this.a);
                        r1 = bool4;
                        bool = bool4;
                        httpURLConnection4 = httpURLConnection3;
                        if (httpURLConnection3 != null) {
                            httpURLConnection4.disconnect();
                            r1 = bool;
                        }
                    } catch (ArrayIndexOutOfBoundsException e4) {
                        e = e4;
                        httpURLConnection2 = httpURLConnection5;
                        e.printStackTrace();
                        Boolean bool5 = Boolean.FALSE;
                        i.this.a(Boolean.valueOf(this.e));
                        l.a("Httpdns request failed for %s(%s), caught ArrayIndexOutOfBoundsException", this.b.toString(), this.a);
                        this.c.a(-1, this.b, null, this.a);
                        r1 = bool5;
                        if (httpURLConnection2 != null) {
                            bool = bool5;
                            httpURLConnection4 = httpURLConnection2;
                            httpURLConnection4.disconnect();
                            r1 = bool;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnection5;
                        th.printStackTrace();
                        Boolean bool6 = Boolean.FALSE;
                        i.this.a(Boolean.valueOf(this.e));
                        l.a("Httpdns request failed for %s(%s), caught Exception", this.b.toString(), this.a);
                        this.c.a(-1, this.b, null, this.a);
                        r1 = bool6;
                        if (httpURLConnection != null) {
                            bool = bool6;
                            httpURLConnection4 = httpURLConnection;
                            httpURLConnection4.disconnect();
                            r1 = bool;
                        }
                    }
                } catch (Throwable th3) {
                    if (str != 0) {
                        str.disconnect();
                    }
                    if (r4.booleanValue() && this.e) {
                        if (BDNetworkStateChangeReceiver.isIPv4Reachable()) {
                            i.this.q = 0;
                        } else if (BDNetworkStateChangeReceiver.isIPv6Reachable()) {
                            i.this.r = 0;
                        }
                    }
                    throw th3;
                }
            } catch (IOException e5) {
                e2 = e5;
                httpURLConnection3 = null;
            } catch (ArrayIndexOutOfBoundsException e6) {
                e = e6;
                httpURLConnection2 = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
            }
            if (map != null) {
                a aVar4 = this.c;
                d dVar3 = this.b;
                String str4 = this.a;
                aVar4.a(-1, dVar3, null, str4);
                r4 = r1;
                this = str4;
                str = aVar4;
            } else {
                a aVar5 = this.c;
                d dVar4 = this.b;
                String str5 = this.a;
                aVar5.a(-1, dVar4, null, str5);
                r4 = r1;
                this = str5;
                str = aVar5;
            }
        }
    }

    private class c implements HostnameVerifier {
        private c() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("httpdns.baidubce.com", sSLSession);
        }
    }

    public enum d {
        DNLIST_HOSTS,
        TAG_OF_HOSTS
    }

    public class e {
        private final ArrayList<String> b;
        private final ArrayList<String> c;
        private final long d;

        public e(ArrayList<String> arrayList, ArrayList<String> arrayList2, long j) {
            this.b = arrayList;
            this.c = arrayList2;
            this.d = j;
        }

        public ArrayList<String> a() {
            return this.b;
        }

        public ArrayList<String> b() {
            return this.c;
        }

        public long c() {
            return this.d;
        }
    }

    private i() {
        c = new c();
    }

    public int d() {
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0039 A[RETURN] */
    private long a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        long j;
        if (jSONObject != null) {
            try {
                j = jSONObject.getLong("ttl");
            } catch (JSONException e2) {
                e2.printStackTrace();
                l.a("Httpdns request failed, host(%s), response has no ttl, will use defaults ttl(60s)", str);
                return -1L;
            }
        } else {
            j = -1;
        }
        long j2 = jSONObject2 != null ? jSONObject2.getLong("ttl") : -1L;
        if (j > 0 && j2 > 0) {
            if (j < j2) {
                return j;
            }
            return j2;
        }
        if (j <= 0) {
            if (j2 > 0) {
                return j2;
            }
            return -1L;
        }
        return j;
    }

    private String b(String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString("msg");
        } catch (JSONException e2) {
            e2.printStackTrace();
            l.a("Httpdns request failed, host(%s), response has no msg in %s ", str2, str);
            return null;
        }
    }

    public ArrayList c() {
        return this.m;
    }

    String e() {
        boolean z = b;
        String str = this.o;
        return !z ? str : com.baidu.bdhttpdns.e.g(str);
    }

    boolean f() {
        return this.p;
    }

    static i a() {
        if (a == null) {
            synchronized (i.class) {
                try {
                    if (a == null) {
                        a = new i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    void c(String str) {
        this.n = str;
    }

    void d(String str) {
        String strF = com.baidu.bdhttpdns.e.f(str);
        this.o = strF;
        if (strF == null) {
            this.o = str;
            b = false;
        }
    }

    public void b() {
        this.q = 0;
        this.r = 0;
        this.e = null;
        this.g = null;
    }

    public void b(boolean z) {
        this.p = z;
    }

    public static boolean b(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(InputStream inputStream, HttpURLConnection httpURLConnection) {
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (contentEncoding != null) {
            try {
                if (contentEncoding.contains("gzip")) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int contentLength = httpURLConnection.getContentLength();
                    if (contentLength <= 0) {
                        contentLength = StreamSearcher.MAX_PATTERN_LENGTH;
                        byte[] bArr = new byte[StreamSearcher.MAX_PATTERN_LENGTH];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (-1 == i) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } else {
                        byte[] bArr2 = new byte[contentLength];
                        inputStream.read(bArr2);
                        byteArrayOutputStream.write(bArr2, 0, contentLength);
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    return a(byteArrayOutputStream.toByteArray(), contentLength);
                }
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
                return null;
            } catch (IOException e3) {
                e3.printStackTrace();
                return null;
            }
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb2.toString();
            }
            sb2.append(line);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, long j) {
        return com.baidu.bdhttpdns.e.e(String.format("%s-%s-%d", str, e(), Long.valueOf(j)));
    }

    private String a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr), i);
            do {
                int i2 = gZIPInputStream.read(bArr2, 0, i);
                byteArrayOutputStream.write(bArr2, 0, i2);
                if (i2 == -1) {
                    break;
                }
            } while (!b(byteArrayOutputStream.toString()));
            gZIPInputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private ArrayList<String> a(String str, String str2, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ip");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            l.a("Httpdns request warning, host(%s), response has no ip field in %s", str2, str);
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (strOptString == null || strOptString.isEmpty()) {
                l.a("Httpdns request warning, host(%s), response of data get ip error in %s", str2, str);
            } else if (com.baidu.bdhttpdns.e.a(strOptString) || com.baidu.bdhttpdns.e.b(strOptString)) {
                arrayList.add(strOptString);
            } else {
                l.a("Httpdns request warning, host(%s), response of data get invalid ip(%s) in %s", str2, strOptString, str);
            }
        }
        return arrayList;
    }

    Map a(String str, String str2) {
        ArrayList<String> arrayListA;
        ArrayList<String> arrayListA2;
        i iVar = this;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("serverip")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("serverip");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ipv4");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    iVar.e = jSONArrayOptJSONArray.optString(0);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ipv6");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    iVar.g = "[" + jSONArrayOptJSONArray2.optString(0) + "]";
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 == null) {
                l.a("Httpdns request failed, hostsOrTag(%s), response has empty data", str2);
                return null;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("ipv4");
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("ipv6");
                long jA = iVar.a(next, jSONObjectOptJSONObject4, jSONObjectOptJSONObject5);
                if (jA < 0) {
                    map.put(next, null);
                } else {
                    String strB = iVar.b("ipv4Obj", next, jSONObjectOptJSONObject4);
                    String strB2 = iVar.b("ipv6Obj", next, jSONObjectOptJSONObject5);
                    if (strB == null || strB.isEmpty()) {
                        l.a("Host(%s) ipv4Msg(%s), will deprecated the ipv4List result", next, strB);
                        arrayListA = null;
                    } else {
                        arrayListA = iVar.a("ipv4Obj", next, jSONObjectOptJSONObject4);
                    }
                    if (strB2 == null || strB2.isEmpty()) {
                        l.a("Host(%s) ipv6Msg(%s), will deprecated the ipv6List result", next, strB2);
                        arrayListA2 = null;
                    } else {
                        arrayListA2 = iVar.a("ipv6Obj", next, jSONObjectOptJSONObject5);
                    }
                    if ((arrayListA == null || arrayListA.isEmpty()) && (arrayListA2 == null || arrayListA2.isEmpty())) {
                        l.a("Httpdns request failed, host(%s), response has no valid ip", next);
                        map.put(next, null);
                    } else {
                        map.put(next, iVar.new e(arrayListA, arrayListA2, jA));
                    }
                    iVar = this;
                }
            }
            return map;
        } catch (JSONException e2) {
            e2.printStackTrace();
            l.a("Httpdns request failed, hostsOrTag(%s), response parse data json error", str2);
            return null;
        }
    }

    Map a(String str, String str2, d dVar) {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("isMsgOK", bool);
        map.put("isSignExpired", bool);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("msg");
            if (strOptString == null || strOptString.isEmpty()) {
                l.a("Httpdns request failed for %s(%s), response lack of msg", dVar.toString(), str2);
                return map;
            }
            if (!"SignatureExpired".equals(strOptString)) {
                if ("ok".equals(strOptString)) {
                    map.put("isMsgOK", Boolean.TRUE);
                    return map;
                }
                l.a("Httpdns request failed for %s(%s), response msg(%s) is not ok", dVar.toString(), str2, strOptString);
                return map;
            }
            int iOptInt = jSONObject.optInt("timestamp");
            if (iOptInt == 0) {
                l.a("Httpdns request failed for %s(%s), response get invalid timestamp", dVar.toString(), str2);
                return map;
            }
            this.i = ((long) iOptInt) - (System.currentTimeMillis() / 1000);
            map.put("isSignExpired", Boolean.TRUE);
            return map;
        } catch (JSONException e2) {
            e2.printStackTrace();
            l.a("Httpdns request failed for %s(%s), response parse json error", dVar.toString(), str2);
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Boolean bool) {
        try {
            if (bool.booleanValue()) {
                if (BDNetworkStateChangeReceiver.isIPv4Reachable()) {
                    int i = this.q + 1;
                    this.q = i;
                    l.a("requestV4IDCFailNum: %s", Integer.valueOf(i));
                } else if (BDNetworkStateChangeReceiver.isIPv6Reachable()) {
                    int i2 = this.r + 1;
                    this.r = i2;
                    l.a("requestV6IDCFailNum: %s", Integer.valueOf(i2));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(String str) {
        synchronized (this.l) {
            try {
                if (!this.m.contains(str)) {
                    this.m.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(String str, d dVar, a aVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        synchronized (this.k) {
            if (dVar.equals(d.DNLIST_HOSTS)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(Arrays.asList(str.split(",")));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (this.j.contains(str2)) {
                        l.a("Httpdns request request for host(%s) is in processing，will exclude it.", str2);
                        it.remove();
                    } else {
                        this.j.add(str2);
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                for (int i = 0; i < arrayList.size(); i++) {
                    sb2.append((String) arrayList.get(i));
                    sb2.append(",");
                }
                str = sb2.toString().replaceAll("^,*|,*$", "");
            }
            if (str != null && !str.isEmpty()) {
                try {
                    m.a().b().execute(new b(str, dVar, aVar));
                } catch (RejectedExecutionException e2) {
                    e2.printStackTrace();
                    l.a("Httpdns request failed, host(%s), async tasks has exceed the maximum thread limit.", str);
                }
            }
        }
    }

    public void a(ArrayList<String> arrayList, a aVar) {
        ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
        int i = 0;
        int i2 = 0;
        while (i < arrayList2.size()) {
            String str = "";
            int i3 = 0;
            while (true) {
                int i4 = this.s;
                if (i3 >= i4 || (i = i3 + (i4 * i2)) >= arrayList2.size()) {
                    break;
                }
                str = str + ((String) arrayList2.get(i)) + ",";
                i3++;
            }
            i2++;
            if (str != null && !str.isEmpty()) {
                String strSubstring = str.substring(0, str.length() - 1);
                l.a("Hosts for httpdns request is (%s) ", strSubstring);
                a(strSubstring, d.DNLIST_HOSTS, aVar);
            }
        }
    }

    void a(boolean z) {
        this.h = z;
    }
}
