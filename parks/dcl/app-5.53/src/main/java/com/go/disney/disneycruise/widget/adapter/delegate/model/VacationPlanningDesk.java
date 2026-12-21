package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningDesk implements RecyclerViewType {
    private boolean available = true;
    private String ctaText;
    private boolean focusedForAccessibility;
    private int guestPositionInQueue;
    private boolean isLoading;
    private int operationInProgressMessageResId;
    private VacationPlanningDashboardBookingStateItem state;
    private String title;
    private int unavailableMessageResId;
    private int viewType;

    public boolean isAvailable() {
        return this.available;
    }

    public int getUnavailableMessageResId() {
        return this.unavailableMessageResId;
    }

    public void setUnavailable(int i) {
        this.available = false;
        this.unavailableMessageResId = i;
    }

    public int getOperationInProgressMessageResId() {
        return this.operationInProgressMessageResId;
    }

    public void setOperationInProgressMessageResId(int i) {
        this.operationInProgressMessageResId = i;
    }

    public int getGuestPositionInQueue() {
        return this.guestPositionInQueue;
    }

    public void setGuestPositionInQueue(int i) {
        this.guestPositionInQueue = i;
    }

    public boolean isFocusedForAccessibility() {
        return this.focusedForAccessibility;
    }

    public void setFocusedForAccessibility(boolean z) {
        this.focusedForAccessibility = z;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public int getViewType() {
        return this.viewType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public void setCtaText(String str) {
        this.ctaText = str;
    }

    public VacationPlanningDashboardBookingStateItem getState() {
        return this.state;
    }

    public void setState(VacationPlanningDashboardBookingStateItem vacationPlanningDashboardBookingStateItem) {
        this.state = vacationPlanningDashboardBookingStateItem;
    }

    public boolean isLoading() {
        return this.isLoading;
    }

    public void setLoading(boolean z) {
        this.isLoading = z;
    }
}
