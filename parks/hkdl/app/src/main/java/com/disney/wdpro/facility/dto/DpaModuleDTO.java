package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class DpaModuleDTO extends ModuleDTO<DpaModuleSectionDTO, DpaModuleConfigurationDTO> {
    public String id;

    public class DpaModuleConfigurationDTO extends ModuleDTO.Configuration {
        public String analyticsListValue;
        public String minappversion;
        public String moduleOrderingId;
        public String templateId;
        public String visibletoall;

        public DpaModuleConfigurationDTO() {
        }
    }

    public static class DpaModuleSectionDTO extends ModuleDTO.Sections {
        public String accessibilityCopy;
        public String subtitle;
        public String title;
    }
}
