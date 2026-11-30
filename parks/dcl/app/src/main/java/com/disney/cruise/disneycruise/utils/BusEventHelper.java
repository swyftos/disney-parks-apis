package com.disney.cruise.disneycruise.utils;

import com.squareup.otto.Bus;
import com.squareup.otto.ThreadEnforcer;

/* JADX INFO: loaded from: classes3.dex */
public class BusEventHelper {
    public static Bus eventBus;

    public static Bus getInstance() {
        if (eventBus == null) {
            eventBus = new Bus(ThreadEnforcer.MAIN);
        }
        return eventBus;
    }
}
