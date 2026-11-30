package com.baidu.location.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import com.baidu.location.Jni;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Instrumented
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m f11420b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SQLiteDatabase f11422d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11423e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a f11424f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    a f11425g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f11426h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11427i = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f11419a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f11421c = com.baidu.location.e.i.g() + "/hst.db";

    @Instrumented
    class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f11428o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f11429p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f11430q = true;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f11431r = false;

        a() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            ((com.baidu.location.e.g) this).d = 1;
            String strQ = com.baidu.location.c.h.a().q();
            if (strQ != null) {
                ((com.baidu.location.e.g) this).m = Jni.encodeTp4(strQ);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f11429p);
            this.f11429p = null;
            ((com.baidu.location.e.g) this).g.put("bloc", strEncodeTp4);
        }

        public void a(String str, String str2) {
            if (m.this.f11423e) {
                return;
            }
            m.this.f11423e = true;
            this.f11428o = str;
            if (p.a().b()) {
                this.f11429p = str2 + "&enc=2";
            } else {
                this.f11429p = str2;
            }
            ExecutorService executorServiceC = z.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.e.e.b);
            } else {
                b(com.baidu.location.e.e.b);
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x003a A[Catch: Exception -> 0x010c, PHI: r10
  0x003a: PHI (r10v6 java.lang.String) = 
  (r10v5 java.lang.String)
  (r10v5 java.lang.String)
  (r10v5 java.lang.String)
  (r10v5 java.lang.String)
  (r10v17 java.lang.String)
 binds: [B:7:0x0012, B:9:0x001c, B:15:0x0037, B:11:0x0027, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x010c, blocks: (B:6:0x000e, B:8:0x0014, B:15:0x0037, B:16:0x003a, B:18:0x0042, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:26:0x005e, B:28:0x0064, B:30:0x008c, B:32:0x0093, B:34:0x00a4, B:45:0x00ea, B:10:0x001e, B:12:0x0029), top: B:57:0x000e, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:18:0x0042 A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:6:0x000e, B:8:0x0014, B:15:0x0037, B:16:0x003a, B:18:0x0042, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:26:0x005e, B:28:0x0064, B:30:0x008c, B:32:0x0093, B:34:0x00a4, B:45:0x00ea, B:10:0x001e, B:12:0x0029), top: B:57:0x000e, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:6:0x000e, B:8:0x0014, B:15:0x0037, B:16:0x003a, B:18:0x0042, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:26:0x005e, B:28:0x0064, B:30:0x008c, B:32:0x0093, B:34:0x00a4, B:45:0x00ea, B:10:0x001e, B:12:0x0029), top: B:57:0x000e, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:6:0x000e, B:8:0x0014, B:15:0x0037, B:16:0x003a, B:18:0x0042, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:26:0x005e, B:28:0x0064, B:30:0x008c, B:32:0x0093, B:34:0x00a4, B:45:0x00ea, B:10:0x001e, B:12:0x0029), top: B:57:0x000e, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x005b  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:6:0x000e, B:8:0x0014, B:15:0x0037, B:16:0x003a, B:18:0x0042, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:26:0x005e, B:28:0x0064, B:30:0x008c, B:32:0x0093, B:34:0x00a4, B:45:0x00ea, B:10:0x001e, B:12:0x0029), top: B:57:0x000e, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x008c A[Catch: Exception -> 0x010c, TRY_LEAVE, TryCatch #0 {Exception -> 0x010c, blocks: (B:6:0x000e, B:8:0x0014, B:15:0x0037, B:16:0x003a, B:18:0x0042, B:19:0x0046, B:21:0x004a, B:23:0x0056, B:26:0x005e, B:28:0x0064, B:30:0x008c, B:32:0x0093, B:34:0x00a4, B:45:0x00ea, B:10:0x001e, B:12:0x0029), top: B:57:0x000e, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00cb A[Catch: Exception -> 0x00ea, TRY_ENTER, TryCatch #1 {Exception -> 0x00ea, blocks: (B:35:0x00ab, B:38:0x00cb, B:41:0x00d6, B:43:0x00e3, B:44:0x00e7, B:39:0x00d0), top: B:59:0x00ab }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00d0 A[Catch: Exception -> 0x00ea, TryCatch #1 {Exception -> 0x00ea, blocks: (B:35:0x00ab, B:38:0x00cb, B:41:0x00d6, B:43:0x00e3, B:44:0x00e7, B:39:0x00d0), top: B:59:0x00ab }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00d6 A[Catch: Exception -> 0x00ea, TryCatch #1 {Exception -> 0x00ea, blocks: (B:35:0x00ab, B:38:0x00cb, B:41:0x00d6, B:43:0x00e3, B:44:0x00e7, B:39:0x00d0), top: B:59:0x00ab }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00e3 A[Catch: Exception -> 0x00ea, TryCatch #1 {Exception -> 0x00ea, blocks: (B:35:0x00ab, B:38:0x00cb, B:41:0x00d6, B:43:0x00e3, B:44:0x00e7, B:39:0x00d0), top: B:59:0x00ab }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e7 A[Catch: Exception -> 0x00ea, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ea, blocks: (B:35:0x00ab, B:38:0x00cb, B:41:0x00d6, B:43:0x00e3, B:44:0x00e7, B:39:0x00d0), top: B:59:0x00ab }] */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
        
            r10 = ((com.baidu.location.e.g) r9).e;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(boolean z6) {
            String strD;
            JSONObject jSONObject;
            JSONObject jSONObject2;
            Long lValueOf;
            int i6;
            ContentValues contentValues;
            SQLiteDatabase sQLiteDatabase;
            String str;
            int iUpdate;
            SQLiteDatabase sQLiteDatabase2;
            if (z6 && strD != null) {
                try {
                    if (strD.contains("enc") && p.a().b()) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(strD);
                            if (jSONObject3.has("enc")) {
                                strD = p.a().b(jSONObject3.getString("enc"));
                                if (strD.contains("enc3")) {
                                    strD = com.baidu.location.e.i.d(strD);
                                }
                                if (this.f11430q) {
                                    jSONObject = new JSONObject(strD);
                                    if (jSONObject.has("content")) {
                                        jSONObject2 = jSONObject.getJSONObject("content");
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    if (jSONObject2 != null) {
                                        lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                                        i6 = jSONObject2.getJSONObject("imo").getInt("mv");
                                        if (Jni.encode3(this.f11428o).longValue() == lValueOf.longValue()) {
                                            contentValues = new ContentValues();
                                            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                            contentValues.put("hst", Integer.valueOf(i6));
                                            sQLiteDatabase = m.this.f11422d;
                                            str = "id = \"" + lValueOf + "\"";
                                            if (sQLiteDatabase == null) {
                                                iUpdate = sQLiteDatabase.update("hstdata", contentValues, str, null);
                                            } else {
                                                iUpdate = SQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str, (String[]) null);
                                            }
                                            if (iUpdate <= 0) {
                                                contentValues.put("id", lValueOf);
                                                sQLiteDatabase2 = m.this.f11422d;
                                                if (sQLiteDatabase2 == null) {
                                                    sQLiteDatabase2.insert("hstdata", null, contentValues);
                                                } else {
                                                    SQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", (String) null, contentValues);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putByteArray("mac", this.f11428o.getBytes());
                                            bundle.putInt("hotspot", i6);
                                            m.this.a(bundle);
                                        }
                                    }
                                }
                            } else {
                                if (strD.contains("enc3")) {
                                    strD = com.baidu.location.e.i.d(strD);
                                }
                                if (this.f11430q) {
                                    jSONObject = new JSONObject(strD);
                                    if (jSONObject.has("content")) {
                                        jSONObject2 = jSONObject.getJSONObject("content");
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    if (jSONObject2 != null) {
                                        lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                                        i6 = jSONObject2.getJSONObject("imo").getInt("mv");
                                        if (Jni.encode3(this.f11428o).longValue() == lValueOf.longValue()) {
                                            contentValues = new ContentValues();
                                            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                            contentValues.put("hst", Integer.valueOf(i6));
                                            sQLiteDatabase = m.this.f11422d;
                                            str = "id = \"" + lValueOf + "\"";
                                            if (sQLiteDatabase == null) {
                                                iUpdate = sQLiteDatabase.update("hstdata", contentValues, str, null);
                                            } else {
                                                iUpdate = SQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str, (String[]) null);
                                            }
                                            if (iUpdate <= 0) {
                                                contentValues.put("id", lValueOf);
                                                sQLiteDatabase2 = m.this.f11422d;
                                                if (sQLiteDatabase2 == null) {
                                                    sQLiteDatabase2.insert("hstdata", null, contentValues);
                                                } else {
                                                    SQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", (String) null, contentValues);
                                                }
                                            }
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putByteArray("mac", this.f11428o.getBytes());
                                            bundle2.putInt("hotspot", i6);
                                            m.this.a(bundle2);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    } else {
                        if (strD.contains("enc3")) {
                            strD = com.baidu.location.e.i.d(strD);
                        }
                        if (this.f11430q) {
                            jSONObject = new JSONObject(strD);
                            if (jSONObject.has("content")) {
                                jSONObject2 = jSONObject.getJSONObject("content");
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 != null && jSONObject2.has("imo")) {
                                lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                                i6 = jSONObject2.getJSONObject("imo").getInt("mv");
                                if (Jni.encode3(this.f11428o).longValue() == lValueOf.longValue()) {
                                    contentValues = new ContentValues();
                                    contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                    contentValues.put("hst", Integer.valueOf(i6));
                                    try {
                                        sQLiteDatabase = m.this.f11422d;
                                        str = "id = \"" + lValueOf + "\"";
                                        if (sQLiteDatabase == null) {
                                            iUpdate = sQLiteDatabase.update("hstdata", contentValues, str, null);
                                        } else {
                                            iUpdate = SQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str, (String[]) null);
                                        }
                                        if (iUpdate <= 0) {
                                            contentValues.put("id", lValueOf);
                                            sQLiteDatabase2 = m.this.f11422d;
                                            if (sQLiteDatabase2 == null) {
                                                sQLiteDatabase2.insert("hstdata", null, contentValues);
                                            } else {
                                                SQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", (String) null, contentValues);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putByteArray("mac", this.f11428o.getBytes());
                                    bundle3.putInt("hotspot", i6);
                                    m.this.a(bundle3);
                                }
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            } else if (this.f11430q) {
                m.this.f();
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
            m.this.f11423e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        a(bundle);
    }

    public void b() {
        try {
            File file = new File(f11421c);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f11422d = sQLiteDatabaseOpenOrCreateDatabase;
                if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                    sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseOpenOrCreateDatabase, "CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                }
                this.f11422d.setVersion(1);
            }
        } catch (Exception unused) {
            this.f11422d = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.f11422d;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f11422d = null;
            }
        }
    }

    public synchronized int d() {
        int i6;
        int i7 = -3;
        if (this.f11423e) {
            return -3;
        }
        try {
            if (com.baidu.location.c.h.a().l() && this.f11422d != null) {
                WifiInfo wifiInfoP = com.baidu.location.c.h.a().p();
                Cursor cursorRawQuery = null;
                String strA = com.baidu.location.c.h.a().a(wifiInfoP, (String) null);
                if (wifiInfoP != null && strA != null) {
                    String strReplace = strA.replace(":", "");
                    Long lEncode3 = Jni.encode3(strReplace);
                    String str = this.f11426h;
                    if (str == null || !strReplace.equals(str) || (i6 = this.f11427i) <= -2) {
                        try {
                            SQLiteDatabase sQLiteDatabase = this.f11422d;
                            String[] strArr = {String.valueOf(lEncode3)};
                            cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery("select * from hstdata where id = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from hstdata where id = ?", strArr);
                            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                                i7 = -2;
                            } else {
                                i7 = cursorRawQuery.getInt(1);
                                this.f11426h = strReplace;
                                this.f11427i = i7;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (Exception unused) {
                            if (cursorRawQuery != null) {
                            }
                        } catch (Throwable th) {
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        i7 = i6;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.f11427i = i7;
        return i7;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0097 A[EXC_TOP_SPLITTER, PHI: r3 r4
  0x0097: PHI (r3v3 android.database.Cursor) = (r3v2 android.database.Cursor), (r3v4 android.database.Cursor) binds: [B:39:0x0095, B:34:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x0097: PHI (r4v1 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:39:0x0095, B:34:0x008c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public void e() {
        WifiInfo wifiInfoP;
        if (this.f11423e) {
            return;
        }
        try {
            if (!com.baidu.location.c.h.a().l() || this.f11422d == null || (wifiInfoP = com.baidu.location.c.h.a().p()) == null || wifiInfoP.getBSSID() == null) {
                f();
                return;
            }
            String strReplace = wifiInfoP.getBSSID().replace(":", "");
            Long lEncode3 = Jni.encode3(strReplace);
            Cursor cursorRawQuery = null;
            boolean z6 = false;
            try {
                SQLiteDatabase sQLiteDatabase = this.f11422d;
                String[] strArr = {String.valueOf(lEncode3)};
                cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery("select * from hstdata where id = ?", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "select * from hstdata where id = ?", strArr);
                if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                    z6 = true;
                } else {
                    int i6 = cursorRawQuery.getInt(1);
                    if ((System.currentTimeMillis() / 1000) - ((long) cursorRawQuery.getInt(2)) > 259200) {
                        z6 = true;
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("mac", strReplace.getBytes());
                        bundle.putInt("hotspot", i6);
                        a(bundle);
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            if (z6) {
                if (this.f11424f == null) {
                    this.f11424f = new a();
                }
                a aVar = this.f11424f;
                if (aVar != null) {
                    aVar.a(strReplace, a(true));
                }
            }
        } catch (Exception unused4) {
        }
    }

    public static m a() {
        m mVar;
        synchronized (f11419a) {
            try {
                if (f11420b == null) {
                    f11420b = new m();
                }
                mVar = f11420b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x00d0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00e9, please report this as an issue */
    private String a(boolean z6) {
        String strO;
        int iB;
        String string;
        String[] strArrSplit;
        String[] strArrSplit2;
        com.baidu.location.c.b bVarF = com.baidu.location.c.h.a().f();
        com.baidu.location.c.m mVarR = com.baidu.location.c.h.a().r();
        StringBuffer stringBuffer = new StringBuffer(1024);
        if (bVarF != null && bVarF.b()) {
            stringBuffer.append(com.baidu.location.c.h.a().b(bVarF));
        }
        if (mVarR == null || mVarR.a() <= 1) {
            strO = com.baidu.location.c.h.a().o();
            if (strO != null) {
            }
            if (z6) {
                stringBuffer.append("&imo=1");
            }
            stringBuffer.append(com.baidu.location.c.f.a().m());
            stringBuffer.append(com.baidu.location.e.c.a().a(false));
            stringBuffer.append(d.a().c());
            stringBuffer.append(g.a().c());
            stringBuffer.append(com.baidu.location.e.i.d(com.baidu.location.f.getServiceContext()));
            iB = com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext());
            if (iB >= 0) {
                stringBuffer.append("&lmd=");
                stringBuffer.append(iB);
            }
            stringBuffer.append("&cnloc=");
            stringBuffer.append(n.a().b());
            string = stringBuffer.toString();
            if (string.length() > com.baidu.location.e.i.a0) {
                strArrSplit = string.split("&cl_list=");
                if (strArrSplit.length == 2) {
                    strArrSplit2 = strArrSplit[1].split("&", 2);
                    if (strArrSplit2.length == 2) {
                        return strArrSplit[0] + "&cl_list=null";
                    }
                    return strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
                }
            }
            return string;
        }
        strO = com.baidu.location.c.h.a().a(15, false, mVarR, com.baidu.location.e.i.L);
        stringBuffer.append(strO);
        if (z6) {
            stringBuffer.append("&imo=1");
        }
        stringBuffer.append(com.baidu.location.c.f.a().m());
        stringBuffer.append(com.baidu.location.e.c.a().a(false));
        stringBuffer.append(d.a().c());
        stringBuffer.append(g.a().c());
        stringBuffer.append(com.baidu.location.e.i.d(com.baidu.location.f.getServiceContext()));
        iB = com.baidu.location.e.i.b(com.baidu.location.f.getServiceContext());
        if (iB >= 0) {
            stringBuffer.append("&lmd=");
            stringBuffer.append(iB);
        }
        stringBuffer.append("&cnloc=");
        stringBuffer.append(n.a().b());
        string = stringBuffer.toString();
        if (string.length() > com.baidu.location.e.i.a0) {
            strArrSplit = string.split("&cl_list=");
            if (strArrSplit.length == 2) {
                strArrSplit2 = strArrSplit[1].split("&", 2);
                if (strArrSplit2.length == 2) {
                    return strArrSplit[0] + "&cl_list=null";
                }
                return strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        d.a().a(bundle, 406);
    }

    public void a(String str) {
        if (this.f11423e) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i6 = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i6));
            SQLiteDatabase sQLiteDatabase = this.f11422d;
            String str2 = "id = \"" + lValueOf + "\"";
            if ((sQLiteDatabase == null ? sQLiteDatabase.update("hstdata", contentValues, str2, null) : SQLiteInstrumentation.update(sQLiteDatabase, "hstdata", contentValues, str2, (String[]) null)) <= 0) {
                contentValues.put("id", lValueOf);
                SQLiteDatabase sQLiteDatabase2 = this.f11422d;
                if (sQLiteDatabase2 == null) {
                    sQLiteDatabase2.insert("hstdata", null, contentValues);
                } else {
                    SQLiteInstrumentation.insert(sQLiteDatabase2, "hstdata", (String) null, contentValues);
                }
            }
        } catch (Exception unused) {
        }
    }
}
