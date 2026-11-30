package com.disney.wdpro.locationservices.location_regions.commons.models;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import java.util.ArrayList;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "<init>", "()V", "map", "input", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegionMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionMapper.kt\ncom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n1563#2:15\n1634#2,3:16\n*S KotlinDebug\n*F\n+ 1 RegionMapper.kt\ncom/disney/wdpro/locationservices/location_regions/commons/models/RegionMapper\n*L\n11#1:15\n11#1:16,3\n*E\n"})
public final class RegionMapper implements Mapper<Set<? extends RegionDTO>, Set<? extends Region>> {
    @Inject
    public RegionMapper() {
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    public /* bridge */ /* synthetic */ Set<? extends Region> map(Set<? extends RegionDTO> set) {
        return map2((Set<RegionDTO>) set);
    }

    @NotNull
    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public Set<Region> map2(@NotNull Set<RegionDTO> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Set<RegionDTO> set = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (RegionDTO regionDTO : set) {
            arrayList.add(new Region(regionDTO.getRegionId(), regionDTO.getSourceId(), regionDTO.getThirdPartyIdentifiers(), regionDTO.getRegionLevel().name()));
        }
        return CollectionsKt.toSet(arrayList);
    }
}
