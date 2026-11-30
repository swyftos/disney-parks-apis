package com.baidu.lbsapi.auth;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class f {
    private Context a;
    private List<HashMap<String, String>> b = null;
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
            f fVar = f.this;
            fVar.a(fVar.b, this.a, this.b, this.c, this.d);
        }
    }

    interface b<Result> {
        void a(Result result);
    }

    protected f(Context context) {
        this.a = context;
    }

    private List<HashMap<String, String>> a(HashMap<String, String> map, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            HashMap map2 = new HashMap();
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                String string = it.next().toString();
                map2.put(string, map.get(string));
            }
            arrayList.add(map2);
            return arrayList;
        }
        for (String str : strArr) {
            HashMap map3 = new HashMap();
            Iterator<String> it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                String string2 = it2.next().toString();
                map3.put(string2, map.get(string2));
            }
            map3.put("mcode", str);
            arrayList.add(map3);
        }
        return arrayList;
    }

    private void a(String str) {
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

    protected void a(HashMap<String, String> map, String[] strArr, String str, int i, String str2, String str3, b<String> bVar) {
        this.b = a(map, strArr);
        this.c = bVar;
        new Thread(new a(str, i, str2, str3)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<HashMap<String, String>> list, String str, int i, String str2, String str3) throws Throwable {
        int i2;
        com.baidu.lbsapi.auth.b.a("syncConnect start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        if (list == null || list.size() == 0) {
            com.baidu.lbsapi.auth.b.b("syncConnect failed,params list is null or size is 0");
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < list.size()) {
            com.baidu.lbsapi.auth.b.a("syncConnect resuest " + i3 + "  start!!!");
            HashMap<String, String> map = list.get(i3);
            g gVar = new g(this.a);
            if (gVar.a()) {
                String strA = gVar.a(map, str, i, str2, str3);
                if (strA == null) {
                    strA = "";
                }
                com.baidu.lbsapi.auth.b.a("syncConnect resuest " + i3 + "  result:" + strA);
                arrayList.add(strA);
                try {
                    JSONObject jSONObject = new JSONObject(strA);
                    if (jSONObject.has("status") && jSONObject.getInt("status") == 0) {
                        com.baidu.lbsapi.auth.b.a("auth end and break");
                        a(strA);
                        return;
                    }
                } catch (JSONException unused) {
                    com.baidu.lbsapi.auth.b.a("continue-------------------------------");
                }
            } else {
                com.baidu.lbsapi.auth.b.a("Current network is not available.");
                arrayList.add(ErrorMessage.a("Current network is not available."));
            }
            com.baidu.lbsapi.auth.b.a("syncConnect end");
            i3++;
        }
        com.baidu.lbsapi.auth.b.a("--iiiiii:" + i3 + "<><>paramList.size():" + list.size() + "<><>authResults.size():" + arrayList.size());
        if (list.size() <= 0 || i3 != list.size() || arrayList.size() <= 0 || i3 != arrayList.size() || (i2 = i3 - 1) <= 0) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i2));
            if (!jSONObject2.has("status") || jSONObject2.getInt("status") == 0) {
                return;
            }
            com.baidu.lbsapi.auth.b.a("i-1 result is not 0,return first result");
            a((String) arrayList.get(0));
        } catch (JSONException e) {
            a(ErrorMessage.a("JSONException:" + e.getMessage()));
        }
    }
}
