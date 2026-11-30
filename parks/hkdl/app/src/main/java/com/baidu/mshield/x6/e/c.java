package com.baidu.mshield.x6.e;

import android.content.Context;
import androidx.media3.exoplayer.upstream.j;
import com.baidu.mshield.x6.f.l;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class c {
    public Context a;
    public g b;
    public com.baidu.mshield.x6.b.b c;
    public int d;

    public c(Context context, int i) {
        this.a = context;
        this.d = i;
        this.b = new g(context, i);
        this.c = new com.baidu.mshield.x6.b.b(this.a);
    }

    public final long a() {
        long j = j.DEFAULT_LOCATION_EXCLUSION_MS;
        try {
            int i = h.d;
            if (i == 0 || i == 1 || i == 2) {
                j = 5000;
            } else if ((i < 3 || i >= 10) && i >= 10) {
                j = -1;
            }
            h.d = i + 1;
            return j;
        } catch (Throwable th2) {
            com.baidu.mshield.x6.f.f.b(th2);
            return j;
        }
    }

    public void b() {
        JSONObject jSONObjectA;
        try {
            com.baidu.mshield.b.c.a.a("report static alive for start");
            JSONObject jSONObjectA2 = this.b.a();
            if (jSONObjectA2 != null) {
                jSONObjectA = com.baidu.mshield.x6.f.f.a(this.a, jSONObjectA2, com.baidu.mshield.x6.f.g.c, true);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("11111", "-1");
                jSONObjectA = com.baidu.mshield.x6.f.f.a(this.a, jSONObject, com.baidu.mshield.x6.f.g.c, true);
            }
            com.baidu.mshield.b.c.a.a("sendJson:" + jSONObjectA);
            if (!com.baidu.mshield.b.a.d.b(this.a)) {
                h.c = false;
                h.c = false;
                return;
            }
            int iA = l.a(this.a, jSONObjectA == null ? jSONObjectA.toString() : JSONObjectInstrumentation.toString(jSONObjectA));
            com.baidu.mshield.b.c.a.c("result: " + iA);
            if (iA == 0) {
                this.c.s(com.baidu.mshield.x6.f.f.c());
                this.c.b(true);
                this.c.e(false);
            } else {
                long jA = a();
                if (com.baidu.mshield.b.a.d.b(this.a) && jA > 0) {
                    f.b(this.a).a(jA);
                }
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.x6.f.f.b(th2);
            } finally {
                h.c = false;
            }
        }
    }
}
