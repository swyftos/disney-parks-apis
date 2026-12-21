package com.disney.wdpro.facility.feature.permissions.dto;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
