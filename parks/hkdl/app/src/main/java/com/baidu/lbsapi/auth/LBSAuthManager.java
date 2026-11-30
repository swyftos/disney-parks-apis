package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.apptentive.android.sdk.Version;
import com.baidu.android.bbalbs.common.util.DeviceId;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public class LBSAuthManager {
    public static final int CODE_AUTHENTICATE_SUCC = 0;
    public static final int CODE_AUTHENTICATING = 602;
    public static final int CODE_INNER_ERROR = -1;
    public static final int CODE_KEY_NOT_EXIST = 101;
    public static final int CODE_NETWORK_FAILED = -11;
    public static final int CODE_NETWORK_INVALID = -10;
    public static final int CODE_UNAUTHENTICATE = 601;
    public static final String VERSION = "1.0.28";
    private static Context a = null;
    private static String b = null;
    private static int c = -1;
    private static String d;
    private static String e;
    private static h f;
    private static int g;
    private static LBSAuthManager i;
    private byte[] r;
    private static Hashtable<String, LBSAuthManagerListener> h = new Hashtable<>();
    private static String j = "";
    private static String k = "";
    private static String l = "";
    private static boolean m = false;
    private static String n = null;
    private e o = null;
    private f p = null;
    private boolean q = false;
    private final Handler s = new a(Looper.getMainLooper());

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            com.baidu.lbsapi.auth.b.a("handleMessage !!");
            if (message.what == 0) {
                LBSAuthManager.this.b((JSONObject) message.obj);
            }
            LBSAuthManagerListener lBSAuthManagerListener = (LBSAuthManagerListener) LBSAuthManager.h.get(message.getData().getString("listenerKey"));
            com.baidu.lbsapi.auth.b.a("handleMessage listener = " + lBSAuthManagerListener);
            if (lBSAuthManagerListener != null) {
                lBSAuthManagerListener.onAuthResult(message.what, message.obj.toString());
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ Hashtable e;

        b(int i, boolean z, String str, String str2, Hashtable hashtable) {
            this.a = i;
            this.b = z;
            this.c = str;
            this.d = str2;
            this.e = hashtable;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.baidu.lbsapi.auth.b.a("status = " + this.a + "; forced = " + this.b + "checkAK = " + LBSAuthManager.this.a(this.c));
            int i = this.a;
            if (i != 601 && !this.b && i != -1 && !LBSAuthManager.this.a(this.c)) {
                if (602 != this.a) {
                    com.baidu.lbsapi.auth.b.a("authenticate else");
                    LBSAuthManager.this.a((String) null, this.c);
                    return;
                } else {
                    com.baidu.lbsapi.auth.b.a("authenticate wait ");
                    if (LBSAuthManager.f != null) {
                        LBSAuthManager.f.b();
                    }
                    LBSAuthManager.this.a((String) null, this.c);
                    return;
                }
            }
            com.baidu.lbsapi.auth.b.a("authenticate sendAuthRequest");
            String[] strArrB = com.baidu.lbsapi.auth.d.b(LBSAuthManager.a);
            if (strArrB == null || strArrB.length <= 1) {
                LBSAuthManager.this.a(this.b, this.d, this.e, this.c, LBSAuthManager.b, LBSAuthManager.c, LBSAuthManager.d, LBSAuthManager.e);
                return;
            }
            com.baidu.lbsapi.auth.b.a("authStrings.length:" + strArrB.length);
            com.baidu.lbsapi.auth.b.a("more sha1 auth");
            LBSAuthManager.this.a(this.b, this.d, (Hashtable<String, String>) this.e, strArrB, this.c, LBSAuthManager.b, LBSAuthManager.c, LBSAuthManager.d, LBSAuthManager.e);
        }
    }

    class c implements e.b<String> {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // com.baidu.lbsapi.auth.e.b
        public void a(String str) {
            LBSAuthManager.this.a(str, this.a);
        }
    }

    class d implements f.b<String> {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // com.baidu.lbsapi.auth.f.b
        public void a(String str) {
            LBSAuthManager.this.a(str, this.a);
        }
    }

    private LBSAuthManager(Context context) {
        a = context;
        h hVar = f;
        if (hVar != null && !hVar.isAlive()) {
            f = null;
        }
        com.baidu.lbsapi.auth.b.c("BaiduApiAuth SDK Version:1.0.28");
        h();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081 A[PHI: r5
  0x0081: PHI (r5v9 java.io.FileInputStream) = (r5v8 java.io.FileInputStream), (r5v10 java.io.FileInputStream) binds: [B:35:0x006f, B:42:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    private String a(int i2) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable th;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        try {
            fileInputStream = new FileInputStream(new File("/proc/" + i2 + "/cmdline"));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String line = bufferedReader.readLine();
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                        return line;
                    } catch (FileNotFoundException unused) {
                        if (bufferedReader != 0) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (IOException unused2) {
                        if (bufferedReader != 0) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused3) {
                    bufferedReader = 0;
                } catch (IOException unused4) {
                    bufferedReader = 0;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException unused5) {
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                if (bufferedReader != 0) {
                    bufferedReader.close();
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (IOException unused6) {
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                if (bufferedReader != 0) {
                    bufferedReader.close();
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader = null;
            }
        } catch (FileNotFoundException unused7) {
            fileInputStream = null;
            inputStreamReader = null;
        } catch (IOException unused8) {
            fileInputStream = null;
            inputStreamReader = null;
        } catch (Throwable th5) {
            inputStreamReader = null;
            th = th5;
            fileInputStream = null;
        }
    }

    private int b(String str) {
        int i2 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i2 = jSONObject.getInt("status");
            if (jSONObject.has("current") && i2 == 0) {
                long j2 = jSONObject.getLong("current");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((jCurrentTimeMillis - j2) / 3600000.0d < 24.0d) {
                    if (this.q) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                        if (!simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j2)))) {
                        }
                    }
                }
                i2 = 601;
            }
            if (jSONObject.has("current") && i2 == 602) {
                if ((System.currentTimeMillis() - jSONObject.getLong("current")) / 1000 > 180.0d) {
                    return CODE_UNAUTHENTICATE;
                }
            }
            return i2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return i2;
        }
    }

    public static LBSAuthManager getInstance(Context context) {
        if (i == null) {
            synchronized (LBSAuthManager.class) {
                try {
                    if (i == null) {
                        i = new LBSAuthManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (context != null) {
            a = context;
        } else if (com.baidu.lbsapi.auth.b.a) {
            com.baidu.lbsapi.auth.b.b("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return i;
    }

    private void h() {
        synchronized (LBSAuthManager.class) {
            if (f == null) {
                h hVar = new h("auth");
                f = hVar;
                hVar.start();
                while (f.a == null) {
                    try {
                        com.baidu.lbsapi.auth.b.a("wait for create auth thread.");
                        Thread.sleep(3L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    private String i() {
        return a.getSharedPreferences("authStatus_" + a(a), 0).getString("status", "{\"status\":601}");
    }

    private String j() {
        try {
            JSONObject jSONObject = new JSONObject(i());
            return !jSONObject.has("extend") ? "" : jSONObject.getString("extend");
        } catch (JSONException unused) {
            return "";
        }
    }

    public int authenticate(boolean z, String str, Hashtable<String, String> hashtable, LBSAuthManagerListener lBSAuthManagerListener) {
        synchronized (LBSAuthManager.class) {
            boolean z2 = false;
            if (hashtable != null) {
                try {
                    String str2 = hashtable.get("zero_auth");
                    if (str2 != null && Integer.valueOf(str2).intValue() == 1) {
                        z2 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.q = z2;
            String str3 = System.currentTimeMillis() + "";
            if (lBSAuthManagerListener != null) {
                h.put(str3, lBSAuthManagerListener);
            }
            String strA = a(a, str3);
            if (strA != null && !strA.equals("")) {
                g++;
                com.baidu.lbsapi.auth.b.a(" mAuthCounter  ++ = " + g);
                String strI = i();
                com.baidu.lbsapi.auth.b.a("getAuthMessage from cache:" + strI);
                int iB = b(strI);
                if (iB == 601) {
                    try {
                        JSONObject jSONObjectPut = new JSONObject().put("status", CODE_AUTHENTICATING);
                        c(jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
                h();
                h hVar = f;
                if (hVar != null && hVar.a != null) {
                    com.baidu.lbsapi.auth.b.a("mThreadLooper.mHandler = " + f.a);
                    f.a.post(new b(iB, z, str3, str, hashtable));
                    return iB;
                }
                return -1;
            }
            return CODE_KEY_NOT_EXIST;
        }
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.r) != null && bArr.length > 0) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                byte[] bArrA = com.baidu.lbsapi.auth.c.a(str.getBytes(charset));
                byte[] bArr2 = this.r;
                return new String(com.baidu.lbsapi.auth.a.a(bArr2, bArr2, bArrA), charset);
            } catch (Exception e2) {
                LogInstrumentation.e("LBSAuthManager", "decodeAESMessage", e2);
            }
        }
        return null;
    }

    public String getCUID() {
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        if (a == null) {
            return "";
        }
        try {
            com.baidu.lbsapi.auth.b.a("mIsPrivacyMode " + m);
            if (m) {
                String cuid = DeviceId.getCUID(a);
                n = cuid;
                com.baidu.lbsapi.auth.b.a("getCUID: " + cuid);
                return cuid;
            }
            SharedPreferences sharedPreferences = a.getSharedPreferences("Map_Privacy", 0);
            if (sharedPreferences.contains("cuid")) {
                return sharedPreferences.getString("cuid", "");
            }
            String str = i.a(UUID.randomUUID().toString().getBytes(), true) + "|MAPSDK001";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("cuid", str);
            editorEdit.apply();
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getKey() {
        Context context = a;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = a;
        return context == null ? "" : com.baidu.lbsapi.auth.d.a(context);
    }

    public boolean getPrivacyMode() {
        return m;
    }

    public String getPublicKey(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setAndroidId(String str) {
        if (a == null || TextUtils.isEmpty(str)) {
            return;
        }
        k = str;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        d = str;
        e = str2;
    }

    public void setKey(String str) {
        if (a == null || TextUtils.isEmpty(str)) {
            return;
        }
        j = str;
    }

    public void setPackageName(String str) {
        l = str;
    }

    public void setPrivacyMode(boolean z) {
        Context context = a;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!z) {
            m = sharedPreferences.getBoolean("privacyMode", false);
            return;
        }
        editorEdit.putBoolean("privacyMode", z);
        editorEdit.apply();
        m = z;
    }

    public void setProxy(String str, int i2) {
        b = str;
        c = i2;
    }

    private String a(Context context) throws Throwable {
        String strA;
        try {
            strA = a(Process.myPid());
        } catch (IOException unused) {
            strA = null;
        }
        return strA != null ? strA : a.getPackageName();
    }

    private void c(String str) {
        a.getSharedPreferences("authStatus_" + a(a), 0).edit().putString("status", str).apply();
    }

    private String a(Context context, String str) {
        String strA;
        LBSAuthManagerListener lBSAuthManagerListener;
        String str2 = "";
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                String string = bundle.getString("com.baidu.lbsapi.API_KEY");
                if (string != null) {
                    try {
                        if (string.equals("")) {
                        }
                        return string;
                    } catch (PackageManager.NameNotFoundException unused) {
                        str2 = string;
                        LBSAuthManagerListener lBSAuthManagerListener2 = h.get(str);
                        if (lBSAuthManagerListener2 != null) {
                            lBSAuthManagerListener2.onAuthResult(CODE_KEY_NOT_EXIST, ErrorMessage.a(CODE_KEY_NOT_EXIST, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                        }
                        return str2;
                    }
                }
                LBSAuthManagerListener lBSAuthManagerListener3 = h.get(str);
                if (lBSAuthManagerListener3 != null) {
                    strA = ErrorMessage.a(CODE_KEY_NOT_EXIST, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值");
                    str2 = string;
                    lBSAuthManagerListener = lBSAuthManagerListener3;
                }
                return string;
            }
            lBSAuthManagerListener = h.get(str);
            if (lBSAuthManagerListener == null) {
                return "";
            }
            strA = ErrorMessage.a(CODE_KEY_NOT_EXIST, "AndroidManifest.xml的application中没有meta-data标签");
            lBSAuthManagerListener.onAuthResult(CODE_KEY_NOT_EXIST, strA);
            return str2;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("en")) {
            return;
        }
        if (jSONObject.optInt("en", 0) == 0) {
            if (jSONObject.optString("ck").length() > 0) {
                this.r = com.baidu.lbsapi.auth.c.a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        } else {
            a(jSONObject, "ak");
            a(jSONObject, "ck");
            a(jSONObject, "sk");
            a(jSONObject, "uid");
            a(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str, String str2) {
        h hVar;
        if (str == null) {
            try {
                str = i();
            } catch (Throwable th) {
                throw th;
            }
        }
        Message messageObtainMessage = this.s.obtainMessage();
        int i2 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            if (!jSONObject.has("current")) {
                jSONObject.put("current", System.currentTimeMillis());
            }
            c(JSONObjectInstrumentation.toString(jSONObject));
            if (jSONObject.has("current")) {
                jSONObject.remove("current");
            }
            i2 = jSONObject.getInt("status");
            messageObtainMessage.what = i2;
            messageObtainMessage.obj = jSONObject;
            Bundle bundle = new Bundle();
            bundle.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle);
            this.s.sendMessage(messageObtainMessage);
        } catch (JSONException e2) {
            e2.printStackTrace();
            messageObtainMessage.what = i2;
            messageObtainMessage.obj = new JSONObject();
            Bundle bundle2 = new Bundle();
            bundle2.putString("listenerKey", str2);
            messageObtainMessage.setData(bundle2);
            this.s.sendMessage(messageObtainMessage);
        }
        h hVar2 = f;
        if (hVar2 != null) {
            hVar2.a();
        }
        g--;
        com.baidu.lbsapi.auth.b.a("httpRequest called mAuthCounter-- = " + g);
        if (g == 0 && (hVar = f) != null) {
            hVar.c();
            f = null;
        }
    }

    private void a(HashMap<String, String> map, String str, String str2) {
        if (map == null || map.size() <= 0 || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        try {
            String strB = j.b(str2);
            if (strB == null || strB.length() <= 0) {
                map.put(str, str2);
            } else {
                map.put(str, strB);
            }
        } catch (Exception e2) {
            map.put(str, str2);
            LogInstrumentation.e("LBSAuthManager", "encodeAuthParam", e2);
        }
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        if (jSONObject.has("ck")) {
            jSONObject.remove("ck");
        }
        if (jSONObject.has("en")) {
            jSONObject.remove("en");
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.length() <= 0 || str == null || str.length() <= 0 || !jSONObject.has(str)) {
            return;
        }
        try {
            byte[] bArrA = j.a(jSONObject.optString(str));
            if (bArrA != null && bArrA.length > 0) {
                jSONObject.put(str, new String(bArrA, StandardCharsets.UTF_8));
                if ("ck".equals(str)) {
                    this.r = bArrA;
                    return;
                }
                return;
            }
            jSONObject.put(str, "");
            jSONObject.put("decode_status", -1);
        } catch (Exception e2) {
            LogInstrumentation.e("LBSAuthManager", " decodeAuthResult ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, Hashtable<String, String> hashtable, String str2, String str3, int i2, String str4, String str5) {
        String strA;
        String strA2 = a(a, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        j.a();
        map.put("pk", j.b() != null ? j.b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        com.baidu.lbsapi.auth.b.a("url:https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        a(map, "ak", strA2);
        com.baidu.lbsapi.auth.b.a("ak:" + map.get("ak"));
        a(map, "mcode", com.baidu.lbsapi.auth.d.a(a));
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry<String, String> entry : hashtable.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map.put(key, value);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(k) ? getCUID() : n;
        com.baidu.lbsapi.auth.b.a("cuid:" + n);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", a.getPackageName());
        map.put(Version.TYPE, VERSION);
        map.put("macaddr", "");
        try {
            strA = com.baidu.lbsapi.auth.d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            map.put("language", "");
        } else {
            map.put("language", strA);
        }
        if (z) {
            map.put("force", z ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strJ = j();
        if (!TextUtils.isEmpty(strJ)) {
            map.put("extend", strJ);
        }
        e eVar = new e(a);
        this.o = eVar;
        eVar.a(map, str3, i2, str4, str5, new c(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, Hashtable<String, String> hashtable, String[] strArr, String str2, String str3, int i2, String str4, String str5) {
        String strA;
        String strA2 = a(a, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        j.a();
        map.put("pk", j.b() != null ? j.b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        map.put("output", "json");
        a(map, "ak", strA2);
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry<String, String> entry : hashtable.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    map.put(key, value);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(k) ? getCUID() : n;
        com.baidu.lbsapi.auth.b.a("sendAuthRequests : cuid: " + cuid);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", a.getPackageName());
        map.put(Version.TYPE, VERSION);
        map.put("macaddr", "");
        try {
            strA = com.baidu.lbsapi.auth.d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            map.put("language", "");
        } else {
            map.put("language", strA);
        }
        if (z) {
            map.put("force", z ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strJ = j();
        if (!TextUtils.isEmpty(strJ)) {
            map.put("extend", strJ);
        }
        String[] strArr2 = new String[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String strB = j.b(strArr[i3]);
            if (strB == null || strB.length() <= 0) {
                strArr2[i3] = strArr[i3];
            } else {
                strArr2[i3] = strB;
            }
        }
        f fVar = new f(a);
        this.p = fVar;
        fVar.a(map, strArr2, str3, i2, str4, str5, new d(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        String string;
        String strA = a(a, str);
        try {
            JSONObject jSONObject = new JSONObject(i());
            if (!jSONObject.has("ak")) {
                return true;
            }
            string = jSONObject.getString("ak");
        } catch (JSONException e2) {
            e2.printStackTrace();
            string = "";
        }
        return (strA == null || string == null || strA.equals(string)) ? false : true;
    }
}
