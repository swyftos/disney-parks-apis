package com.go.disney.disneycruise.athome.data;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.Guest;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PaymentSummaryModel {
    private static final String DECLINED = "Declined";
    private static final String EMPTY_STRING = "";
    private static final DecimalFormat FORMATTER = new DecimalFormat("#,##0.00");
    private final List<ResProfile> profileArray;
    private final Item selectedItem;

    public PaymentSummaryModel(Item item, List<ResProfile> profileArray) {
        this.selectedItem = item;
        this.profileArray = profileArray;
    }

    public String[] getGuestProfileArray(int i) {
        StringBuilder sb = new StringBuilder();
        ResProfile profileByGuest = getProfileByGuest(this.selectedItem.getGuests()[i]);
        if (profileByGuest != null) {
            sb.append(profileByGuest.getName().getFirstName());
            sb.append(" ");
            sb.append(profileByGuest.getName().getLastName());
        }
        String[] strArr = new String[2];
        if (isDirectAndHasInvoice(i)) {
            strArr[0] = sb.toString();
            strArr[1] = getGuestInvoiceAmount(i);
            return strArr;
        }
        strArr[0] = sb.toString();
        strArr[1] = "";
        return strArr;
    }

    private ResProfile getProfileByGuest(Guest guest) {
        for (ResProfile resProfile : this.profileArray) {
            if (resProfile.getId().equals(guest.getId())) {
                return resProfile;
            }
        }
        return null;
    }

    public String[] getGuestPair() {
        String[] strArr = new String[2];
        if (isDirectReservation()) {
            strArr[0] = String.valueOf(this.selectedItem.getInvoice().getInsurance().getTotalCoveredGuests());
            strArr[1] = getInsuranceAmount();
            return strArr;
        }
        strArr[0] = String.valueOf(this.selectedItem.getInvoice().getInsurance().getTotalCoveredGuests());
        strArr[1] = "";
        return strArr;
    }

    public int getGuestSize() {
        return this.selectedItem.getGuests().length;
    }

    public String[] getGroundTransferPaidValues() {
        String[] strArr = new String[2];
        if (isDirectAndHasGroundTransferPaid()) {
            strArr[0] = String.valueOf(this.selectedItem.getInvoice().getGroundTransfer().getTotalBookedGuests());
            strArr[1] = getGroundTransferAmount();
            return strArr;
        }
        strArr[0] = String.valueOf(this.selectedItem.getInvoice().getGroundTransfer().getTotalBookedGuests());
        strArr[1] = "";
        return strArr;
    }

    public int getPaymentSummaryValueVisibility(String value) {
        return (DECLINED.equalsIgnoreCase(value) || isDirectReservation() || isInDirectAndHasGroundTransferPartiallyDeclined()) ? 0 : 8;
    }

    public int getBalanceModifiableVisibility() {
        return this.selectedItem.getInvoice().getBalance().isModifiable() ? 0 : 8;
    }

    public int getResortTotalValueVisibility() {
        return hasAdditionalItems() ? 0 : 8;
    }

    public int getPenalityVisibility() {
        return hasPenality() ? 0 : 8;
    }

    public boolean isDirectReservation() {
        return this.selectedItem.getReservationType().equalsIgnoreCase(Constants.DIRECT_RESERVATION);
    }

    public boolean isInDirectReservation() {
        return this.selectedItem.getReservationType().equalsIgnoreCase(Constants.NON_DIRECT);
    }

    public int directReservationVisibility() {
        return isDirectReservation() ? 8 : 0;
    }

    public int taReservationVisibility() {
        return isDirectReservation() ? 0 : 8;
    }

    public int taReservationVisibilityForPPG() {
        return hasPrepaidGratuity() ? 0 : 8;
    }

    public boolean isDeckNotEmpty() {
        return !TextUtils.isEmpty(getStateroomDeck());
    }

    public String getStateroomDeck() {
        return this.selectedItem.getItemStateroom().getDeck();
    }

    public boolean isLocationNotEmpty() {
        return !TextUtils.isEmpty(getStateroomLocation());
    }

    public String getStateroomLocation() {
        return this.selectedItem.getItemStateroom().getLocation();
    }

    public boolean isDirectAndHasInvoice(int i) {
        return isDirectReservation() && isValidInvoice(i);
    }

    private boolean isValidInvoice(int i) {
        return (this.selectedItem.getGuests()[i].getInvoice() == null || this.selectedItem.getGuests()[i].getInvoice().getCost() == null) ? false : true;
    }

    public String getGuestInvoiceAmount(int i) {
        return this.selectedItem.getGuests()[i].getInvoice().getCost().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getGuests()[i].getInvoice().getCost().getAmount(), getGuestInvoiceCurrency(i));
    }

    public String getGuestInvoiceCurrency(int i) {
        return this.selectedItem.getGuests()[i].getInvoice().getCost().getCurrency() != null ? this.selectedItem.getGuests()[i].getInvoice().getCost().getCurrency() : "";
    }

    public String getInsuranceAmount() {
        return this.selectedItem.getInvoice().getInsurance().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getInsurance().getAmount(), getInsuranceCurrency());
    }

    public boolean hasInsurance() {
        return this.selectedItem.getInvoice().getInsurance() != null && this.selectedItem.isCanViewInsurance();
    }

    public String getInsuranceCurrency() {
        return this.selectedItem.getInvoice().getInsurance().getCurrency() != null ? this.selectedItem.getInvoice().getInsurance().getCurrency() : "";
    }

    public boolean hasGroundTransfer() {
        return this.selectedItem.getInvoice().getGroundTransfer() != null;
    }

    public boolean isDirectAndHasGroundTransferPaid() {
        return isDirectReservation() && this.selectedItem.getInvoice().getGroundTransfer().getPaid() != null;
    }

    public boolean isInDirectAndHasGroundTransferPartiallyDeclined() {
        return isInDirectReservation() && this.selectedItem.getInvoice().getGroundTransfer().isPartiallyDeclined();
    }

    public String getGroundTransferAmount() {
        return this.selectedItem.getInvoice().getGroundTransfer().getPaid().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getGroundTransfer().getPaid().getAmount(), getGroundTransferCurrency());
    }

    public String getGroundTransferCurrency() {
        return this.selectedItem.getInvoice().getGroundTransfer().getPaid().getCurrency() != null ? this.selectedItem.getInvoice().getGroundTransfer().getPaid().getCurrency() : "";
    }

    public boolean hasAirFare() {
        return this.selectedItem.getInvoice().getAirFare() != null && getAirFareBookedGuests() > 0;
    }

    public int getAirFareBookedGuests() {
        return this.selectedItem.getInvoice().getAirFare().getTotalBookedGuests();
    }

    public String getAirFareAmount() {
        return this.selectedItem.getInvoice().getAirFare().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getAirFare().getAmount(), getAirFareCurrency());
    }

    public String getAirFareTaxes() {
        return this.selectedItem.getInvoice().getAirFare().getTaxes() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getAirFare().getTaxes(), getAirFareCurrency());
    }

    public String getAirFareCurrency() {
        return this.selectedItem.getInvoice().getAirFare().getCurrency() != null ? this.selectedItem.getInvoice().getAirFare().getCurrency() : "";
    }

    public boolean hasPrepaidGratuity() {
        return this.selectedItem.getInvoice().getPrepaidGratuity() != null;
    }

    public int getPrepaidGratuityGuestCount() {
        return this.selectedItem.getInvoice().getPrepaidGratuity().getTotalBookedGuests();
    }

    public String getPrepaidGratuityAmount() {
        return this.selectedItem.getInvoice().getPrepaidGratuity().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getPrepaidGratuity().getAmount(), getPrepaidGratuityCurrency());
    }

    public String getPrepaidGratuityCurrency() {
        return this.selectedItem.getInvoice().getPrepaidGratuity().getCurrency() != null ? this.selectedItem.getInvoice().getPrepaidGratuity().getCurrency() : "";
    }

    public boolean hasPreCruiseHotels() {
        return this.selectedItem.getInvoice().getPreCruiseHotels() != null;
    }

    public String getPreCruiseHotelName(int i) {
        return this.selectedItem.getInvoice().getPreCruiseHotels()[i].getName();
    }

    public String getPreCruiseHotelsAmount(int i) {
        return this.selectedItem.getInvoice().getPreCruiseHotels()[i].getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getPreCruiseHotels()[i].getAmount(), getPreCruiseHotelsCurrency(i));
    }

    public String getPreCruiseHotelsCurrency(int i) {
        return this.selectedItem.getInvoice().getPreCruiseHotels()[i].getCurrency() != null ? this.selectedItem.getInvoice().getPreCruiseHotels()[i].getCurrency() : "";
    }

    public boolean hasThemeParkTickets() {
        return this.selectedItem.getInvoice().getThemeParkTickets() != null;
    }

    public String getThemeParkTicketsAmount() {
        return this.selectedItem.getInvoice().getThemeParkTickets().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getThemeParkTickets().getAmount(), getThemeParkTicketsCurrency());
    }

    public String getThemeParkTicketsCurrency() {
        return this.selectedItem.getInvoice().getThemeParkTickets().getCurrency() != null ? this.selectedItem.getInvoice().getThemeParkTickets().getCurrency() : "";
    }

    public boolean hasABDPackage() {
        return this.selectedItem.getInvoice().getAbd() != null;
    }

    public String getABDPackageAmount() {
        return this.selectedItem.getInvoice().getAbd().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getAbd().getAmount(), getABDPackageCurrency());
    }

    public String getABDPackageCurrency() {
        return this.selectedItem.getInvoice().getAbd().getCurrency() != null ? this.selectedItem.getInvoice().getAbd().getCurrency() : "";
    }

    public boolean hasWeddingPackage() {
        return this.selectedItem.getInvoice().getWedding() != null;
    }

    public String getWeddingPackageAmount() {
        return this.selectedItem.getInvoice().getWedding().getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getWedding().getAmount(), getWeddingPackageCurrency());
    }

    public String getWeddingPackageCurrency() {
        return this.selectedItem.getInvoice().getWedding().getCurrency() != null ? this.selectedItem.getInvoice().getWedding().getCurrency() : "";
    }

    public boolean hasPostCruiseHotels() {
        return this.selectedItem.getInvoice().getPostCruiseHotels() != null;
    }

    public String getPostCruiseHotelName(int i) {
        return this.selectedItem.getInvoice().getPostCruiseHotels()[i].getName();
    }

    public String getPostCruiseHotelsAmount(int i) {
        return this.selectedItem.getInvoice().getPostCruiseHotels()[i].getAmount() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getPostCruiseHotels()[i].getAmount(), getPostCruiseHotelsCurrency(i));
    }

    public String getPostCruiseHotelsCurrency(int i) {
        return this.selectedItem.getInvoice().getPostCruiseHotels()[i].getCurrency() != null ? this.selectedItem.getInvoice().getPostCruiseHotels()[i].getCurrency() : "";
    }

    public boolean hasTicketAndHotel() {
        return this.selectedItem.getInvoice().getTicketAndHotel() != null;
    }

    public String getTicketAndHotelTaxes() {
        return this.selectedItem.getInvoice().getTicketAndHotel().getTaxes() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getTicketAndHotel().getTaxes(), getTicketAndHotelCurrency());
    }

    public String getTicketAndHotelCurrency() {
        return this.selectedItem.getInvoice().getTicketAndHotel().getCurrency() != null ? this.selectedItem.getInvoice().getTicketAndHotel().getCurrency() : "";
    }

    private boolean hasInvoiceStateRoom() {
        return this.selectedItem.getInvoice().getInvoiceStateRoom() != null;
    }

    public String getStateRoomTaxesAndFees() {
        return (!hasInvoiceStateRoom() || this.selectedItem.getInvoice().getInvoiceStateRoom().getTaxesAndFees() == null) ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getInvoiceStateRoom().getTaxesAndFees(), getInvoiceStateRoomCurrency());
    }

    public String getInvoiceStateRoomCurrency() {
        return (!hasInvoiceStateRoom() || this.selectedItem.getInvoice().getInvoiceStateRoom().getCurrency() == null) ? "" : this.selectedItem.getInvoice().getInvoiceStateRoom().getCurrency();
    }

    public String getInvoiceStateRoomTotal() {
        return (!hasInvoiceStateRoom() || this.selectedItem.getInvoice().getInvoiceStateRoom().getTotal() == null) ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getInvoiceStateRoom().getTotal(), getInvoiceStateRoomCurrency());
    }

    public int getInvoiceStateRoomVisibility() {
        return hasInvoiceStateRoom() ? 0 : 8;
    }

    public boolean hasAdditionalItems() {
        return this.selectedItem.getInvoice().getAdditionalItems() != null;
    }

    public String getAdditionalItemsAmount() {
        return (!hasAdditionalItems() || this.selectedItem.getInvoice().getAdditionalItems().getAmount() == null) ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getAdditionalItems().getAmount(), getAdditionalItemsCurrency());
    }

    public String getAdditionalItemsCurrency() {
        return this.selectedItem.getInvoice().getAdditionalItems().getCurrency() != null ? this.selectedItem.getInvoice().getAdditionalItems().getCurrency() : "";
    }

    public boolean hasPenality() {
        return this.selectedItem.getInvoice().getPenalty() != null;
    }

    public String getPenalityAmount() {
        return (!hasPenality() || this.selectedItem.getInvoice().getPenalty().getAmount() == null) ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getPenalty().getAmount(), getPenalityCurrency());
    }

    public String getPenalityCurrency() {
        return this.selectedItem.getInvoice().getPenalty().getCurrency() != null ? this.selectedItem.getInvoice().getPenalty().getCurrency() : "";
    }

    public String getBalanceTotal() {
        return this.selectedItem.getInvoice().getBalance().getTotal() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getBalance().getTotal(), getBalanceCurrency());
    }

    public String getBalanceCurrency() {
        return this.selectedItem.getInvoice().getBalance().getCurrency() != null ? this.selectedItem.getInvoice().getBalance().getCurrency() : "";
    }

    public String getBalancePaid() {
        return this.selectedItem.getInvoice().getBalance().getPaid() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getBalance().getPaid(), getBalanceCurrency());
    }

    public String getBalanceDue() {
        return this.selectedItem.getInvoice().getBalance().getDue() == null ? "" : ReservationUtils.currencyFormat(this.selectedItem.getInvoice().getBalance().getDue(), getBalanceCurrency()).replace("-", "");
    }

    public String getBalanceDueNoCurrency() {
        if (this.selectedItem.getInvoice().getBalance().getDue() == null) {
            return "";
        }
        return FORMATTER.format(this.selectedItem.getInvoice().getBalance().getDue());
    }

    public int getBalanceType() {
        if (this.selectedItem.getInvoice().getBalance().getDue() == null) {
            return R.string.empty_string;
        }
        if (this.selectedItem.getInvoice().getBalance().getDue().compareTo(BigDecimal.ZERO) < 0) {
            return R.string.summary_refund_amount;
        }
        return R.string.summary_remaining_balance;
    }

    public int guestTitle() {
        return getGuestSize() == 1 ? R.string.number_guest_count : R.string.number_guests_count;
    }

    public int vppTitle() {
        return getGuestPair()[0].equals("1") ? R.string.text_guest_count : R.string.text_guests_count;
    }

    public int groundTransferTitle() {
        return getGroundTransferPaidValues()[0].equals("1") ? R.string.text_guest_count : R.string.text_guests_count;
    }

    public int airTravelTitle() {
        return getAirFareBookedGuests() == 1 ? R.string.number_guest_count : R.string.number_guests_count;
    }

    public int gratuityTitle() {
        return getPrepaidGratuityGuestCount() == 1 ? R.string.number_guest_count : R.string.number_guests_count;
    }

    public List<Pair<String, String>> getVppData(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] guestPair = getGuestPair();
        if (this.selectedItem.getInvoice().getInsurance().getTotalCoveredGuests() == 0) {
            arrayList.add(new Pair<>(context.getString(guestTitle(), Integer.valueOf(getGuestSize())), context.getString(R.string.declined)));
            return arrayList;
        }
        if (this.selectedItem.getInvoice().getInsurance().isPartiallyDeclined()) {
            arrayList.add(new Pair<>(context.getString(vppTitle(), guestPair[0]), guestPair[1]));
            getVppDataPartiallyDeclined(arrayList, context);
            return arrayList;
        }
        if (this.selectedItem.getInvoice().getInsurance().getTotalCoveredGuests() > 0 && !this.selectedItem.getInvoice().getInsurance().isPartiallyDeclined()) {
            arrayList.add(new Pair<>(context.getString(vppTitle(), guestPair[0]), guestPair[1]));
            return arrayList;
        }
        arrayList.add(new Pair<>(context.getString(vppTitle(), guestPair[0]), guestPair[1]));
        return arrayList;
    }

    private void getVppDataPartiallyDeclined(List<Pair<String, String>> items, Context context) {
        for (int i = 0; i < getGuestSize(); i++) {
            if (this.selectedItem.getGuests()[i].getInvoice().getInsurance().isDeclined()) {
                for (int i2 = 0; i2 < this.profileArray.size(); i2++) {
                    if (this.selectedItem.getGuests()[i].getId().equalsIgnoreCase(this.profileArray.get(i2).getId())) {
                        items.add(new Pair<>(getGuestProfileArray(i)[0], context.getString(R.string.declined)));
                    }
                }
            }
        }
    }

    public List<Pair<String, String>> getGroundTransferData(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] groundTransferPaidValues = getGroundTransferPaidValues();
        if (this.selectedItem.getInvoice().getGroundTransfer().getTotalBookedGuests() == 0) {
            arrayList.add(new Pair<>(context.getString(guestTitle(), 0), context.getString(R.string.empty_string)));
            return arrayList;
        }
        if (this.selectedItem.getInvoice().getGroundTransfer().isPartiallyDeclined()) {
            arrayList.add(new Pair<>(context.getString(groundTransferTitle(), groundTransferPaidValues[0]), groundTransferPaidValues[1]));
            getGroundTransferDataPartiallyDeclined(arrayList, context);
            return arrayList;
        }
        arrayList.add(new Pair<>(context.getString(groundTransferTitle(), groundTransferPaidValues[0]), groundTransferPaidValues[1]));
        return arrayList;
    }

    private void getGroundTransferDataPartiallyDeclined(List<Pair<String, String>> items, Context context) {
        for (int i = 0; i < getGuestSize(); i++) {
            if (this.selectedItem.getGuests()[i].getInvoice().getGroundTransfer().isDeclined()) {
                for (int i2 = 0; i2 < this.profileArray.size(); i2++) {
                    if (this.selectedItem.getGuests()[i].getId().equalsIgnoreCase(this.profileArray.get(i2).getId())) {
                        items.add(new Pair<>(getGuestProfileArray(i)[0], context.getString(R.string.none_selected)));
                    }
                }
            }
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    public List<Pair<String, String>> getAdditionalItems(Context context) {
        ArrayList arrayList = new ArrayList();
        if (hasPreCruiseHotels()) {
            for (int i = 0; i < this.selectedItem.getInvoice().getPreCruiseHotels().length; i++) {
                arrayList.add(new Pair(context.getString(R.string.summary_pre_cruise, getPreCruiseHotelName(i)), getPreCruiseHotelsAmount(i)));
            }
        }
        if (hasThemeParkTickets()) {
            arrayList.add(new Pair(context.getString(R.string.theme_park_ticket), getThemeParkTicketsAmount()));
        }
        if (hasABDPackage()) {
            arrayList.add(new Pair(context.getString(R.string.abd_package, Integer.valueOf(this.selectedItem.getInvoice().getAbd().getTotalBookedGuests())), getABDPackageAmount()));
        }
        if (hasWeddingPackage()) {
            arrayList.add(new Pair(context.getString(R.string.wedding_package), getWeddingPackageAmount()));
        }
        if (hasPostCruiseHotels()) {
            for (int i2 = 0; i2 < this.selectedItem.getInvoice().getPostCruiseHotels().length; i2++) {
                arrayList.add(new Pair(context.getString(R.string.summary_post_cruise, getPostCruiseHotelName(i2)), getPostCruiseHotelsAmount(i2)));
            }
        }
        if (hasTicketAndHotel()) {
            arrayList.add(new Pair(context.getString(R.string.resort_ticket_taxes), getTicketAndHotelTaxes()));
        }
        return arrayList;
    }
}
