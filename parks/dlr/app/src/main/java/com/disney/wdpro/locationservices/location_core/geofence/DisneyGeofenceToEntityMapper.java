package com.disney.wdpro.locationservices.location_core.geofence;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00060\tJ\n\u0010\n\u001a\u00020\u0006*\u00020\u0005J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b*\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyGeofenceToEntityMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "toEntity", "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/entity/DisneyGeofenceEntity;", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "toEntitiesList", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toModel", "toModelsList", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyLocationGeofenceRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyLocationGeofenceRepository.kt\ncom/disney/wdpro/locationservices/location_core/geofence/DisneyGeofenceToEntityMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1563#2:94\n1634#2,3:95\n1563#2:98\n1634#2,3:99\n*S KotlinDebug\n*F\n+ 1 DisneyLocationGeofenceRepository.kt\ncom/disney/wdpro/locationservices/location_core/geofence/DisneyGeofenceToEntityMapper\n*L\n76#1:94\n76#1:95,3\n90#1:98\n90#1:99,3\n*E\n"})
public final class DisneyGeofenceToEntityMapper {
    @Inject
    public DisneyGeofenceToEntityMapper() {
    }

    @NotNull
    public final List<DisneyGeofenceEntity> toEntitiesList(@NotNull Collection<DisneyGeofence> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<DisneyGeofence> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(toEntity((DisneyGeofence) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final DisneyGeofenceEntity toEntity(@NotNull DisneyGeofence disneyGeofence) {
        Intrinsics.checkNotNullParameter(disneyGeofence, "<this>");
        return new DisneyGeofenceEntity(disneyGeofence.getId(), disneyGeofence.getLatitude(), disneyGeofence.getLongitude(), disneyGeofence.getRadius(), disneyGeofence.getTransitionTypes());
    }

    @NotNull
    public final DisneyGeofence toModel(@NotNull DisneyGeofenceEntity disneyGeofenceEntity) {
        Intrinsics.checkNotNullParameter(disneyGeofenceEntity, "<this>");
        return new DisneyGeofence(disneyGeofenceEntity.getId(), disneyGeofenceEntity.getLatitude(), disneyGeofenceEntity.getLongitude(), disneyGeofenceEntity.getRadius(), disneyGeofenceEntity.getTransitionTypes());
    }

    @NotNull
    public final List<DisneyGeofence> toModelsList(@NotNull Collection<DisneyGeofenceEntity> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<DisneyGeofenceEntity> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(toModel((DisneyGeofenceEntity) it.next()));
        }
        return arrayList;
    }
}
