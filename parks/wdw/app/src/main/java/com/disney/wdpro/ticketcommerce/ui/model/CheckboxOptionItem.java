package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class CheckboxOptionItem implements g {
    private String checkboxTitle;
    private String description;
    private boolean isChecked;
    private int viewType = 12;

    public String getCheckboxTitle() {
        return this.checkboxTitle;
    }

    public String getDescription() {
        return this.description;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setCheckboxTitle(String str) {
        this.checkboxTitle = str;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }
}
