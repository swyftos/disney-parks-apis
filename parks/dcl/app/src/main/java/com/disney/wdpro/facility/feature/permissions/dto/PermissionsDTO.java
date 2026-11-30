package com.disney.wdpro.facility.feature.permissions.dto;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionsDTO {

    /* JADX INFO: renamed from: android, reason: collision with root package name */
    private AndroidDTO f4676android;
    private List<PermissionDTO> defaults;
    private List<FlowDTO> lobs;

    public List<PermissionDTO> getDefaults() {
        return this.defaults;
    }

    public AndroidDTO getAndroid() {
        return this.f4676android;
    }

    public List<FlowDTO> getLobs() {
        return this.lobs;
    }
}
