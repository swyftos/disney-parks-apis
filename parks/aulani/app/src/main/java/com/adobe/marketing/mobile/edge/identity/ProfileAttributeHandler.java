package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
interface ProfileAttributeHandler {
    Map<String, Object> collectFromEvent(Event event);

    Map<String, Object> collectFromStorage();

    String getAttributeKey();
}
