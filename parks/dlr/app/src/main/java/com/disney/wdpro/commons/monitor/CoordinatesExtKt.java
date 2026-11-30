package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toLocationCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CoordinatesExtKt {
    @Nullable
    public static final Coordinates toLocationCoordinates(@NotNull com.disney.wdpro.dinecheckin.services.checkin.model.Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "<this>");
        String latitude = coordinates.getLatitude();
        Double doubleOrNull = latitude != null ? StringsKt.toDoubleOrNull(latitude) : null;
        String longitude = coordinates.getLongitude();
        Double doubleOrNull2 = longitude != null ? StringsKt.toDoubleOrNull(longitude) : null;
        if (doubleOrNull == null || doubleOrNull2 == null) {
            return null;
        }
        return new Coordinates(doubleOrNull.doubleValue(), doubleOrNull2.doubleValue());
    }
}
