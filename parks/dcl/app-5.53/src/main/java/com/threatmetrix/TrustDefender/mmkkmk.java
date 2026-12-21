package com.threatmetrix.TrustDefender;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class mmkkmk extends ddgdgg {

    /* JADX INFO: renamed from: b04420442т04420442т, reason: contains not printable characters */
    public static int f2192b0442044204420442 = 90;

    /* JADX INFO: renamed from: b0442т044204420442т, reason: contains not printable characters */
    public static int f2193b0442044204420442 = 2;

    /* JADX INFO: renamed from: bт0442044204420442т, reason: contains not printable characters */
    public static int f2194b0442044204420442 = 0;

    /* JADX INFO: renamed from: bт04420442т0442т, reason: contains not printable characters */
    private static final String f2195b044204420442;

    /* JADX INFO: renamed from: bтт044204420442т, reason: contains not printable characters */
    public static int f2196b044204420442 = 1;

    /* JADX INFO: renamed from: b044204420442т0442т, reason: contains not printable characters */
    private Request f2197b0442044204420442;

    /* JADX INFO: renamed from: b0442тт04420442т, reason: contains not printable characters */
    private Response f2198b044204420442;

    /* JADX INFO: renamed from: bт0442т04420442т, reason: contains not printable characters */
    private Call f2199b044204420442;

    /* JADX INFO: renamed from: bттт04420442т, reason: contains not printable characters */
    private final OkHttpClient f2200b04420442;

    static {
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(mmkkmk.class);
        int i = f2192b0442044204420442;
        if ((i * (f2196b044204420442 + i)) % m1971b041F041F() != 0) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = m1970b041F041F();
        }
        f2195b044204420442 = strM1514b041D041D041D;
    }

    public mmkkmk(mmmmkk mmmmkkVar, kkxxkk kkxxkkVar, List<String> list, List<String> list2) {
        super(mmmmkkVar, kkxxkkVar, list, list2);
        this.f2197b0442044204420442 = null;
        this.f2198b044204420442 = null;
        this.f2199b044204420442 = null;
        this.f2200b04420442 = mmmmkkVar.getClient();
    }

    /* JADX INFO: renamed from: b041F041FПП041FП, reason: contains not printable characters */
    public static int m1968b041F041F041F() {
        return 1;
    }

    /* JADX INFO: renamed from: b041FП041FП041FП, reason: contains not printable characters */
    private void m1969b041F041F041F(String str, kkkkxx kkkkxxVar) throws Throwable {
        Request requestBuild;
        Request.Builder builderUrl = new Request.Builder().url(str);
        String strM1247b044B044B = this.f1153b0412041204120412.m1247b044B044B();
        if (strM1247b044B044B != null) {
            Map<String, String> map = this.f1149b04120412041204120412;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("nњ>CDUџѠѡEJK\\Ѧ", (char) 4, (char) 4);
            Class cls = Character.TYPE;
            try {
                map.put((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "&E8F\u0002\u0017>=GN", '(', (char) 1), strM1247b044B044B);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        for (Map.Entry<String, String> entry : this.f1149b04120412041204120412.entrySet()) {
            if (entry.getValue() == null) {
                String str2 = f2195b044204420442;
                StringBuilder sb = new StringBuilder();
                String strM1426b043704370437 = wjjjjj.m1426b043704370437("[ψ+01BύώϏ278Iϔ", 'm', (char) 243, (char) 0);
                Class cls2 = Character.TYPE;
                try {
                    sb.append((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls2, cls2).invoke(null, "\u0016\u001c\u0012\u0011C\u0019\u0003\r\u0015\u0004=\u0003\u000b\r9", (char) 241, (char) 3));
                    sb.append(entry.getKey());
                    kkmkkk.i(str2, sb.toString());
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } else {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        if (kkkkxxVar != null) {
            FormBody.Builder builder = new FormBody.Builder();
            for (String str3 : kkkkxxVar.keySet()) {
                String strSubstring = (String) kkkkxxVar.get(str3);
                if (mkmmkm.m1925b042F042F042F(strSubstring)) {
                    Integer numM1439b042D042D = kkkkxxVar.m1439b042D042D(str3);
                    if (numM1439b042D042D != null && strSubstring.length() > numM1439b042D042D.intValue()) {
                        strSubstring = strSubstring.substring(0, numM1439b042D042D.intValue());
                    }
                    if (numM1439b042D042D == null && kkkkxxVar.m1441b042D042D() != 0 && strSubstring.length() > kkkkxxVar.m1441b042D042D()) {
                        strSubstring = strSubstring.substring(0, kkkkxxVar.m1441b042D042D());
                    }
                    builder.add(str3, strSubstring);
                }
            }
            builderUrl.post(builder.build());
        }
        synchronized (this) {
            try {
                requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
                this.f2197b0442044204420442 = requestBuild;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            OkHttpClient okHttpClient = this.f2200b04420442;
            Call callNewCall = okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild);
            this.f2199b044204420442 = callNewCall;
            Response responseExecute = callNewCall.execute();
            this.f2198b044204420442 = responseExecute;
            Handshake handshake = responseExecute.handshake();
            this.f1152b0412041204120412 = m1243b044B044B044B(handshake != null, handshake != null ? handshake.peerCertificates() : null, f2195b044204420442);
        } catch (IOException e3) {
            m1235b044B044B044B044B(e3);
            kkxxkk kkxxkkVar = this.f1148b04120412041204120412;
            if (kkxxkkVar == null || !kkxxkkVar.isCancelled()) {
                String str4 = f2195b044204420442;
                String strM1426b043704370438 = wjjjjj.m1426b043704370437("(ДЕx}~\u0010КЛ~\u0004\u0005\u0016Р", (char) 153, (char) 211, (char) 0);
                Class cls3 = Character.TYPE;
                try {
                    kkmkkk.e(str4, (String) gdddgd.class.getMethod(strM1426b043704370438, String.class, cls3, cls3, cls3).invoke(null, "y\u0016\u001f#\u001d\u001dY/+\\0$43+(:*e\u001c\u001a\u0012", Character.valueOf(SafeJsonPrimitive.NULL_CHAR), (char) 19, (char) 3), e3);
                    return;
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            }
            String str5 = f2195b044204420442;
            String strM1426b043704370439 = wjjjjj.m1426b043704370437("\u0016ҁejk|҆҇҈lqr\u0004ҍ", SafeJsonPrimitive.NULL_CHAR, (char) 19, (char) 3);
            Class cls4 = Character.TYPE;
            try {
                kkmkkk.i(str5, (String) gdddgd.class.getMethod(strM1426b043704370439, String.class, cls4, cls4).invoke(null, "O||}ut\u0007|\u0004\u00046\u0001\u0007\u000e\u007f\u000e\u000f\u0013\u000f\u0014\u0006\u0006B\b\u001a\u000bF\u001c\u0018I\u000e\r\u001b\u0011\u0014\u001cQ", (char) 4, (char) 4));
                mo1240b041304130413();
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (RuntimeException e6) {
            String str6 = f2195b044204420442;
            String strM1425b043704370438 = wjjjjj.m1425b043704370437("\rɺɹWZYhɴɳQTSbɮ", (char) 233, (char) 5);
            Class cls5 = Character.TYPE;
            try {
                kkmkkk.e(str6, (String) gdddgd.class.getMethod(strM1425b043704370438, String.class, cls5, cls5, cls5).invoke(null, "<[pcer\u001frvpwmrk'm\u0002mp|\u0002w~~K", 'm', (char) 243, (char) 0), e6);
                this.f1152b0412041204120412 = THMStatusCode.THM_Connection_Error;
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: b041FППП041FП, reason: contains not printable characters */
    public static int m1970b041F041F() {
        return 42;
    }

    /* JADX INFO: renamed from: bП041FПП041FП, reason: contains not printable characters */
    public static int m1971b041F041F() {
        return 2;
    }

    /* JADX INFO: renamed from: bПП041FП041FП, reason: contains not printable characters */
    public static int m1972b041F041F() {
        return 0;
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b04130413Г041304130413 */
    public long mo1230b04130413041304130413(String str) throws Throwable {
        m1969b041F041F041F(str, null);
        if (this.f2198b044204420442 == null || this.f1152b0412041204120412 != THMStatusCode.THM_OK) {
            return -1L;
        }
        int i = f2192b0442044204420442;
        if (((f2196b044204420442 + i) * i) % f2193b0442044204420442 != 0) {
            if (((i + m1968b041F041F041F()) * f2192b0442044204420442) % f2193b0442044204420442 != f2194b0442044204420442) {
                f2192b0442044204420442 = m1970b041F041F();
                f2194b0442044204420442 = m1970b041F041F();
            }
            f2192b0442044204420442 = 12;
            f2196b044204420442 = m1970b041F041F();
        }
        return this.f2198b044204420442.code();
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b0413Г0413041304130413 */
    public String mo1231b04130413041304130413() {
        Request request = this.f2197b0442044204420442;
        if (request == null) {
            return null;
        }
        HttpUrl httpUrlUrl = request.url();
        int i = f2192b0442044204420442;
        if (((f2196b044204420442 + i) * i) % m1971b041F041F() != f2194b0442044204420442) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = 9;
        }
        int i2 = f2192b0442044204420442;
        if (((f2196b044204420442 + i2) * i2) % f2193b0442044204420442 != f2194b0442044204420442) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = 35;
        }
        return httpUrlUrl.host();
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b041D041DНННН */
    public long mo1232b041D041D(String str, kkkkxx kkkkxxVar) throws Throwable {
        m1969b041F041F041F(str, kkkkxxVar);
        if (this.f2198b044204420442 != null) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    f2192b0442044204420442 = 79;
                    if (this.f1152b0412041204120412 == THMStatusCode.THM_OK) {
                        return this.f2198b044204420442.code();
                    }
                }
            }
        }
        if (((f2192b0442044204420442 + m1968b041F041F041F()) * f2192b0442044204420442) % f2193b0442044204420442 == f2194b0442044204420442) {
            return -1L;
        }
        f2192b0442044204420442 = m1970b041F041F();
        f2194b0442044204420442 = m1970b041F041F();
        return -1L;
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b041DННННН */
    public InputStream mo1233b041D() throws IOException {
        Response response = this.f2198b044204420442;
        if (response == null) {
            return null;
        }
        InputStream inputStreamByteStream = response.body().byteStream();
        int i = f2192b0442044204420442;
        int i2 = f2196b044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % f2193b0442044204420442 != f2194b0442044204420442) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = m1970b041F041F();
        }
        if ((i * i3) % f2193b0442044204420442 != 0) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = m1970b041F041F();
        }
        return inputStreamByteStream;
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bГ04130413041304130413 */
    public int mo1238b04130413041304130413() {
        int i = f2192b0442044204420442;
        int iM1968b041F041F041F = i * (m1968b041F041F041F() + i);
        int i2 = f2193b0442044204420442;
        if (iM1968b041F041F041F % i2 != 0) {
            f2192b0442044204420442 = 52;
            f2194b0442044204420442 = 94;
            if ((52 * (f2196b044204420442 + 52)) % i2 != 0) {
                f2192b0442044204420442 = 69;
                f2194b0442044204420442 = 2;
            }
        }
        Response response = this.f2198b044204420442;
        if (response != null) {
            return response.code();
        }
        return -1;
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bГ0413Г041304130413 */
    public void mo1239b0413041304130413() {
        if (this.f2198b044204420442 != null) {
            int i = f2192b0442044204420442;
            if ((i * (f2196b044204420442 + i)) % f2193b0442044204420442 != 0) {
                f2192b0442044204420442 = m1970b041F041F();
                f2194b0442044204420442 = 4;
            }
            this.f2198b044204420442.body().close();
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bГГ0413Г04130413 */
    public void mo1240b041304130413() {
        int i = f2192b0442044204420442;
        if ((i * (f2196b044204420442 + i)) % f2193b0442044204420442 != 0) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = m1970b041F041F();
        }
        Call call = this.f2199b044204420442;
        int i2 = f2192b0442044204420442;
        if ((i2 * (f2196b044204420442 + i2)) % f2193b0442044204420442 != 0) {
            f2192b0442044204420442 = m1970b041F041F();
            f2194b0442044204420442 = 38;
        }
        if (call != null) {
            this.f2199b044204420442.cancel();
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bН041DНННН */
    public String mo1241b041D() {
        Request request = this.f2197b0442044204420442;
        if (request != null) {
            return request.url().toString();
        }
        int iM1970b041F041F = m1970b041F041F() + f2196b044204420442;
        int iM1970b041F041F2 = m1970b041F041F();
        int i = f2192b0442044204420442;
        if (((f2196b044204420442 + i) * i) % f2193b0442044204420442 != m1972b041F041F()) {
            f2192b0442044204420442 = 97;
            f2194b0442044204420442 = m1970b041F041F();
        }
        if ((iM1970b041F041F * iM1970b041F041F2) % f2193b0442044204420442 != f2194b0442044204420442) {
            f2192b0442044204420442 = 94;
            f2194b0442044204420442 = m1970b041F041F();
        }
        return null;
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bНН041DННН */
    public void mo1242b041D() {
        synchronized (this) {
            this.f2197b0442044204420442 = null;
        }
        this.f1149b04120412041204120412.clear();
    }
}
