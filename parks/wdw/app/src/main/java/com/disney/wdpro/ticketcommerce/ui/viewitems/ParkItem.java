package com.disney.wdpro.ticketcommerce.ui.viewitems;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class ParkItem implements g, Comparable<ParkItem> {
    private boolean eligible;
    private long endDate;
    private String facilityId;
    private boolean isTicketParkHoursEnabled;
    private String park;
    private String parkImageUrl;
    private String price;
    private boolean selected;
    private int sortOrder;
    private long startDate;
    private String unavailableText;
    private final int viewType;

    public ParkItem(int i, String str, String str2, String str3, String str4, long j, long j2, int i2, boolean z) {
        this.viewType = i;
        this.park = str;
        this.parkImageUrl = str2;
        this.facilityId = str3;
        this.price = str4;
        this.startDate = j;
        this.endDate = j2;
        this.sortOrder = i2;
        this.isTicketParkHoursEnabled = z;
    }

    public long getEndDate() {
        return this.endDate;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getPark() {
        return this.park;
    }

    public String getParkImageUrl() {
        return this.parkImageUrl;
    }

    public String getPrice() {
        return this.price;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public long getStartDate() {
        return this.startDate;
    }

    public String getUnavailableText() {
        return this.unavailableText;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isEligible() {
        return this.eligible;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isTicketParkHoursEnabled() {
        return this.isTicketParkHoursEnabled;
    }

    public void setEligible(boolean z) {
        this.eligible = z;
    }

    public void setEndDate(long j) {
        this.endDate = j;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setPark(String str) {
        this.park = str;
    }

    public void setParkImageUrl(String str) {
        this.parkImageUrl = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setSortOrder(int i) {
        this.sortOrder = i;
    }

    public void setStartDate(long j) {
        this.startDate = j;
    }

    public void setTicketParkHoursEnabled(boolean z) {
        this.isTicketParkHoursEnabled = z;
    }

    public void setUnavailableText(String str) {
        this.unavailableText = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(ParkItem parkItem) {
        return Integer.compare(this.sortOrder, parkItem.sortOrder);
    }
}
