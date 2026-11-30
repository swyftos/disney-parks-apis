package com.disney.wdpro.analytics;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Target;
import com.adobe.marketing.mobile.TargetOrder;
import com.adobe.marketing.mobile.TargetParameters;
import com.adobe.marketing.mobile.TargetProduct;
import com.adobe.marketing.mobile.TargetRequest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Singleton
public class AdobeABTestingHelper implements ABTestingHelper {
    private Map<String, String> defaultParameters = new HashMap();

    @Override // com.disney.wdpro.analytics.ABTestingHelper
    public void init(boolean z) {
        this.defaultParameters.put("mboxHost", z ? AnalyticsConstants.CONFIG_PROD : "QA");
    }

    @Override // com.disney.wdpro.analytics.ABTestingHelper
    public void executeRequest(String str, String str2, Map<String, String> map, final ABTestingHelper.ABTestingCallback aBTestingCallback) {
        map.putAll(this.defaultParameters);
        TargetParameters targetParametersBuild = new TargetParameters.Builder().parameters(map).build();
        Objects.requireNonNull(aBTestingCallback);
        Target.retrieveLocationContent(Collections.singletonList(new TargetRequest(str, targetParametersBuild, str2, new AdobeCallback() { // from class: com.disney.wdpro.analytics.AdobeABTestingHelper$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                aBTestingCallback.processResponse((String) obj);
            }
        })), new TargetParameters.Builder().build());
    }

    @Override // com.disney.wdpro.analytics.ABTestingHelper
    public void createOrderConfirmRequest(final OrderConfirmRequestData orderConfirmRequestData) {
        TargetParameters targetParametersBuild = new TargetParameters.Builder().order(new TargetOrder(orderConfirmRequestData.getOrderId(), orderConfirmRequestData.getOrderTotal(), orderConfirmRequestData.getPurchasedIds())).parameters(orderConfirmRequestData.getParameters()).product(new TargetProduct(orderConfirmRequestData.getProductId(), orderConfirmRequestData.getProductCategoryId())).profileParameters(orderConfirmRequestData.getProfileParameters()).build();
        Target.retrieveLocationContent(Collections.singletonList(new TargetRequest(orderConfirmRequestData.getName(), targetParametersBuild, orderConfirmRequestData.getDefaultContent(), new AdobeCallback() { // from class: com.disney.wdpro.analytics.AdobeABTestingHelper$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                orderConfirmRequestData.getResult().processResponse((String) obj);
            }
        })), targetParametersBuild);
    }
}
