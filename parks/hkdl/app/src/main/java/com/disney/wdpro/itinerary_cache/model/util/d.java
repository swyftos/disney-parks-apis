package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class d extends c {
    public static String a(List<Asset> list) {
        return list == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), list);
    }

    public static String b(Date date) {
        if (date == null) {
            return null;
        }
        return c.SIMPLE_DATE_FORMAT.format(date);
    }

    public static String c(DiningItemAddOns diningItemAddOns) {
        return GsonInstrumentation.toJson(new Gson(), diningItemAddOns);
    }

    public static String d(sw.g gVar) {
        return gVar.name();
    }

    public static String e(Map<String, Link> map) {
        return map == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), map);
    }

    public static String f(PartyMix partyMix) {
        return GsonInstrumentation.toJson(new Gson(), partyMix);
    }

    public static String g(uw.b bVar) {
        return bVar.a();
    }

    public static String h(uw.d dVar) {
        return dVar.a();
    }

    public static String i(uw.e eVar) {
        return eVar.a();
    }

    public static String j(uw.f fVar) {
        return fVar.a();
    }
}
