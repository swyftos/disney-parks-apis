package com.go.disney.disneycruise.dcl_vga.data.mappers;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_vga.data.remote.models.VirtualAssistantAuthenticationRequest;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAssistantAuthenticationRequestMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/mappers/VirtualAssistantAuthenticationRequestMapper;", "", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/google/gson/Gson;)V", "toRequest", "Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationRequest;", AnalyticsConstants.CASTAWAY_ID, "", "shipName", "appVersion", "useGenAI", "", "toMap", "request", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class VirtualAssistantAuthenticationRequestMapper {
    private final Gson gson;

    @Inject
    public VirtualAssistantAuthenticationRequestMapper(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    public final VirtualAssistantAuthenticationRequest toRequest(String castawayId, String shipName, String appVersion, boolean useGenAI) {
        Intrinsics.checkNotNullParameter(castawayId, AnalyticsConstants.CASTAWAY_ID);
        Intrinsics.checkNotNullParameter(shipName, "shipName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return new VirtualAssistantAuthenticationRequest(castawayId, shipName, null, appVersion, useGenAI, 4, null);
    }

    public final String toMap(VirtualAssistantAuthenticationRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(request) : GsonInstrumentation.toJson(gson, request);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
