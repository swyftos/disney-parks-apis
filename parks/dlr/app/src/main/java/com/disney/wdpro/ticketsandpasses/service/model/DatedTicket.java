package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class DatedTicket {
    private final String endDateTime;
    private final String exchangeStatus;
    private final boolean governmentIdLinked;
    private final p<Guest> guest;
    private final String orderConfirmationNumber;
    private final String productInstanceId;
    private final p<String> rowName;
    private final p<String> seatName;
    private final p<String> sectionName;
    private final String sku;
    private final String startDateTime;
    private final String status;
    private final p<String> visualId;

    public static class Guest {
        private String guestName;

        public Guest(String str) {
            this.guestName = str;
        }

        public String getGuestName() {
            return this.guestName;
        }
    }

    public DatedTicket(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Guest guest) {
        this.visualId = p.b(str);
        this.orderConfirmationNumber = str2;
        this.governmentIdLinked = z;
        this.productInstanceId = str3;
        this.status = str4;
        this.exchangeStatus = str5;
        this.sku = str6;
        this.startDateTime = str7;
        this.endDateTime = str8;
        this.guest = p.b(guest);
        this.sectionName = p.b(str9);
        this.rowName = p.b(str10);
        this.seatName = p.b(str11);
    }

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public String getExchangeStatus() {
        return this.exchangeStatus;
    }

    public boolean getGovernmentIdLinked() {
        return this.governmentIdLinked;
    }

    public p<Guest> getGuest() {
        return this.guest;
    }

    public String getOrderConfirmationNumber() {
        return this.orderConfirmationNumber;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public p<String> getRowName() {
        return this.rowName;
    }

    public p<String> getSeatName() {
        return this.seatName;
    }

    public p<String> getSectionName() {
        return this.sectionName;
    }

    public String getSku() {
        return this.sku;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public String getStatus() {
        return this.status;
    }

    public p<String> getVisualId() {
        return this.visualId;
    }
}
