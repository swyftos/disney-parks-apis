package com.disney.wdpro.base_sales_ui_lib.analytics.parsers;

import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TargetCheckBoxResponse {
    private String errorText;
    private String experience;
    private boolean hideCheckbox;
    private String legalText;

    public p<String> getErrorText() {
        return p.b(this.errorText);
    }

    public p<String> getExperience() {
        return p.b(this.experience);
    }

    public p<String> getLegalText() {
        return p.b(this.legalText);
    }

    public boolean isHideCheckbox() {
        return this.hideCheckbox;
    }
}
