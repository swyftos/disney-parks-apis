package ps;

import au.x;
import com.google.common.base.p;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class f {
    private final x finderItem;

    public f(x xVar) {
        this.finderItem = (x) p.s(xVar);
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("view.type", "Detail");
        map.put("page.detailname", this.finderItem.getName());
        map.put("entity.type", this.finderItem.F1().name());
        map.put("onesourceid", this.finderItem.getId().split(";")[0]);
        map.put(e.a().getKey(), e.a().getValue());
        return map;
    }

    public Map<String, String> b(String str) {
        HashMap map = new HashMap();
        map.put("view.type", "Detail");
        map.put("page.detailname", this.finderItem.getName());
        map.put("entity.type", this.finderItem.F1().name());
        map.put("onesourceid", this.finderItem.getId().split(";")[0]);
        String key = e.a().getKey();
        if (str == null) {
            str = e.a().getValue();
        }
        map.put(key, str);
        return map;
    }
}
