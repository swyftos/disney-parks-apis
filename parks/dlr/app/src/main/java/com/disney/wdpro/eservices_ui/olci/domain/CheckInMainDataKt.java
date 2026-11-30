package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\t\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\f\u001a\n\u0010\r\u001a\u00020\u000e*\u00020\u000f\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012\u001a\n\u0010\u0013\u001a\u00020\u0014*\u00020\u0015\u001a\n\u0010\u0016\u001a\u00020\u0017*\u00020\u0018¨\u0006\u0019"}, d2 = {"toCheckInInfoList", "", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInMainData;", "toCheckInReservationInfo", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInReservationInfo;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;", "toCheckInUserInfo", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInAddressInfo;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;", "toCheckInCardInfo", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInCreditCard;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInCreditCard;", "toCheckInPinInfo", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInPinInfo;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPinData;", "toCheckInArrivalTime", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInArrivalTime;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArrivalTimeData;", "toCheckInMessaging", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInMessaging;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInResortMessagingData;", "toCheckInInfoOptionals", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInOptionals;", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInOptionals;", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInMainData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInMainData.kt\ncom/disney/wdpro/eservices_ui/olci/domain/CheckInMainDataKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class CheckInMainDataKt {
    @NotNull
    public static final CheckInInfo.CheckInArrivalTime toCheckInArrivalTime(@NotNull CheckInArrivalTimeData checkInArrivalTimeData) {
        Intrinsics.checkNotNullParameter(checkInArrivalTimeData, "<this>");
        Boolean boolValueOf = Boolean.valueOf(checkInArrivalTimeData.getArrivalTime().length() > 0);
        String arrivalTime = checkInArrivalTimeData.getArrivalTime();
        if (arrivalTime.length() == 0) {
            arrivalTime = null;
        }
        return new CheckInInfo.CheckInArrivalTime(boolValueOf, null, arrivalTime, checkInArrivalTimeData.getShowArrivalTime(), 2, null);
    }

    @NotNull
    public static final CheckInInfo.CheckInCreditCard toCheckInCardInfo(@NotNull CheckInCreditCard checkInCreditCard) {
        String cardType;
        Intrinsics.checkNotNullParameter(checkInCreditCard, "<this>");
        String creditCardNumber = checkInCreditCard.getCreditCardNumber();
        return new CheckInInfo.CheckInCreditCard(Boolean.valueOf(creditCardNumber != null && creditCardNumber.length() > 0 && (cardType = checkInCreditCard.getCardType()) != null && cardType.length() > 0 && checkInCreditCard.getProcessed()), null, checkInCreditCard.getCreditCardNumber(), checkInCreditCard.getCardType(), 2, null);
    }

    @NotNull
    public static final List<CheckInInfo> toCheckInInfoList(@NotNull CheckInMainData checkInMainData) {
        Intrinsics.checkNotNullParameter(checkInMainData, "<this>");
        return CollectionsKt.listOf(new CheckInInfo[]{toCheckInReservationInfo(checkInMainData.getCheckInReservation()), toCheckInUserInfo(checkInMainData.getCheckInAddress()), toCheckInCardInfo(checkInMainData.getCheckInCreditCard()), toCheckInPinInfo(checkInMainData.getCheckInPinData()), toCheckInArrivalTime(checkInMainData.getCheckInArrivalTime()), toCheckInMessaging(checkInMainData.getCheckInResortMessagingData()), toCheckInInfoOptionals(checkInMainData.getCheckInOptionals())});
    }

    @NotNull
    public static final CheckInInfo.CheckInOptionals toCheckInInfoOptionals(@NotNull CheckInOptionals checkInOptionals) {
        Intrinsics.checkNotNullParameter(checkInOptionals, "<this>");
        Integer numberOfPets = checkInOptionals.getCheckInPets().getNumberOfPets();
        boolean z = (numberOfPets != null ? numberOfPets.intValue() : 0) > 0;
        boolean showSection = checkInOptionals.getCheckInPets().getShowSection();
        Integer numberOfPets2 = checkInOptionals.getCheckInPets().getNumberOfPets();
        return new CheckInInfo.CheckInOptionals(Boolean.valueOf(z), null, !checkInOptionals.getCheckInRoomRequest().getRoomRequests().isEmpty(), showSection, checkInOptionals.getCheckInRoomRequest().getShowRoomRequest(), numberOfPets2 != null ? numberOfPets2.intValue() : 0, checkInOptionals.getCheckInRoomRequest().getRoomRequests(), 2, null);
    }

    @NotNull
    public static final CheckInInfo.CheckInMessaging toCheckInMessaging(@NotNull CheckInResortMessagingData checkInResortMessagingData) {
        String phone;
        String phone2;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(checkInResortMessagingData, "<this>");
        String email = checkInResortMessagingData.getEmail();
        Boolean boolValueOf = Boolean.valueOf((email != null && email.length() > 0) || ((phone = checkInResortMessagingData.getPhone()) != null && phone.length() > 0));
        if (!checkInResortMessagingData.isCheckInUpdatable()) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            String email2 = checkInResortMessagingData.getEmail();
            zBooleanValue = ((email2 != null && email2.length() > 0) || ((phone2 = checkInResortMessagingData.getPhone()) != null && phone2.length() > 0)) && checkInResortMessagingData.isSavedByUser();
        }
        Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
        String email3 = checkInResortMessagingData.getEmail();
        boolean z = email3 != null && email3.length() > 0 && zBooleanValue;
        String phone3 = checkInResortMessagingData.getPhone();
        return new CheckInInfo.CheckInMessaging(boolValueOf2, null, z, phone3 != null && phone3.length() > 0 && zBooleanValue, 2, null);
    }

    @NotNull
    public static final CheckInInfo.CheckInPinInfo toCheckInPinInfo(@NotNull CheckInPinData checkInPinData) {
        Intrinsics.checkNotNullParameter(checkInPinData, "<this>");
        Boolean boolValueOf = Boolean.valueOf(checkInPinData.getPinsToSet() == 0 || checkInPinData.getPinsPlaced() == checkInPinData.getPinsToSet());
        int pinsTotal = checkInPinData.getPinsTotal();
        Integer numValueOf = Integer.valueOf(checkInPinData.getPinsToSet());
        if (numValueOf.intValue() == checkInPinData.getPinsPlaced()) {
            numValueOf = null;
        }
        return new CheckInInfo.CheckInPinInfo(boolValueOf, pinsTotal, numValueOf != null ? numValueOf.intValue() : 0, null, 8, null);
    }

    @NotNull
    public static final CheckInInfo.CheckInReservationInfo toCheckInReservationInfo(@NotNull CheckInReservation checkInReservation) {
        Intrinsics.checkNotNullParameter(checkInReservation, "<this>");
        return new CheckInInfo.CheckInReservationInfo(null, null, checkInReservation.getFacilityName(), checkInReservation.getReservationDate(), checkInReservation.getTravelParty(), 3, null);
    }

    @NotNull
    public static final CheckInInfo.CheckInAddressInfo toCheckInUserInfo(@NotNull CheckInAddress checkInAddress) {
        Intrinsics.checkNotNullParameter(checkInAddress, "<this>");
        return new CheckInInfo.CheckInAddressInfo(Boolean.valueOf(checkInAddress.isAddressComplete()), null, checkInAddress.getFirstLine(), checkInAddress.getSecondLine(), checkInAddress.getThirdLine(), 2, null);
    }
}
