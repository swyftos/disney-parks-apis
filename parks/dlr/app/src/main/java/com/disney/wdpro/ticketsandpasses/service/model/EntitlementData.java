package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementData implements Serializable {
    private static final long serialVersionUID = 1;
    private String admissionDate;
    private String entitlementId;
    private String entitlementType;
    private p<Status> status;
    private p<String> guestId = p.a();
    private p<String> guestIdType = p.a();
    private p<String> reason = p.a();
    private p<List<LinkedTicket>> linkedTickets = p.a();
    private p<String> ticketCode = p.a();
    private p<String> ticketDesc = p.a();
    private p<String> ticketType = p.a();
    private p<String> firstName = p.a();
    private p<String> lastName = p.a();
    private p<String> middleName = p.a();
    private p<Map<String, Link>> links = p.a();

    public static class Link {
        private final String href;

        public Link(String str) {
            this.href = str;
        }

        public String getHref() {
            return this.href;
        }
    }

    public enum Status {
        SUCCESS,
        FAILED,
        UNKNOWN
    }

    public String getAdmissionDate() {
        return this.admissionDate;
    }

    public String getEntitlementId() {
        return this.entitlementId;
    }

    public String getEntitlementType() {
        return this.entitlementType;
    }

    public p<String> getFirstName() {
        if (this.firstName == null) {
            this.firstName = p.a();
        }
        return this.firstName;
    }

    public p<String> getGuestId() {
        if (this.guestId == null) {
            this.guestId = p.a();
        }
        return this.guestId;
    }

    public p<String> getGuestIdType() {
        if (this.guestIdType == null) {
            this.guestIdType = p.a();
        }
        return this.guestIdType;
    }

    public p<String> getLastName() {
        if (this.lastName == null) {
            this.lastName = p.a();
        }
        return this.lastName;
    }

    public p<List<LinkedTicket>> getLinkedTickets() {
        if (this.linkedTickets == null) {
            this.linkedTickets = p.a();
        }
        return this.linkedTickets;
    }

    public p<Map<String, Link>> getLinks() {
        if (this.links == null) {
            this.links = p.a();
        }
        return this.links;
    }

    public p<String> getMiddleName() {
        if (this.middleName == null) {
            this.middleName = p.a();
        }
        return this.middleName;
    }

    public p<String> getReason() {
        if (this.reason == null) {
            this.reason = p.a();
        }
        return this.reason;
    }

    public p<Status> getStatus() {
        if (this.status == null) {
            this.status = p.b(Status.UNKNOWN);
        }
        return this.status;
    }

    public p<String> getTicketCode() {
        if (this.ticketCode == null) {
            this.ticketCode = p.a();
        }
        return this.ticketCode;
    }

    public p<String> getTicketDesc() {
        if (this.ticketDesc == null) {
            this.ticketDesc = p.a();
        }
        return this.ticketDesc;
    }

    public p<String> getTicketType() {
        if (this.ticketType == null) {
            this.ticketType = p.a();
        }
        return this.ticketType;
    }
}
