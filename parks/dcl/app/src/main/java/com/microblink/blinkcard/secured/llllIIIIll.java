package com.microblink.blinkcard.secured;

import android.content.Context;
import com.microblink.blinkcard.ping.Ping;
import com.microblink.blinkcard.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public final class llllIIIIll extends IlIlIlIllI {
    public llllIIIIll(Context context) {
        super("com.microblink.blinkcard.ping.preferences", context);
    }

    public final ArrayList llIIlIlIIl() {
        ArrayList arrayList = new ArrayList();
        String string = this.llIIlIlIIl.getString("com.microblink.blinkcard.ping.preferences.pingRecords", null);
        if (string != null && string.length() >= 3) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(Ping.llIIlIlIIl(jSONArray.getJSONObject(i)));
                }
            } catch (Exception e) {
                Log.e(this, e, "PingStorage.getStoredPings failed.", new Object[0]);
                return new ArrayList();
            }
        }
        return arrayList;
    }

    public final void llIIlIlIIl(ArrayList arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Ping) it.next()).llIIlIlIIl());
            }
            llIIlIlIIl("com.microblink.blinkcard.ping.preferences.pingRecords", JSONArrayInstrumentation.toString(jSONArray));
        } catch (Exception e) {
            Log.e(this, e, "PingStorage.storePingData failed.", new Object[0]);
        }
    }
}
