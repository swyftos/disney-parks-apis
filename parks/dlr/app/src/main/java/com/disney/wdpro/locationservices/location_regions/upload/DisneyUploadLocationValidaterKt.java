package com.disney.wdpro.locationservices.location_regions.upload;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"shouldUpload", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "activeConfig", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "guestsLocations", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyUploadLocationValidater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUploadLocationValidater.kt\ncom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationValidaterKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,12:1\n2423#2,14:13\n*S KotlinDebug\n*F\n+ 1 DisneyUploadLocationValidater.kt\ncom/disney/wdpro/locationservices/location_regions/upload/DisneyUploadLocationValidaterKt\n*L\n8#1:13,14\n*E\n"})
public final class DisneyUploadLocationValidaterKt {
    public static final boolean shouldUpload(@NotNull ClientConfigDTO clientConfigDTO, @NotNull GuestLocationsDTO guestLocationsDTO) {
        Object obj;
        Intrinsics.checkNotNullParameter(clientConfigDTO, "activeConfig");
        Intrinsics.checkNotNullParameter(guestLocationsDTO, "guestsLocations");
        Iterator<T> it = guestLocationsDTO.getGpsPoints().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long time = ((GPSPointDTO) next).getEventTimestamp().getTime();
                do {
                    Object next2 = it.next();
                    long time2 = ((GPSPointDTO) next2).getEventTimestamp().getTime();
                    if (time > time2) {
                        next = next2;
                        time = time2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        GPSPointDTO gPSPointDTO = (GPSPointDTO) obj;
        if (gPSPointDTO == null) {
            return false;
        }
        return guestLocationsDTO.getGpsPoints().size() >= clientConfigDTO.getQueue().getFlushSize() || (((System.currentTimeMillis() - gPSPointDTO.getEventTimestamp().getTime()) > TimeUnit.SECONDS.toMillis((long) clientConfigDTO.getQueue().getFlushIntervalInSeconds()) ? 1 : ((System.currentTimeMillis() - gPSPointDTO.getEventTimestamp().getTime()) == TimeUnit.SECONDS.toMillis((long) clientConfigDTO.getQueue().getFlushIntervalInSeconds()) ? 0 : -1)) >= 0);
    }
}
