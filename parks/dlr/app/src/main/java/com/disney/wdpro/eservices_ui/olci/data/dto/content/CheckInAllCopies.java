package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u001dHÆ\u0003J±\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001J\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020QHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006R"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAllCopies;", "", "commons", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "mainScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;", "errorScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "confirmationScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;", "alreadyCheckedInScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;", "reservationInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "address", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAddressCopies;", "creditCard", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardCopies;", "pins", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopies;", "resortMessaging", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCopies;", "roomRequest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCopies;", "petPolicy", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCopies;", "termsAndConditions", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsCopies;", "arrivalTime", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCopies;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAddressCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCopies;)V", "getCommons", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "getMainScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/MainScreen;", "getErrorScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "getConfirmationScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ConfirmationScreen;", "getAlreadyCheckedInScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AlreadyCheckedInScreen;", "getReservationInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "getAddress", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInAddressCopies;", "getCreditCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CreditCardCopies;", "getPins", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopies;", "getResortMessaging", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortMessagingCopies;", "getRoomRequest", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCopies;", "getPetPolicy", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCopies;", "getTermsAndConditions", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/TermsAndConditionsCopies;", "getArrivalTime", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCopies;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInAllCopies {
    public static final int $stable = 8;

    @Nullable
    private final CheckInAddressCopies address;

    @Nullable
    private final AlreadyCheckedInScreen alreadyCheckedInScreen;

    @Nullable
    private final ArrivalTimeCopies arrivalTime;

    @Nullable
    private final CheckInStaticCopiesCommons commons;

    @Nullable
    private final ConfirmationScreen confirmationScreen;

    @Nullable
    private final CreditCardCopies creditCard;

    @Nullable
    private final ErrorScreen errorScreen;

    @Nullable
    private final MainScreen mainScreen;

    @Nullable
    private final PetPolicyCopies petPolicy;

    @Nullable
    private final PinsCopies pins;

    @Nullable
    private final ReservationInfo reservationInfo;

    @Nullable
    private final ResortMessagingCopies resortMessaging;

    @Nullable
    private final RoomRequestCopies roomRequest;

    @Nullable
    private final TermsAndConditionsCopies termsAndConditions;

    public CheckInAllCopies(@Nullable CheckInStaticCopiesCommons checkInStaticCopiesCommons, @Nullable MainScreen mainScreen, @Nullable ErrorScreen errorScreen, @Nullable ConfirmationScreen confirmationScreen, @Nullable AlreadyCheckedInScreen alreadyCheckedInScreen, @Nullable ReservationInfo reservationInfo, @Nullable CheckInAddressCopies checkInAddressCopies, @Nullable CreditCardCopies creditCardCopies, @Nullable PinsCopies pinsCopies, @Nullable ResortMessagingCopies resortMessagingCopies, @Nullable RoomRequestCopies roomRequestCopies, @Nullable PetPolicyCopies petPolicyCopies, @Nullable TermsAndConditionsCopies termsAndConditionsCopies, @Nullable ArrivalTimeCopies arrivalTimeCopies) {
        this.commons = checkInStaticCopiesCommons;
        this.mainScreen = mainScreen;
        this.errorScreen = errorScreen;
        this.confirmationScreen = confirmationScreen;
        this.alreadyCheckedInScreen = alreadyCheckedInScreen;
        this.reservationInfo = reservationInfo;
        this.address = checkInAddressCopies;
        this.creditCard = creditCardCopies;
        this.pins = pinsCopies;
        this.resortMessaging = resortMessagingCopies;
        this.roomRequest = roomRequestCopies;
        this.petPolicy = petPolicyCopies;
        this.termsAndConditions = termsAndConditionsCopies;
        this.arrivalTime = arrivalTimeCopies;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CheckInStaticCopiesCommons getCommons() {
        return this.commons;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ResortMessagingCopies getResortMessaging() {
        return this.resortMessaging;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final RoomRequestCopies getRoomRequest() {
        return this.roomRequest;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PetPolicyCopies getPetPolicy() {
        return this.petPolicy;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TermsAndConditionsCopies getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ArrivalTimeCopies getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MainScreen getMainScreen() {
        return this.mainScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorScreen getErrorScreen() {
        return this.errorScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ConfirmationScreen getConfirmationScreen() {
        return this.confirmationScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AlreadyCheckedInScreen getAlreadyCheckedInScreen() {
        return this.alreadyCheckedInScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ReservationInfo getReservationInfo() {
        return this.reservationInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CheckInAddressCopies getAddress() {
        return this.address;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CreditCardCopies getCreditCard() {
        return this.creditCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PinsCopies getPins() {
        return this.pins;
    }

    @NotNull
    public final CheckInAllCopies copy(@Nullable CheckInStaticCopiesCommons commons, @Nullable MainScreen mainScreen, @Nullable ErrorScreen errorScreen, @Nullable ConfirmationScreen confirmationScreen, @Nullable AlreadyCheckedInScreen alreadyCheckedInScreen, @Nullable ReservationInfo reservationInfo, @Nullable CheckInAddressCopies address, @Nullable CreditCardCopies creditCard, @Nullable PinsCopies pins, @Nullable ResortMessagingCopies resortMessaging, @Nullable RoomRequestCopies roomRequest, @Nullable PetPolicyCopies petPolicy, @Nullable TermsAndConditionsCopies termsAndConditions, @Nullable ArrivalTimeCopies arrivalTime) {
        return new CheckInAllCopies(commons, mainScreen, errorScreen, confirmationScreen, alreadyCheckedInScreen, reservationInfo, address, creditCard, pins, resortMessaging, roomRequest, petPolicy, termsAndConditions, arrivalTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInAllCopies)) {
            return false;
        }
        CheckInAllCopies checkInAllCopies = (CheckInAllCopies) other;
        return Intrinsics.areEqual(this.commons, checkInAllCopies.commons) && Intrinsics.areEqual(this.mainScreen, checkInAllCopies.mainScreen) && Intrinsics.areEqual(this.errorScreen, checkInAllCopies.errorScreen) && Intrinsics.areEqual(this.confirmationScreen, checkInAllCopies.confirmationScreen) && Intrinsics.areEqual(this.alreadyCheckedInScreen, checkInAllCopies.alreadyCheckedInScreen) && Intrinsics.areEqual(this.reservationInfo, checkInAllCopies.reservationInfo) && Intrinsics.areEqual(this.address, checkInAllCopies.address) && Intrinsics.areEqual(this.creditCard, checkInAllCopies.creditCard) && Intrinsics.areEqual(this.pins, checkInAllCopies.pins) && Intrinsics.areEqual(this.resortMessaging, checkInAllCopies.resortMessaging) && Intrinsics.areEqual(this.roomRequest, checkInAllCopies.roomRequest) && Intrinsics.areEqual(this.petPolicy, checkInAllCopies.petPolicy) && Intrinsics.areEqual(this.termsAndConditions, checkInAllCopies.termsAndConditions) && Intrinsics.areEqual(this.arrivalTime, checkInAllCopies.arrivalTime);
    }

    @Nullable
    public final CheckInAddressCopies getAddress() {
        return this.address;
    }

    @Nullable
    public final AlreadyCheckedInScreen getAlreadyCheckedInScreen() {
        return this.alreadyCheckedInScreen;
    }

    @Nullable
    public final ArrivalTimeCopies getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    public final CheckInStaticCopiesCommons getCommons() {
        return this.commons;
    }

    @Nullable
    public final ConfirmationScreen getConfirmationScreen() {
        return this.confirmationScreen;
    }

    @Nullable
    public final CreditCardCopies getCreditCard() {
        return this.creditCard;
    }

    @Nullable
    public final ErrorScreen getErrorScreen() {
        return this.errorScreen;
    }

    @Nullable
    public final MainScreen getMainScreen() {
        return this.mainScreen;
    }

    @Nullable
    public final PetPolicyCopies getPetPolicy() {
        return this.petPolicy;
    }

    @Nullable
    public final PinsCopies getPins() {
        return this.pins;
    }

    @Nullable
    public final ReservationInfo getReservationInfo() {
        return this.reservationInfo;
    }

    @Nullable
    public final ResortMessagingCopies getResortMessaging() {
        return this.resortMessaging;
    }

    @Nullable
    public final RoomRequestCopies getRoomRequest() {
        return this.roomRequest;
    }

    @Nullable
    public final TermsAndConditionsCopies getTermsAndConditions() {
        return this.termsAndConditions;
    }

    public int hashCode() {
        CheckInStaticCopiesCommons checkInStaticCopiesCommons = this.commons;
        int iHashCode = (checkInStaticCopiesCommons == null ? 0 : checkInStaticCopiesCommons.hashCode()) * 31;
        MainScreen mainScreen = this.mainScreen;
        int iHashCode2 = (iHashCode + (mainScreen == null ? 0 : mainScreen.hashCode())) * 31;
        ErrorScreen errorScreen = this.errorScreen;
        int iHashCode3 = (iHashCode2 + (errorScreen == null ? 0 : errorScreen.hashCode())) * 31;
        ConfirmationScreen confirmationScreen = this.confirmationScreen;
        int iHashCode4 = (iHashCode3 + (confirmationScreen == null ? 0 : confirmationScreen.hashCode())) * 31;
        AlreadyCheckedInScreen alreadyCheckedInScreen = this.alreadyCheckedInScreen;
        int iHashCode5 = (iHashCode4 + (alreadyCheckedInScreen == null ? 0 : alreadyCheckedInScreen.hashCode())) * 31;
        ReservationInfo reservationInfo = this.reservationInfo;
        int iHashCode6 = (iHashCode5 + (reservationInfo == null ? 0 : reservationInfo.hashCode())) * 31;
        CheckInAddressCopies checkInAddressCopies = this.address;
        int iHashCode7 = (iHashCode6 + (checkInAddressCopies == null ? 0 : checkInAddressCopies.hashCode())) * 31;
        CreditCardCopies creditCardCopies = this.creditCard;
        int iHashCode8 = (iHashCode7 + (creditCardCopies == null ? 0 : creditCardCopies.hashCode())) * 31;
        PinsCopies pinsCopies = this.pins;
        int iHashCode9 = (iHashCode8 + (pinsCopies == null ? 0 : pinsCopies.hashCode())) * 31;
        ResortMessagingCopies resortMessagingCopies = this.resortMessaging;
        int iHashCode10 = (iHashCode9 + (resortMessagingCopies == null ? 0 : resortMessagingCopies.hashCode())) * 31;
        RoomRequestCopies roomRequestCopies = this.roomRequest;
        int iHashCode11 = (iHashCode10 + (roomRequestCopies == null ? 0 : roomRequestCopies.hashCode())) * 31;
        PetPolicyCopies petPolicyCopies = this.petPolicy;
        int iHashCode12 = (iHashCode11 + (petPolicyCopies == null ? 0 : petPolicyCopies.hashCode())) * 31;
        TermsAndConditionsCopies termsAndConditionsCopies = this.termsAndConditions;
        int iHashCode13 = (iHashCode12 + (termsAndConditionsCopies == null ? 0 : termsAndConditionsCopies.hashCode())) * 31;
        ArrivalTimeCopies arrivalTimeCopies = this.arrivalTime;
        return iHashCode13 + (arrivalTimeCopies != null ? arrivalTimeCopies.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInAllCopies(commons=" + this.commons + ", mainScreen=" + this.mainScreen + ", errorScreen=" + this.errorScreen + ", confirmationScreen=" + this.confirmationScreen + ", alreadyCheckedInScreen=" + this.alreadyCheckedInScreen + ", reservationInfo=" + this.reservationInfo + ", address=" + this.address + ", creditCard=" + this.creditCard + ", pins=" + this.pins + ", resortMessaging=" + this.resortMessaging + ", roomRequest=" + this.roomRequest + ", petPolicy=" + this.petPolicy + ", termsAndConditions=" + this.termsAndConditions + ", arrivalTime=" + this.arrivalTime + ")";
    }
}
