package com.disney.wdpro.fnb.commons.util;

import android.location.Location;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "Landroid/location/Location;", "a", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;)Landroid/location/Location;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class i {
    @Nullable
    public static final Location a(@Nullable Coordinates coordinates) {
        if (coordinates == null) {
            return null;
        }
        Location location = new Location("gps");
        location.setLatitude(coordinates.getLat());
        location.setLongitude(coordinates.getLong());
        return location;
    }
}
