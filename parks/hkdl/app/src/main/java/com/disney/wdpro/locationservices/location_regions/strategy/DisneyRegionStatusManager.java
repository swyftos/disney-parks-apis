package com.disney.wdpro.locationservices.location_regions.strategy;

import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", C4Constants.LogDomain.DEFAULT, "updateRegionStatus", C4Constants.LogDomain.DEFAULT, "configuration", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "location", "Landroid/location/Location;", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Landroid/location/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DisneyRegionStatusManager {
    Object updateRegionStatus(LocationRegionsConfiguration locationRegionsConfiguration, Location location, Continuation<? super Boolean> continuation);
}
