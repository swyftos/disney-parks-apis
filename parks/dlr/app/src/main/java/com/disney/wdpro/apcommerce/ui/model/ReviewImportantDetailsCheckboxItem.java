package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
        return RecyclerViewConstants.REVIEW_IMPORTANT_DETAILS_CHECKBOX_ITEM;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }
}
