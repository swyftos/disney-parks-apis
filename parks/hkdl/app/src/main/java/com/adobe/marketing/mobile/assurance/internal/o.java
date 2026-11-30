package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionEventListener;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class o implements ExtensionEventListener {
    private final AssuranceExtension a;

    o(AssuranceExtension assuranceExtension) {
        this.a = assuranceExtension;
    }

    @Override // com.adobe.marketing.mobile.ExtensionEventListener
    public void a(Event event) {
        String strQ = event.q();
        Map<String, Object> mapO = event.o();
        if (strQ == null) {
            ed.t.a("Assurance", "AssuranceListenerHubPlacesRequests", "[hear] Event name is null", new Object[0]);
            return;
        }
        if (!strQ.equals("requestgetnearbyplaces")) {
            if (strQ.equals("requestreset")) {
                this.a.o(j.CRITICAL, "Places - Resetting Location");
            }
        } else {
            if (e0.h(mapO)) {
                ed.t.a("Assurance", "AssuranceListenerHubPlacesRequests", "[hear] for event requestgetnearbyplaces - Event data is null", new Object[0]);
                return;
            }
            try {
                this.a.o(j.NORMAL, String.format(Locale.US, "Places - Requesting %d nearby POIs from (%.6f, %.6f)", Integer.valueOf(td.b.d(mapO, "count")), Double.valueOf(td.b.c(mapO, "latitude")), Double.valueOf(td.b.c(mapO, "longitude"))));
            } catch (td.c e) {
                ed.t.f("Assurance", "AssuranceListenerHubPlacesRequests", "Unable to log-local Places event: " + e.getLocalizedMessage(), new Object[0]);
            }
        }
    }
}
