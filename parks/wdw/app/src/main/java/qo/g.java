package qo;

import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1;
import com.google.common.base.s;
import gp.x;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    private final x finderItem;

    public g(x xVar) {
        this.finderItem = (x) s.s(xVar);
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("view.type", a1.ANALYTICS_VIEW_TYPE_VALUE);
        map.put(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, this.finderItem.getName());
        map.put("entity.type", this.finderItem.getFacilityType().name());
        map.put(OlciAnalyticsUtils.ONE_SOURCE_ID_KEY, this.finderItem.getId().split(";")[0]);
        map.put(f.a().getKey(), f.a().getValue());
        return map;
    }
}
