package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PreferenceResponseDTO {
    private List<PreferenceOptionDTO> preferenceOptions;
    private List<PreferenceDTO> preferences;

    public List<PreferenceDTO> getPreferences() {
        return this.preferences;
    }

    public List<PreferenceOptionDTO> getPreferenceOptions() {
        return this.preferenceOptions;
    }
}
