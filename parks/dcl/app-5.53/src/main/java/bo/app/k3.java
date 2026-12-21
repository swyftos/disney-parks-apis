package bo.app;

import com.braze.support.BrazeLogger;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class k3 implements c2 {
    private static final String c = BrazeLogger.getBrazeLogTag(k3.class);
    protected final List b;

    protected k3(List list) {
        this.b = list;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONArray forJsonPut() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((c2) it.next()).forJsonPut());
            }
            return jSONArray;
        } catch (Exception e) {
            BrazeLogger.e(c, "Caught exception creating Json.", e);
            return jSONArray;
        }
    }
}
