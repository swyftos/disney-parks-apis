package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import com.go.disney.disneycruise.athome.database.SecondaryCardEntity;
import com.go.disney.disneycruise.athome.database.SecondaryCardsDatabase;
import com.go.disney.disneycruise.athome.database.SecondaryCardsDatabaseInitializer;
import com.go.disney.disneycruise.athome.model.reservation.GroundTransfer;
import com.go.disney.disneycruise.athome.model.reservation.Insurance;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class CardUtils {
    private CardUtils() {
    }

    public static void insertSelectedCard(Context context, String confirmationNo, int cardType) {
        AsyncTaskInstrumentation.execute(new SecondaryCardsDatabaseInitializer(SecondaryCardsDatabase.getDatabase(context), new SecondaryCardEntity(confirmationNo, cardType)), new String[]{Constants.SECONDARY_CARD_DB_INSERT});
    }

    public static CustomCardData populateSecondaryCardModel(Item item, boolean isAdult) {
        CustomCardData customCardData = new CustomCardData();
        Insurance insurance = item.getInvoice().getInsurance();
        GroundTransfer groundTransfer = item.getInvoice().getGroundTransfer();
        customCardData.setConfirmationNo(item.getConfirmationNumber());
        customCardData.setDirectBooking(item.getReservationType());
        customCardData.setFreezeWindow(item.isClosed());
        customCardData.setPrimaryCardStatus(item.getStatus());
        if (insurance != null) {
            customCardData.setVPPCoveredGuestCount(insurance.getTotalCoveredGuests());
            customCardData.setVPPPartiallyDeclined(insurance.isPartiallyDeclined());
            customCardData.setVPPModifiable(insurance.isModifiable());
            customCardData.setInsurance(insurance);
        }
        customCardData.setCanViewInsurance(item.isCanViewInsurance());
        customCardData.setDineSeatingPreference(item.getDineSeatingPreference());
        customCardData.setPrepaidGratuities(item.getPrepaidGratuities());
        customCardData.setPaymentModifiable(item.getInvoice().getBalance().isModifiable());
        customCardData.setDueBalance(item.getInvoice().getBalance().getDue());
        customCardData.setForeignCurrency(item.getInvoice().getBalance().getCurrency());
        customCardData.setDueDate(item.getInvoice().getBalance().getDueDate());
        customCardData.setBookedGuestCOunt(groundTransfer.getTotalBookedGuests());
        customCardData.setGroundPartiallyDeclined(groundTransfer.isPartiallyDeclined());
        customCardData.setGroundModifiable(groundTransfer.isModifiable());
        customCardData.setGroundPartiallyDeclined(groundTransfer.isPartiallyDeclined());
        customCardData.setGroundCoveredGuestCountt(groundTransfer.getTotalBookedGuests());
        customCardData.setCanViewFlight(item.isCanViewFlight());
        customCardData.setAdult(isAdult);
        customCardData.setGuestCount(item.getGuests().length);
        customCardData.setBalancePaid(item.getInvoice().getBalance().getPaid());
        customCardData.setDietaryRequestsFiled(item.getDietaryRequests().isFiled());
        customCardData.setChildAmenitiesFiled(item.getChildAmenities().isFiled());
        customCardData.setCelebrationRequestsFiled(item.getCelebrationRequests().isFiled());
        customCardData.setDietaryRequestsModifiable(item.getDietaryRequests().isModifiable());
        customCardData.setChildAmenitiesModifiable(item.getChildAmenities().isModifiable());
        customCardData.setCelebrationRequestsModifiable(item.getCelebrationRequests().isModifiable());
        customCardData.setSpecialRequestsOrServices(item.getSpecialRequestOrServices());
        return customCardData;
    }
}
