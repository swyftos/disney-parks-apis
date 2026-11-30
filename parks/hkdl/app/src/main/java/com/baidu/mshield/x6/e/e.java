package com.baidu.mshield.x6.e;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.upstream.j;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.f.l;
import com.baidu.platform.comapi.map.MapController;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class e {
    public Context a;
    public com.baidu.mshield.x6.b.c b;
    public int c;
    public int d;

    public e(Context context, int i) {
        this(context, i, 0);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0243 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0248 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0257 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0262 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x026f A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2 A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8 A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0212  */
    /* JADX WARN: Code duplicated, block: B:95:0x0223 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0228 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0011, B:12:0x0016, B:14:0x0077, B:16:0x007d, B:30:0x00a8, B:32:0x00ae, B:36:0x00b6, B:38:0x00c8, B:40:0x00d8, B:42:0x00fa, B:44:0x010a, B:48:0x0121, B:50:0x0128, B:52:0x0142, B:54:0x014b, B:56:0x0159, B:58:0x0167, B:60:0x0177, B:62:0x0184, B:64:0x0191, B:66:0x01a2, B:68:0x01ac, B:69:0x01b3, B:71:0x01be, B:75:0x01c9, B:77:0x01d8, B:83:0x01f7, B:90:0x020c, B:93:0x0214, B:95:0x0223, B:97:0x022c, B:102:0x023a, B:104:0x0243, B:106:0x024c, B:105:0x0248, B:108:0x0257, B:110:0x0262, B:112:0x0275, B:111:0x026f, B:96:0x0228, B:88:0x0207, B:82:0x01f4, B:19:0x0084, B:21:0x008a, B:29:0x00a5, B:79:0x01e0, B:23:0x0090, B:25:0x009c, B:85:0x01ff), top: B:122:0x0004, outer: #4, inners: #0, #2, #3 }] */
    public void a() {
        JSONObject jSONObject;
        com.baidu.mshield.x6.b.b bVar;
        long jCurrentTimeMillis;
        String strH;
        Object obj;
        String strD;
        String strB;
        JSONObject jSONObjectA;
        String string;
        int iA;
        int i;
        String string2;
        try {
            synchronized (e.class) {
                try {
                    if (!com.baidu.mshield.b.e.a.d(this.a)) {
                        com.baidu.mshield.b.c.a.a("run isCanRequestNetBackground=false");
                        return;
                    }
                    com.baidu.mshield.b.c.a.a("startzidcheck===" + this.c + ";" + h.b);
                    h.b = true;
                    Object objB = com.baidu.mshield.x6.f.b.b(this.a);
                    String strB2 = this.b.b();
                    String strE = this.b.e();
                    String strC = this.b.c();
                    String strF = this.b.f();
                    String strD2 = this.b.d();
                    Object obj2 = strB2 + "#" + strC;
                    if (!TextUtils.isEmpty(strF) || TextUtils.isEmpty(strD2)) {
                        if (!TextUtils.isEmpty(strF) && !TextUtils.isEmpty(strD2)) {
                            try {
                                if (Long.parseLong(strD2) > Long.parseLong(strF) && !TextUtils.isEmpty(strC)) {
                                    strB2 = strC;
                                }
                            } catch (Throwable th2) {
                                com.baidu.mshield.x6.f.f.b(th2);
                            }
                        }
                        if (TextUtils.isEmpty(strB2) || TextUtils.isEmpty(strE)) {
                            strE = strB2;
                        }
                        Object objB2 = com.baidu.mshield.utility.c.b(this.a);
                        jSONObject = new JSONObject();
                        jSONObject.put("token", strE);
                        jSONObject.put("ut", com.baidu.mshield.x6.f.f.g(this.a));
                        jSONObject.put("magic", objB);
                        jSONObject.put("token_rt", this.b.f());
                        bVar = new com.baidu.mshield.x6.b.b(this.a);
                        bVar.k(this.c);
                        Object objB3 = com.baidu.mshield.utility.c.b(this.a);
                        jSONObject.put("mz", objB2);
                        jSONObject.put("ds", com.baidu.mshield.x6.f.b.a(this.a));
                        jSONObject.put("zid", objB3);
                        jSONObject.put("act_st", String.valueOf(this.d));
                        jSONObject.put("chn_st", com.baidu.mshield.x6.f.f.a(this.a, "plc95", false) ? "1" : "0");
                        jSONObject.put("os_ver", EngineImpl.getInstance(this.a).getPropertyByType("arl"));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("1", bVar.J());
                        jSONObject2.put("2", bVar.K());
                        jSONObject2.put("3", jCurrentTimeMillis);
                        jSONObject2.put("4", bVar.m());
                        jSONObject.put("reason", jSONObject2);
                        jSONObject.put("tp", String.valueOf(this.c));
                        jSONObject.put("tk", obj2);
                        jSONObject.put("pd", String.valueOf(Process.myPid()));
                        jSONObject.put("lrc", String.valueOf(bVar.F()));
                        jSONObject.put("cc", bVar.B());
                        strH = bVar.h();
                        if (!TextUtils.isEmpty(strH)) {
                            jSONObject.put("dc", String.valueOf(com.baidu.mshield.x6.f.d.a(bVar.i(), strH)));
                        }
                        jSONObject.put("lre", bVar.j());
                        if (bVar.z()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        jSONObject.put("ipo", obj);
                        strD = com.baidu.mshield.x6.f.f.d(this.a);
                        if (TextUtils.isEmpty(strD)) {
                            jSONObject.put("rmf", "");
                        } else {
                            try {
                                jSONObject.put("rmf", new JSONObject(strD).optString("2", ""));
                            } catch (Throwable th3) {
                                com.baidu.mshield.x6.f.f.b(th3);
                            }
                        }
                        a(jSONObject);
                        bVar.d(0);
                        strB = "";
                        try {
                            strB = com.baidu.mshield.utility.c.b(this.a);
                        } catch (Throwable th4) {
                            com.baidu.mshield.x6.f.f.b(th4);
                        }
                        if (TextUtils.isEmpty(strB)) {
                            strB = "";
                        }
                        jSONObject.put(EngineImpl.KEY_CUID, strB);
                        jSONObjectA = com.baidu.mshield.x6.f.f.a(this.a, jSONObject, com.baidu.mshield.x6.f.g.d, false);
                        Context context = this.a;
                        if (jSONObjectA == null) {
                            string = jSONObjectA.toString();
                        } else {
                            string = JSONObjectInstrumentation.toString(jSONObjectA);
                        }
                        iA = l.a(context, string, this.d);
                        for (i = 1; iA == -100 && i < 3; i++) {
                            Thread.sleep(2000L);
                            Context context2 = this.a;
                            if (jSONObjectA == null) {
                                string2 = jSONObjectA.toString();
                            } else {
                                string2 = JSONObjectInstrumentation.toString(jSONObjectA);
                            }
                            iA = l.a(context2, string2, this.d);
                        }
                        if (iA == -100) {
                            bVar.g(false);
                            if (com.baidu.mshield.b.a.d.b(this.a)) {
                                f.b(this.a).a(j.DEFAULT_LOCATION_EXCLUSION_MS);
                            }
                        } else {
                            bVar.c(jCurrentTimeMillis);
                            bVar.d(1);
                        }
                    } else {
                        if (!TextUtils.isEmpty(strC)) {
                            strB2 = strC;
                        }
                        if (TextUtils.isEmpty(strB2)) {
                            strE = strB2;
                        } else {
                            strE = strB2;
                        }
                        Object objB4 = com.baidu.mshield.utility.c.b(this.a);
                        jSONObject = new JSONObject();
                        jSONObject.put("token", strE);
                        jSONObject.put("ut", com.baidu.mshield.x6.f.f.g(this.a));
                        jSONObject.put("magic", objB);
                        jSONObject.put("token_rt", this.b.f());
                        bVar = new com.baidu.mshield.x6.b.b(this.a);
                        bVar.k(this.c);
                        Object objB5 = com.baidu.mshield.utility.c.b(this.a);
                        jSONObject.put("mz", objB4);
                        jSONObject.put("ds", com.baidu.mshield.x6.f.b.a(this.a));
                        jSONObject.put("zid", objB5);
                        jSONObject.put("act_st", String.valueOf(this.d));
                        jSONObject.put("chn_st", com.baidu.mshield.x6.f.f.a(this.a, "plc95", false) ? "1" : "0");
                        jSONObject.put("os_ver", EngineImpl.getInstance(this.a).getPropertyByType("arl"));
                        jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("1", bVar.J());
                        jSONObject3.put("2", bVar.K());
                        jSONObject3.put("3", jCurrentTimeMillis);
                        jSONObject3.put("4", bVar.m());
                        jSONObject.put("reason", jSONObject3);
                        jSONObject.put("tp", String.valueOf(this.c));
                        jSONObject.put("tk", obj2);
                        jSONObject.put("pd", String.valueOf(Process.myPid()));
                        jSONObject.put("lrc", String.valueOf(bVar.F()));
                        jSONObject.put("cc", bVar.B());
                        strH = bVar.h();
                        if (!TextUtils.isEmpty(strH)) {
                            jSONObject.put("dc", String.valueOf(com.baidu.mshield.x6.f.d.a(bVar.i(), strH)));
                        }
                        jSONObject.put("lre", bVar.j());
                        if (bVar.z()) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        jSONObject.put("ipo", obj);
                        strD = com.baidu.mshield.x6.f.f.d(this.a);
                        if (TextUtils.isEmpty(strD)) {
                            jSONObject.put("rmf", "");
                        } else {
                            jSONObject.put("rmf", new JSONObject(strD).optString("2", ""));
                        }
                        a(jSONObject);
                        bVar.d(0);
                        strB = "";
                        strB = com.baidu.mshield.utility.c.b(this.a);
                        if (TextUtils.isEmpty(strB)) {
                            strB = "";
                        }
                        jSONObject.put(EngineImpl.KEY_CUID, strB);
                        jSONObjectA = com.baidu.mshield.x6.f.f.a(this.a, jSONObject, com.baidu.mshield.x6.f.g.d, false);
                        Context context3 = this.a;
                        if (jSONObjectA == null) {
                            string = jSONObjectA.toString();
                        } else {
                            string = JSONObjectInstrumentation.toString(jSONObjectA);
                        }
                        iA = l.a(context3, string, this.d);
                        while (iA == -100) {
                            Thread.sleep(2000L);
                            Context context4 = this.a;
                            if (jSONObjectA == null) {
                                string2 = jSONObjectA.toString();
                            } else {
                                string2 = JSONObjectInstrumentation.toString(jSONObjectA);
                            }
                            iA = l.a(context4, string2, this.d);
                        }
                        if (iA == -100) {
                            bVar.g(false);
                            if (com.baidu.mshield.b.a.d.b(this.a)) {
                                f.b(this.a).a(j.DEFAULT_LOCATION_EXCLUSION_MS);
                            }
                        } else {
                            bVar.c(jCurrentTimeMillis);
                            bVar.d(1);
                        }
                    }
                    h.b = false;
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            com.baidu.mshield.x6.f.f.b(th6);
        }
    }

    public e(Context context, int i, int i2) {
        this.a = context;
        this.c = i;
        this.d = i2;
        this.b = new com.baidu.mshield.x6.b.c(context);
    }

    public final void a(JSONObject jSONObject) {
        String str;
        Throwable th2;
        String strOptString;
        String str2;
        String str3;
        String strOptString2 = "";
        try {
            String strD = com.baidu.mshield.x6.f.f.d(this.a);
            if (TextUtils.isEmpty(strD)) {
                str3 = "";
                str2 = str3;
            } else {
                JSONObject jSONObject2 = new JSONObject(strD);
                String strOptString3 = jSONObject2.optString("1");
                if (TextUtils.isEmpty(strOptString3)) {
                    str = "";
                } else {
                    str = new String(com.baidu.mshield.b.a.c.b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                    com.baidu.mshield.b.c.a.a("doRmfDetect ungzDrf : " + str);
                }
                try {
                    strOptString = jSONObject2.optString("3");
                    try {
                        strOptString2 = jSONObject2.optString("2");
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            com.baidu.mshield.x6.f.f.b(th2);
                            try {
                                jSONObject.put("15094", com.baidu.mshield.x6.f.f.a(th2));
                            } catch (Throwable th4) {
                                com.baidu.mshield.x6.f.f.b(th4);
                            }
                        } catch (Throwable th5) {
                            com.baidu.mshield.x6.f.f.b(th5);
                            return;
                        }
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    strOptString = "";
                }
                str2 = strOptString;
                str3 = strOptString2;
                strOptString2 = str;
            }
        } catch (Throwable th7) {
            str = "";
            th2 = th7;
            strOptString = str;
        }
        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
        com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.a);
        String strE = bVar.E();
        if (TextUtils.isEmpty(strE)) {
            strE = "#";
        }
        boolean zA = com.baidu.mshield.x6.f.f.a(this.a, false);
        jSONObject.put("15082", str3 + "#" + strE + "#" + (zA ? 1 : 0));
        jSONObject.put("15083", str2);
        String strG = bVar.G();
        if (TextUtils.isEmpty(strG)) {
            strG = "#";
        }
        jSONObject.put("15112", str3 + "#" + strG + "#" + (zA ? 1 : 0));
        boolean zF = com.baidu.xclient.gdid.a.f(this.a);
        jSONObject.put("15006", zF ? "1" : "0");
        if (TextUtils.isEmpty(strOptString2)) {
            com.baidu.mshield.b.c.a.a("real machine sig is empty");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zF) {
            String strA = a(strOptString2, true);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            com.baidu.mshield.b.c.a.a("cpp param 2 result : " + strA);
            jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
            jSONObject.put("15085", strA);
            jSONObject.put("isj", "0");
            jSONObject.put("ise", "1");
            com.baidu.mshield.b.c.a.b("native cpp=" + strA);
            return;
        }
        String strA2 = a(strOptString2, false);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        com.baidu.mshield.b.c.a.a("java param 2 result : " + strA2);
        jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis));
        jSONObject.put("15085", strA2);
        jSONObject.put("isj", "1");
        jSONObject.put("ise", "0");
    }

    public final String a(String str, boolean z) {
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("eid");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("pattern");
                    String strOptString = jSONObjectOptJSONObject.optString(MapController.ITEM_LAYER_TAG);
                    String strOptString2 = jSONObjectOptJSONObject.optString("value");
                    if (iOptInt2 != 0) {
                        str2 = "";
                        if (iOptInt2 == 2 || iOptInt2 == 3) {
                            String[] strArrSplit = strOptString.split("\\|");
                            String str3 = strArrSplit[0];
                            String str4 = strArrSplit[1];
                            str2 = strArrSplit.length == 3 ? strArrSplit[2] : "";
                            if (iOptInt2 == 2) {
                                if (z) {
                                    strValueOf = (String) com.baidu.xclient.gdid.a.a(25, strOptString, strOptString2, (Object) null);
                                } else {
                                    strValueOf = com.baidu.mshield.x6.f.j.b(str3, str4, str2, strOptString2);
                                }
                            } else if (z) {
                                strValueOf = (String) com.baidu.xclient.gdid.a.a(26, strOptString, strOptString2, (Object) null);
                            } else {
                                strValueOf = com.baidu.mshield.x6.f.j.a(str3, str4, str2, strOptString2);
                            }
                        }
                        jSONObject.put(String.valueOf(iOptInt), str2);
                    } else if (z) {
                        strValueOf = (String) com.baidu.xclient.gdid.a.a(24, strOptString, strOptString2, (Object) null);
                    } else {
                        strValueOf = String.valueOf(com.baidu.mshield.x6.f.f.c(strOptString));
                    }
                    str2 = strValueOf;
                    jSONObject.put(String.valueOf(iOptInt), str2);
                } catch (Throwable th2) {
                    com.baidu.mshield.x6.f.f.b(th2);
                }
            }
        } catch (Throwable th3) {
            com.baidu.mshield.x6.f.f.b(th3);
        }
        return JSONObjectInstrumentation.toString(jSONObject);
    }
}
