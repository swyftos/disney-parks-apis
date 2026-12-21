package com.disney.ix.sdk.api.common;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.common.model.UnregisterEventRequest;
import com.disney.ix.sdk.api.common.model.UnregisterEventResponse;
import com.disney.ix.sdk.api.common.model.request.CloseRequest;
import com.disney.ix.sdk.api.common.model.request.DeepLinkRequest;
import com.disney.ix.sdk.api.common.model.request.GameInitRequest;
import com.disney.ix.sdk.api.common.model.request.GetLanguageRequest;
import com.disney.ix.sdk.api.common.model.response.CloseResponse;
import com.disney.ix.sdk.api.common.model.response.DeepLinkResponse;
import com.disney.ix.sdk.api.common.model.response.GameInitResponse;
import com.disney.ix.sdk.api.common.model.response.GetLanguageResponse;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.RegisterEventResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"%\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"commonRequestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "getCommonRequestSerializers", "()Ljava/util/Map;", "commonResponseSerializers", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "getCommonResponseSerializers", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SerializersKt {
    private static final Map<String, KSerializer<? extends ApiRequestPayload>> commonRequestSerializers;
    private static final Map<String, KSerializer<? extends ApiResponsePayload>> commonResponseSerializers;

    public static final Map<String, KSerializer<? extends ApiRequestPayload>> getCommonRequestSerializers() {
        return commonRequestSerializers;
    }

    static {
        Pair pair = TuplesKt.to("GAME_CLOSE", CloseRequest.INSTANCE.serializer());
        Pair pair2 = TuplesKt.to("GAME_INIT", GameInitRequest.INSTANCE.serializer());
        DeepLinkRequest.Companion companion = DeepLinkRequest.INSTANCE;
        commonRequestSerializers = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("GET_DEEP_LINK", companion.serializer()), TuplesKt.to("GET_LANGUAGE", GetLanguageRequest.INSTANCE.serializer()), TuplesKt.to("REGISTER_DEEP_LINK_EVENT", companion.serializer()), TuplesKt.to("DEEP_LINK_EVENT", companion.serializer()), TuplesKt.to("UNREGISTER_EVENT", UnregisterEventRequest.INSTANCE.serializer())});
        Pair pair3 = TuplesKt.to("GAME_CLOSE", CloseResponse.INSTANCE.serializer());
        Pair pair4 = TuplesKt.to("GAME_INIT", GameInitResponse.INSTANCE.serializer());
        DeepLinkResponse.Companion companion2 = DeepLinkResponse.INSTANCE;
        commonResponseSerializers = MapsKt.mapOf(new Pair[]{pair3, pair4, TuplesKt.to("GET_DEEP_LINK", companion2.serializer()), TuplesKt.to("GET_LANGUAGE", GetLanguageResponse.INSTANCE.serializer()), TuplesKt.to("REGISTER_DEEP_LINK_EVENT", RegisterEventResponse.INSTANCE.serializer()), TuplesKt.to("DEEP_LINK_EVENT", companion2.serializer()), TuplesKt.to("UNREGISTER_EVENT", UnregisterEventResponse.INSTANCE.serializer())});
    }

    public static final Map<String, KSerializer<? extends ApiResponsePayload>> getCommonResponseSerializers() {
        return commonResponseSerializers;
    }
}
