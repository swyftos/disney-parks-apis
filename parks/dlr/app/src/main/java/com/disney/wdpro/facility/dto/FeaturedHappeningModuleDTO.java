package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class FeaturedHappeningModuleDTO extends ModuleDTO<FeaturedHappeningSectionDTO, FeaturedHappeningConfigurationDTO> {

    public static class FeaturedHappeningConfigurationDTO extends ModuleDTO.Configuration {
        public String minappversion;
    }

    public static class FeaturedHappeningSectionDTO extends ModuleDTO.Sections {
        public String facilityId;
        public String subtitle;
        public String title;
    }
}
