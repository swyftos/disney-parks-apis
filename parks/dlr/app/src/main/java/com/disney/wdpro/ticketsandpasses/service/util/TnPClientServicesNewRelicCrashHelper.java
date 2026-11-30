package com.disney.wdpro.ticketsandpasses.service.util;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.google.common.base.y;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Singleton
public class TnPClientServicesNewRelicCrashHelper {
    private o crashHelper;

    @Inject
    public TnPClientServicesNewRelicCrashHelper(o oVar) {
        this.crashHelper = oVar;
    }

    public void trackTimedActionEnd(String str) {
        this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, str);
    }

    public void trackTimedActionStart(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put(TicketAndPassesServiceConstants.ANALYTICS_FLOW, str3);
        map.put(TicketAndPassesServiceConstants.ANALYTICS_ENDPOINT, str);
        this.crashHelper.trackTimedActionStart(str2, map);
    }

    public void trackTimedActionUpdate(String str, int i, List<String> list, String str2) {
        HashMap map = new HashMap();
        map.put(TicketAndPassesServiceConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(i));
        if (list != null && !list.isEmpty()) {
            map.put(TicketAndPassesServiceConstants.ANALYTICS_CONVERSATION_ID, list.get(0));
        }
        if (!y.b(str2)) {
            map.put(TicketAndPassesServiceConstants.ANALYTICS_NUMBER_OF_TICKETS, str2);
        }
        this.crashHelper.trackTimedActionUpdate(str, map);
    }
}
