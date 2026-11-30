package com.disney.wdpro.locationservices.location_regions.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.geofence.DisneyLocationRegionsGeofenceBootCompletedReceiver;
import com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/DisneyLocationRegionsComponent;", C4Constants.LogDomain.DEFAULT, "inject", C4Constants.LogDomain.DEFAULT, "uploadJobScheduler", "Lcom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationJobScheduler;", "bootCompletedReceiver", "Lcom/disney/wdpro/locationservices/location_regions/geofence/DisneyLocationRegionsGeofenceBootCompletedReceiver;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DisneyLocationRegionsComponent {
    void inject(DisneyLocationRegionsGeofenceBootCompletedReceiver bootCompletedReceiver);

    void inject(DisneyUploadLocationJobScheduler uploadJobScheduler);
}
