package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortPinSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SettlementDetailSection;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class OlciViewModel {
    private AdditionalInfo additionalInfoConditions;
    private String cardExpirationMonth;
    private String cardExpirationMonthAccessibility;
    private String cardExpirationYear;
    private String cardExpirationYearAccessibility;
    private int cardLogoDrawableId;
    private String cardNumberLastFourDigits;
    private String cardType;
    private boolean editionEnabled;
    private String emailNotification;
    private String firstLineAddress;
    private String giftCardAmount;
    private boolean hasDpayCard;
    private boolean magicBandsOptedOut;
    private String mobileNotification;
    private final PetPolicyInfo petInfo;
    private PetPolicySection petPolicySection;
    private final int pinsCount;
    private boolean pinsEstablished;
    private final boolean pinsNotSet;
    private final int pinsToSetCount;
    private ReservationAddressSection reservationAddressSection;
    private ResortPinSection resortPinSection;
    private String secondLineAddress;
    private Boolean serviceYouWayOptedIn;
    private PaymentSessionResponse sessionDetails;
    private SettlementDetailSection settlementDetailSection;
    boolean showDpayView;
    private String thirdLineAddress;

    OlciViewModel(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, boolean z, boolean z2, Boolean bool, AdditionalInfo additionalInfo, SettlementDetailSection settlementDetailSection, PetPolicySection petPolicySection, String str9, String str10, String str11, ReservationAddressSection reservationAddressSection, int i2, int i3, boolean z3, boolean z4, ResortPinSection resortPinSection, PaymentSessionResponse paymentSessionResponse, boolean z5, boolean z6, PetPolicyInfo petPolicyInfo) {
        this.cardNumberLastFourDigits = str;
        this.cardExpirationMonth = str2;
        this.cardExpirationYear = str3;
        this.cardExpirationMonthAccessibility = str4;
        this.cardExpirationYearAccessibility = str5;
        this.cardLogoDrawableId = i;
        this.cardType = str6;
        this.emailNotification = str7;
        this.mobileNotification = str8;
        this.editionEnabled = z;
        this.magicBandsOptedOut = z2;
        this.serviceYouWayOptedIn = bool;
        this.additionalInfoConditions = additionalInfo;
        this.settlementDetailSection = settlementDetailSection;
        this.petPolicySection = petPolicySection;
        this.firstLineAddress = str9;
        this.secondLineAddress = str10;
        this.thirdLineAddress = str11;
        this.reservationAddressSection = reservationAddressSection;
        this.pinsCount = i2;
        this.pinsToSetCount = i3;
        this.pinsEstablished = z3;
        this.pinsNotSet = z4;
        this.resortPinSection = resortPinSection;
        this.sessionDetails = paymentSessionResponse;
        this.showDpayView = z5;
        this.hasDpayCard = z6;
        this.petInfo = petPolicyInfo;
    }

    public boolean arePinsEstablished() {
        return this.pinsEstablished;
    }

    public AdditionalInfo getAdditionalInfoConditions() {
        return this.additionalInfoConditions;
    }

    public String getCardExpirationMonth() {
        return this.cardExpirationMonth;
    }

    public String getCardExpirationMonthAccessibility() {
        return this.cardExpirationMonthAccessibility;
    }

    public String getCardExpirationYear() {
        return this.cardExpirationYear;
    }

    public String getCardExpirationYearAccessibility() {
        return this.cardExpirationYearAccessibility;
    }

    public int getCardLogoDrawableId() {
        return this.cardLogoDrawableId;
    }

    public String getCardNumberLastFourDigits() {
        return this.cardNumberLastFourDigits;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getEmailNotification() {
        return this.emailNotification;
    }

    public String getFirstLineAddress() {
        return this.firstLineAddress;
    }

    public String getGiftCardAmount() {
        return this.giftCardAmount;
    }

    public String getMobileNotification() {
        return this.mobileNotification;
    }

    public PetPolicyInfo getPetPolicyInfo() {
        return this.petInfo;
    }

    public PetPolicySection getPetPolicySection() {
        return this.petPolicySection;
    }

    public int getPinsCount() {
        return this.pinsCount;
    }

    public int getPinsToSetCount() {
        return this.pinsToSetCount;
    }

    public ReservationAddressSection getReservationAddressSection() {
        return this.reservationAddressSection;
    }

    public ResortPinSection getResortPinSection() {
        return this.resortPinSection;
    }

    public String getSecondLineAddress() {
        return this.secondLineAddress;
    }

    public PaymentSessionResponse getSessionDetails() {
        return this.sessionDetails;
    }

    public String getSettlementDetailSectionAddCard() {
        return this.settlementDetailSection.getAddCardText();
    }

    public String getSettlementDetailSectionAdditionalInformation() {
        return this.settlementDetailSection.getAdditionalInformation();
    }

    public String getSettlementDetailSectionAdditionalInformationDetail() {
        return this.settlementDetailSection.getAdditionalInformationDetail();
    }

    public String getSettlementDetailSectionAdditionalInformationReview() {
        return this.settlementDetailSection.getAdditionalInformationDetailReview();
    }

    public String getSettlementDetailSectionDescription() {
        return this.settlementDetailSection.getDescription();
    }

    public String getSettlementDetailSectionScanCard() {
        return this.settlementDetailSection.getScanCardText();
    }

    public String getSettlementDetailSectionTitle() {
        return this.settlementDetailSection.getTitle();
    }

    public String getSettlementDetailSectionTitleAccessibility() {
        return this.settlementDetailSection.getTitleAccessibility();
    }

    public String getSettlementDetailSectionUpdateCard() {
        return this.settlementDetailSection.getUpdateCardText();
    }

    public String getThirdLineAddress() {
        return this.thirdLineAddress;
    }

    public boolean hasAddress() {
        return (TextUtils.isEmpty(this.firstLineAddress) || TextUtils.isEmpty(this.thirdLineAddress)) ? false : true;
    }

    public boolean hasCreditCard() {
        return (this.cardExpirationMonth == null || this.cardExpirationYear == null) ? false : true;
    }

    public boolean hasDpayCard() {
        return this.hasDpayCard;
    }

    public boolean hasPinsNotSet() {
        return this.pinsNotSet;
    }

    public boolean isEditionEnabled() {
        return this.editionEnabled;
    }

    public boolean isMagicBandsOptedOut() {
        return this.magicBandsOptedOut;
    }

    public Boolean isServiceYouWayOptedIn() {
        return this.serviceYouWayOptedIn;
    }

    public void resetCard() {
        setCardNumberLastFourDigits(null);
        setCardExpirationMonth(null);
        setCardExpirationYear(null);
        setCardExpirationMonthAccessibility(null);
        setCardExpirationYearAccessibility(null);
        setCardLogoDrawableId(0);
    }

    public void setCardExpirationMonth(String str) {
        this.cardExpirationMonth = str;
    }

    public void setCardExpirationMonthAccessibility(String str) {
        this.cardExpirationMonthAccessibility = str;
    }

    public void setCardExpirationYear(String str) {
        this.cardExpirationYear = str;
    }

    public void setCardExpirationYearAccessibility(String str) {
        this.cardExpirationYearAccessibility = str;
    }

    public void setCardLogoDrawableId(int i) {
        this.cardLogoDrawableId = i;
    }

    public void setCardNumberLastFourDigits(String str) {
        this.cardNumberLastFourDigits = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setEmailNotification(String str) {
        this.emailNotification = str;
    }

    public void setFirstLineAddress(String str) {
        this.firstLineAddress = str;
    }

    public void setGiftCardAmount(String str) {
        this.giftCardAmount = str;
    }

    public void setMagicBandsOptedOut(boolean z) {
        this.magicBandsOptedOut = z;
    }

    public void setMobileNotification(String str) {
        this.mobileNotification = str;
    }

    public void setPinsEstablished(boolean z) {
        this.pinsEstablished = z;
    }

    public void setSecondLineAddress(String str) {
        this.secondLineAddress = str;
    }

    public void setShowDpayView(boolean z) {
        this.showDpayView = z;
    }

    public void setThirdLineAddress(String str) {
        this.thirdLineAddress = str;
    }

    public boolean shouldShowDpayView() {
        return this.showDpayView;
    }

    OlciViewModel(String str, String str2, boolean z, boolean z2, Boolean bool, AdditionalInfo additionalInfo, SettlementDetailSection settlementDetailSection, PetPolicySection petPolicySection, int i, int i2, boolean z3, boolean z4, ResortPinSection resortPinSection, PaymentSessionResponse paymentSessionResponse, boolean z5, boolean z6, PetPolicyInfo petPolicyInfo) {
        this.emailNotification = str;
        this.mobileNotification = str2;
        this.editionEnabled = z;
        this.magicBandsOptedOut = z2;
        this.serviceYouWayOptedIn = bool;
        this.additionalInfoConditions = additionalInfo;
        this.settlementDetailSection = settlementDetailSection;
        this.petPolicySection = petPolicySection;
        this.pinsCount = i;
        this.pinsToSetCount = i2;
        this.pinsEstablished = z3;
        this.pinsNotSet = z4;
        this.resortPinSection = resortPinSection;
        this.sessionDetails = paymentSessionResponse;
        this.showDpayView = z5;
        this.hasDpayCard = z6;
        this.petInfo = petPolicyInfo;
    }
}
