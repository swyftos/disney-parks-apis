package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketOrder {
    private p<Name> name = p.a();
    private String orderId;
    private List<Ticket> tickets;

    public static class Name {
        private final String firstName;
        private final String lastName;

        public Name(String str, String str2) {
            this.firstName = str;
            this.lastName = str2;
        }

        public String getFirstName() {
            return this.firstName;
        }

        public String getLastNanme() {
            return this.lastName;
        }
    }

    public p<Name> getName() {
        return this.name;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public List<Ticket> getTickets() {
        return this.tickets;
    }
}
