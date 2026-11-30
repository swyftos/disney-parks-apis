package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SearchSuggestionDTO extends ModuleDTO<SearchSuggestionSectionDTO, SuggestionConfigurationDTO> {

    public static class SearchSuggestionSectionDTO extends ModuleDTO.Sections {
        public String searchterm;
        public String title;
    }

    public static class SuggestionConfigurationDTO extends ModuleDTO.Configuration {
        public String minappversion;
    }
}
