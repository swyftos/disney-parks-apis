package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H'J\u0016\u0010\r\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H'J\b\u0010\u000f\u001a\u00020\tH'J\u0016\u0010\u0010\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H'J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0007H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationsDao;", C4Constants.LogDomain.DEFAULT, "getAllGuestLocations", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationEntity;", "getAllGuestLocationsLimitBy", "limit", C4Constants.LogDomain.DEFAULT, "insertAllGuestLocations", C4Constants.LogDomain.DEFAULT, "guestLocationsList", "updateGuestLocation", "guestLocation", "updateAllGuestLocations", "deleteGuestLocation", "deleteAllGuestLocations", "deleteLocationsByIds", MethodChannelParams.IDS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "deleteAllLocationsOlderThanDate", MethodChannelParams.DATE, "Ljava/util/Date;", "deleteOldestItemsThatExceedRowLimit", "rowLimit", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface GuestLocationsDao {
    void deleteAllGuestLocations();

    void deleteAllLocationsOlderThanDate(Date date);

    void deleteGuestLocation(GuestLocationEntity guestLocation);

    void deleteLocationsByIds(Set<String> ids);

    void deleteOldestItemsThatExceedRowLimit(int rowLimit);

    List<GuestLocationEntity> getAllGuestLocations();

    List<GuestLocationEntity> getAllGuestLocationsLimitBy(int limit);

    void insertAllGuestLocations(List<GuestLocationEntity> guestLocationsList);

    void updateAllGuestLocations(List<GuestLocationEntity> guestLocationsList);

    void updateGuestLocation(GuestLocationEntity guestLocation);
}
