package com.disney.wdpro.ticketsandpasses.service.model.script.modifications;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ModificationProduct;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class GroupingResponse {
    private ModsCMSContent cms;
    private Configuration configuration;

    @SerializedName("grouping")
    private Map<String, String> groupingMap;

    @SerializedName("eligibleProducts")
    private p<List<ModificationProduct>> modificationProducts = p.a();

    @SerializedName("totalPricing")
    private p<Pricing> modalTotalPricing = p.a();
    private p<Boolean> containsPriceFromDPE = p.a();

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

    public class Configuration implements Serializable {
        private boolean maxPass;
        private boolean numDays;
        private boolean ticketType;
        private boolean validDate;
        private p<Boolean> geniePlus = p.a();
        private p<Boolean> parkSelection = p.a();
        private p<Boolean> annualPasses = p.a();

        public Configuration() {
        }

        public boolean isAnnualPasses() {
            p<Boolean> pVar = this.annualPasses;
            if (pVar == null || !pVar.d()) {
                return false;
            }
            return ((Boolean) this.annualPasses.h()).booleanValue();
        }

        public p<Boolean> isGeniePlus() {
            p<Boolean> pVar = this.geniePlus;
            return pVar == null ? p.a() : pVar;
        }

        public boolean isMaxPass() {
            return this.maxPass;
        }

        public boolean isNumDays() {
            return this.numDays;
        }

        public p<Boolean> isParkSelectionEnabled() {
            p<Boolean> pVar = this.parkSelection;
            return pVar == null ? p.a() : pVar;
        }

        public boolean isTicketType() {
            return this.ticketType;
        }

        public boolean isValidDate() {
            return this.validDate;
        }
    }

    public class Description implements Serializable {
        private p<String> title = p.a();
        private p<String> type = p.a();
        private p<String> description = p.a();
        private p<LinkContent> linkContent = p.a();
        private p<String> subType = p.a();

        public Description() {
        }

        public String getDescription() {
            p<String> pVar = this.description;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }

        public p<LinkContent> getLinkContent() {
            p<LinkContent> pVar = this.linkContent;
            return pVar == null ? p.a() : pVar;
        }

        public p<String> getSubType() {
            p<String> pVar = this.subType;
            return pVar == null ? p.a() : pVar;
        }

        public p<String> getTitle() {
            p<String> pVar = this.title;
            return pVar == null ? p.a() : pVar;
        }

        public String getType() {
            p<String> pVar = this.type;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public class Descriptions implements Serializable {
        private p<String> type = p.a();
        private p<List<Description>> description = p.a();

        public Descriptions() {
        }

        public List<Description> getDescription() {
            p<List<Description>> pVar = this.description;
            if (pVar == null) {
                return null;
            }
            return (List) pVar.h();
        }

        public String getType() {
            p<String> pVar = this.type;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public class LinkContent implements Serializable {
        private p<String> title = p.a();
        private p<String> description = p.a();
        private p<String> type = p.a();

        public LinkContent() {
        }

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

        public String getType() {
            p<String> pVar = this.type;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public class ModsCMSContent implements Serializable {
        private TicketModChangeDate ticketModChangeDate;
        private TicketModChangeGeniePlus ticketModChangeGeniePlus;
        private TicketModMoreChanges ticketModChangeNumOfDays;
        private TicketModMoreChangesAndDetails ticketModChangeTicketType;
        private TicketModConfirmAndPurchase ticketModConfirmPurchase;
        private TicketModTitle ticketModConfirmation;
        private TicketModHub ticketModHub;
        private TicketModTitleAndButton ticketModPartySelect;
        private TicketModChangeDate ticketUpgradeChangeDate;
        private TicketModMoreChanges ticketUpgradeChangeNumOfDays;
        private TicketModMoreChangesAndDetails ticketUpgradeChangeTicketType;
        private TicketModConfirmAndPurchase ticketUpgradeConfirmPurchase;
        private TicketModTitle ticketUpgradeConfirmation;
        private TicketUpgradeDaysRemaining ticketUpgradeDaysRemaining;
        private TicketModHub ticketUpgradeHub;
        private TicketModTitleAndButton ticketUpgradePartySelect;
        private p<TicketModChangeThemePark> ticketModChangeThemePark = p.a();
        private p<BlockoutConfigurationCMSContent> blockoutConfiguration = p.a();

        public class TicketDaysRemaining implements Serializable {
            private p<Descriptions> daysRemaining = p.a();
            private p<String> daysRemaining1Day = p.a();

            public TicketDaysRemaining() {
            }

            public Descriptions getDaysRemaining() {
                p<Descriptions> pVar = this.daysRemaining;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public String getDaysRemaining1Day() {
                p<String> pVar = this.daysRemaining1Day;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModChangeDate extends TicketModTitle implements Serializable {
            private p<String> button;
            private p<String> buttonContinue;
            private p<String> buttonMoreChanges;
            private p<String> buttonSubmitChanges;
            private p<String> disclaimerMessage;
            private p<String> flexCurrentSelection;
            private p<String> flexDescription;
            private p<String> totalCostToChangeFromText;
            private p<String> trayCostToChange;
            private p<String> trayDate;
            private p<String> trayDateParkSpecific;
            private p<String> trayDateRange;
            private p<String> trayDateRange1Day;
            private p<String> trayDisclaimer;
            private p<String> trayFromPrice;
            private p<String> trayLink;
            private p<String> trayLinkText;
            private p<String> traySelectionNew;
            private p<String> traySelectionOriginal;
            private p<String> validityDatesDisclaimer;
            private p<String> validityDatesDisclaimer1Day;

            public TicketModChangeDate() {
                super();
                this.button = p.a();
                this.buttonMoreChanges = p.a();
                this.buttonSubmitChanges = p.a();
                this.buttonContinue = p.a();
                this.flexDescription = p.a();
                this.disclaimerMessage = p.a();
                this.flexCurrentSelection = p.a();
                this.validityDatesDisclaimer = p.a();
                this.validityDatesDisclaimer1Day = p.a();
                this.trayCostToChange = p.a();
                this.trayFromPrice = p.a();
                this.totalCostToChangeFromText = p.a();
                this.traySelectionOriginal = p.a();
                this.traySelectionNew = p.a();
                this.trayDate = p.a();
                this.trayDateParkSpecific = p.a();
                this.trayDateRange = p.a();
                this.trayDateRange1Day = p.a();
                this.trayDisclaimer = p.a();
                this.trayLinkText = p.a();
                this.trayLink = p.a();
            }

            public String getButton() {
                p<String> pVar = this.button;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonContinue() {
                p<String> pVar = this.buttonContinue;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonMoreChanges() {
                p<String> pVar = this.buttonMoreChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonSubmitChanges() {
                p<String> pVar = this.buttonSubmitChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getDisclaimerMessage() {
                p<String> pVar = this.disclaimerMessage;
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

            public String getFlexDescription() {
                p<String> pVar = this.flexDescription;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTotalCostToChangeFromText() {
                p<String> pVar = this.totalCostToChangeFromText;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayCostToChange() {
                p<String> pVar = this.trayCostToChange;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayDate() {
                p<String> pVar = this.trayDate;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayDateParkSpecific() {
                p<String> pVar = this.trayDateParkSpecific;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayDateRange() {
                p<String> pVar = this.trayDateRange;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayDateRange1Day() {
                p<String> pVar = this.trayDateRange1Day;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayDisclaimer() {
                p<String> pVar = this.trayDisclaimer;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayFromPrice() {
                p<String> pVar = this.trayFromPrice;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayLink() {
                p<String> pVar = this.trayLink;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTrayLinkText() {
                p<String> pVar = this.trayLinkText;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTraySelectionNew() {
                p<String> pVar = this.traySelectionNew;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTraySelectionOriginal() {
                p<String> pVar = this.traySelectionOriginal;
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

        public class TicketModChangeGeniePlus extends TicketModMoreChanges implements Serializable {
            private p<String> buttonCheckout;
            private p<String> checkboxTitle;
            private p<String> costToChange;
            private p<String> importantDetailsLink;
            private p<String> learnMoreLink;
            private p<Descriptions> pricingSumAdult;
            private p<Descriptions> pricingSumChild;
            private p<Descriptions> pricingSumDescValidityDate;
            private p<String> pricingSumSubtotal;
            private p<String> pricingSumTax;
            private p<String> pricingSumUSD;
            private p<ViewDetailsModel> viewDetailsModel;

            public TicketModChangeGeniePlus() {
                super();
                this.buttonCheckout = p.a();
                this.learnMoreLink = p.a();
                this.importantDetailsLink = p.a();
                this.checkboxTitle = p.a();
                this.costToChange = p.a();
                this.pricingSumUSD = p.a();
                this.pricingSumSubtotal = p.a();
                this.pricingSumTax = p.a();
                this.pricingSumAdult = p.a();
                this.pricingSumChild = p.a();
                this.pricingSumDescValidityDate = p.a();
                this.viewDetailsModel = p.a();
            }

            public String getButtonCheckout() {
                p<String> pVar = this.buttonCheckout;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getCheckboxTitle() {
                p<String> pVar = this.checkboxTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getCostToChange() {
                p<String> pVar = this.costToChange;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getImportantDetailsLink() {
                p<String> pVar = this.importantDetailsLink;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getLearnMoreLink() {
                p<String> pVar = this.learnMoreLink;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public Descriptions getPricingSumAdult() {
                p<Descriptions> pVar = this.pricingSumAdult;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getPricingSumChild() {
                p<Descriptions> pVar = this.pricingSumChild;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getPricingSumDescValidityDate() {
                p<Descriptions> pVar = this.pricingSumDescValidityDate;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public String getPricingSumSubtotal() {
                p<String> pVar = this.pricingSumSubtotal;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumTax() {
                p<String> pVar = this.pricingSumTax;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumUSD() {
                p<String> pVar = this.pricingSumUSD;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public ViewDetailsModel getViewDetailsModel() {
                p<ViewDetailsModel> pVar = this.viewDetailsModel;
                if (pVar == null) {
                    return null;
                }
                return (ViewDetailsModel) pVar.h();
            }
        }

        public class TicketModChangeThemePark implements Serializable {
            private p<String> title = p.a();
            private p<String> selectYourParkTitle = p.a();
            private p<String> explanation = p.a();
            private p<String> stopSaleExplanation = p.a();
            private p<String> buttonCheckout = p.a();
            private p<String> buttonMoreChanges = p.a();
            private p<String> buttonSubmitChanges = p.a();
            private p<String> buttonCancel = p.a();
            private p<String> costPerTicket = p.a();
            private p<String> noCostPerTicket = p.a();
            private p<String> unavailable = p.a();
            private p<String> costToChange = p.a();
            private p<String> pricingSumUSD = p.a();
            private p<String> pricingSumSubtotal = p.a();
            private p<String> pricingSumTax = p.a();
            private p<String> pricingSumAdultQty = p.a();
            private p<String> pricingSumChildQty = p.a();
            private p<String> pricingSumDetails1Day = p.a();
            private p<String> pricingSumDetailsMultiDay = p.a();
            private p<String> totalCostToChangeFromText = p.a();

            public TicketModChangeThemePark() {
            }

            public String getButtonCancel() {
                p<String> pVar = this.buttonCancel;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonCheckout() {
                p<String> pVar = this.buttonCheckout;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonMoreChanges() {
                p<String> pVar = this.buttonMoreChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonSubmitChanges() {
                p<String> pVar = this.buttonSubmitChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getCostPerTicket() {
                p<String> pVar = this.costPerTicket;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getCostToChange() {
                p<String> pVar = this.costToChange;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getExplanation() {
                p<String> pVar = this.explanation;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getNoCostPerTicket() {
                p<String> pVar = this.noCostPerTicket;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumAdultQty() {
                p<String> pVar = this.pricingSumAdultQty;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumChildQty() {
                p<String> pVar = this.pricingSumChildQty;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumDetails1Day() {
                p<String> pVar = this.pricingSumDetails1Day;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumDetailsMultiDay() {
                p<String> pVar = this.pricingSumDetailsMultiDay;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumSubtotal() {
                p<String> pVar = this.pricingSumSubtotal;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumTax() {
                p<String> pVar = this.pricingSumTax;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumUSD() {
                p<String> pVar = this.pricingSumUSD;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getSelectYourParkTitle() {
                p<String> pVar = this.selectYourParkTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getStopSaleExplanation() {
                p<String> pVar = this.stopSaleExplanation;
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

            public String getTotalCostToChangeFromText() {
                p<String> pVar = this.totalCostToChangeFromText;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getUnavailable() {
                p<String> pVar = this.unavailable;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModConfirmAndPurchase extends TicketModTitle implements Serializable {
            private p<String> button;
            private p<String> buttonSubmitChanges;

            public TicketModConfirmAndPurchase() {
                super();
                this.button = p.a();
                this.buttonSubmitChanges = p.a();
            }

            public String getButton() {
                p<String> pVar = this.button;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonSubmitChanges() {
                p<String> pVar = this.buttonSubmitChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModHub extends TicketModTitleAndButton implements Serializable {
            private p<String> buttonCheckoutNoCost;
            private p<String> buttonUndo;
            private p<String> changePartyTitle;
            private p<String> costToChange;
            private p<String> disclaimerMessage;
            private p<String> geniePlusAlreadyAddedTitle;
            private p<String> geniePlusNewlyAddedTitle;
            private p<String> geniePlusNotAddedTitle;
            private p<String> geniePlusOriginalTicketTitle;
            private p<String> geniePlusTitle;
            private p<String> numberOfDaysTitle;
            private p<String> originalTicket;
            private p<String> parkSelectionTitle;
            private p<String> pricingSumSubtotal;
            private p<String> pricingSumTax;
            private p<String> pricingSumUSD;
            private p<String> requestedChange;
            private p<String> ticketTypeTitle;
            private p<String> unavailable;
            private p<String> validDatesTitle;

            public TicketModHub() {
                super();
                this.buttonUndo = p.a();
                this.buttonCheckoutNoCost = p.a();
                this.disclaimerMessage = p.a();
                this.changePartyTitle = p.a();
                this.validDatesTitle = p.a();
                this.numberOfDaysTitle = p.a();
                this.ticketTypeTitle = p.a();
                this.parkSelectionTitle = p.a();
                this.requestedChange = p.a();
                this.unavailable = p.a();
                this.originalTicket = p.a();
                this.costToChange = p.a();
                this.pricingSumUSD = p.a();
                this.pricingSumSubtotal = p.a();
                this.pricingSumTax = p.a();
                this.geniePlusTitle = p.a();
                this.geniePlusOriginalTicketTitle = p.a();
                this.geniePlusAlreadyAddedTitle = p.a();
                this.geniePlusNewlyAddedTitle = p.a();
                this.geniePlusNotAddedTitle = p.a();
            }

            public String getButtonCheckoutNoCost() {
                p<String> pVar = this.buttonCheckoutNoCost;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonUndo() {
                p<String> pVar = this.buttonUndo;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getChangePartyTitle() {
                p<String> pVar = this.changePartyTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getCostToChange() {
                p<String> pVar = this.costToChange;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getDisclaimerMessage() {
                p<String> pVar = this.disclaimerMessage;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getGeniePlusAlreadyAddedTitle() {
                p<String> pVar = this.geniePlusAlreadyAddedTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getGeniePlusNewlyAddedTitle() {
                p<String> pVar = this.geniePlusNewlyAddedTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getGeniePlusNotAddedTitle() {
                p<String> pVar = this.geniePlusNotAddedTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getGeniePlusOriginalTicketTitle() {
                p<String> pVar = this.geniePlusOriginalTicketTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getGeniePlusTitle() {
                p<String> pVar = this.geniePlusTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getNumberOfDaysTitle() {
                p<String> pVar = this.numberOfDaysTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getOriginalTicket() {
                p<String> pVar = this.originalTicket;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getParkSelectionTitle() {
                p<String> pVar = this.parkSelectionTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumSubtotal() {
                p<String> pVar = this.pricingSumSubtotal;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumTax() {
                p<String> pVar = this.pricingSumTax;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getPricingSumUSD() {
                p<String> pVar = this.pricingSumUSD;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getRequestedChange() {
                p<String> pVar = this.requestedChange;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getTicketTypeTitle() {
                p<String> pVar = this.ticketTypeTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getUnavailable() {
                p<String> pVar = this.unavailable;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getValidDatesTitle() {
                p<String> pVar = this.validDatesTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModMoreChanges extends TicketModTitleAndButton implements Serializable {
            private p<String> buttonMoreChanges;
            private p<String> buttonSubmitChanges;
            private p<String> explanation;
            private p<String> stopSaleExplanation;
            private p<String> stopSaleItemCaption;

            public TicketModMoreChanges() {
                super();
                this.buttonMoreChanges = p.a();
                this.buttonSubmitChanges = p.a();
                this.explanation = p.a();
                this.stopSaleExplanation = p.a();
                this.stopSaleItemCaption = p.a();
            }

            public String getButtonMoreChanges() {
                p<String> pVar = this.buttonMoreChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getButtonSubmitChanges() {
                p<String> pVar = this.buttonSubmitChanges;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getExplanation() {
                p<String> pVar = this.explanation;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getStopSaleExplanation() {
                p<String> pVar = this.stopSaleExplanation;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getStopSaleItemCaption() {
                p<String> pVar = this.stopSaleItemCaption;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModMoreChangesAndDetails extends TicketModMoreChanges implements Serializable {
            private p<String> importantDetails;
            private p<ViewDetailsModel> viewDetailsModel;
            private p<String> viewDetailsTitle;

            public TicketModMoreChangesAndDetails() {
                super();
                this.importantDetails = p.a();
                this.viewDetailsTitle = p.a();
                this.viewDetailsModel = p.a();
            }

            public String getImportantDetails() {
                p<String> pVar = this.importantDetails;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public ViewDetailsModel getViewDetailsModel() {
                p<ViewDetailsModel> pVar = this.viewDetailsModel;
                if (pVar == null) {
                    return null;
                }
                return (ViewDetailsModel) pVar.h();
            }

            public String getViewDetailsTitle() {
                p<String> pVar = this.viewDetailsTitle;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModTitle extends TicketValidityDates implements Serializable {
            private p<String> title;

            public TicketModTitle() {
                super();
                this.title = p.a();
            }

            public String getTitle() {
                p<String> pVar = this.title;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketModTitleAndButton extends TicketModTitle implements Serializable {
            private p<String> button;

            public TicketModTitleAndButton() {
                super();
                this.button = p.a();
            }

            public String getButton() {
                p<String> pVar = this.button;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketUpgradeDaysRemaining implements Serializable {
            private p<String> singleDay = p.a();
            private p<Descriptions> multiDay = p.a();
            private p<String> remainingBeforePurchase = p.a();
            private p<String> remainingAfterPurchase = p.a();

            public TicketUpgradeDaysRemaining() {
            }

            public Descriptions getMultiDay() {
                p<Descriptions> pVar = this.multiDay;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public String getRemainingAfterPurchase() {
                p<String> pVar = this.remainingAfterPurchase;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getRemainingBeforePurchase() {
                p<String> pVar = this.remainingBeforePurchase;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }

            public String getSingleDay() {
                p<String> pVar = this.singleDay;
                if (pVar == null) {
                    return null;
                }
                return (String) pVar.h();
            }
        }

        public class TicketValidityDates extends TicketDaysRemaining implements Serializable {
            private p<Descriptions> validityDates;
            private p<Descriptions> validityDates1Day;
            private p<Descriptions> validityDates1DayFlex;
            private p<Descriptions> validityDates1DayWithBuffer;
            private p<Descriptions> validityDates1DayWithBufferFlex;
            private p<Descriptions> validityDatesFlex;

            public TicketValidityDates() {
                super();
                this.validityDates = p.a();
                this.validityDates1Day = p.a();
                this.validityDates1DayWithBuffer = p.a();
                this.validityDatesFlex = p.a();
                this.validityDates1DayFlex = p.a();
                this.validityDates1DayWithBufferFlex = p.a();
            }

            public Descriptions getValidityDates() {
                p<Descriptions> pVar = this.validityDates;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getValidityDates1Day() {
                p<Descriptions> pVar = this.validityDates1Day;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getValidityDates1DayFlex() {
                p<Descriptions> pVar = this.validityDates1DayFlex;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getValidityDates1DayWithBuffer() {
                p<Descriptions> pVar = this.validityDates1DayWithBuffer;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getValidityDates1DayWithBufferFlex() {
                p<Descriptions> pVar = this.validityDates1DayWithBufferFlex;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }

            public Descriptions getValidityDatesFlex() {
                p<Descriptions> pVar = this.validityDatesFlex;
                if (pVar == null) {
                    return null;
                }
                return (Descriptions) pVar.h();
            }
        }

        public ModsCMSContent() {
        }

        public BlockoutConfigurationCMSContent getBlockoutConfiguration() {
            p<BlockoutConfigurationCMSContent> pVar = this.blockoutConfiguration;
            if (pVar == null) {
                return null;
            }
            return (BlockoutConfigurationCMSContent) pVar.h();
        }

        public TicketModChangeDate getTicketModChangeDate() {
            return this.ticketModChangeDate;
        }

        public TicketModChangeGeniePlus getTicketModChangeGeniePlus() {
            return this.ticketModChangeGeniePlus;
        }

        public TicketModMoreChanges getTicketModChangeNumOfDays() {
            return this.ticketModChangeNumOfDays;
        }

        public TicketModChangeThemePark getTicketModChangeThemePark() {
            p<TicketModChangeThemePark> pVar = this.ticketModChangeThemePark;
            if (pVar == null) {
                return null;
            }
            return (TicketModChangeThemePark) pVar.h();
        }

        public TicketModMoreChangesAndDetails getTicketModChangeTicketType() {
            return this.ticketModChangeTicketType;
        }

        public TicketModConfirmAndPurchase getTicketModConfirmPurchase() {
            return this.ticketModConfirmPurchase;
        }

        public TicketModTitle getTicketModConfirmation() {
            return this.ticketModConfirmation;
        }

        public TicketModHub getTicketModHub() {
            return this.ticketModHub;
        }

        public TicketModTitleAndButton getTicketModPartySelect() {
            return this.ticketModPartySelect;
        }

        public TicketModChangeDate getTicketUpgradeChangeDate() {
            return this.ticketUpgradeChangeDate;
        }

        public TicketModMoreChanges getTicketUpgradeChangeNumOfDays() {
            return this.ticketUpgradeChangeNumOfDays;
        }

        public TicketModMoreChangesAndDetails getTicketUpgradeChangeTicketType() {
            return this.ticketUpgradeChangeTicketType;
        }

        public TicketModConfirmAndPurchase getTicketUpgradeConfirmPurchase() {
            return this.ticketUpgradeConfirmPurchase;
        }

        public TicketModTitle getTicketUpgradeConfirmation() {
            return this.ticketUpgradeConfirmation;
        }

        public TicketUpgradeDaysRemaining getTicketUpgradeDaysRemaining() {
            return this.ticketUpgradeDaysRemaining;
        }

        public TicketModHub getTicketUpgradeHub() {
            return this.ticketUpgradeHub;
        }

        public TicketModTitleAndButton getTicketUpgradePartySelect() {
            return this.ticketUpgradePartySelect;
        }
    }

    public class ViewDetailsModel implements Serializable {
        private p<List<Descriptions>> descriptions;
        private p<String> title;

        public ViewDetailsModel() {
        }

        public List<Descriptions> getDescriptions() {
            p<List<Descriptions>> pVar = this.descriptions;
            if (pVar == null) {
                return null;
            }
            return (List) pVar.h();
        }

        public String getTitle() {
            p<String> pVar = this.title;
            if (pVar == null) {
                return null;
            }
            return (String) pVar.h();
        }
    }

    public ModsCMSContent getCms() {
        return this.cms;
    }

    public Configuration getConfiguration() {
        return this.configuration;
    }

    public p<Boolean> getContainsPriceFromDPE() {
        return !this.containsPriceFromDPE.d() ? p.a() : this.containsPriceFromDPE;
    }

    public Map<String, String> getGroupingMap() {
        return this.groupingMap;
    }

    public p<Pricing> getModalTotalPricing() {
        return !this.modalTotalPricing.d() ? p.a() : this.modalTotalPricing;
    }

    public p<List<ModificationProduct>> getModificationProducts() {
        return !this.modificationProducts.d() ? p.a() : this.modificationProducts;
    }
}
