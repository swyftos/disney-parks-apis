package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesCalendarDrawerItem implements g {
    private String costToChangeDescription;
    private long endDate;
    private String fromPriceCost;
    private boolean isTicketParkHoursEnabled;
    private int numberOfDays;
    private boolean requestAccessibilityFocus;
    private String selectedTicket;
    private long startDate;
    private String ticketValidDateDescription;
    private String trayDisclaimer;
    private String trayLink;
    private String trayLinkText;

    public String getCostToChangeDescription() {
        return this.costToChangeDescription;
    }

    public long getEndDate() {
        return this.endDate;
    }

    public String getFromPriceCost() {
        return this.fromPriceCost;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public String getSelectedTicket() {
        return this.selectedTicket;
    }

    public long getStartDate() {
        return this.startDate;
    }

    public String getTicketValidDateDescription() {
        return this.ticketValidDateDescription;
    }

    public String getTrayDisclaimer() {
        return this.trayDisclaimer;
    }

    public String getTrayLink() {
        return this.trayLink;
    }

    public String getTrayLinkText() {
        return this.trayLinkText;
    }

    public int getViewType() {
        return RecyclerViewConstants.MODS_CHANGE_DATES_CALENDAR_DRAWER_ITEM;
    }

    public boolean isRequestAccessibilityFocus() {
        return this.requestAccessibilityFocus;
    }

    public boolean isTicketParkHoursEnabled() {
        return this.isTicketParkHoursEnabled;
    }

    public void setCostToChangeDescription(String str) {
        this.costToChangeDescription = str;
    }

    public void setEndDate(long j) {
        this.endDate = j;
    }

    public void setFromPriceCost(String str) {
        this.fromPriceCost = str;
    }

    public void setNumberOfDays(int i) {
        this.numberOfDays = i;
    }

    public void setRequestAccessibilityFocus(boolean z) {
        this.requestAccessibilityFocus = z;
    }

    public void setSelectedTicket(String str) {
        this.selectedTicket = str;
    }

    public void setStartDate(long j) {
        this.startDate = j;
    }

    public void setTicketParkHoursEnabled(boolean z) {
        this.isTicketParkHoursEnabled = z;
    }

    public void setTicketValidDateDescription(String str) {
        this.ticketValidDateDescription = str;
    }

    public void setTrayDisclaimer(String str) {
        this.trayDisclaimer = str;
    }

    public void setTrayLink(String str) {
        this.trayLink = str;
    }

    public void setTrayLinkText(String str) {
        this.trayLinkText = str;
    }
}
