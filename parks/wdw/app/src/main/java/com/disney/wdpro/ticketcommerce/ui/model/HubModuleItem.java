package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class HubModuleItem implements g {
    private String contentDescription;
    private String currentSelection;
    private String currentSelectionTitle;
    private String editButtonIcon;
    private String hubModuleIcon;
    private String optionUnavailable;
    private boolean optionUnavailableVisible;
    private String previousSelection;
    private String previousSelectionTitle;
    private String title;
    private boolean editButtonVisible = true;
    private boolean editButtonEnabled = true;
    private boolean currentSelectionTitleVisible = false;
    private int viewType = RecyclerViewConstants.HUB_MODULE_ITEM;

    public String getContentDescription() {
        return this.contentDescription;
    }

    public String getCurrentSelection() {
        return this.currentSelection;
    }

    public String getCurrentSelectionTitle() {
        return this.currentSelectionTitle;
    }

    public String getEditButtonIcon() {
        return this.editButtonIcon;
    }

    public String getHubModuleIcon() {
        return this.hubModuleIcon;
    }

    public String getOptionUnavailable() {
        return this.optionUnavailable;
    }

    public String getPreviousSelection() {
        return this.previousSelection;
    }

    public String getPreviousSelectionTitle() {
        return this.previousSelectionTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isCurrentSelectionTitleVisible() {
        return this.currentSelectionTitleVisible;
    }

    public boolean isEditButtonEnabled() {
        return this.editButtonEnabled;
    }

    public boolean isEditButtonVisible() {
        return this.editButtonVisible;
    }

    public boolean isOptionUnavailableVisible() {
        return this.optionUnavailableVisible;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public void setCurrentSelection(String str) {
        this.currentSelection = str;
    }

    public void setCurrentSelectionTitle(String str) {
        this.currentSelectionTitle = str;
    }

    public void setCurrentSelectionTitleVisible(boolean z) {
        this.currentSelectionTitleVisible = z;
    }

    public void setEditButtonEnabled(boolean z) {
        this.editButtonEnabled = z;
    }

    public void setEditButtonIcon(String str) {
        this.editButtonIcon = str;
    }

    public void setEditButtonVisible(boolean z) {
        this.editButtonVisible = z;
    }

    public void setHubModuleIcon(String str) {
        this.hubModuleIcon = str;
    }

    public void setOptionUnavailable(String str) {
        this.optionUnavailable = str;
    }

    public void setOptionUnavailableVisible(boolean z) {
        this.optionUnavailableVisible = z;
    }

    public void setPreviousSelection(String str) {
        this.previousSelection = str;
    }

    public void setPreviousSelectionTitle(String str) {
        this.previousSelectionTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }
}
