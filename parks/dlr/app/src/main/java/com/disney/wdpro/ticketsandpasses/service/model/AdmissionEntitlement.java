package com.disney.wdpro.ticketsandpasses.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AdmissionEntitlement implements Serializable {
    private static final long serialVersionUID = 1;
    private DaysRemaining daysRemaining;
    private String entitlementId;
    private Guest guest;
    private Links links;
    private Modifiable modifiable;
    private Transferable transferable;
    private String validityEndDate;
    private WdproProduct wdproProduct;

    public static class Category {
        private String id;

        public String getId() {
            return this.id;
        }
    }

    public static class DaysRemaining {
        private List<EntitlementDetail> entitlementDetails;

        public List<EntitlementDetail> getEntitlementDetails() {
            return this.entitlementDetails;
        }
    }

    public static class EntitlementDetail {
        private List<Info> ParkInfo;

        public List<Info> getParkInfo() {
            return this.ParkInfo;
        }
    }

    public static class Guest {
        private String firstName;
        private List<GuestIdentifier> guestIdentifiers;
        private String lastName;

        public String getFirstName() {
            return this.firstName;
        }

        public List<GuestIdentifier> getGuestIdentifiers() {
            return this.guestIdentifiers;
        }

        public String getLastName() {
            return this.lastName;
        }
    }

    public static class GuestIdentifier {
        private String type;
        private String value;

        public String getType() {
            return this.type;
        }

        public String getValue() {
            return this.value;
        }
    }

    public static class Info implements Serializable {
        private static final long serialVersionUID = 1;
        private int TotalNumberOfDaysRemaining;

        @SerializedName("ParkType")
        private ParkType parkType;

        public ParkType getParkType() {
            return this.parkType;
        }

        public int getTotalNumberOfDaysRemaining() {
            return this.TotalNumberOfDaysRemaining;
        }
    }

    public static class Links {
        private TicketProduct ticketProduct;

        public TicketProduct getTicketProduct() {
            return this.ticketProduct;
        }
    }

    public static class Modifiable {
        public boolean isModifiable;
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

    public enum ParkType {
        SPORTS,
        WDW,
        THEME_PARK,
        WATER_PARK,
        SYSTEM_INTERFACE
    }

    public static class TicketProduct {
        private String href;

        public String getHref() {
            return this.href;
        }
    }

    public static class Transferable {
        private boolean isTransferable;

        public boolean isTransferable() {
            return this.isTransferable;
        }
    }

    public static class WdproProduct {
        private Category category;
        private String id;
        private String name;
        private List<Option> options;

        public Category getCategory() {
            return this.category;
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
    }

    public DaysRemaining getDaysRemaining() {
        return this.daysRemaining;
    }

    public String getEntitlementId() {
        return this.entitlementId;
    }

    public Guest getGuest() {
        return this.guest;
    }

    public Links getLinks() {
        return this.links;
    }

    public Modifiable getModifiable() {
        return this.modifiable;
    }

    public Transferable getTransferable() {
        return this.transferable;
    }

    public String getValidityEndDate() {
        return this.validityEndDate;
    }

    public WdproProduct getWdproProduct() {
        return this.wdproProduct;
    }
}
