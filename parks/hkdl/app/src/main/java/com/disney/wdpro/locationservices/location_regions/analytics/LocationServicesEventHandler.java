package com.disney.wdpro.locationservices.location_regions.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;", C4Constants.LogDomain.DEFAULT, "recordLocationServiceEvent", C4Constants.LogDomain.DEFAULT, "eventName", C4Constants.LogDomain.DEFAULT, "attributes", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface LocationServicesEventHandler {
    void recordLocationServiceEvent(String eventName, HashMap<String, Object> attributes);
}
