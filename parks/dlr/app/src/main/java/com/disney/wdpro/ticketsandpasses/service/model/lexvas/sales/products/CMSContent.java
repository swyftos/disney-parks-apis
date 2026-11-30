package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class CMSContent implements Serializable {
    private p<BlockoutConfigurationCMSContent> blockoutConfiguration = p.a();
    private p<ThemeParkSelection> themeParkSelection = p.a();
    private TicketConfiguration ticketConfiguration;
    private TicketConfirmPurchase ticketConfirmPurchase;
    private TicketConfirmation ticketConfirmation;
    private TicketCustomization ticketCustomization;
    private TicketListing ticketListing;
    private TicketLowestPrice ticketLowestPrice;

    public class BlockoutConfigurationCMSContent implements Serializable {
        private p<String> blockoutNotificationTitle = p.a();
        private p<String> blockoutNotificationDescription = p.a();
        private p<String> blockoutNotificationUrl = p.a();
        private p<String> blockoutNotificationButtonText = p.a();
        private p<String> blockoutCalendarDatesNotAvailableNotice = p.a();
        private p<String> blockoutCalendarDatesNotAvailableMessage = p.a();
        private p<String> blockoutCalendarDatesNotAvailableHeader = p.a();

        public BlockoutConfigurationCMSContent() {
        }

        public String getBlockoutCalendarDatesNotAvailableHeader() {
            p<String> pVar = this.blockoutCalendarDatesNotAvailableHeader;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getBlockoutCalendarDatesNotAvailableMessage() {
            p<String> pVar = this.blockoutCalendarDatesNotAvailableMessage;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getBlockoutCalendarDatesNotAvailableNotice() {
            p<String> pVar = this.blockoutCalendarDatesNotAvailableNotice;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getBlockoutNotificationButtonText() {
            p<String> pVar = this.blockoutNotificationButtonText;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getBlockoutNotificationDescription() {
            p<String> pVar = this.blockoutNotificationDescription;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getBlockoutNotificationTitle() {
            p<String> pVar = this.blockoutNotificationTitle;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getBlockoutNotificationUrl() {
            p<String> pVar = this.blockoutNotificationUrl;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public static class ThemeParkSelection implements Serializable {
        private p<String> title = p.a();
        private p<String> subtitle = p.a();

        public String getSubTitle() {
            p<String> pVar = this.subtitle;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public static class TicketConfiguration implements Serializable {
        private p<String> title = p.a();
        private p<String> button = p.a();
        private p<String> validityDatesDisclaimer = p.a();
        private p<String> validityDatesDisclaimer1Day = p.a();

        public String getButton() {
            p<String> pVar = this.button;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getValidityDatesDisclaimer() {
            p<String> pVar = this.validityDatesDisclaimer;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getValidityDatesDisclaimer1Day() {
            p<String> pVar = this.validityDatesDisclaimer1Day;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public static class TicketConfirmPurchase implements Serializable {
        private p<String> title = p.a();
        private p<String> button = p.a();

        public String getButton() {
            p<String> pVar = this.button;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public static class TicketConfirmation implements Serializable {
        private p<String> title = p.a();

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public static class TicketCustomization implements Serializable {
        private p<String> title = p.a();
        private p<String> button = p.a();
        private p<String> flexCurrentSelection = p.a();
        private p<ZeroPriceFlexDescription> zeroPriceFlexDescription = p.a();

        public String getButton() {
            p<String> pVar = this.button;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getFlexCurrentSelection() {
            p<String> pVar = this.flexCurrentSelection;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public ZeroPriceFlexDescription getZeroPriceFlexDescriptions() {
            p<ZeroPriceFlexDescription> pVar = this.zeroPriceFlexDescription;
            if (pVar == null) {
                return null;
            }
            return (ZeroPriceFlexDescription) pVar.h();
        }
    }

    public static class TicketListing implements Serializable {
        private p<String> title = p.a();

        @SerializedName(CouchbaseResourceConstants.DESCRIPTION)
        private p<List<LinkContent.Description>> descriptions = p.a();

        public p<List<LinkContent.Description>> getDescriptions() {
            p<List<LinkContent.Description>> pVar = this.descriptions;
            return pVar == null ? p.a() : pVar;
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public static class TicketLowestPrice {
        private p<String> title = p.a();
        private p<String> description = p.a();

        public String getDescription() {
            p<String> pVar = this.description;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public BlockoutConfigurationCMSContent getBlockoutConfiguration() {
        p<BlockoutConfigurationCMSContent> pVar = this.blockoutConfiguration;
        if (pVar == null) {
            return null;
        }
        return (BlockoutConfigurationCMSContent) pVar.h();
    }

    public ThemeParkSelection getThemeParkSelection() {
        p<ThemeParkSelection> pVar = this.themeParkSelection;
        if (pVar == null) {
            return null;
        }
        return (ThemeParkSelection) pVar.h();
    }

    public TicketConfiguration getTicketConfiguration() {
        return this.ticketConfiguration;
    }

    public TicketConfirmPurchase getTicketConfirmPurchase() {
        return this.ticketConfirmPurchase;
    }

    public TicketConfirmation getTicketConfirmation() {
        return this.ticketConfirmation;
    }

    public TicketCustomization getTicketCustomization() {
        return this.ticketCustomization;
    }

    public TicketListing getTicketListing() {
        return this.ticketListing;
    }

    public TicketLowestPrice getTicketLowestPrice() {
        return this.ticketLowestPrice;
    }
}
