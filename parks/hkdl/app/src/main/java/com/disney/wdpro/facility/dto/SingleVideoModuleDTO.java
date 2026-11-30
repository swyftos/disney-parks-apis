package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SingleVideoModuleDTO extends ModuleDTO<SingleVideoModuleSectionDTO, SingleVideoModuleConfigurationDTO> {
    public String id;

    public class SingleVideoModuleConfigurationDTO extends ModuleDTO.Configuration {
        public String analyticsListValue;
        public String backgroundColor;
        public String darkMode;
        public String loops;
        public String minappversion;
        public String moduleOrderingId;
        public String templateId;
        public String visibletoall;

        public SingleVideoModuleConfigurationDTO() {
        }
    }

    public static class SingleVideoModuleSectionDTO extends ModuleDTO.Sections {
        public String accessibilityCopy;
        public String subtitle;
        public String title;
    }
}
