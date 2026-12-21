package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.db.entities.IconImage;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Filter implements Serializable {
    private String displayOrder;
    private String emptyList;
    private String id;
    private IconImage images;
    private String linkedFilter;
    private String name;
    private Rules rules;
    private List<String> subfilters;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayOrder() {
        return this.displayOrder;
    }

    public void setDisplayOrder(String displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getLinkedFilter() {
        return this.linkedFilter;
    }

    public void setLinkedFilter(String linkedFilter) {
        this.linkedFilter = linkedFilter;
    }

    public String getEmptyList() {
        return this.emptyList;
    }

    public void setEmptyList(String emptyList) {
        this.emptyList = emptyList;
    }

    public List<String> getSubfilters() {
        return this.subfilters;
    }

    public void setSubfilters(List<String> subfilters) {
        this.subfilters = subfilters;
    }

    public Rules getRules() {
        return this.rules;
    }

    public void setRules(Rules rules) {
        this.rules = rules;
    }

    public IconImage getImages() {
        return this.images;
    }

    public void setImages(IconImage images) {
        this.images = images;
    }

    public String getIconHexCharacter() {
        IconImage iconImage = this.images;
        if (iconImage != null) {
            return iconImage.getIcon().getHexCharacter();
        }
        return "";
    }

    public boolean isActivity() {
        return !CollectionsUtils.isNullOrEmpty(getRules().getElements()) && getRules().getElements().contains("ACTIVITIES");
    }

    public String toString() {
        String string;
        Rules rules = this.rules;
        if (rules == null) {
            string = "";
        } else {
            string = rules.toString();
        }
        return "Filter [id = " + this.id + ", hex = " + getIconHexCharacter() + ", displayOrder = " + this.displayOrder + ", subfilters = " + this.subfilters + ", rules = " + string + "]";
    }
}
