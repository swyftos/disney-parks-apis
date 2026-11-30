package com.disney.wdpro.facility.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class StylizedCTA extends CTA implements Serializable {
    private String backgroundColor;
    private String color;
    private CTAStateColors defaultColors;
    private CTAStateColors disabledColors;
    private boolean enabled;
    private CTAStateColors filledColors;

    @Nullable
    public String getColor() {
        return this.color;
    }

    @Nullable
    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @Nullable
    public CTAStateColors getDefaultColors() {
        return this.defaultColors;
    }

    @Nullable
    public CTAStateColors getFilledColors() {
        return this.filledColors;
    }

    @Nullable
    public CTAStateColors getDisabledColors() {
        return this.disabledColors;
    }
}
