package com.disney.ix.sdk.api.config;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.config.model.request.GetConfigRequest;
import com.disney.ix.sdk.api.config.model.request.GetContentRequest;
import com.disney.ix.sdk.api.config.model.response.GetConfigResponse;
import com.disney.ix.sdk.api.config.model.response.GetContentResponse;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"%\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"configRequestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "getConfigRequestSerializers", "()Ljava/util/Map;", "configResponseSerializers", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "getConfigResponseSerializers", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SerializersKt {
    private static final Map<String, KSerializer<? extends ApiRequestPayload>> configRequestSerializers = MapsKt.mapOf(new Pair[]{TuplesKt.to("GET_CONTENT", GetContentRequest.INSTANCE.serializer()), TuplesKt.to("GET_CONFIG", GetConfigRequest.INSTANCE.serializer())});
    private static final Map<String, KSerializer<? extends ApiResponsePayload>> configResponseSerializers = MapsKt.mapOf(new Pair[]{TuplesKt.to("GET_CONTENT", GetContentResponse.INSTANCE.serializer()), TuplesKt.to("GET_CONFIG", GetConfigResponse.INSTANCE.serializer())});

    public static final Map<String, KSerializer<? extends ApiRequestPayload>> getConfigRequestSerializers() {
        return configRequestSerializers;
    }

    public static final Map<String, KSerializer<? extends ApiResponsePayload>> getConfigResponseSerializers() {
        return configResponseSerializers;
    }
}
