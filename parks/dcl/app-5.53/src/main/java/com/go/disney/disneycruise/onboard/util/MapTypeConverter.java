package com.go.disney.disneycruise.onboard.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapTypeConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/onboard/util/MapTypeConverter;", "", "<init>", "()V", "fromMapType", "Lcom/go/disney/disneycruise/onboard/data/content/model/MapType;", "value", "", "mapTypeToString", "mapType", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MapTypeConverter {
    public final MapType fromMapType(String value) {
        MapType mapType = MapType.PortMap;
        if (Intrinsics.areEqual(value, mapType.getValue())) {
            return mapType;
        }
        MapType mapType2 = MapType.PortShoppingMap;
        if (Intrinsics.areEqual(value, mapType2.getValue())) {
            return mapType2;
        }
        return null;
    }

    public final String mapTypeToString(MapType mapType) {
        if (mapType != null) {
            return mapType.getValue();
        }
        return null;
    }
}
