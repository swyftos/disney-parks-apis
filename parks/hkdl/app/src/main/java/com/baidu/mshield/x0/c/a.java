package com.baidu.mshield.x0.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a extends b {
    public static String a = "";

    /* JADX INFO: renamed from: com.baidu.mshield.x0.c.a$a, reason: collision with other inner class name */
    @Instrumented
    public static class C0111a extends TimerTask {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ com.baidu.mshield.x0.l.a c;

        public C0111a(JSONObject jSONObject, Context context, com.baidu.mshield.x0.l.a aVar) {
            this.a = jSONObject;
            this.b = context;
            this.c = aVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            String str2;
            String str3;
            int i;
            String str4 = "4";
            try {
                int iOptInt = this.a.optInt("1", 0);
                String strOptString = this.a.optString("4", "");
                String strOptString2 = this.a.optString("5", "");
                String strOptString3 = this.a.optString("6", "");
                int iOptInt2 = this.a.has("7") ? this.a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                com.baidu.mshield.b.c.a.b("detect app encryptStr====" + a.a);
                String strB = com.baidu.xclient.gdid.a.b(a.a);
                com.baidu.mshield.b.c.a.b("detect app decryptStr====" + strB);
                JSONObject jSONObject = !TextUtils.isEmpty(strB) ? new JSONObject(strB) : new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                String str5 = "8";
                String str6 = "0";
                if (jSONObject.length() > 0) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str7 = strOptString2;
                        String next = itKeys.next();
                        String str8 = strOptString;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        JSONObject jSONObject3 = jSONObject;
                        String strOptString4 = jSONObjectOptJSONObject.optString("p");
                        String str9 = strValueOf;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = jSONObject2;
                        PackageInfo packageInfoB = b.b(this.b, strOptString4);
                        if (packageInfoB != null) {
                            str2 = next;
                            if (iOptInt == 1) {
                                jSONObject4.put(str6, e.a(new File(packageInfoB.applicationInfo.sourceDir)));
                            }
                            jSONObject4.put("1", "1");
                            if (b.c(this.b, strOptString4)) {
                                jSONObject4.put(str4, "1");
                            } else {
                                jSONObject4.put(str4, str6);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    iOptInt2 = iOptInt2;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    str6 = str6;
                                    String next2 = itKeys2.next();
                                    str5 = str5;
                                    String strOptString5 = jSONObjectOptJSONObject2.optString(next2);
                                    if (!TextUtils.isEmpty(strOptString5)) {
                                        JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString5).exists()) {
                                            String[] strArrA = com.baidu.mshield.b.a.b.a(strOptString5);
                                            stringBuffer.append(strArrA[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrA[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrA[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrA[3]);
                                        }
                                        arrayList.add(strOptString5);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        jSONObjectOptJSONObject2 = jSONObject7;
                                    }
                                }
                            }
                            String str10 = str5;
                            JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                            String str11 = str6;
                            int i2 = iOptInt2;
                            jSONObject4.put("3", String.valueOf(b.a(this.b, strOptString4, arrayList)));
                            jSONObject4.put("5", JSONObjectInstrumentation.toString(jSONObject6));
                            jSONObject4.put("6", packageInfoB.firstInstallTime);
                            jSONObject4.put("7", packageInfoB.lastUpdateTime);
                            if (jSONObject8 == null || jSONObject8.length() <= 0) {
                                str5 = str10;
                                str3 = str11;
                                jSONObject4.put(str5, str3);
                            } else {
                                str5 = str10;
                                jSONObject4.put(str5, "1");
                                str3 = str11;
                            }
                            jSONObject4.put("9", packageInfoB.versionName);
                            i = i2;
                            if (i == 1) {
                                String[] strArrA2 = b.a(this.b, strOptString4);
                                for (int i3 = 0; i3 < strArrA2.length; i3++) {
                                    String str12 = strArrA2[i3];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str12)) {
                                        String[] strArrA3 = com.baidu.mshield.b.a.b.a(str12);
                                        stringBuffer2.append(strArrA3[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrA3[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrA3[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrA3[3]);
                                    }
                                    jSONObject4.put(String.valueOf(i3 + 10), stringBuffer2.toString());
                                }
                            }
                        } else {
                            str = str4;
                            iOptInt = iOptInt;
                            str2 = next;
                            str3 = str6;
                            i = iOptInt2;
                            jSONObject4.put("1", str3);
                        }
                        jSONObject5.put(str2, jSONObject4);
                        str6 = str3;
                        iOptInt2 = i;
                        strOptString = str8;
                        strOptString2 = str7;
                        jSONObject = jSONObject3;
                        strValueOf = str9;
                        iOptInt = iOptInt;
                        jSONObject2 = jSONObject5;
                        str4 = str;
                    }
                }
                String str13 = strOptString;
                String str14 = strOptString2;
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("3", jSONObject2);
                jSONObject9.put(str6, strValueOf);
                jSONObject9.put("5", str13);
                jSONObject9.put("6", str14);
                jSONObject9.put("7", strOptString3);
                jSONObject9.put(str5, EngineImpl.getInstance(this.b).getPropertyByType("mod"));
                jSONArray.put(jSONObject9);
                com.baidu.mshield.b.c.a.b("handleNativeCollect: upArray=" + jSONArray);
                d.b(this.b, jSONArray, "1001159");
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(str13);
                stringBuffer3.append("_");
                stringBuffer3.append(str14);
                stringBuffer3.append("_");
                stringBuffer3.append(strOptString3);
                this.c.f(stringBuffer3.toString());
                a.a = "";
            } catch (Throwable th2) {
                d.a(th2);
            }
        }
    }

    public static void a(Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            String strC = aVar.c("plc114");
            com.baidu.mshield.b.c.a.b("handleNativeCollect: policy=" + strC);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strC);
            boolean z = jSONObject.optInt("1", 0) == 1;
            com.baidu.mshield.b.c.a.b("handleNativeCollect: sw=" + z);
            if (z && (jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv6")) != null) {
                com.baidu.mshield.b.c.a.b("detect app encrypt===" + a);
                int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                if (TextUtils.isEmpty(a)) {
                    return;
                }
                new Timer().schedule(new C0111a(jSONObjectOptJSONObject, context, aVar), iOptInt * 1000);
            }
        } catch (Throwable th2) {
            d.a(th2);
        }
    }
}
