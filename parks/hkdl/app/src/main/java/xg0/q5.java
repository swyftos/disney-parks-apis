package xg0;

import android.content.Context;
import com.microblink.blinkcard.ping.Ping;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public final class q5 extends o1 {
    public q5(Context context) {
        super("com.microblink.blinkcard.ping.preferences", context);
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        String string = this.a.getString("com.microblink.blinkcard.ping.preferences.pingRecords", null);
        if (string != null && string.length() >= 3) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(Ping.a(jSONArray.getJSONObject(i)));
                }
            } catch (Exception e) {
                zg0.e.c(this, e, "PingStorage.getStoredPings failed.", new Object[0]);
                return new ArrayList();
            }
        }
        return arrayList;
    }

    public final void e(ArrayList arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Ping) it.next()).b());
            }
            c("com.microblink.blinkcard.ping.preferences.pingRecords", JSONArrayInstrumentation.toString(jSONArray));
        } catch (Exception e) {
            zg0.e.c(this, e, "PingStorage.storePingData failed.", new Object[0]);
        }
    }
}
