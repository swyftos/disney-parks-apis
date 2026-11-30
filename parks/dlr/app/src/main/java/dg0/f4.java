package dg0;

import com.microblink.blinkcard.ping.Ping;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class f4 {
    public String a = "https://ping.microblink.com/api/v2/ping";
    public String b = "https://ping.microblink.com/api/v2/ping;multi";

    public final z a(n3 n3Var) throws q3 {
        e2 e2VarC = e2.c(this.b);
        e2VarC.d().setConnectTimeout(10000);
        List list = n3Var.a;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Ping) it.next()).b());
        }
        e2VarC.b();
        try {
            byte[] bytes = JSONArrayInstrumentation.toString(jSONArray).getBytes("UTF-8");
            e2VarC.b.write(bytes, 0, bytes.length);
            return new z(e2VarC.a());
        } catch (Exception e) {
            throw new q3(e);
        }
    }
}
