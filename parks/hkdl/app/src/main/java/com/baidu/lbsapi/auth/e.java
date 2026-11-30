package com.baidu.lbsapi.auth;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class e {
    private Context a;
    private HashMap<String, String> b = null;
    private b<String> c = null;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        a(String str, int i, String str2, String str3) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            com.baidu.lbsapi.auth.b.a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
            e.this.a(new g(e.this.a).a(e.this.b, this.a, this.b, this.c, this.d));
        }
    }

    interface b<Result> {
        void a(Result result);
    }

    protected e(Context context) {
        this.a = context;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        JSONObject jSONObject;
        if (str == null) {
            str = "";
        }
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("status", -1);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        b<String> bVar = this.c;
        if (bVar != null) {
            bVar.a(JSONObjectInstrumentation.toString(jSONObject));
        }
    }

    protected void a(HashMap<String, String> map, String str, int i, String str2, String str3, b<String> bVar) {
        this.b = a(map);
        this.c = bVar;
        new Thread(new a(str, i, str2, str3)).start();
    }
}
