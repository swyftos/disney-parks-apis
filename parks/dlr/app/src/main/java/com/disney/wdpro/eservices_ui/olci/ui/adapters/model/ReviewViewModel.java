package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Header;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.InformationSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortPinSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.SettlementDetailSection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsSection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001Bë\u0002\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010#\u001a\u00020\u0007\u0012\b\u0010$\u001a\u0004\u0018\u00010%\u0012\u0006\u0010&\u001a\u00020\u0012\u0012\u0006\u0010'\u001a\u00020\u0012\u0012\u0006\u0010(\u001a\u00020\u0007\u0012\u0006\u0010)\u001a\u00020\u0007\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\u0006\u0010,\u001a\u00020\u0007\u0012\u0006\u0010-\u001a\u00020\u0007\u0012\b\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101J\b\u0010Q\u001a\u00020RH\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u00106R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00103R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00103R\u0014\u0010\u0016\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00106R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0014\u0010\u001f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u00103R\u0014\u0010#\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u00106R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010?\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u00103R\u0016\u0010A\u001a\u0004\u0018\u00010B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010E\u001a\u0004\u0018\u00010F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0016\u0010I\u001a\u0004\u0018\u00010J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0016\u0010M\u001a\u0004\u0018\u00010N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ReviewViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "arrivalTime", "", "arrivalDate", "arrivalTimeLabel", "isDmeAccommodation", "", "firstLineAddress", "secondLineAddress", "thirdLineAddress", "countryCode", "lastFourDigits", "cardExpirationMonth", "cardExpirationYear", "cardExpirationMonthAccessibility", "cardExpirationYearAccessibility", "cardLogoDrawableId", "", "cardName", "firstRequest", "secondRequest", "isRoomReadyOverLocation", "emailNotification", "mobileNotification", "editionEnabled", "notificationsTermsConditions", "", "notificationsTitle", "notificationsDescription", "magicBandsOptedOut", "magicBandsDescription", "serviceYouWayOptedIn", "additionalInfoConditions", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;", "isAllowedMagicBandsOrderModification", "olciStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "pinsCount", "pinsToSetCount", "pinsEstablished", "pinsNotSetted", "sessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "showDpayView", "hasDpayCard", "petInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZLjava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AdditionalInfo;ZLcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;IIZZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;ZZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;)V", "getArrivalTime", "()Ljava/lang/String;", "getArrivalDate", "getArrivalTimeLabel", "()Z", "getCountryCode", "getFirstRequest", "getSecondRequest", "getNotificationsTermsConditions", "()Ljava/lang/CharSequence;", "getNotificationsTitle", "getNotificationsDescription", "getMagicBandsDescription", "reviewIntro", "getReviewIntro", "header", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "getHeader", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "getResortCommunicationSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "roomRequestSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "getRoomRequestSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "termsAndConditionsSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "getTermsAndConditionsSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsSection;", "getReservationAddressSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReviewViewModel extends OlciViewModel {
    public static final int $stable = 8;

    @Nullable
    private final String arrivalDate;

    @Nullable
    private final String arrivalTime;

    @Nullable
    private final String arrivalTimeLabel;

    @Nullable
    private final String countryCode;

    @Nullable
    private final String firstRequest;
    private final boolean isAllowedMagicBandsOrderModification;
    private final boolean isDmeAccommodation;
    private final boolean isRoomReadyOverLocation;

    @NotNull
    private final String magicBandsDescription;

    @Nullable
    private final CharSequence notificationsDescription;

    @Nullable
    private final CharSequence notificationsTermsConditions;

    @Nullable
    private final CharSequence notificationsTitle;

    @Nullable
    private final CheckInStaticContent olciStaticContent;

    @Nullable
    private final String secondRequest;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public ReviewViewModel(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, int i, @Nullable String str13, @Nullable String str14, @Nullable String str15, boolean z2, @Nullable String str16, @Nullable String str17, boolean z3, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, boolean z4, @NotNull String str18, @Nullable Boolean bool, @Nullable AdditionalInfo additionalInfo, boolean z5, @Nullable CheckInStaticContent checkInStaticContent, int i2, int i3, boolean z6, boolean z7, @Nullable PaymentSessionResponse paymentSessionResponse, boolean z8, boolean z9, @Nullable PetPolicyInfo petPolicyInfo) {
        ResortPinSection resortPinSection;
        ReservationAddressSection reservationAddressSection;
        PetPolicySection petPolicySection;
        SettlementDetailSection settlementDetailSection;
        Intrinsics.checkNotNullParameter(str18, "magicBandsDescription");
        super(str8, str9, str10, str11, str12, i, str13, str16, str17, z3, z4, bool, additionalInfo, (checkInStaticContent == null || (settlementDetailSection = checkInStaticContent.getSettlementDetailSection()) == null) ? new SettlementDetailSection(null, null, null, null, null, null, null, null, null, 511, null) : settlementDetailSection, (checkInStaticContent == null || (petPolicySection = checkInStaticContent.getPetPolicySection()) == null) ? new PetPolicySection(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : petPolicySection, str4, str5, str6, (checkInStaticContent == null || (reservationAddressSection = checkInStaticContent.getReservationAddressSection()) == null) ? new ReservationAddressSection(null, null, null, 7, null) : reservationAddressSection, i2, i3, z6, z7, (checkInStaticContent == null || (resortPinSection = checkInStaticContent.getResortPinSection()) == null) ? new ResortPinSection(null, null, null, null, null, null, 63, null) : resortPinSection, paymentSessionResponse, z8, z9, petPolicyInfo);
        this.arrivalTime = str;
        this.arrivalDate = str2;
        this.arrivalTimeLabel = str3;
        this.isDmeAccommodation = z;
        this.countryCode = str7;
        this.firstRequest = str14;
        this.secondRequest = str15;
        this.isRoomReadyOverLocation = z2;
        this.notificationsTermsConditions = charSequence;
        this.notificationsTitle = charSequence2;
        this.notificationsDescription = charSequence3;
        this.magicBandsDescription = str18;
        this.isAllowedMagicBandsOrderModification = z5;
        this.olciStaticContent = checkInStaticContent;
    }

    @Nullable
    public String getArrivalDate() {
        return this.arrivalDate;
    }

    @Nullable
    public String getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    public String getArrivalTimeLabel() {
        return this.arrivalTimeLabel;
    }

    @Nullable
    public String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public String getFirstRequest() {
        return this.firstRequest;
    }

    @Nullable
    public Header getHeader() {
        Header header;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (header = checkInStaticContent.getHeader()) == null) ? new Header(null, null, null, null, 15, null) : header;
    }

    @NotNull
    public String getMagicBandsDescription() {
        return this.magicBandsDescription;
    }

    @Nullable
    public CharSequence getNotificationsDescription() {
        return this.notificationsDescription;
    }

    @Nullable
    public CharSequence getNotificationsTermsConditions() {
        return this.notificationsTermsConditions;
    }

    @Nullable
    public CharSequence getNotificationsTitle() {
        return this.notificationsTitle;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel
    @NotNull
    public ReservationAddressSection getReservationAddressSection() {
        ReservationAddressSection reservationAddressSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (reservationAddressSection = checkInStaticContent.getReservationAddressSection()) == null) ? new ReservationAddressSection(null, null, null, 7, null) : reservationAddressSection;
    }

    @Nullable
    public ResortCommunicationSection getResortCommunicationSection() {
        ResortCommunicationSection resortCommunicationSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (resortCommunicationSection = checkInStaticContent.getResortCommunicationSection()) == null) ? new ResortCommunicationSection(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null) : resortCommunicationSection;
    }

    @NotNull
    public String getReviewIntro() {
        InformationSection informationSection;
        String review;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (informationSection = checkInStaticContent.getInformationSection()) == null || (review = informationSection.getReview()) == null) ? "" : review;
    }

    @Nullable
    public RoomRequestSection getRoomRequestSection() {
        RoomRequestSection roomRequestSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (roomRequestSection = checkInStaticContent.getRoomRequestSection()) == null) ? new RoomRequestSection(null, null, null, null, null, null, null, null, 255, null) : roomRequestSection;
    }

    @Nullable
    public String getSecondRequest() {
        return this.secondRequest;
    }

    @Nullable
    public TermsAndConditionsSection getTermsAndConditionsSection() {
        TermsAndConditionsSection termsAndConditionsSection;
        CheckInStaticContent checkInStaticContent = this.olciStaticContent;
        return (checkInStaticContent == null || (termsAndConditionsSection = checkInStaticContent.getTermsAndConditionsSection()) == null) ? new TermsAndConditionsSection(null, null, null, null, null, null, 63, null) : termsAndConditionsSection;
    }

    /* JADX INFO: renamed from: isAllowedMagicBandsOrderModification, reason: from getter */
    public boolean getIsAllowedMagicBandsOrderModification() {
        return this.isAllowedMagicBandsOrderModification;
    }

    /* JADX INFO: renamed from: isDmeAccommodation, reason: from getter */
    public boolean getIsDmeAccommodation() {
        return this.isDmeAccommodation;
    }

    /* JADX INFO: renamed from: isRoomReadyOverLocation, reason: from getter */
    public boolean getIsRoomReadyOverLocation() {
        return this.isRoomReadyOverLocation;
    }
}
