package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes33.dex */
public class SelectAllViewItem implements g {
    private boolean checked;
    private String text;

    public SelectAllViewItem() {
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }

    public void setText(String str) {
        this.text = str;
    }

    public SelectAllViewItem(boolean z, String str) {
        this.checked = z;
        this.text = str;
    }
}
