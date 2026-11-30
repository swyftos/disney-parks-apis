package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionEventListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class p implements ExtensionEventListener {
    private final AssuranceExtension a;

    p(AssuranceExtension assuranceExtension) {
        this.a = assuranceExtension;
    }

    @Override // com.adobe.marketing.mobile.ExtensionEventListener
    public void a(Event event) {
        String strQ;
        String strQ2;
        String strQ3 = event.q();
        Map<String, Object> mapO = event.o();
        if (strQ3 == null || mapO == null) {
            ld.t.a("Assurance", "AssuranceListenerHubPlacesResponses", "[hear] Event data is null", new Object[0]);
            return;
        }
        if (!strQ3.equals("responsegetnearbyplaces")) {
            if (!strQ3.equals("responseprocessregionevent") || (strQ = ae.b.q(ae.b.v(Object.class, mapO, "triggeringregion", new HashMap()), "regionname", null)) == null) {
                return;
            }
            this.a.o(j.HIGH, String.format(Locale.US, "Places - Processed %s for region \"%s\".", ae.b.q(mapO, "regioneventtype", ""), strQ));
            return;
        }
        List<Map> listT = ae.b.t(Map.class, mapO, "nearbypois", new ArrayList());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(Locale.US, "Places - Found %d nearby POIs%s", Integer.valueOf(listT.size()), !listT.isEmpty() ? ":" : "."));
        for (Map map : listT) {
            if (e0.j(map) && (strQ2 = ae.b.q(map, "regionname", null)) != null) {
                sb2.append(String.format(Locale.US, "\n\t- %s%s", strQ2, ae.b.l(map, "useriswithin", false) ? " (inside)" : ""));
            }
        }
        this.a.o(j.NORMAL, sb2.toString());
    }
}
