package com.disney.wdpro.facility.model;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
