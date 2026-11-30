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
public class c extends b {
    public static String a;
    public static String b;

    @Instrumented
    public static class a extends TimerTask {
        public final /* synthetic */ JSONObject a;
        public final /* synthetic */ Context b;

        public a(JSONObject jSONObject, Context context) {
            this.a = jSONObject;
            this.b = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            String str2;
            int i;
            String str3;
            JSONObject jSONObject;
            boolean z;
            String str4 = "4";
            try {
                int iOptInt = this.a.optInt("1", 0);
                String strOptString = this.a.optString("4", "");
                int iOptInt2 = this.a.has("7") ? this.a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                com.baidu.mshield.b.c.a.b("detect app encryptStr====" + c.b);
                String strB = com.baidu.xclient.gdid.a.b(c.b);
                com.baidu.mshield.b.c.a.b("detect app decryptStr====" + strB);
                JSONObject jSONObject2 = !TextUtils.isEmpty(strB) ? new JSONObject(strB) : new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str5 = "0";
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Iterator<String> it = itKeys;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                        JSONObject jSONObject4 = jSONObject2;
                        String strOptString2 = jSONObjectOptJSONObject.optString("p");
                        String str6 = strOptString;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                        JSONObject jSONObject5 = new JSONObject();
                        String str7 = strValueOf;
                        PackageInfo packageInfoB = b.b(this.b, strOptString2);
                        if (packageInfoB != null) {
                            str3 = next;
                            if (iOptInt == 1) {
                                jSONObject5.put(str5, e.a(new File(packageInfoB.applicationInfo.sourceDir)));
                            }
                            jSONObject5.put("1", "1");
                            if (b.c(this.b, strOptString2)) {
                                jSONObject5.put(str4, "1");
                            } else {
                                jSONObject5.put(str4, str5);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    jSONObject3 = jSONObject3;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    iOptInt2 = iOptInt2;
                                    String next2 = itKeys2.next();
                                    str5 = str5;
                                    String strOptString3 = jSONObjectOptJSONObject2.optString(next2);
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString3).exists()) {
                                            String[] strArrA = com.baidu.mshield.b.a.b.a(strOptString3);
                                            stringBuffer.append(strArrA[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrA[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrA[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrA[3]);
                                        }
                                        arrayList.add(strOptString3);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        jSONObjectOptJSONObject2 = jSONObject7;
                                    }
                                }
                            }
                            String str8 = str5;
                            JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                            int i2 = iOptInt2;
                            jSONObject = jSONObject3;
                            jSONObject5.put("3", String.valueOf(b.a(this.b, strOptString2, arrayList)));
                            jSONObject5.put("5", JSONObjectInstrumentation.toString(jSONObject6));
                            jSONObject5.put("6", packageInfoB.firstInstallTime);
                            jSONObject5.put("7", packageInfoB.lastUpdateTime);
                            if (jSONObject8 == null || jSONObject8.length() <= 0) {
                                str2 = str8;
                                jSONObject5.put("8", str2);
                            } else {
                                jSONObject5.put("8", "1");
                                str2 = str8;
                            }
                            jSONObject5.put("9", packageInfoB.versionName);
                            i = i2;
                            if (i == 1) {
                                String[] strArrA2 = b.a(this.b, strOptString2);
                                for (int i3 = 0; i3 < strArrA2.length; i3++) {
                                    String str9 = strArrA2[i3];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str9)) {
                                        String[] strArrA3 = com.baidu.mshield.b.a.b.a(str9);
                                        stringBuffer2.append(strArrA3[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrA3[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrA3[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrA3[3]);
                                    }
                                    jSONObject5.put(String.valueOf(i3 + 10), stringBuffer2.toString());
                                }
                                z = true;
                            } else {
                                z = true;
                            }
                        } else {
                            str = str4;
                            iOptInt = iOptInt;
                            str2 = str5;
                            i = iOptInt2;
                            str3 = next;
                            jSONObject = jSONObject3;
                            z = true;
                            jSONObject5.put("1", str2);
                        }
                        JSONObject jSONObject9 = jSONObject;
                        jSONObject9.put(str3, jSONObject5);
                        jSONObject3 = jSONObject9;
                        iOptInt2 = i;
                        itKeys = it;
                        jSONObject2 = jSONObject4;
                        strOptString = str6;
                        strValueOf = str7;
                        str4 = str;
                        str5 = str2;
                        iOptInt = iOptInt;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("3", jSONObject3);
                jSONObject10.put(str5, strValueOf);
                jSONObject10.put("5", strOptString);
                jSONObject10.put("8", EngineImpl.getInstance(this.b).getPropertyByType("mod"));
                jSONArray.put(jSONObject10);
                com.baidu.mshield.b.c.a.b("handleNativeCollect: upArray=" + jSONArray);
                d.b(this.b, jSONArray, "1001159");
            } catch (Throwable th2) {
                d.a(th2);
            }
        }
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            String strC = aVar.c("plc115");
            com.baidu.mshield.b.c.a.b("handleCollectRoutine: policy=" + strC);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strC);
            boolean z = true;
            if (jSONObject.optInt("1", 0) != 1) {
                z = false;
            }
            com.baidu.mshield.b.c.a.b("handleCollectRoutine: sw=" + z);
            if (z) {
                if (System.currentTimeMillis() - aVar.h() < ((long) jSONObject.optInt("3", 24)) * 3600000) {
                    com.baidu.mshield.b.c.a.b("handleCollectRoutine not time");
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv4");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                    if ((jSONObjectOptJSONObject.has("7") ? jSONObjectOptJSONObject.optJSONObject("7").optInt("2", 0) : 0) == 0) {
                        b = a;
                    } else {
                        b = jSONObjectOptJSONObject.optString("2");
                    }
                    if (TextUtils.isEmpty(b)) {
                        return;
                    }
                    new Timer().schedule(new a(jSONObjectOptJSONObject, context), iOptInt * 1000);
                }
            }
        } catch (Throwable th2) {
            d.a(th2);
        }
    }
}
