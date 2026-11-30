package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentResult;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BasePaymentResultModel implements Serializable {
    protected static final String PARAM_RESULT = "result";
    protected static final String PARAM_RESULT_STATUS = "resultStatus";
    private static final long serialVersionUID = 1;
    protected String result;
    protected String resultStatus;

    public PaymentResult getResult(boolean z) {
        return z ? PaymentResult.SUCCESS : PaymentResult.FAIL;
    }

    public String getResult() {
        return this.result;
    }

    public String getResultStatus() {
        return this.resultStatus;
    }

    public abstract PaymentResult isStatusSuccessful();
}
