package com.disney.wdpro.locationservices.location_core.geofence;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H¦@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0005J&\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geofenceIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAllGeofences", "upsertGeofences", "geofences", "keepExisting", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DisneyLocationGeofenceRepository {
    static /* synthetic */ Object upsertGeofences$default(DisneyLocationGeofenceRepository disneyLocationGeofenceRepository, List list, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upsertGeofences");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return disneyLocationGeofenceRepository.upsertGeofences(list, z, continuation);
    }

    @Nullable
    Object getGeofences(@NotNull Continuation<? super List<DisneyGeofence>> continuation);

    @Nullable
    Object removeAllGeofences(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object removeGeofences(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object upsertGeofences(@NotNull List<DisneyGeofence> list, boolean z, @NotNull Continuation<? super Unit> continuation);
}
