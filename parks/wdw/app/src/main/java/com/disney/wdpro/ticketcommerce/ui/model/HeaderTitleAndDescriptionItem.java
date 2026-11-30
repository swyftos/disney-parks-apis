package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class HeaderTitleAndDescriptionItem implements g {
    protected boolean animationShown;
    protected boolean announceAccessibility;
    protected String announceAccessibilityContent;
    protected String description;
    protected String title;
    protected int viewType = RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM;
    private boolean isSpannableString = true;
    private int titleRes = -1;
    private int descriptionRes = -1;

    public String getAnnounceAccessibilityContent() {
        return this.announceAccessibilityContent;
    }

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
        return this.viewType;
    }

    public boolean isAnimationShown() {
        return this.animationShown;
    }

    public boolean isAnnounceAccessibility() {
        return this.announceAccessibility;
    }

    public boolean isSpannableString() {
        return this.isSpannableString;
    }

    public void setAnimationShown(boolean z) {
        this.animationShown = z;
    }

    public void setAnnounceAccessibility(boolean z) {
        this.announceAccessibility = z;
    }

    public void setAnnounceAccessibilityContent(String str) {
        this.announceAccessibilityContent = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDescriptionRes(int i) {
        this.descriptionRes = i;
    }

    public void setIsSpannableString(boolean z) {
        this.isSpannableString = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleRes(int i) {
        this.titleRes = i;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }
}
