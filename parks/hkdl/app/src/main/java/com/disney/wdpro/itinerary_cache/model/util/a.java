package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.resort.PackageEntitlement;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class a extends c {
    public static String a(PackageEntitlement packageEntitlement) {
        return packageEntitlement == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), packageEntitlement);
    }
}
