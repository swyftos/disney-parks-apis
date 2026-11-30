package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.service.model.resort_dlr.DlrOlciEligibility;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class f extends c {
    public static String a(DlrOlciEligibility dlrOlciEligibility) {
        return GsonInstrumentation.toJson(new Gson(), dlrOlciEligibility);
    }
}
