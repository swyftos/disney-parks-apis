package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.virtual_queue.BoardingGroup;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueStatus;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class m extends c {
    public static String a(BoardingGroup boardingGroup) {
        return boardingGroup == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), boardingGroup);
    }

    public static String b(VirtualQueueStatus virtualQueueStatus) {
        return virtualQueueStatus == null ? C4Constants.LogDomain.DEFAULT : GsonInstrumentation.toJson(new Gson(), virtualQueueStatus);
    }
}
