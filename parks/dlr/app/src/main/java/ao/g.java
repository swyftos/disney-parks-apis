package ao;

import com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1;
import com.google.common.base.s;
import java.util.HashMap;
import java.util.Map;
import ro.x;

/* JADX INFO: loaded from: classes35.dex */
public class g {
    private final x finderItem;

    public g(x xVar) {
        this.finderItem = (x) s.s(xVar);
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("view.type", a1.ANALYTICS_VIEW_TYPE_VALUE);
        map.put("page.detailname", this.finderItem.getName());
        map.put("entity.type", this.finderItem.v1().name());
        map.put("onesourceid", this.finderItem.getId().split(";")[0]);
        map.put(f.a().getKey(), f.a().getValue());
        return map;
    }
}
