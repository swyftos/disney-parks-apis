package com.disney.ix.sdk.api.state;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.RegisterEventResponse;
import com.disney.ix.sdk.api.state.model.request.GetStateRequest;
import com.disney.ix.sdk.api.state.model.request.SetStateRequest;
import com.disney.ix.sdk.api.state.model.response.GetStateResponse;
import com.disney.ix.sdk.api.state.model.response.SetStateResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"%\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"stateRequestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "getStateRequestSerializers", "()Ljava/util/Map;", "stateResponseSerializers", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "getStateResponseSerializers", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SerializersKt {
    private static final Map<String, KSerializer<? extends ApiRequestPayload>> stateRequestSerializers;
    private static final Map<String, KSerializer<? extends ApiResponsePayload>> stateResponseSerializers;

    public static final Map<String, KSerializer<? extends ApiRequestPayload>> getStateRequestSerializers() {
        return stateRequestSerializers;
    }

    static {
        SetStateRequest.Companion companion = SetStateRequest.INSTANCE;
        Pair pair = TuplesKt.to("SET_EXTERNAL_STATE", companion.serializer());
        Pair pair2 = TuplesKt.to("SET_INTERNAL_STATE", companion.serializer());
        GetStateRequest.Companion companion2 = GetStateRequest.INSTANCE;
        stateRequestSerializers = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("GET_INTERNAL_STATE", companion2.serializer()), TuplesKt.to("EXTERNAL_STATE_EVENT", companion2.serializer()), TuplesKt.to("REGISTER_EXTERNAL_STATE_EVENT", companion2.serializer())});
        SetStateResponse.Companion companion3 = SetStateResponse.INSTANCE;
        Pair pair3 = TuplesKt.to("SET_EXTERNAL_STATE", companion3.serializer());
        Pair pair4 = TuplesKt.to("SET_INTERNAL_STATE", companion3.serializer());
        GetStateResponse.Companion companion4 = GetStateResponse.INSTANCE;
        stateResponseSerializers = MapsKt.mapOf(new Pair[]{pair3, pair4, TuplesKt.to("GET_INTERNAL_STATE", companion4.serializer()), TuplesKt.to("EXTERNAL_STATE_EVENT", companion4.serializer()), TuplesKt.to("REGISTER_EXTERNAL_STATE_EVENT", RegisterEventResponse.INSTANCE.serializer())});
    }

    public static final Map<String, KSerializer<? extends ApiResponsePayload>> getStateResponseSerializers() {
        return stateResponseSerializers;
    }
}
