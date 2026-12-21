package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PageEventsPluginHandler implements PageEventsPlugin.PageEventsPluginListener {
    private DCLEventHandler handler;

    public PageEventsPluginHandler(DCLEventHandler handler) {
        this.handler = handler;
    }

    public void didReceiveClose(String commandParameters) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.showProgressDialog(false);
            this.handler.safeFinish();
        }
    }

    public void didReceiveError(String commandParameters) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.handleErrorFlow("", commandParameters, null, "");
        }
    }
}
