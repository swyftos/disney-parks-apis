package com.disney.wdpro.facility.model;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class FinderConfigurationModel {
    private FinderConfig config;

    public FinderConfig getConfig() {
        return this.config;
    }

    public static class FinderConfig {
        private Map<String, String> availabilityMapper;
        private Map<String, List<Facility$FacilityDataType>> availabilityTypesMap;

        public Map<String, String> getAvailabilityMapper() {
            return this.availabilityMapper;
        }

        public void setAvailabilityTypesMap(Map<String, List<Facility$FacilityDataType>> map) {
            this.availabilityTypesMap = map;
        }
    }
}
