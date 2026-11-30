package com.disney.wdpro.zootopia_ui_lib.model.ticketlist;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ZootopiaPartyMember implements Serializable {
    private static final long serialVersionUID = 1;
    private String name;
    private String passImageUrl;
    private String productTypeId;
    private String sku;
    private String ticketAgeGroupName;
    private ZootopiaTicketTypes ticketType;
    private String ticketTypeName;
    private String vid;

    public String getName() {
        return this.name;
    }

    public String getPassImageUrl() {
        return this.passImageUrl;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public String getSku() {
        return this.sku;
    }

    public String getTicketAgeGroupName() {
        return this.ticketAgeGroupName;
    }

    public ZootopiaTicketTypes getTicketType() {
        return this.ticketType;
    }

    public String getTicketTypeName() {
        return this.ticketTypeName;
    }

    public String getVid() {
        return this.vid;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPassImageUrl(String str) {
        this.passImageUrl = str;
    }

    public void setProductTypeId(String str) {
        this.productTypeId = str;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setTicketAgeGroupName(String str) {
        this.ticketAgeGroupName = str;
    }

    public void setTicketType(ZootopiaTicketTypes zootopiaTicketTypes) {
        this.ticketType = zootopiaTicketTypes;
    }

    public void setTicketTypeName(String str) {
        this.ticketTypeName = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }
}
