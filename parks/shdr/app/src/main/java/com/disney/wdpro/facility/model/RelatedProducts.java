package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RelatedProducts implements Serializable {
    private List<String> attraction;
    private List<RelatedCoupons> coupons;
    private List<String> entertainment;
    private List<String> findInHere;
    private List<String> hotFood;
    private List<String> restaurant;
    private List<RelatedTickets> tickets;

    public List<String> getAttraction() {
        return this.attraction;
    }

    public List<RelatedCoupons> getCoupons() {
        return this.coupons;
    }

    public List<String> getEntertainment() {
        return this.entertainment;
    }

    public List<String> getFindInHere() {
        return this.findInHere;
    }

    public List<String> getHotFood() {
        return this.hotFood;
    }

    public List<String> getRestaurant() {
        return this.restaurant;
    }

    public List<RelatedTickets> getTickets() {
        return this.tickets;
    }
}
