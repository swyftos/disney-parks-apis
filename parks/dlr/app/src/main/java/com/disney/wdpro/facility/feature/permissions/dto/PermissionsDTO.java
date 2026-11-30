package com.disney.wdpro.facility.feature.permissions.dto;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class PermissionsDTO {
    private AndroidDTO android;
    private List<PermissionDTO> defaults;
    private List<FlowDTO> lobs;

    public AndroidDTO getAndroid() {
        return this.android;
    }

    public List<PermissionDTO> getDefaults() {
        return this.defaults;
    }

    public List<FlowDTO> getLobs() {
        return this.lobs;
    }
}
