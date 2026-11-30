package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarTitleAndDescriptionItem extends HeaderTitleAndDescriptionItem {
    private String description;
    private String link;
    private String linkText;
    private String lowestRate;
    private int numberOfDays;
    private boolean requestAccessibilityFocus;

    @Override // com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem
    public String getDescription() {
        return this.description;
    }

    public String getLink() {
        return this.link;
    }

    public String getLinkText() {
        return this.linkText;
    }

    public String getLowestRate() {
        return this.lowestRate;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem
    public int getViewType() {
        return RecyclerViewConstants.CALENDAR_TITLE_AND_DESCRIPTION;
    }

    public boolean isRequestAccessibilityFocus() {
        return this.requestAccessibilityFocus;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem
    public void setDescription(String str) {
        this.description = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setLinkText(String str) {
        this.linkText = str;
    }

    public void setLowestRate(String str) {
        this.lowestRate = str;
    }

    public void setNumberOfDays(int i) {
        this.numberOfDays = i;
    }

    public void setRequestAccessibilityFocus(boolean z) {
        this.requestAccessibilityFocus = z;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem
    public void setViewType(int i) {
        this.viewType = i;
    }
}
