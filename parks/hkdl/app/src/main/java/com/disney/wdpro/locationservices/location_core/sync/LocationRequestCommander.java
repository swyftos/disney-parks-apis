package com.disney.wdpro.locationservices.location_core.sync;

import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/sync/LocationRequestCommander;", C4Constants.LogDomain.DEFAULT, "handleLocation", C4Constants.LogDomain.DEFAULT, "location", "Landroid/location/Location;", "source", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "(Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface LocationRequestCommander {
    Object handleLocation(Location location, DisneyLocationSource disneyLocationSource, Continuation<? super Unit> continuation);
}
