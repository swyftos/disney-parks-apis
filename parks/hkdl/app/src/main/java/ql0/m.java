package ql0;

import android.content.Context;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class m {

    @Instrumented
    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;
        final /* synthetic */ Context c;

        a(String str, c cVar, Context context) {
            this.a = str;
            this.b = cVar;
            this.c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(this.a)));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                }
                bufferedReader.close();
                JSONObject jSONObject = new JSONObject(sb.toString().trim());
                if (TextUtils.isEmpty(JSONObjectInstrumentation.toString(jSONObject))) {
                    throw new FileNotFoundException();
                }
                m.b(jSONObject, this.b, this.c);
            } catch (FileNotFoundException e) {
                j.a(e.getMessage());
            } catch (IOException e2) {
                j.a(e2.getMessage());
            } catch (JSONException e3) {
                j.a(e3.getMessage());
            }
        }
    }

    private static String a() {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "io.branch.preinstall.apps.path");
        } catch (Exception unused) {
            return null;
        }
    }

    public static void b(JSONObject jSONObject, c cVar, Context context) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                if (next.equals("apps") && (jSONObject.get(next) instanceof JSONObject) && jSONObject.getJSONObject(next).get(l0.v(context)) != null) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next).getJSONObject(l0.v(context));
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        u uVar = u.campaign;
                        if (next2.equals(uVar.getKey()) && TextUtils.isEmpty(y.D(context).z(uVar.getKey()))) {
                            cVar.C0(jSONObject2.get(next2).toString());
                        } else {
                            u uVar2 = u.partner;
                            if (next2.equals(uVar2.getKey()) && TextUtils.isEmpty(y.D(context).z(uVar2.getKey()))) {
                                cVar.D0(jSONObject2.get(next2).toString());
                            } else {
                                cVar.E0(next2, jSONObject2.get(next2).toString());
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                j.a(e.getMessage());
            }
        }
    }

    public static void c(c cVar, Context context) {
        if (cVar != null) {
            String strA = a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            d(strA, cVar, context);
        }
    }

    private static void d(String str, c cVar, Context context) {
        new Thread(new a(str, cVar, context)).start();
    }

    public static void e(Context context, HashMap<String, String> map) {
        c cVarP = c.P();
        y yVarD = y.D(context);
        if (TextUtils.isEmpty(yVarD.z(u.partner.getKey())) && TextUtils.isEmpty(yVarD.z(u.campaign.getKey()))) {
            t tVar = t.UTMCampaign;
            if (!TextUtils.isEmpty(map.get(tVar.getKey()))) {
                cVarP.C0(map.get(tVar.getKey()));
            }
            t tVar2 = t.UTMMedium;
            if (TextUtils.isEmpty(map.get(tVar2.getKey()))) {
                return;
            }
            cVarP.D0(map.get(tVar2.getKey()));
        }
    }
}
