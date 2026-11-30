package com.disney.wdpro.facility.feature.permissions.dto;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlowDTO {
    private String androidHalf;
    private String androidSingle;
    private String id;
    private MultiDTO multi;
    private OverridesDTO overrides;

    public String getId() {
        return this.id;
    }

    @Nullable
    public String getSingle() {
        return this.androidSingle;
    }

    @Nullable
    public String getHalf() {
        return this.androidHalf;
    }

    @Nullable
    public MultiDTO getMulti() {
        return this.multi;
    }

    @Nullable
    public OverridesDTO getOverrides() {
        return this.overrides;
    }
}
