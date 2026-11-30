package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarErrorDrawerItem implements g {
    private String description;
    private int numDays;
    private boolean requestAccessibilityFocus;
    private String title;
    private TreeSet<String> unavailableDates;

    public String getDescription() {
        return this.description;
    }

    public int getNumDays() {
        return this.numDays;
    }

    public String getTitle() {
        return this.title;
    }

    public TreeSet<String> getUnavailableDates() {
        return this.unavailableDates;
    }

    public int getViewType() {
        return RecyclerViewConstants.CALENDAR_ERROR_DRAWER_ITEM;
    }

    public boolean isRequestAccessibilityFocus() {
        return this.requestAccessibilityFocus;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setNumDays(int i) {
        this.numDays = i;
    }

    public void setRequestAccessibilityFocus(boolean z) {
        this.requestAccessibilityFocus = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUnavailableDates(TreeSet<String> treeSet) {
        this.unavailableDates = treeSet;
    }
}
