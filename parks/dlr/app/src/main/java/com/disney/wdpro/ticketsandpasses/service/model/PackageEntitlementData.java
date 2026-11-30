package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class PackageEntitlementData {

    @SerializedName("packageAdmissionEntitlements")
    private final List<PackageTickets> packageEntries;

    public class CategoryCode {
        private String id;

        public CategoryCode() {
        }

        public String getId() {
            return this.id;
        }

        public void setId(String str) {
            this.id = str;
        }
    }

    public class Guest {
        private p<String> firstName = p.a();
        private p<String> lastName = p.a();
        private List<GuestIdentifier> guestIdentifiers = new ArrayList();

        public Guest() {
        }

        public p<String> getFirstName() {
            return this.firstName;
        }

        public List<GuestIdentifier> getGuestIdentifiers() {
            return this.guestIdentifiers;
        }

        public p<String> getLastName() {
            return this.lastName;
        }
    }

    public class GuestIdentifier {
        private String type;
        private String value;

        public GuestIdentifier() {
        }

        public String getType() {
            return this.type;
        }

        public String getValue() {
            return this.value;
        }
    }

    public static class Option {
        private String optionType;
        private List<String> optionValue;

        public String getOptionType() {
            return this.optionType;
        }

        public List<String> getOptionValue() {
            return this.optionValue;
        }
    }

    public final class PackageTickets {
        private String endDate;
        private Guest guest;
        private WdproTicketCode wdproTicketCode;
        private p<String> ticketDescription = p.a();
        private p<String> ticketStatus = p.a();
        private p<String> barCodeNumber = p.a();

        public PackageTickets() {
        }

        public p<String> getBarCodeNumber() {
            return this.barCodeNumber;
        }

        public String getEndDate() {
            return this.endDate;
        }

        public Guest getGuest() {
            return this.guest;
        }

        public p<String> getTicketDescription() {
            return this.ticketDescription;
        }

        public p<String> getTicketStatus() {
            return this.ticketStatus;
        }

        public WdproTicketCode getWdproTicketCode() {
            return this.wdproTicketCode;
        }

        public void setBarCodeNumber(p<String> pVar) {
            this.barCodeNumber = pVar;
        }

        public void setEndDate(String str) {
            this.endDate = str;
        }

        public void setGuest(Guest guest) {
            this.guest = guest;
        }

        public void setTicketDescription(p<String> pVar) {
            this.ticketDescription = pVar;
        }

        public void setTicketStatus(p<String> pVar) {
            this.ticketStatus = pVar;
        }

        public void setWdproTicketCode(WdproTicketCode wdproTicketCode) {
            this.wdproTicketCode = wdproTicketCode;
        }
    }

    public class TicketCategoryCode {
        private CategoryCode category;

        public TicketCategoryCode() {
        }

        public CategoryCode getCategory() {
            return this.category;
        }

        public void setCategory(CategoryCode categoryCode) {
            this.category = categoryCode;
        }
    }

    public class WdproTicketCode {
        private String id;
        private String name;
        private List<Option> options;
        private p<TicketCategoryCode> ticket = p.a();

        public WdproTicketCode() {
        }

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public List<Option> getOptions() {
            return this.options;
        }

        public p<TicketCategoryCode> getTicket() {
            return this.ticket;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTicket(p<TicketCategoryCode> pVar) {
            this.ticket = pVar;
        }
    }

    public PackageEntitlementData(List<PackageTickets> list) {
        this.packageEntries = list;
    }

    public List<PackageTickets> getEntries() {
        return this.packageEntries;
    }
}
