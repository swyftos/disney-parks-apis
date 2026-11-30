package lh0;

import com.microblink.blinkcard.ping.Ping;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class f4 {
    public String a = "https://ping.microblink.com/api/v2/ping";
    public String b = "https://ping.microblink.com/api/v2/ping;multi";

    public final z a(n3 n3Var) throws q3 {
        e2 e2VarD = e2.d(this.b);
        e2VarD.c().setConnectTimeout(10000);
        List list = n3Var.a;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Ping) it.next()).b());
        }
        e2VarD.b();
        try {
            byte[] bytes = JSONArrayInstrumentation.toString(jSONArray).getBytes("UTF-8");
            e2VarD.b.write(bytes, 0, bytes.length);
            return new z(e2VarD.a());
        } catch (Exception e) {
            throw new q3(e);
        }
    }
}
