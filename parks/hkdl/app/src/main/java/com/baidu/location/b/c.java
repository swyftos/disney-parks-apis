package com.baidu.location.b;

import android.content.Context;
import android.os.Environment;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Instrumented
public class c {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11147a = new c();
    }

    private c() {
    }

    public static c a() {
        return b.f11147a;
    }

    public void a(Context context) {
        LogInstrumentation.d("UrlConfigManger", "updateUrl");
        if (context == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getExternalFilesDir(Environment.DIRECTORY_MOVIES));
            String str = File.separator;
            sb.append(str);
            sb.append("baiduLocDev");
            sb.append(str);
            sb.append("loc_local_config");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            try {
                if (!new File(string).exists()) {
                    LogInstrumentation.d("baidu_location_dev", "loc_local_config not exit...");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(string);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i6 = fileInputStream.read(bArr);
                    if (i6 <= 0) {
                        fileInputStream.close();
                        a(sb2.toString());
                        return;
                    }
                    sb2.append(new String(bArr, 0, i6));
                }
            } catch (FileNotFoundException | IOException e7) {
                e7.printStackTrace();
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    private void a(String str, String str2, String str3) {
        LogInstrumentation.d("UrlConfigManger", "setConfig");
        LogInstrumentation.d("baidu_location_dev", "type:" + str + ", owner: " + str2 + " ,url: " + str3);
        if (str2.contains("default_owner") || "default_url".equals(str3) || !str3.contains("https")) {
            LogInstrumentation.d("baidu_location_dev", "url 不合法");
            return;
        }
        str.getClass();
        switch (str) {
            case "indoor_roadnet":
                com.baidu.location.e.e.d = str3;
                break;
            case "vdr_log_update":
                com.baidu.location.e.e.g = str3;
                break;
            case "hdyawupdate":
                com.baidu.location.e.e.i = str3;
                break;
            case "basement_inout":
                com.baidu.location.e.e.j = str3;
                break;
            case "indoor_poi_data":
                com.baidu.location.e.e.f = str3;
                break;
            case "loc":
                com.baidu.location.e.e.b = str3;
                break;
            case "cfgs":
                com.baidu.location.e.e.c = str3;
                break;
            case "indoor_rects":
                com.baidu.location.e.e.e = str3;
                break;
        }
    }

    private boolean a(String str) {
        JSONArray jSONArrayOptJSONArray;
        LogInstrumentation.d("UrlConfigManger", "parseConfig");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("url_config") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("url_config")) == null) {
                return true;
            }
            for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i6);
                a(jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("owner"), jSONObjectOptJSONObject.optString("url"));
            }
            return true;
        } catch (JSONException e7) {
            e7.printStackTrace();
            return false;
        }
    }
}
