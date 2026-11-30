package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class j extends c {
    public static String a(OlciEligibility olciEligibility) {
        return GsonInstrumentation.toJson(new Gson(), olciEligibility);
    }
}
