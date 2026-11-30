package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.resort_dlr.StayLength;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class e {
    public static String a(uw.c cVar) {
        return cVar.a();
    }

    public static String b(StayLength stayLength) {
        return stayLength == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), stayLength);
    }
}
