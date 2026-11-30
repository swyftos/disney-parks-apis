package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TitleAndDescriptionTextItem implements g {
    private String description;
    private String title;
    private int titleRes = -1;
    private int descriptionRes = -1;

    public String getDescription() {
        return this.description;
    }

    public int getDescriptionRes() {
        return this.descriptionRes;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTitleRes() {
        return this.titleRes;
    }

    public int getViewType() {
        return RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDescriptionRes(int i) {
        this.descriptionRes = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleRes(int i) {
        this.titleRes = i;
    }
}
