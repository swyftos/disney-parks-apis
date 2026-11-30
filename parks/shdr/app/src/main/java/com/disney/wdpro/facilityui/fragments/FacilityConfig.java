package com.disney.wdpro.facilityui.fragments;

import com.disney.wdpro.facilityui.manager.ParkHoursConfig;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacilityConfig {
    List<FacilityType> getAllFacilityTypes();

    String getDestination();

    String getDestinationForSearch();

    Set<FacilityType> getFacilityTypesWithWaitTime();

    List<LocationFilterItem> getLocationFilterItemList();

    ParkHoursConfig getParkHoursConfig();

    Map<String, Integer> getSpecialFacilityIcons();

    ArrayList<String> getSpecialSortFacilityIds();

    WayfindingFacilityConfig getWayfindingFacilityConfig();

    boolean isDisplayPois();

    boolean isInParkTestModeEnabled();
}
