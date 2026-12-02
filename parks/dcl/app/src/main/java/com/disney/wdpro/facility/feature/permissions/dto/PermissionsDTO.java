package com.disney.wdpro.facility.feature.permissions.dto;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class PermissionsDTO {
    private AndroidDTO android;
    private List<PermissionDTO> defaults;
    private List<FlowDTO> lobs;

    public List<PermissionDTO> getDefaults() {
        return this.defaults;
    }

    public AndroidDTO getAndroid() {
        return this.android;
    }

    public List<FlowDTO> getLobs() {
        return this.lobs;
    }
}
