package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SearchSuggestionDTO extends ModuleDTO<SearchSuggestionSectionDTO, SuggestionConfigurationDTO> {

    public static class SearchSuggestionSectionDTO extends ModuleDTO.Sections {
        public String searchterm;
        public String title;
    }

    public static class SuggestionConfigurationDTO extends ModuleDTO.Configuration {
        public String minappversion;
    }
}
