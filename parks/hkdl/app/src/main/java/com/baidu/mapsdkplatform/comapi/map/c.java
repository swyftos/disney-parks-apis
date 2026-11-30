package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class c {
    private static final String a = "c";
    private AsyncHttpClient b;

    class a extends HttpClient.ProtoResultCallback {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ InterfaceC0102c c;

        a(Context context, String str, InterfaceC0102c interfaceC0102c) {
            this.a = context;
            this.b = str;
            this.c = interfaceC0102c;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            String strA = c.this.a(this.a, this.b);
            if (!c.this.b(strA)) {
                strA = null;
            }
            InterfaceC0102c interfaceC0102c = this.c;
            if (interfaceC0102c != null) {
                interfaceC0102c.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strA);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap failed error = " + httpStateError.ordinal());
            }
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            c.this.a(this.a, str, this.b, this.c);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap result = " + str);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.c$c, reason: collision with other inner class name */
    public interface InterfaceC0102c {
        void onCustomMapStyleLoadFailed(int i, String str, String str2);

        void onCustomMapStyleLoadSuccess(boolean z, String str);

        void onPreLoadLastCustomMapStyle(String str);
    }

    private static class d {
        private static final c a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    private c() {
        this.b = new AsyncHttpClient();
    }

    private void b(Context context, String str, String str2, InterfaceC0102c interfaceC0102c) {
        this.b.get(str, new a(context, str2, interfaceC0102c));
    }

    private String b(Context context, String str) {
        if (!b(a(context, str))) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(a(context));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = ((JSONObject) jSONArray.opt(i)).optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            }
        } catch (JSONException unused) {
        }
        return "";
    }

    public static c a() {
        return d.a;
    }

    public void a(Context context, String str, InterfaceC0102c interfaceC0102c) {
        a(context, str, true, interfaceC0102c);
    }

    private void a(Context context, String str, boolean z, InterfaceC0102c interfaceC0102c) {
        String strA = a(context, str);
        if (!b(strA)) {
            strA = null;
        }
        if (interfaceC0102c != null) {
            interfaceC0102c.onPreLoadLastCustomMapStyle(strA);
        }
        if (!NetworkUtil.isNetworkAvailable(context)) {
            if (interfaceC0102c != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NETWORK_ERROR;
                interfaceC0102c.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strA);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strA2 = a(context, str, z);
        if (TextUtils.isEmpty(strA2)) {
            LogInstrumentation.e(a, "build request url failed");
        } else {
            b(context, strA2, str, interfaceC0102c);
        }
    }

    class b implements com.baidu.mapsdkplatform.comapi.commonutils.c.c.d {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ InterfaceC0102c c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        b(Context context, String str, InterfaceC0102c interfaceC0102c, String str2, String str3) {
            this.a = context;
            this.b = str;
            this.c = interfaceC0102c;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.c.c.d
        public void a(File file) throws Throwable {
            boolean zA = c.this.a(this.a, file, this.b);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap loadStyleFile success ret = " + zA);
            }
            if (zA) {
                c.this.a(this.a, this.b, this.d);
                if (this.c != null) {
                    this.c.onCustomMapStyleLoadSuccess(true, c.this.b(this.e) ? this.e : null);
                    return;
                }
                return;
            }
            InterfaceC0102c interfaceC0102c = this.c;
            if (interfaceC0102c != null) {
                interfaceC0102c.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "UnZipStyleFile onFailed", null);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.c.c.d
        public void a() {
            InterfaceC0102c interfaceC0102c = this.c;
            if (interfaceC0102c != null) {
                interfaceC0102c.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "loadStyleFile onFailed", null);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("CustomMap loadStyleFile failed");
            }
        }
    }

    private String a(Context context, String str, boolean z) {
        if (context == null) {
            return "";
        }
        String strB = b(context, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        if (z) {
            linkedHashMap.put("type", "publish");
        } else {
            linkedHashMap.put("type", "edit");
        }
        linkedHashMap.put("md5", strB);
        linkedHashMap.put("token", SyncSysInfo.getAuthToken());
        String str2 = a(linkedHashMap) + SyncSysInfo.getPhoneInfo();
        return a("api.map.baidu.com/sdkproxy/v2/lbs_androidsdk/custom/v2/getjsonstyle") + "?" + (str2 + "&sign=" + AppMD5.getSignMD5String(str2));
    }

    private String a(Map<String, String> map) {
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : map.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(map.get(str));
            if (i == 0) {
                sb.append(str);
                sb.append("=");
                sb.append(strEncodeUrlParamsValue);
            } else {
                sb.append("&");
                sb.append(str);
                sb.append("=");
                sb.append(strEncodeUrlParamsValue);
            }
            i++;
        }
        return sb.toString();
    }

    private String a(String str) {
        if (HttpClient.isHttpsEnable) {
            return "https://" + str;
        }
        return "http://" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, InterfaceC0102c interfaceC0102c) {
        String strA = a(context, str2);
        String str3 = b(strA) ? strA : null;
        if (TextUtils.isEmpty(str)) {
            if (interfaceC0102c != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.SERVER_ERROR;
                interfaceC0102c.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), str3);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("message");
            if (!a(iOptInt, strA)) {
                if (interfaceC0102c != null) {
                    interfaceC0102c.onCustomMapStyleLoadSuccess(false, str3);
                }
            } else {
                if (iOptInt != 0) {
                    if (interfaceC0102c != null) {
                        interfaceC0102c.onCustomMapStyleLoadFailed(iOptInt, strOptString, str3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                    a(context, jSONObjectOptJSONObject.optString("pb_url", ""), str2, jSONObjectOptJSONObject.optString("md5", ""), interfaceC0102c);
                } else if (interfaceC0102c != null) {
                    interfaceC0102c.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.SERVER_ERROR.ordinal(), "custom style data is null", str3);
                }
            }
        } catch (JSONException unused) {
            if (interfaceC0102c != null) {
                interfaceC0102c.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "parse response result failed", str3);
            }
        }
    }

    private boolean a(int i, String str) {
        return (103 == i && b(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getAbsolutePath() + File.separator + "sc_sty_" + str + ".sty";
    }

    private void a(Context context, String str, String str2, String str3, InterfaceC0102c interfaceC0102c) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        String strA = a(str);
        String strA2 = a(context, str2);
        new com.baidu.mapsdkplatform.comapi.commonutils.c.c().a(strA, context.getFilesDir().getAbsolutePath(), str2 + ".zip", 2, new b(context, str2, interfaceC0102c, str3, strA2));
    }

    private String a(Context context) throws Throwable {
        BufferedReader bufferedReader;
        IOException e;
        BufferedReader bufferedReader2 = null;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        return "";
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                }
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
            bufferedReader.close();
            return sb.toString();
        } catch (IOException e6) {
            bufferedReader = null;
            e = e6;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2) throws Throwable {
        JSONArray jSONArray;
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        String strA = a(context);
        PrintWriter printWriter = null;
        try {
            try {
                if (TextUtils.isEmpty(strA)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(strA);
                }
                int length = jSONArray.length();
                if (length == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    jSONArray.put(jSONObject);
                } else {
                    int i = 0;
                    JSONObject jSONObject2 = null;
                    while (true) {
                        if (i >= length) {
                            i = -1;
                            break;
                        }
                        jSONObject2 = (JSONObject) jSONArray.opt(i);
                        if (jSONObject2 != null && jSONObject2.has(str)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i != -1 && jSONObject2 != null) {
                        jSONObject2.put(str, str2);
                        jSONArray.put(i, jSONObject2);
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str, str2);
                        jSONArray.put(jSONObject3);
                    }
                }
                PrintWriter printWriter2 = new PrintWriter(new FileWriter(file.getAbsoluteFile()));
                try {
                    printWriter2.write(JSONArrayInstrumentation.toString(jSONArray));
                    printWriter2.close();
                } catch (Exception e) {
                    e = e;
                    printWriter = printWriter2;
                    e.printStackTrace();
                    if (printWriter != null) {
                        printWriter.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    printWriter = printWriter2;
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context, File file, String str) throws Throwable {
        if (file == null || context == null) {
            return false;
        }
        ZipFile zipFile = null;
        try {
            try {
                try {
                    ZipFile zipFile2 = new ZipFile(file.getAbsoluteFile());
                    try {
                        ZipEntry entry = zipFile2.getEntry(str + ".sty");
                        if (entry == null) {
                            try {
                                zipFile2.close();
                                return false;
                            } catch (IOException e) {
                                LogInstrumentation.e(a, "Close zipFile failed", e);
                                return false;
                            }
                        }
                        boolean zA = a(zipFile2.getInputStream(entry), new FileOutputStream(new File(a(context, str))));
                        file.delete();
                        try {
                            zipFile2.close();
                            return zA;
                        } catch (IOException e2) {
                            LogInstrumentation.e(a, "Close zipFile failed", e2);
                            return zA;
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a, "unzip style file FileNotFoundException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (IOException e4) {
                        e = e4;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a, "unzip style file IOException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (IllegalStateException e5) {
                        e = e5;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a, "unzip style file IllegalStateException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (NullPointerException e6) {
                        e = e6;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a, "unzip style file NullPointerException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (SecurityException e10) {
                        e = e10;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a, "unzip style file SecurityException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (ZipException e11) {
                        e = e11;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a, "unzip style file ZipException", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (Exception unused) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException e12) {
                                LogInstrumentation.e(a, "Close zipFile failed", e12);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e13) {
                    LogInstrumentation.e(a, "Close zipFile failed", e13);
                    return false;
                }
            } catch (FileNotFoundException e14) {
                e = e14;
            } catch (IOException e15) {
                e = e15;
            } catch (IllegalStateException e16) {
                e = e16;
            } catch (NullPointerException e17) {
                e = e17;
            } catch (SecurityException e18) {
                e = e18;
            } catch (ZipException e19) {
                e = e19;
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException, NullPointerException {
        if (inputStream == null || fileOutputStream == null) {
            return false;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            } catch (Throwable th2) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    LogInstrumentation.e(a, "Close InputStream error", e);
                }
                try {
                    fileOutputStream.close();
                    throw th2;
                } catch (IOException e2) {
                    LogInstrumentation.e(a, "Close OutputStream error", e2);
                    throw th2;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e3) {
            LogInstrumentation.e(a, "Close InputStream error", e3);
        }
        try {
            fileOutputStream.close();
            return true;
        } catch (IOException e4) {
            LogInstrumentation.e(a, "Close OutputStream error", e4);
            return true;
        }
    }
}
