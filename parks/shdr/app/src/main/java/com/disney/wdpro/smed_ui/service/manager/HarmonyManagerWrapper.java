package com.disney.wdpro.smed_ui.service.manager;

import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.remoteconfig.ResponseEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class HarmonyManagerWrapper<Event extends ResponseEvent, Payload> {
    private final Class<Event> eventClass;
    private final HttpExecutor<Event> httpExecutor;

    public interface HttpExecutor<Payload> {
        Payload execute() throws Exception;
    }

    public HarmonyManagerWrapper(Class<Event> cls, HttpExecutor<Event> httpExecutor) {
        this.eventClass = cls;
        this.httpExecutor = httpExecutor;
    }

    public Event execute() {
        Event event = null;
        try {
            Event eventNewInstance = this.eventClass.newInstance();
            try {
                eventNewInstance.setResult(this.httpExecutor.execute());
                return eventNewInstance;
            } catch (Exception e) {
                e = e;
                event = eventNewInstance;
                ExceptionHandler.normal(e).handleException();
                if (event != null) {
                    event.setException(e);
                    event.setResult(false);
                }
                return event;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
