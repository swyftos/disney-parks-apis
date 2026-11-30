package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.genie_plus.GeniePlusFeature;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class g extends c {
    public static String a(List<GeniePlusFeature> list) {
        return list == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), list);
    }
}
