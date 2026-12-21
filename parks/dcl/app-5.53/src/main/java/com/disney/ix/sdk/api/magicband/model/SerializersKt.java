package com.disney.ix.sdk.api.magicband.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.magicband.model.request.ScanMagicBandRequest;
import com.disney.ix.sdk.api.magicband.model.response.ScanMagicBandResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"#\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"magicBandRequestSerializers", "", "", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/magicband/model/request/ScanMagicBandRequest;", "getMagicBandRequestSerializers", "()Ljava/util/Map;", "magicBandResponseSerializers", "Lcom/disney/ix/sdk/api/magicband/model/response/ScanMagicBandResponse;", "getMagicBandResponseSerializers", "ix-container-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SerializersKt {
    private static final Map<String, KSerializer<ScanMagicBandRequest>> magicBandRequestSerializers = MapsKt.mapOf(TuplesKt.to("SCAN_MAGIC_BAND", ScanMagicBandRequest.INSTANCE.serializer()));
    private static final Map<String, KSerializer<ScanMagicBandResponse>> magicBandResponseSerializers = MapsKt.mapOf(TuplesKt.to("SCAN_MAGIC_BAND", ScanMagicBandResponse.INSTANCE.serializer()));

    public static final Map<String, KSerializer<ScanMagicBandRequest>> getMagicBandRequestSerializers() {
        return magicBandRequestSerializers;
    }

    public static final Map<String, KSerializer<ScanMagicBandResponse>> getMagicBandResponseSerializers() {
        return magicBandResponseSerializers;
    }
}
