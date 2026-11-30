package com.disney.wdpro.facility.repository;

import com.disney.wdpro.facility.model.BuildingLocation;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface BuildingRepository {
    List<BuildingLocation> findBuildingLocationsByBuildingNamesAndFacilityId(String str, Set<String> set);
}
