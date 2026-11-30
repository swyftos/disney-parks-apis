package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HubPreferencesResponseDTO {
    private List<HubPreferencesErrorDTO> errors;
    private HubPreferenceGuestSelectionDTO preferenceGuestSelection;

    public HubPreferenceGuestSelectionDTO getHubPreferenceGuestSelection() {
        return this.preferenceGuestSelection;
    }

    public List<HubPreferencesErrorDTO> getErrors() {
        return this.errors;
    }
}
