package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentResult;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AlipayPaymentResultModel extends BasePaymentResultModel {
    public static final String ALIPAY_PAYMENT_IN_PROGRESS_CODE = "8000";
    public static final String ALIPAY_PAYMENT_RESULT_SUCCESS_CODE = "9000";
    private static final String PARAM_MEMORY = "memo";
    private static final long serialVersionUID = 1;
    private String memo;

    public AlipayPaymentResultModel(Map<String, String> map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            if ("resultStatus".equals(str)) {
                this.resultStatus = map.get(str);
            } else if ("result".equals(str)) {
                this.result = map.get(str);
            } else if (PARAM_MEMORY.equals(str)) {
                this.memo = map.get(str);
            }
        }
    }

    public String getMemo() {
        return this.memo;
    }

    @Override // com.disney.wdpro.payment_ui_lib.model.BasePaymentResultModel
    public PaymentResult isStatusSuccessful() {
        return getResult(getResultStatus().equals("9000") || getResultStatus().equals("8000"));
    }

    public String toString() {
        return String.format("resultStatus={%s};memo={%s};result={%s}", this.resultStatus, this.memo, this.result);
    }
}
