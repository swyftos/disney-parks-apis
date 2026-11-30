package bo.app;

import com.braze.support.BrazeLogger;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k3 implements c2 {
    private static final String c = BrazeLogger.getBrazeLogTag((Class<?>) k3.class);
    protected final List b;

    protected k3(List list) {
        this.b = list;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONArray getJsonObject() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((c2) it.next()).getJsonObject());
            }
            return jSONArray;
        } catch (Exception e) {
            BrazeLogger.e(c, "Caught exception creating Json.", e);
            return jSONArray;
        }
    }
}
