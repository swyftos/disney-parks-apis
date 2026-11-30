package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes33.dex */
public class ReviewImportantDetailsCheckboxItem implements g {
    private final String checkboxText;
    private boolean checked;
    private final String linkRange;

    public ReviewImportantDetailsCheckboxItem(String str, String str2) {
        this.checkboxText = str;
        this.linkRange = str2;
    }

    public String getCheckboxText() {
        return this.checkboxText;
    }

    public String getLinkRange() {
        return this.linkRange;
    }

    public int getViewType() {
        return 304;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }
}
