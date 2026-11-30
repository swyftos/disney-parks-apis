package com.baidu.mshield.x0.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x6.f.f;
import com.baidu.mshield.x6.f.l;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a {
    public static a a;
    public final Context b;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.j.a$a, reason: collision with other inner class name */
    public class C0114a extends com.baidu.mshield.x0.d.h.b {
        public final /* synthetic */ b b;

        public C0114a(b bVar) {
            this.b = bVar;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            a.this.a(this.b);
        }
    }

    public interface b {
        void a(int i);
    }

    public a(Context context) {
        this.b = context;
    }

    public final void b(JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("handleRmfPolicy:" + jSONObject);
            if (jSONObject == null) {
                l.e = "";
                return;
            }
            boolean zA = f.a(this.b, false);
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.b);
            if (zA) {
                bVar.v(JSONObjectInstrumentation.toString(jSONObject));
                l.e = "";
            } else {
                l.e = JSONObjectInstrumentation.toString(jSONObject);
                bVar.p();
            }
            com.baidu.mshield.b.c.a.b("handleRmfPolicy ungz:" + new String(c.b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8"));
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public static synchronized a a(Context context) {
        try {
            if (a == null) {
                a = new a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }

    public final int a(b bVar) {
        boolean zA;
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(this.b);
            long j = aVar.j();
            long jM = ((long) aVar.m()) * 60000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jM <= 0) {
                if (bVar != null) {
                    bVar.a(1);
                }
                return 1;
            }
            if (jCurrentTimeMillis - j >= jM) {
                zA = d.n(this.b) ? a() : false;
                aVar.c(jCurrentTimeMillis);
            } else {
                zA = false;
            }
            if (zA) {
                if (bVar != null) {
                    bVar.a(0);
                }
                return 0;
            }
            if (bVar != null) {
                bVar.a(1);
            }
            return 1;
        } catch (Throwable th2) {
            d.a(th2);
            if (bVar != null) {
                bVar.a(2);
            }
            return 2;
        }
    }

    public final void b(String str) {
        try {
            com.baidu.mshield.b.c.a.b("handleFgPolicy:" + str);
            l.b(this.b, str);
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public int a(b bVar, boolean z) {
        if (z) {
            com.baidu.mshield.x0.d.h.d.b().a(new C0114a(bVar));
            return 0;
        }
        return a(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059 A[Catch: all -> 0x0174, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0174, blocks: (B:5:0x0008, B:22:0x004a, B:26:0x0059, B:82:0x016e, B:78:0x0147, B:70:0x012d, B:62:0x0113, B:54:0x00dd, B:50:0x00b4, B:42:0x009d, B:34:0x0086, B:21:0x0045, B:63:0x0116, B:65:0x011e, B:68:0x0124, B:55:0x00e0, B:57:0x00e8, B:60:0x010d, B:43:0x00a0, B:45:0x00a8, B:48:0x00ae, B:79:0x014a, B:35:0x0089, B:37:0x0091, B:40:0x0097, B:71:0x0130, B:73:0x0138, B:76:0x013e, B:51:0x00b7, B:27:0x0072, B:29:0x007a, B:32:0x0080), top: B:100:0x0008, inners: #1, #2, #3, #4, #6, #9, #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: all -> 0x007e, TryCatch #12 {all -> 0x007e, blocks: (B:27:0x0072, B:29:0x007a, B:32:0x0080), top: B:112:0x0072, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #12 {all -> 0x007e, blocks: (B:27:0x0072, B:29:0x007a, B:32:0x0080), top: B:112:0x0072, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[Catch: all -> 0x0095, TryCatch #6 {all -> 0x0095, blocks: (B:35:0x0089, B:37:0x0091, B:40:0x0097), top: B:102:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #6 {all -> 0x0095, blocks: (B:35:0x0089, B:37:0x0091, B:40:0x0097), top: B:102:0x0089, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8 A[Catch: all -> 0x00ac, TryCatch #3 {all -> 0x00ac, blocks: (B:43:0x00a0, B:45:0x00a8, B:48:0x00ae), top: B:97:0x00a0, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #3 {all -> 0x00ac, blocks: (B:43:0x00a0, B:45:0x00a8, B:48:0x00ae), top: B:97:0x00a0, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8 A[Catch: all -> 0x010b, TryCatch #2 {all -> 0x010b, blocks: (B:55:0x00e0, B:57:0x00e8, B:60:0x010d), top: B:96:0x00e0, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010d A[Catch: all -> 0x010b, TRY_LEAVE, TryCatch #2 {all -> 0x010b, blocks: (B:55:0x00e0, B:57:0x00e8, B:60:0x010d), top: B:96:0x00e0, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x011e A[Catch: all -> 0x0122, TryCatch #1 {all -> 0x0122, blocks: (B:63:0x0116, B:65:0x011e, B:68:0x0124), top: B:95:0x0116, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0124 A[Catch: all -> 0x0122, TRY_LEAVE, TryCatch #1 {all -> 0x0122, blocks: (B:63:0x0116, B:65:0x011e, B:68:0x0124), top: B:95:0x0116, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0138 A[Catch: all -> 0x013c, TryCatch #9 {all -> 0x013c, blocks: (B:71:0x0130, B:73:0x0138, B:76:0x013e), top: B:107:0x0130, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x013e A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #9 {all -> 0x013c, blocks: (B:71:0x0130, B:73:0x0138, B:76:0x013e), top: B:107:0x0130, outer: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0057, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0059, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x00e8, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0086 -> B:102:0x0089). Please report as a decompilation issue!!! */
    public final synchronized boolean a() {
        String str;
        Throwable th2;
        String str2;
        String str3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        String str4 = "";
        String str5 = "";
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(this.b);
            try {
                HashMap<String, String> mapB = new com.baidu.mshield.x0.i.a(this.b, null).b();
                if (mapB == null) {
                    return false;
                }
                str2 = mapB.get("decrpt");
                try {
                    str3 = mapB.get(MapBundleKey.MapObjKey.OBJ_URL);
                    try {
                        str5 = mapB.get("source");
                    } catch (Throwable th3) {
                        th2 = th3;
                        str = str3;
                        str4 = str2;
                        d.a(th2);
                        str2 = str4;
                        str3 = str;
                    }
                } catch (Throwable th4) {
                    str = "";
                    th2 = th4;
                }
                aVar.d(System.currentTimeMillis());
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                com.baidu.mshield.b.c.a.b("policy sdata====" + str2);
                JSONObject jSONObject2 = new JSONObject(str2);
                try {
                    jSONObject = jSONObject2.getJSONObject("sec");
                    if (jSONObject != null) {
                        a(jSONObject, str2, str3, str5);
                    } else {
                        com.baidu.mshield.b.c.a.b("sec sdata is empty ");
                    }
                } catch (Throwable th5) {
                    d.a(th5);
                }
                try {
                    strOptString2 = jSONObject2.optString("fig");
                    if (strOptString2 != null) {
                        b(strOptString2);
                    } else {
                        com.baidu.mshield.b.c.a.b("finger sdata is empty ");
                    }
                } catch (Throwable th6) {
                    d.a(th6);
                }
                try {
                    strOptString = jSONObject2.optString("sig");
                    if (strOptString != null) {
                        a(strOptString);
                    } else {
                        com.baidu.mshield.b.c.a.b("sig sdata is empty ");
                    }
                } catch (Throwable th7) {
                    d.a(th7);
                }
                try {
                    String strOptString3 = jSONObject2.optString("prv");
                    com.baidu.mshield.b.c.a.b("privacyPolicy===" + strOptString3);
                    new com.baidu.mshield.x0.l.c(this.b).c(strOptString3);
                } catch (Throwable th8) {
                    d.a(th8);
                }
                try {
                    jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("sgs");
                    if (jSONObjectOptJSONObject3 != null) {
                        com.baidu.mshield.b.c.a.b("sgs data ：" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
                        l.b = jSONObjectOptJSONObject3.optString("3", "");
                    } else {
                        com.baidu.mshield.b.c.a.b("sgs sdata is empty ");
                    }
                } catch (Throwable th9) {
                    d.a(th9);
                }
                try {
                    jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("drf");
                    if (jSONObjectOptJSONObject2 != null) {
                        a(jSONObjectOptJSONObject2);
                    } else {
                        com.baidu.mshield.b.c.a.b("drf sdata is empty ");
                        a((JSONObject) null);
                    }
                } catch (Throwable th10) {
                    d.a(th10);
                }
                try {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("rmf");
                    if (jSONObjectOptJSONObject != null) {
                        b(jSONObjectOptJSONObject);
                    } else {
                        com.baidu.mshield.b.c.a.b("rmf sdata is empty ");
                        b((JSONObject) null);
                    }
                } catch (Throwable th11) {
                    d.a(th11);
                }
                try {
                    String strOptString4 = jSONObject2.optString("ids");
                    com.baidu.mshield.b.c.a.b("ids===" + strOptString4);
                    EngineImpl.getInstance(this.b).ids = strOptString4;
                } catch (Throwable th12) {
                    d.a(th12);
                }
                return true;
            } catch (Throwable th13) {
                str = "";
                th2 = th13;
            }
            d.a(th2);
            str2 = str4;
            str3 = str;
            aVar.d(System.currentTimeMillis());
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            com.baidu.mshield.b.c.a.b("policy sdata====" + str2);
            JSONObject jSONObject3 = new JSONObject(str2);
            jSONObject = jSONObject3.getJSONObject("sec");
            if (jSONObject != null) {
                a(jSONObject, str2, str3, str5);
            } else {
                com.baidu.mshield.b.c.a.b("sec sdata is empty ");
            }
            strOptString2 = jSONObject3.optString("fig");
            if (strOptString2 != null) {
                b(strOptString2);
            } else {
                com.baidu.mshield.b.c.a.b("finger sdata is empty ");
            }
            strOptString = jSONObject3.optString("sig");
            if (strOptString != null) {
                a(strOptString);
            } else {
                com.baidu.mshield.b.c.a.b("sig sdata is empty ");
            }
            String strOptString5 = jSONObject3.optString("prv");
            com.baidu.mshield.b.c.a.b("privacyPolicy===" + strOptString5);
            new com.baidu.mshield.x0.l.c(this.b).c(strOptString5);
            jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("sgs");
            if (jSONObjectOptJSONObject3 != null) {
                com.baidu.mshield.b.c.a.b("sgs data ：" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
                l.b = jSONObjectOptJSONObject3.optString("3", "");
            } else {
                com.baidu.mshield.b.c.a.b("sgs sdata is empty ");
            }
            jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("drf");
            if (jSONObjectOptJSONObject2 != null) {
                a(jSONObjectOptJSONObject2);
            } else {
                com.baidu.mshield.b.c.a.b("drf sdata is empty ");
                a((JSONObject) null);
            }
            jSONObjectOptJSONObject = jSONObject3.optJSONObject("rmf");
            if (jSONObjectOptJSONObject != null) {
                b(jSONObjectOptJSONObject);
            } else {
                com.baidu.mshield.b.c.a.b("rmf sdata is empty ");
                b((JSONObject) null);
            }
            String strOptString6 = jSONObject3.optString("ids");
            com.baidu.mshield.b.c.a.b("ids===" + strOptString6);
            EngineImpl.getInstance(this.b).ids = strOptString6;
            return true;
        } catch (Throwable th14) {
            d.a(th14);
            return false;
        }
    }

    public final void a(JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("handleDrfPolicy:" + jSONObject);
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.b);
            if (jSONObject == null) {
                l.d = "";
                return;
            }
            l.d = JSONObjectInstrumentation.toString(jSONObject);
            com.baidu.mshield.b.c.a.b("handleDrfPolicy ungz:" + new String(c.b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8"));
            bVar.g(jSONObject.optString("2"));
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public final void a(com.baidu.mshield.x0.l.a aVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5");
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("1", 0);
            if (iOptInt == 0 && aVar.d()) {
                EngineImpl.getInstance(this.b).unload();
            }
            aVar.b(iOptInt);
            aVar.f(jSONObjectOptJSONObject.optInt("9", 0));
            aVar.g(jSONObjectOptJSONObject.optInt("15", 3));
        }
    }

    public final void a(JSONObject jSONObject, String str, String str2, String str3) {
        String strOptString;
        String strOptString2;
        int iOptInt;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("handleSecPolicy:");
            sb.append(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            com.baidu.mshield.b.c.a.b(sb.toString());
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(this.b);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject != null) {
                aVar.b("plc03", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject));
                com.baidu.mshield.b.c.a.b("3" + jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject2 != null) {
                aVar.b("plc15", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject2));
                com.baidu.mshield.b.c.a.b("15" + jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("16");
            if (jSONObjectOptJSONObject3 != null) {
                aVar.b("plc16", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject3));
                com.baidu.mshield.b.c.a.b("16" + jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("18");
            if (jSONObjectOptJSONObject4 != null) {
                aVar.b("plc18", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject4));
                com.baidu.mshield.b.c.a.b("18" + jSONObjectOptJSONObject4);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject5 != null) {
                aVar.b("plc20", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject5));
                com.baidu.mshield.b.c.a.b("20" + jSONObjectOptJSONObject5);
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("36");
            if (jSONObjectOptJSONObject6 != null) {
                aVar.b("plc36", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject6));
                com.baidu.mshield.b.c.a.b("36" + jSONObjectOptJSONObject6);
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("62");
            if (jSONObjectOptJSONObject7 != null) {
                aVar.b("plc62", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject7));
                com.baidu.mshield.b.c.a.b("62" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject7));
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("71");
            if (jSONObjectOptJSONObject8 != null) {
                aVar.b("plc71", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject8));
                com.baidu.mshield.b.c.a.b("71" + jSONObjectOptJSONObject8);
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("83");
            if (jSONObjectOptJSONObject9 != null) {
                aVar.b("plc83", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject9));
                com.baidu.mshield.b.c.a.b("83" + jSONObjectOptJSONObject9);
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("84");
            if (jSONObjectOptJSONObject10 != null) {
                aVar.b("plc84", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject10));
                com.baidu.mshield.b.c.a.b("84" + jSONObjectOptJSONObject10);
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("94");
            if (jSONObjectOptJSONObject11 != null) {
                aVar.b("plc94", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject11));
                com.baidu.mshield.b.c.a.b("94" + jSONObjectOptJSONObject11);
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("95");
            if (jSONObjectOptJSONObject12 != null) {
                aVar.b("plc95", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject12));
                com.baidu.mshield.b.c.a.b("95" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject12));
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("107");
            if (jSONObjectOptJSONObject13 != null) {
                aVar.b("plc107", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject13));
                com.baidu.mshield.b.c.a.b("107" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject13));
                if (jSONObjectOptJSONObject13.has("5")) {
                    JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject13.optJSONObject("5");
                    if (jSONObjectOptJSONObject14.has("t")) {
                        aVar.d(jSONObjectOptJSONObject14.optInt("t", 180));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("51");
            if (jSONObjectOptJSONObject15 != null) {
                aVar.b("plc51", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject15));
                a(aVar, jSONObjectOptJSONObject15);
                com.baidu.mshield.b.c.a.b("51" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject15));
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("102");
            if (jSONObjectOptJSONObject16 != null) {
                aVar.b("plc102", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject16));
                int iOptInt2 = jSONObjectOptJSONObject16.optJSONObject("5").optInt("1", 60);
                aVar.c(iOptInt2);
                com.baidu.mshield.x0.g.a.d = iOptInt2;
                com.baidu.mshield.b.c.a.b("102" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject16));
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("104");
            if (jSONObjectOptJSONObject17 != null) {
                aVar.b("plc104", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject17));
                com.baidu.mshield.b.c.a.b("104" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject17));
            }
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("114");
            if (jSONObjectOptJSONObject18 != null) {
                com.baidu.mshield.b.c.a.b("114" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject18));
                JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject18.optJSONObject("5");
                if (jSONObjectOptJSONObject19.has("uv6") && jSONObjectOptJSONObject19.optJSONObject("uv6").has("2")) {
                    com.baidu.mshield.x0.c.a.a = jSONObjectOptJSONObject19.optJSONObject("uv6").optString("2");
                    com.baidu.mshield.b.c.a.b("policy detect app encrypt===" + com.baidu.mshield.x0.c.a.a);
                    jSONObjectOptJSONObject19.optJSONObject("uv6").remove("2");
                    com.baidu.mshield.b.c.a.b("policy detect encryptStr====" + com.baidu.mshield.x0.c.a.a);
                    aVar.b("plc114", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject18));
                } else {
                    aVar.b("plc114", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject18));
                }
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("115");
            if (jSONObjectOptJSONObject20 != null) {
                String strC = aVar.c("plc115");
                String strOptString3 = "";
                if (TextUtils.isEmpty(strC)) {
                    strOptString = "";
                    strOptString2 = strOptString;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strC);
                    aVar.a(jSONObject2.optInt("3"));
                    JSONObject jSONObjectOptJSONObject21 = jSONObject2.optJSONObject("5");
                    strOptString2 = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("2")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("2") : "";
                    strOptString = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("4")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("4") : "";
                }
                com.baidu.mshield.b.c.a.b("115" + JSONObjectInstrumentation.toString(jSONObjectOptJSONObject20));
                JSONObject jSONObjectOptJSONObject22 = jSONObjectOptJSONObject20.optJSONObject("5");
                if (jSONObjectOptJSONObject22.has("uv4")) {
                    JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject22.optJSONObject("uv4");
                    if (jSONObjectOptJSONObject23.has("4")) {
                        strOptString3 = jSONObjectOptJSONObject23.optString("4");
                        aVar.e(strOptString3);
                    }
                    int i = 0;
                    if (jSONObjectOptJSONObject23.has("7")) {
                        int iOptInt3 = jSONObjectOptJSONObject23.optJSONObject("7").optInt("2", 0);
                        iOptInt = jSONObjectOptJSONObject23.optJSONObject("7").optInt("3", 0);
                        i = iOptInt3;
                    } else {
                        iOptInt = 0;
                    }
                    if (jSONObjectOptJSONObject23.has("2")) {
                        String strOptString4 = jSONObjectOptJSONObject23.optString("2");
                        if (i != 0 && !TextUtils.isEmpty(strOptString3)) {
                            if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString3) && strOptString3.equals(strOptString)) {
                                jSONObjectOptJSONObject23.put("2", strOptString2);
                            }
                        } else {
                            com.baidu.mshield.x0.c.c.a = strOptString4;
                            jSONObjectOptJSONObject23.remove("2");
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString3) && !strOptString3.equals(strOptString) && iOptInt == 1) {
                        aVar.a(0L);
                    }
                    aVar.b("plc115", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject20));
                } else {
                    aVar.b("plc115", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject20));
                }
            }
            aVar.a(true);
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public final void a(String str) {
        try {
            com.baidu.mshield.b.c.a.b("handleEmulatorSig:" + str);
            if (!TextUtils.isEmpty(str)) {
                String strA = e.a(str);
                l.c = strA;
                new com.baidu.mshield.x6.b.b(this.b).h(strA);
                String str2 = new String(c.b(Base64.decode(str.getBytes(), 0)), "utf-8");
                com.baidu.mshield.b.c.a.b("handleEmulatorSig ungz:" + str2);
                l.a = str2;
                return;
            }
            f.c(this.b);
        } catch (Throwable th2) {
            d.a(th2);
        }
    }
}
