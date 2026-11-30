package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.LanguageResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LanguageHybridAction implements HybridAction {
    private static final String LOCAL_CN_LANGUAGE = "zh";
    private static final String LOCAL_US_LANGUAGE = "en";

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        LanguageResponse languageResponse = new LanguageResponse();
        languageResponse.setLanguage(Locale.getDefault().getLanguage().toLowerCase().contains("zh") ? "zh" : "en");
        callBackFunction.onCallBack(new Gson().toJson(languageResponse));
    }
}
