package com.disney.cruise.disneycruise.utils;

import com.squareup.otto.Bus;
import com.squareup.otto.ThreadEnforcer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class BusEventHelper {
    public static Bus eventBus;

    public static Bus getInstance() {
        if (eventBus == null) {
            eventBus = new Bus(ThreadEnforcer.MAIN);
        }
        return eventBus;
    }
}
