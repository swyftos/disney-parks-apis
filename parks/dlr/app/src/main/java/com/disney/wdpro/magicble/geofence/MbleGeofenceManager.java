package com.disney.wdpro.magicble.geofence;

import com.disney.wdpro.geofence.model.GeofenceWrapper;
import com.disney.wdpro.magicble.common.MbleGeofence;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "", "getGeofenceRegions", "", "Lcom/disney/wdpro/magicble/common/MbleGeofence;", "registerGeofences", "Lcom/disney/wdpro/geofence/model/GeofenceWrapper;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleGeofenceManager {
    @Nullable
    List<MbleGeofence> getGeofenceRegions();

    @NotNull
    List<GeofenceWrapper> registerGeofences();
}
