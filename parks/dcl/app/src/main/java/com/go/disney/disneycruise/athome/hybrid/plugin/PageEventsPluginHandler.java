package com.go.disney.disneycruise.athome.hybrid.plugin;

import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;

/* JADX INFO: loaded from: classes5.dex */
public class PageEventsPluginHandler implements PageEventsPlugin.PageEventsPluginListener {
    private DCLEventHandler handler;

    public PageEventsPluginHandler(DCLEventHandler handler) {
        this.handler = handler;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String commandParameters) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.showProgressDialog(false);
            this.handler.safeFinish();
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String commandParameters) {
        DCLEventHandler dCLEventHandler = this.handler;
        if (dCLEventHandler != null) {
            dCLEventHandler.handleErrorFlow("", commandParameters, null, "");
        }
    }
}
