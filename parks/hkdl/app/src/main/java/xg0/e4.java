package xg0;

import com.microblink.blinkcard.ping.Ping;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public final class e4 {
    public String a = "https://ping.microblink.com/api/v2/ping";
    public String b = "https://ping.microblink.com/api/v2/ping;multi";

    public final z a(m3 m3Var) throws p3 {
        d2 d2VarD = d2.d(this.b);
        d2VarD.c().setConnectTimeout(10000);
        List list = m3Var.a;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Ping) it.next()).b());
        }
        d2VarD.b();
        try {
            byte[] bytes = JSONArrayInstrumentation.toString(jSONArray).getBytes("UTF-8");
            d2VarD.b.write(bytes, 0, bytes.length);
            return new z(d2VarD.a());
        } catch (Exception e) {
            throw new p3(e);
        }
    }
}
