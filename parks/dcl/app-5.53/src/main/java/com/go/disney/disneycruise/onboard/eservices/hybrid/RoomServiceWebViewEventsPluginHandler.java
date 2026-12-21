package com.go.disney.disneycruise.onboard.eservices.hybrid;

import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceWebViewEventsPluginHandler implements PageEventsPlugin.PageEventsPluginListener {
    private RoomServiceEventHandler handler;

    public void didReceiveClose(String str) {
    }

    public RoomServiceWebViewEventsPluginHandler(RoomServiceEventHandler roomServiceEventHandler) {
        this.handler = roomServiceEventHandler;
    }

    public void didReceiveError(String str) {
        RoomServiceEventHandler roomServiceEventHandler = this.handler;
        if (roomServiceEventHandler != null) {
            roomServiceEventHandler.showErrorBanner();
        }
    }
}
