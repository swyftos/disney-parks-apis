package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.k;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationItem implements g, Cloneable {
    private String description;
    private String id;
    private boolean selected;
    private String title;

    public AffiliationItem(String str, String str2, String str3, boolean z) {
        this.id = str;
        this.title = str2;
        this.description = str3;
        this.selected = z;
    }

    public static k<AffiliationItem, AffiliationItem> cloneFunction() {
        return new k<AffiliationItem, AffiliationItem>() { // from class: com.disney.wdpro.apcommerce.ui.model.AffiliationItem.1
            public AffiliationItem apply(AffiliationItem affiliationItem) {
                return affiliationItem.m229clone();
            }
        };
    }

    public boolean equals(Object obj) {
        return (obj instanceof AffiliationItem) && this.id == ((AffiliationItem) obj).id;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return RecyclerViewConstants.AFFILIATION_ITEM;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AffiliationItem m229clone() {
        return new AffiliationItem(this);
    }

    private AffiliationItem(AffiliationItem affiliationItem) {
        this.id = affiliationItem.getId();
        this.title = affiliationItem.title;
        this.description = affiliationItem.description;
        this.selected = affiliationItem.selected;
    }
}
