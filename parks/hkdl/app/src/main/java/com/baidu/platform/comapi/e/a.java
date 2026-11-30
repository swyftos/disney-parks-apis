package com.baidu.platform.comapi.e;

import com.baidu.platform.comapi.logstatistics.LogStatistics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a {
    private static JSONObject a;
    public static a b;
    private LogStatistics c = null;

    public static a a() {
        if (b == null) {
            b = new a();
        }
        if (a == null) {
            a = new JSONObject();
        }
        return b;
    }

    private void b() {
        a = null;
        a = new JSONObject();
    }

    public synchronized boolean a(String str) {
        boolean zAddLog;
        try {
            if (this.c == null) {
                this.c = LogStatistics.getInstance();
            }
            if (this.c != null) {
                JSONObject jSONObject = a;
                if (jSONObject != null && jSONObject.length() > 0) {
                    LogStatistics logStatistics = this.c;
                    JSONObject jSONObject2 = a;
                    zAddLog = logStatistics.addLog(1100, 1, str, jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
                } else {
                    zAddLog = this.c.addLog(1100, 1, str, null);
                }
                b();
            } else {
                zAddLog = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zAddLog;
    }
}
