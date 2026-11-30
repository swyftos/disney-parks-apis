package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.SharedStateResult;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
interface SharedStateCallback {
    void createXDMSharedState(Map<String, Object> map, Event event);

    SharedStateResult getSharedState(String str, Event event);
}
