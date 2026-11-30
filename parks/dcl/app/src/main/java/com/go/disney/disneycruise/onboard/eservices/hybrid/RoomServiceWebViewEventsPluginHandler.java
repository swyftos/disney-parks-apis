package com.go.disney.disneycruise.onboard.eservices.hybrid;

import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;

/* JADX INFO: loaded from: classes5.dex */
public class RoomServiceWebViewEventsPluginHandler implements PageEventsPlugin.PageEventsPluginListener {
    private RoomServiceEventHandler handler;

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String str) {
    }

    public RoomServiceWebViewEventsPluginHandler(RoomServiceEventHandler roomServiceEventHandler) {
        this.handler = roomServiceEventHandler;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String str) {
        RoomServiceEventHandler roomServiceEventHandler = this.handler;
        if (roomServiceEventHandler != null) {
            roomServiceEventHandler.showErrorBanner();
        }
    }
}
