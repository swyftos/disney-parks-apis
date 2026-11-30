package com.disney.wdpro.hybrid_framework.hybridactions.payment;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ProductInfoAction implements HybridAction {
    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        ProductInfoModel productInfoModel = (ProductInfoModel) new Gson().fromJson(str, ProductInfoModel.class);
        if (productInfoModel != null) {
            hybridListener.setProductInfo(productInfoModel);
        }
        callBackFunction.onCallBack(new Gson().toJson(HybridResponse.constructDefaultSuccessResponse()));
    }
}
