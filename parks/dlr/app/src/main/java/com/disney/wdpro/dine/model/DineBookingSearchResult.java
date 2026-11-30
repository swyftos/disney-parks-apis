package com.disney.wdpro.dine.model;

import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.io.Serializable;
import java.util.Map;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DineBookingSearchResult implements Serializable {
    private static final long serialVersionUID = 0;
    private String adultPrice;
    private x childFinderItem;
    private String childPrice;
    private float distanceFromCurrentPosition;
    private x finderItem;
    private Map<ExplorerDiningProduct, Map<DineTime, String>> mAvailableTimes;
    private boolean showViewAvailableOptionsCTA;
    private String unavailableReason;

    public String getAdultPrice() {
        return this.adultPrice;
    }

    public Map<ExplorerDiningProduct, Map<DineTime, String>> getAvailableTimes() {
        return this.mAvailableTimes;
    }

    public x getChildFinderItem() {
        return this.childFinderItem;
    }

    public String getChildPrice() {
        return this.childPrice;
    }

    public float getDistanceFromCurrentPosition() {
        return this.distanceFromCurrentPosition;
    }

    public x getFinderItem() {
        return this.finderItem;
    }

    public String getUnavailableReason() {
        return this.unavailableReason;
    }

    public boolean isShowViewAvailableOptionsCTA() {
        return this.showViewAvailableOptionsCTA;
    }

    public void setAdultPrice(String str) {
        this.adultPrice = str;
    }

    public void setAvailableTimes(Map<ExplorerDiningProduct, Map<DineTime, String>> map) {
        this.mAvailableTimes = map;
    }

    public void setChildFinderItem(x xVar) {
        this.childFinderItem = xVar;
    }

    public void setChildPrice(String str) {
        this.childPrice = str;
    }

    public void setDistanceFromCurrentPosition(float f) {
        this.distanceFromCurrentPosition = f;
    }

    public void setFinderItem(x xVar) {
        this.finderItem = xVar;
    }

    public void setShowViewAvailableOptionsCTA(boolean z) {
        this.showViewAvailableOptionsCTA = z;
    }

    public void setUnavailableReason(String str) {
        this.unavailableReason = str;
    }
}
