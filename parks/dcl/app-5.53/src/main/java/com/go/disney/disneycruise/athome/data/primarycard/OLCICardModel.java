package com.go.disney.disneycruise.athome.data.primarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel;
import com.go.disney.disneycruise.athome.model.reservation.OlciResStatus;
import com.go.disney.disneycruise.athome.model.reservation.OnlineCheckIn;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.text.ParseException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class OLCICardModel implements PrimaryCardModel {
    private static final String EMPTY_STRING = "";
    private AtHomeAnalytics atHomeAnalytics;
    private OlciCardStatus cardStatus;
    private final OnlineCheckIn checkIn;
    private boolean isOlciUKEnabled;

    public enum OlciCardStatus {
        INVALID,
        OLCI_DISABLED_TEMPORALLY,
        NOT_STARTED_NOT_ALLOWED,
        NOT_STARTED_ALLOWED,
        ACTION_NEEDED_NOT_ALLOWED,
        ACTION_NEEDED_ALLOWED,
        PENDING_NOT_ALLOWED,
        PENDING_ALLOWED,
        COMPLETE_NOT_ALLOWED,
        COMPLETE_ALLOWED,
        ON_HOLD
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int cardType() {
        return 11;
    }

    public OLCICardModel(OnlineCheckIn checkIn, String reason, boolean isOlciEnabled, AtHomeAnalytics atHomeAnalytics, boolean isOlciUKEnabled) {
        this.checkIn = checkIn;
        this.cardStatus = estimateCurrentStatus(reason, isOlciEnabled);
        this.atHomeAnalytics = atHomeAnalytics;
        this.isOlciUKEnabled = isOlciUKEnabled;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getTitle() {
        return R.string.my_online_check_in;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getTitleStatus() {
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[this.cardStatus.ordinal()];
        if (i == 1 || i == 2) {
            return R.string.completed;
        }
        return PrimaryCardModel.EMPTY;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getDescription() {
        switch (AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[this.cardStatus.ordinal()]) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return this.isOlciUKEnabled ? R.string.olci_make_boarding_uk_ship_breeze : R.string.olci_make_boarding_ship_breeze;
            case 10:
                return R.string.olci_disabled_temporally;
            default:
                return PrimaryCardModel.EMPTY;
        }
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public boolean isAcknowledged() {
        OlciCardStatus olciCardStatus = this.cardStatus;
        return olciCardStatus == OlciCardStatus.COMPLETE_NOT_ALLOWED || olciCardStatus == OlciCardStatus.COMPLETE_ALLOWED;
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int[] getActionStrings() {
        switch (AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[this.cardStatus.ordinal()]) {
            case 2:
                return new int[]{R.string.edit};
            case 3:
            default:
                return new int[0];
            case 4:
                return new int[]{R.string.check_in_button_text};
            case 5:
            case 6:
                return new int[]{R.string.continue_check_in_button_text};
            case 7:
            case 8:
                return new int[]{R.string.pending_review_button_text};
        }
    }

    @Override // com.go.disney.disneycruise.athome.model.primarycard.PrimaryCardModel
    public int getButtonVisibility() {
        return getActionStrings().length > 0 ? 0 : 8;
    }

    public boolean isButtonEnabled() {
        OlciCardStatus olciCardStatus = this.cardStatus;
        return (olciCardStatus == OlciCardStatus.ACTION_NEEDED_NOT_ALLOWED || olciCardStatus == OlciCardStatus.PENDING_NOT_ALLOWED) ? false : true;
    }

    public int getEndDateTextVisibility() {
        return this.cardStatus != OlciCardStatus.OLCI_DISABLED_TEMPORALLY ? 0 : 8;
    }

    public String getEndDate() {
        if (this.cardStatus != OlciCardStatus.OLCI_DISABLED_TEMPORALLY) {
            try {
                return AtHomeDateUtils.getFormattedDate(this.checkIn.getEndDate());
            } catch (ParseException e) {
                this.atHomeAnalytics.recordHandledException(e);
                return "";
            }
        }
        return "";
    }

    public String getStartDate() {
        if (this.cardStatus != OlciCardStatus.OLCI_DISABLED_TEMPORALLY) {
            try {
                return AtHomeDateUtils.getFormattedDate(this.checkIn.getStartDate());
            } catch (ParseException e) {
                this.atHomeAnalytics.recordHandledException(e);
                return "";
            }
        }
        return "";
    }

    public OlciCardStatus getStatus() {
        return this.cardStatus;
    }

    private OlciCardStatus estimateCurrentStatus(String reason, boolean isOlciEnabled) {
        OlciCardStatus olciCardStatus = OlciCardStatus.INVALID;
        if (!isOlciEnabled) {
            return OlciCardStatus.OLCI_DISABLED_TEMPORALLY;
        }
        if (this.checkIn.getOlciResStatus() != null) {
            return evaluateCheckIn(this.checkIn, Constants.REQUIRES_PAYMENT.equalsIgnoreCase(reason) || Constants.REQUIRES_PAYMENT_AND_TOO_EARLY_TO_BOOK.equalsIgnoreCase(reason));
        }
        return olciCardStatus;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.data.primarycard.OLCICardModel$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus;
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus;

        static {
            int[] iArr = new int[OlciResStatus.values().length];
            $SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus = iArr;
            try {
                iArr[OlciResStatus.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus[OlciResStatus.ACTION_NEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus[OlciResStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus[OlciResStatus.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus[OlciResStatus.ON_HOLD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[OlciCardStatus.values().length];
            $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus = iArr2;
            try {
                iArr2[OlciCardStatus.COMPLETE_NOT_ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.COMPLETE_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.NOT_STARTED_NOT_ALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.NOT_STARTED_ALLOWED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.ACTION_NEEDED_NOT_ALLOWED.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.ACTION_NEEDED_ALLOWED.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.PENDING_NOT_ALLOWED.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.PENDING_ALLOWED.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.INVALID.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$athome$data$primarycard$OLCICardModel$OlciCardStatus[OlciCardStatus.OLCI_DISABLED_TEMPORALLY.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    private OlciCardStatus evaluateCheckIn(OnlineCheckIn checkIn, boolean isABlockedReason) {
        boolean z = checkIn.isAllowed().booleanValue() && !isABlockedReason;
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$athome$model$reservation$OlciResStatus[checkIn.getOlciResStatus().ordinal()];
        if (i == 1) {
            if (z) {
                return OlciCardStatus.NOT_STARTED_ALLOWED;
            }
            return OlciCardStatus.NOT_STARTED_NOT_ALLOWED;
        }
        if (i == 2) {
            if (z) {
                return OlciCardStatus.ACTION_NEEDED_ALLOWED;
            }
            return OlciCardStatus.ACTION_NEEDED_NOT_ALLOWED;
        }
        if (i == 3) {
            if (z) {
                return OlciCardStatus.PENDING_ALLOWED;
            }
            return OlciCardStatus.PENDING_NOT_ALLOWED;
        }
        if (i == 4) {
            return (z && checkIn.getCanModifyOlci()) ? OlciCardStatus.COMPLETE_ALLOWED : OlciCardStatus.COMPLETE_NOT_ALLOWED;
        }
        if (i == 5) {
            return OlciCardStatus.ON_HOLD;
        }
        return OlciCardStatus.INVALID;
    }
}
