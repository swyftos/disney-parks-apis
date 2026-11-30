package com.disney.wdpro.opp.dine.data.services.order.wrapper;

import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.venuenext.vncore.error.VNError;
import com.venuenext.vncore.error.VNErrorCode;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class VNErrorWrapper implements Serializable {
    private static final long serialVersionUID = 1;
    private final String customErrorMessage;
    private final int errorCode;
    private final VNError vnError;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$venuenext$vncore$error$VNErrorCode;

        static {
            int[] iArr = new int[VNErrorCode.values().length];
            $SwitchMap$com$venuenext$vncore$error$VNErrorCode = iArr;
            try {
                iArr[VNErrorCode.Cart2ValidationError_AlcoholLimit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.Cart2ValidationError_FulfillmentTime.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.Cart2ValidationError_AlcoholWarning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.Cart2ValidationError_InvalidQuantity.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.Cart2ValidationError_InvalidSelection.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.Cart2ValidationError_MaxOrderAmount.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.Cart2ValidationError_OrdersDisabled.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.DisneyErrorCode_InitializeFailed.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.DisneyErrorCode_InvalidEnvironment.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.DisneyErrorCode_InvalidOrganization.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.DisneyErrorCode_CartNotInitialized.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$venuenext$vncore$error$VNErrorCode[VNErrorCode.DisneyErrorCode_RequestFailed.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public VNErrorWrapper(VNError vNError) {
        this.vnError = vNError;
        this.customErrorMessage = vNError.getDescription();
        this.errorCode = mapVnErrorCode(vNError.getCode());
    }

    public static boolean isVNAlcoholWarning(VNError vNError) {
        return (vNError == null || vNError.getCode() == null || vNError.getCode() != VNErrorCode.Cart2ValidationError_AlcoholWarning) ? false : true;
    }

    public static int mapVnErrorCode(VNErrorCode vNErrorCode) {
        if (vNErrorCode == null) {
            return -1;
        }
        switch (AnonymousClass1.$SwitchMap$com$venuenext$vncore$error$VNErrorCode[vNErrorCode.ordinal()]) {
            case 1:
                return OppErrorCodes.CART_VAL_ERR_ALCOHOL_LIMIT;
            case 2:
                return OppErrorCodes.CART_VAL_ERR_FULFILLMENT_TIME;
            case 3:
                return OppErrorCodes.CART_VAL_ERR_ALCOHOL_WARNING;
            case 4:
                return OppErrorCodes.CART_VAL_ERR_INVALID_QTY;
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return OppErrorCodes.CART_VAL_ERR_INVALID_SELECTION;
            case OppOrderState.CANCELLED /* 6 */:
                return OppErrorCodes.CART_VAL_ERR_MAX_ORDER_AMT;
            case OppOrderState.REFUNDED /* 7 */:
                return OppErrorCodes.CART_VAL_ERR_ORDERS_DISABLED;
            case 8:
                return OppErrorCodes.DISNEY_ERR_CODE_INIT_FAILED;
            case OppOrderState.REFUND_FAILED /* 9 */:
                return OppErrorCodes.DISNEY_ERR_CODE_INVALID_ENV;
            case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                return OppErrorCodes.DISNEY_ERR_CODE_INVALID_ORG;
            case OppOrderState.NOT_COLLECTED /* 11 */:
                return OppErrorCodes.DISNEY_ERR_CODE_CART_NOT_INITIALIZED;
            case 12:
                return OppErrorCodes.DISNEY_ERR_CODE_REQUEST_FAILED;
            default:
                return -1;
        }
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        VNError vNError = this.vnError;
        return vNError != null ? vNError.getDescription() : this.customErrorMessage;
    }

    public Throwable getThrowable() {
        VNError vNError = this.vnError;
        if (vNError != null) {
            return vNError.fillInStackTrace();
        }
        return null;
    }

    public VNErrorWrapper(String str) {
        this.customErrorMessage = str;
        this.vnError = null;
        this.errorCode = -1;
    }
}
