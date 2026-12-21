package com.adobe.marketing.mobile.assurance.internal;

import com.adobe.marketing.mobile.services.Log;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class AssurancePluginManager {
    private static final String LOG_TAG = "AssurancePluginManager";
    private final ConcurrentHashMap<String, ConcurrentLinkedQueue<AssurancePlugin>> plugins;
    private final AssuranceSession session;

    AssurancePluginManager(AssuranceSession assuranceSession) {
        this(assuranceSession, new ConcurrentHashMap());
    }

    AssurancePluginManager(AssuranceSession assuranceSession, ConcurrentHashMap<String, ConcurrentLinkedQueue<AssurancePlugin>> concurrentHashMap) {
        this.session = assuranceSession;
        this.plugins = concurrentHashMap;
    }

    void addPlugin(AssurancePlugin assurancePlugin) {
        if (assurancePlugin == null) {
            return;
        }
        String vendor = assurancePlugin.getVendor();
        ConcurrentLinkedQueue<AssurancePlugin> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        ConcurrentLinkedQueue<AssurancePlugin> concurrentLinkedQueuePutIfAbsent = this.plugins.putIfAbsent(vendor, concurrentLinkedQueue);
        if (concurrentLinkedQueuePutIfAbsent == null) {
            concurrentLinkedQueue.add(assurancePlugin);
        } else {
            concurrentLinkedQueuePutIfAbsent.add(assurancePlugin);
        }
        assurancePlugin.onRegistered(this.session);
    }

    void onAssuranceEvent(AssuranceEvent assuranceEvent) {
        ConcurrentLinkedQueue<AssurancePlugin> concurrentLinkedQueue = this.plugins.get(assuranceEvent.getVendor());
        if (concurrentLinkedQueue == null) {
            Log.debug("Assurance", LOG_TAG, String.format("There are no plugins registered to handle incoming Assurance event with vendor : %s", assuranceEvent.getVendor()), new Object[0]);
            return;
        }
        for (AssurancePlugin assurancePlugin : concurrentLinkedQueue) {
            String controlType = assurancePlugin.getControlType();
            if (controlType != null && !controlType.isEmpty() && !controlType.equals("none") && (controlType.equals(AssuranceConstants.ControlType.WILDCARD) || controlType.equals(assuranceEvent.getControlType()))) {
                assurancePlugin.onEventReceived(assuranceEvent);
            }
        }
    }

    void onSessionConnected() {
        Iterator<ConcurrentLinkedQueue<AssurancePlugin>> it = this.plugins.values().iterator();
        while (it.hasNext()) {
            Iterator<AssurancePlugin> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().onSessionConnected();
            }
        }
    }

    void onSessionTerminated() {
        Iterator<ConcurrentLinkedQueue<AssurancePlugin>> it = this.plugins.values().iterator();
        while (it.hasNext()) {
            Iterator<AssurancePlugin> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().onSessionTerminated();
            }
        }
    }

    void onSessionDisconnected(int i) {
        Iterator<ConcurrentLinkedQueue<AssurancePlugin>> it = this.plugins.values().iterator();
        while (it.hasNext()) {
            Iterator<AssurancePlugin> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().onSessionDisconnected(i);
            }
        }
    }
}
