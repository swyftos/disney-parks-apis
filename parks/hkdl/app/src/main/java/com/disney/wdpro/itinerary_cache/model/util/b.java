package com.disney.wdpro.itinerary_cache.model.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class b extends c {
    public static String a(AccommodationStatus accommodationStatus) {
        return accommodationStatus == null ? C4Constants.LogDomain.DEFAULT : accommodationStatus.getStatus();
    }
}
