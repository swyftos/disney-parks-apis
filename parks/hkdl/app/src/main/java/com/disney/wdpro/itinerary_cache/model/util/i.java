package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.dining.Prepaid;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.itinerary.SpecialRequest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class i extends c {
    public static String a(ItineraryItemStatus itineraryItemStatus) {
        return itineraryItemStatus == null ? C4Constants.LogDomain.DEFAULT : itineraryItemStatus.getValue();
    }

    public static String b(List<Allergy> list) {
        return list == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), list);
    }

    public static String c(FastPassSubtype fastPassSubtype) {
        return fastPassSubtype == null ? C4Constants.LogDomain.DEFAULT : fastPassSubtype.getValue();
    }

    public static String d(LineEntitlementKind lineEntitlementKind) {
        return lineEntitlementKind == null ? C4Constants.LogDomain.DEFAULT : lineEntitlementKind.getKindName();
    }

    public static String e(Prepaid prepaid) {
        return GsonInstrumentation.toJson(new Gson(), prepaid);
    }

    public static String f(List<SpecialRequest> list) {
        return list == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), list);
    }
}
