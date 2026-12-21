package com.go.disney.disneycruise.athome.data.primarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import java.math.BigDecimal;
import java.text.ParseException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PaymentCardModel implements PrimaryCardModel {
    private static final int DIRECT_PAID = 111;
    private static final int DIRECT_UNPAID = 110;
    private static final int INVALID = -1;
    private static final int NONDIRECT_PAID = 1011;
    private static final int NONDIRECT_PAID_UNPAID = 1010;
    private AtHomeAnalytics atHomeAnalytics;
    private final String bookingType;
    private int cardStatus;
    private final String currency;
    private final BigDecimal dueBalance;
    private final String dueDate;
    private boolean isClosed;
    private final boolean isModifiable;

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int cardType() {
        return 9;
    }

    public PaymentCardModel(boolean freezeWindow, String bookingType, BigDecimal dueBalance, String dueDate, String currency, boolean isModifiable, AtHomeAnalytics atHomeAnalytics) {
        this.cardStatus = -1;
        this.isClosed = freezeWindow;
        this.bookingType = bookingType;
        this.dueBalance = dueBalance;
        this.dueDate = dueDate;
        this.currency = currency;
        this.isModifiable = isModifiable;
        this.cardStatus = getCardStatus();
        this.atHomeAnalytics = atHomeAnalytics;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getTitle() {
        return this.cardStatus != -1 ? R.string.balance : PrimaryCardModel.EMPTY;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getTitleStatus() {
        int i = this.cardStatus;
        if (i != DIRECT_PAID) {
            if (i == NONDIRECT_PAID_UNPAID) {
                return R.string.balance_due_ta;
            }
            if (i != NONDIRECT_PAID) {
                return PrimaryCardModel.EMPTY;
            }
        }
        return R.string.acknowledged_balance_value;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getDescription() {
        int i = this.cardStatus;
        if (i == DIRECT_UNPAID) {
            return R.string.payment_copy;
        }
        if (i == NONDIRECT_PAID_UNPAID) {
            return R.string.payment_indirect_reservation;
        }
        return PrimaryCardModel.EMPTY;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public boolean isAcknowledged() {
        int i = this.cardStatus;
        return i == DIRECT_PAID || i == NONDIRECT_PAID || i == -1;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public String getDueDate() {
        if (this.cardStatus == DIRECT_UNPAID && this.dueDate != null) {
            try {
                return AtHomeDateUtils.getFormattedDate(this.dueDate) + ".";
            } catch (ParseException e) {
                this.atHomeAnalytics.recordHandledException(e);
                e.printStackTrace();
                return "";
            }
        }
        return "";
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public String getDueBalance() {
        BigDecimal bigDecimal;
        return (this.cardStatus != DIRECT_UNPAID || (bigDecimal = this.dueBalance) == null) ? "" : ReservationUtils.currencyFormat(bigDecimal, this.currency);
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int[] getActionStrings() {
        return this.cardStatus == DIRECT_UNPAID ? new int[]{R.string.payment_button_text} : new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getButtonVisibility() {
        return getActionStrings().length > 0 ? 0 : 8;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getActionStringText() {
        int i = this.cardStatus;
        if (i == DIRECT_UNPAID || i == NONDIRECT_PAID_UNPAID) {
            return R.string.view_summary;
        }
        if (i == DIRECT_PAID || i == NONDIRECT_PAID) {
            return R.string.view;
        }
        return PrimaryCardModel.EMPTY;
    }

    private int getCardStatus() {
        if (Constants.DIRECT_RESERVATION.equalsIgnoreCase(this.bookingType)) {
            BigDecimal bigDecimal = this.dueBalance;
            if (bigDecimal == null) {
                return -1;
            }
            BigDecimal bigDecimal2 = BigDecimal.ZERO;
            if (bigDecimal.compareTo(bigDecimal2) > 0 && this.isModifiable) {
                return DIRECT_UNPAID;
            }
            if (this.dueBalance.compareTo(bigDecimal2) <= 0) {
                return DIRECT_PAID;
            }
            return -1;
        }
        if (Constants.NON_DIRECT.equalsIgnoreCase(this.bookingType)) {
            return !this.isClosed ? NONDIRECT_PAID_UNPAID : NONDIRECT_PAID;
        }
        return -1;
    }
}
