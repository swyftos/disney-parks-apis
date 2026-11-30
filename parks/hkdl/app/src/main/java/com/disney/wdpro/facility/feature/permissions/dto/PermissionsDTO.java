package com.disney.wdpro.facility.feature.permissions.dto;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
