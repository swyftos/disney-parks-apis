package com.go.disney.disneycruise.athome.model.secondarycard;

import com.go.disney.disneycruise.athome.model.reservation.DineSeatingPreference;
import com.go.disney.disneycruise.athome.model.reservation.Insurance;
import com.go.disney.disneycruise.athome.model.reservation.PrepaidGratuities;
import com.go.disney.disneycruise.athome.model.reservation.SpecialRequestsOrServices;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CustomCardData implements Serializable, Cloneable {
    private BigDecimal balancePaid;
    private int bookedGuestCOunt;
    private boolean canViewFlight;
    private boolean canViewInsurance;
    private String confirmationNo;
    private DineSeatingPreference dineSeatingPreference;
    private String directBooking;
    private BigDecimal dueBalance;
    private String dueDate;
    private String foreignCurrency;
    private int groundCoveredGuestCount;
    private int guestCount;
    private Insurance insurance;
    private boolean isAcknowledged;
    private boolean isAdult;
    private boolean isAgent;
    private boolean isCelebrationRequestsFiled;
    private boolean isCelebrationRequestsModifiable;
    private boolean isChildAmenitiesFiled;
    private boolean isChildAmenitiesModifiable;
    private boolean isDietaryRequestsFiled;
    private boolean isDietaryRequestsModifiable;
    private boolean isFreezeWindow;
    private boolean isGoundPartiallyDeclined;
    private boolean isGroundModifiable;
    private boolean isGuest;
    private boolean isPaymentModifiable;
    private boolean isVPPModifiable;
    private boolean isVPPPartiallyDeclined;
    private PrepaidGratuities prepaidGratuities;
    private String primaryCardStatus;
    private SpecialRequestsOrServices specialRequestsOrServices;
    private int vppCoveredGuestCount;

    public boolean isGuest() {
        return this.isGuest;
    }

    public void setGuest(boolean guest) {
        this.isGuest = guest;
    }

    public boolean isAcknowledged() {
        return this.isAcknowledged;
    }

    public void setAcknowledged(boolean acknowledged) {
        this.isAcknowledged = acknowledged;
    }

    public int getGuestCount() {
        return this.guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public Insurance getInsurance() {
        return this.insurance;
    }

    public void setInsurance(Insurance insurance) {
        this.insurance = insurance;
    }

    public boolean isCanViewInsurance() {
        return this.canViewInsurance;
    }

    public void setCanViewInsurance(boolean canViewInsurance) {
        this.canViewInsurance = canViewInsurance;
    }

    public class Builder {
        CustomCardData attributes;

        public Builder() {
            this.attributes = new CustomCardData();
        }

        public Builder(CustomCardData cardAttributes, AtHomeAnalytics atHomeAnalytics) {
            try {
                this.attributes = (CustomCardData) cardAttributes.clone();
            } catch (CloneNotSupportedException e) {
                atHomeAnalytics.recordHandledException(e);
                e.printStackTrace();
            }
        }

        public Builder adult() {
            this.attributes.isAdult = CustomCardData.this.isAdult();
            return this;
        }

        public Builder agent() {
            this.attributes.isAgent = CustomCardData.this.isAgent();
            return this;
        }

        public Builder reservationType() {
            this.attributes.directBooking = CustomCardData.this.getDirectBooking();
            return this;
        }

        public Builder freezeWindows() {
            this.attributes.isFreezeWindow = CustomCardData.this.isFreezeWindow();
            return this;
        }

        public Builder confirmationNo() {
            this.attributes.confirmationNo = CustomCardData.this.getConfirmationNo();
            return this;
        }

        public Builder groundModifiable() {
            this.attributes.isGroundModifiable = CustomCardData.this.isGroundModifiable();
            return this;
        }

        public Builder vppModifiable() {
            this.attributes.isVPPModifiable = CustomCardData.this.isVPPModifiable();
            return this;
        }

        public Builder vppPartialDecline() {
            this.attributes.isVPPPartiallyDeclined = CustomCardData.this.isVPPPartiallyDeclined();
            return this;
        }

        public Builder groundPartialDecline() {
            this.attributes.isGoundPartiallyDeclined = CustomCardData.this.isGroundPartiallyDeclined();
            return this;
        }

        public Builder balanceDue() {
            this.attributes.dueBalance = CustomCardData.this.getDueBalance();
            return this;
        }

        public Builder vppCoveredGuestCount() {
            this.attributes.vppCoveredGuestCount = CustomCardData.this.getVPPCoveredGuestCount();
            return this;
        }

        public Builder groundCoveredGuestCount() {
            this.attributes.groundCoveredGuestCount = CustomCardData.this.getGroundCoveredGuestCount();
            return this;
        }

        public Builder bookedGuestCount() {
            this.attributes.bookedGuestCOunt = CustomCardData.this.getBookedGuestCOunt();
            return this;
        }

        public Builder guestCount() {
            this.attributes.guestCount = CustomCardData.this.getGuestCount();
            return this;
        }

        public Builder dietaryRequestFiled() {
            this.attributes.isDietaryRequestsFiled = CustomCardData.this.isDietaryRequestsFiled();
            return this;
        }

        public Builder childAmenitiesFiled() {
            this.attributes.isChildAmenitiesFiled = CustomCardData.this.isChildAmenitiesFiled();
            return this;
        }

        public Builder celebrationRequestsFiled() {
            this.attributes.isCelebrationRequestsFiled = CustomCardData.this.isCelebrationRequestsFiled();
            return this;
        }

        public Builder dietaryRequestModifiable() {
            this.attributes.isDietaryRequestsModifiable = CustomCardData.this.isDietaryRequestsModifiable();
            return this;
        }

        public Builder childAmenitiesModifiable() {
            this.attributes.isChildAmenitiesModifiable = CustomCardData.this.isChildAmenitiesModifiable();
            return this;
        }

        public Builder celebrationRequestsModifiable() {
            this.attributes.isCelebrationRequestsModifiable = CustomCardData.this.isCelebrationRequestsModifiable();
            return this;
        }

        public Builder setAcknowledged(boolean acknowledged) {
            this.attributes.isAcknowledged = acknowledged;
            return this;
        }

        public Builder canViewFlight() {
            this.attributes.canViewFlight = CustomCardData.this.isCanViewFlight();
            return this;
        }

        public Builder insurance() {
            this.attributes.insurance = CustomCardData.this.getInsurance();
            return this;
        }

        public Builder dineSeatingPreference() {
            this.attributes.dineSeatingPreference = CustomCardData.this.getDineSeatingPreference();
            return this;
        }

        public Builder vppCanViewInsurance() {
            this.attributes.canViewInsurance = CustomCardData.this.isCanViewInsurance();
            return this;
        }

        public Builder prepaidGratuities() {
            this.attributes.prepaidGratuities = CustomCardData.this.getPrepaidGratuities();
            return this;
        }

        public Builder specialRequestOrServices() {
            this.attributes.specialRequestsOrServices = CustomCardData.this.getSpecialRequestsOrServices();
            return this;
        }

        public CustomCardData build() {
            return this.attributes;
        }
    }

    public String getDueDate() {
        return this.dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCanViewFlight() {
        return this.canViewFlight;
    }

    public void setCanViewFlight(boolean canViewFlight) {
        this.canViewFlight = canViewFlight;
    }

    public int getBookedGuestCOunt() {
        return this.bookedGuestCOunt;
    }

    public void setBookedGuestCOunt(int bookedGuestCOunt) {
        this.bookedGuestCOunt = bookedGuestCOunt;
    }

    public String getPrimaryCardStatus() {
        return this.primaryCardStatus;
    }

    public void setPrimaryCardStatus(String primaryCardStatus) {
        this.primaryCardStatus = primaryCardStatus;
    }

    public BigDecimal getDueBalance() {
        return this.dueBalance;
    }

    public void setDueBalance(BigDecimal dueBalance) {
        this.dueBalance = dueBalance;
    }

    public String getForeignCurrency() {
        return this.foreignCurrency;
    }

    public boolean isGroundModifiable() {
        return this.isGroundModifiable;
    }

    public void setGroundModifiable(boolean groundModifiable) {
        this.isGroundModifiable = groundModifiable;
    }

    public boolean isVPPModifiable() {
        return this.isVPPModifiable;
    }

    public void setVPPModifiable(boolean vppModifiable) {
        this.isVPPModifiable = vppModifiable;
    }

    public boolean isPaymentModifiable() {
        return this.isPaymentModifiable;
    }

    public void setPaymentModifiable(boolean paymentModifiable) {
        this.isPaymentModifiable = paymentModifiable;
    }

    public boolean isFreezeWindow() {
        return this.isFreezeWindow;
    }

    public void setFreezeWindow(boolean window) {
        this.isFreezeWindow = window;
    }

    public boolean isAdult() {
        return this.isAdult;
    }

    public void setAdult(boolean adult) {
        this.isAdult = adult;
    }

    public boolean isAgent() {
        return Constants.NON_DIRECT.equalsIgnoreCase(getDirectBooking());
    }

    public String getDirectBooking() {
        return this.directBooking;
    }

    public void setDirectBooking(String directBooking) {
        this.directBooking = directBooking;
    }

    public String getConfirmationNo() {
        return this.confirmationNo;
    }

    public void setConfirmationNo(String confirmationNo) {
        this.confirmationNo = confirmationNo;
    }

    public boolean isForeignCurrency() {
        return !Constants.CURRENCY_USD.equalsIgnoreCase(this.foreignCurrency);
    }

    public void setForeignCurrency(String foreignCurrency) {
        this.foreignCurrency = foreignCurrency;
    }

    public int getVPPCoveredGuestCount() {
        return this.vppCoveredGuestCount;
    }

    public void setVPPCoveredGuestCount(int coveredGuestCount) {
        this.vppCoveredGuestCount = coveredGuestCount;
    }

    public int getGroundCoveredGuestCount() {
        return this.groundCoveredGuestCount;
    }

    public void setGroundCoveredGuestCountt(int groundCoveredGuestCount) {
        this.groundCoveredGuestCount = groundCoveredGuestCount;
    }

    public boolean isVPPPartiallyDeclined() {
        return this.isVPPPartiallyDeclined;
    }

    public void setVPPPartiallyDeclined(boolean partiallyDeclined) {
        this.isVPPPartiallyDeclined = partiallyDeclined;
    }

    public boolean isGroundPartiallyDeclined() {
        return this.isGoundPartiallyDeclined;
    }

    public void setGroundPartiallyDeclined(boolean partiallyDeclined) {
        this.isGoundPartiallyDeclined = partiallyDeclined;
    }

    public BigDecimal getBalancePaid() {
        return this.balancePaid;
    }

    public void setBalancePaid(BigDecimal balancePaid) {
        this.balancePaid = balancePaid;
    }

    public void setDietaryRequestsFiled(boolean dietaryRequestsFiled) {
        this.isDietaryRequestsFiled = dietaryRequestsFiled;
    }

    public boolean isDietaryRequestsFiled() {
        return this.isDietaryRequestsFiled;
    }

    public void setChildAmenitiesFiled(boolean childAmenitiesFiled) {
        this.isChildAmenitiesFiled = childAmenitiesFiled;
    }

    public boolean isChildAmenitiesFiled() {
        return this.isChildAmenitiesFiled;
    }

    public void setCelebrationRequestsFiled(boolean celebrationRequestsFiled) {
        this.isCelebrationRequestsFiled = celebrationRequestsFiled;
    }

    public boolean isCelebrationRequestsFiled() {
        return this.isCelebrationRequestsFiled;
    }

    public void setDietaryRequestsModifiable(boolean dietaryRequestsModifiable) {
        this.isDietaryRequestsModifiable = dietaryRequestsModifiable;
    }

    public boolean isDietaryRequestsModifiable() {
        return this.isDietaryRequestsModifiable;
    }

    public void setChildAmenitiesModifiable(boolean childAmenitiesModifiable) {
        this.isChildAmenitiesModifiable = childAmenitiesModifiable;
    }

    public boolean isChildAmenitiesModifiable() {
        return this.isChildAmenitiesModifiable;
    }

    public void setCelebrationRequestsModifiable(boolean celebrationRequestsModifiable) {
        this.isCelebrationRequestsModifiable = celebrationRequestsModifiable;
    }

    public boolean isCelebrationRequestsModifiable() {
        return this.isCelebrationRequestsModifiable;
    }

    public DineSeatingPreference getDineSeatingPreference() {
        return this.dineSeatingPreference;
    }

    public void setDineSeatingPreference(DineSeatingPreference dineSeatingPreference) {
        this.dineSeatingPreference = dineSeatingPreference;
    }

    public PrepaidGratuities getPrepaidGratuities() {
        return this.prepaidGratuities;
    }

    public void setPrepaidGratuities(PrepaidGratuities prepaidGratuities) {
        this.prepaidGratuities = prepaidGratuities;
    }

    public SpecialRequestsOrServices getSpecialRequestsOrServices() {
        return this.specialRequestsOrServices;
    }

    public void setSpecialRequestsOrServices(SpecialRequestsOrServices specialRequestsOrServices) {
        this.specialRequestsOrServices = specialRequestsOrServices;
    }
}
