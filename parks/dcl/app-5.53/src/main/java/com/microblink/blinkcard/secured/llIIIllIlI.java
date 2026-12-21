package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.ping.Ping;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class llIIIllIlI {
    public String llIIlIlIIl = "https://ping.microblink.com/api/v2/ping";
    public String IlIllIlIIl = "https://ping.microblink.com/api/v2/ping;multi";

    public final IIlIIlIIIl llIIlIlIIl(lIlIlIIIII lililiiiii) throws lIlIllllII {
        IllIllllII illIllllIILlIIlIlIIl = IllIllllII.llIIlIlIIl(this.IlIllIlIIl);
        illIllllIILlIIlIlIIl.llIIlIlIIl().setConnectTimeout(10000);
        List list = lililiiiii.llIIlIlIIl;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Ping) it.next()).llIIlIlIIl());
        }
        illIllllIILlIIlIlIIl.IllIIIllII();
        try {
            byte[] bytes = JSONArrayInstrumentation.toString(jSONArray).getBytes("UTF-8");
            illIllllIILlIIlIlIIl.IlIllIlIIl.write(bytes, 0, bytes.length);
            return new IIlIIlIIIl(illIllllIILlIIlIlIIl.IlIllIlIIl());
        } catch (Exception e) {
            throw new lIlIllllII(e);
        }
    }
}
