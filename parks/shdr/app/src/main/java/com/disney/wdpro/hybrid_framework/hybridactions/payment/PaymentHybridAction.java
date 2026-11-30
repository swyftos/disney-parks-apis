package com.disney.wdpro.hybrid_framework.hybridactions.payment;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentHybridAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        try {
            HybridPaymentModel hybridPaymentModel = (HybridPaymentModel) new Gson().fromJson(str, HybridPaymentModel.class);
            hybridListener.addToFunctions(HybridActionConstants.ACTION_PAY, callBackFunction);
            hybridListener.navigateToPayPage(hybridPaymentModel);
        } catch (JsonSyntaxException e) {
            ExceptionHandler.normal(e).handleException();
        } catch (IllegalStateException e2) {
            ExceptionHandler.normal(e2).handleException();
        }
    }
}
