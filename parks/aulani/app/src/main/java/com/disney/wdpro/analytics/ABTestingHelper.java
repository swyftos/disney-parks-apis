package com.disney.wdpro.analytics;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ABTestingHelper {

    public interface ABTestingCallback {
        void processResponse(String str);
    }

    void createOrderConfirmRequest(OrderConfirmRequestData orderConfirmRequestData);

    void executeRequest(String str, String str2, Map<String, String> map, ABTestingCallback aBTestingCallback);

    void init(boolean z);
}
