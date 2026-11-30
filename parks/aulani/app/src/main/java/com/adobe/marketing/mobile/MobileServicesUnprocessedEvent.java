package com.adobe.marketing.mobile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesUnprocessedEvent {
    private ExtensionApi api;
    private Event event;
    private List<String> hardStateDependencies;
    private List<String> softStateDependencies;

    MobileServicesUnprocessedEvent(ExtensionApi extensionApi, Event event, List<String> list, List<String> list2) {
        this.event = event;
        this.api = extensionApi;
        this.hardStateDependencies = list != null ? new ArrayList(list) : new ArrayList();
        this.softStateDependencies = list2 != null ? new ArrayList(list2) : new ArrayList();
    }

    Event getEvent() {
        return this.event;
    }

    Map<String, EventData> getSharedState() {
        HashMap map = new HashMap();
        for (String str : this.hardStateDependencies) {
            EventData sharedEventState = this.api.getSharedEventState(str, this.event);
            if (sharedEventState == EventHub.SHARED_STATE_PENDING) {
                Log.debug("Mobile Services Extension", "Couldn't retrieve shared state for %s, it was pending", new Object[]{str});
                return null;
            }
            map.put(str, new EventData(sharedEventState));
        }
        for (String str2 : this.softStateDependencies) {
            EventData sharedEventState2 = this.api.getSharedEventState(str2, this.event);
            if (sharedEventState2 == EventHub.SHARED_STATE_PENDING || sharedEventState2 == null) {
                Log.debug("Mobile Services Extension", "Couldn't retrieve shared state for %s, it was pending", new Object[]{str2});
            } else {
                map.put(str2, new EventData(sharedEventState2));
            }
        }
        return map;
    }

    boolean isReadyToProcess() {
        for (String str : this.hardStateDependencies) {
            if (this.api.getSharedEventState(str, this.event) == EventHub.SHARED_STATE_PENDING) {
                Log.debug("Mobile Services Extension", "Couldn't retrieve shared state for %s, it was pending", new Object[]{str});
                return false;
            }
        }
        return true;
    }
}
