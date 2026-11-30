package com.disney.wdpro.facility.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class TextProperties {
    private String accessibility;
    private String backgroundColor;
    private String[] clickableTextArea;
    private String color;
    private boolean hasSubstituteForZero;
    private boolean hideNonSignificantZeros;
    private String icon;
    private String text;
    private DigitZeroImage zeroImages;

    @Nullable
    public String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public String getColor() {
        return this.color;
    }

    @Nullable
    public String getText() {
        return this.text;
    }

    @Nullable
    public String getIcon() {
        return this.icon;
    }

    @Nullable
    public String[] getClickableTextArea() {
        return this.clickableTextArea;
    }

    public boolean isHasSubstituteForZero() {
        return this.hasSubstituteForZero;
    }

    public boolean isHideNonSignificantZeros() {
        return this.hideNonSignificantZeros;
    }

    public DigitZeroImage getZeroImages() {
        return this.zeroImages;
    }
}
