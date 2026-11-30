package com.disney.ix.sdk.api.analytics;

import com.disney.ix.sdk.api.analytics.model.request.TrackActionRequest;
import com.disney.ix.sdk.api.analytics.model.request.TrackStateRequest;
import com.disney.ix.sdk.api.analytics.model.response.TrackActionResponse;
import com.disney.ix.sdk.api.analytics.model.response.TrackStateResponse;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"%\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"%\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"analyticsRequestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "getAnalyticsRequestSerializers", "()Ljava/util/Map;", "analyticsResponseSerializers", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "getAnalyticsResponseSerializers", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SerializersKt {
    private static final Map<String, KSerializer<? extends ApiRequestPayload>> analyticsRequestSerializers = MapsKt.mapOf(TuplesKt.to("TRACK_ACTION", TrackActionRequest.INSTANCE.serializer()), TuplesKt.to("TRACK_STATE", TrackStateRequest.INSTANCE.serializer()));
    private static final Map<String, KSerializer<? extends ApiResponsePayload>> analyticsResponseSerializers = MapsKt.mapOf(TuplesKt.to("TRACK_ACTION", TrackActionResponse.INSTANCE.serializer()), TuplesKt.to("TRACK_STATE", TrackStateResponse.INSTANCE.serializer()));

    public static final Map<String, KSerializer<? extends ApiRequestPayload>> getAnalyticsRequestSerializers() {
        return analyticsRequestSerializers;
    }

    public static final Map<String, KSerializer<? extends ApiResponsePayload>> getAnalyticsResponseSerializers() {
        return analyticsResponseSerializers;
    }
}
