package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Ticket {
    private final List<Barcode> barcode;
    private p<String> calendarId;
    private final Map<String, Name> names;
    private final List<Policy> policies;
    private final int quantity;

    public static class Barcode {
        private p<String> guestName = p.a();
        private String id;

        public p<String> getGuestName() {
            return this.guestName;
        }

        public String getId() {
            return this.id;
        }
    }

    public static class Description {
        private final String id;
        private final String text;
        private final p<UsageType> usageType;

        public Description(String str, String str2, p<UsageType> pVar) {
            this.id = str;
            this.text = str2;
            this.usageType = pVar;
        }

        public String getId() {
            return this.id;
        }

        public String getText() {
            return this.text;
        }

        public p<UsageType> getUsageType() {
            return this.usageType;
        }
    }

    public static class Policy {
        private final List<Description> descriptions;

        public Policy(List<Description> list) {
            this.descriptions = list;
        }

        public List<Description> getDescriptions() {
            return this.descriptions;
        }
    }

    public Ticket(int i, List<Barcode> list, Map<String, Name> map, List<Policy> list2, String str) {
        this.quantity = i;
        this.barcode = list;
        this.names = map;
        this.policies = list2;
        this.calendarId = p.b(str);
    }

    public List<Barcode> getBarcode() {
        return this.barcode;
    }

    public p<String> getCalendarId() {
        return this.calendarId;
    }

    public Map<String, Name> getNames() {
        return this.names;
    }

    public List<Policy> getPolicies() {
        return this.policies;
    }

    public int getQuantity() {
        return this.quantity;
    }
}
