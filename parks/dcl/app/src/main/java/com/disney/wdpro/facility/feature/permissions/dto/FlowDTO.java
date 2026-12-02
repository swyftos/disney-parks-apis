package com.disney.wdpro.facility.feature.permissions.dto;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class FlowDTO {
    private String androidHalf;
    private String androidSingle;
    private String id;
    private MultiDTO multi;
    private OverridesDTO overrides;

    public String getId() {
        return this.id;
    }

    public String getSingle() {
        return this.androidSingle;
    }

    public String getHalf() {
        return this.androidHalf;
    }

    public MultiDTO getMulti() {
        return this.multi;
    }

    public OverridesDTO getOverrides() {
        return this.overrides;
    }
}
