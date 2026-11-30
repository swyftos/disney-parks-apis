package com.disney.wdpro.ticketcommerce.ui.launcher;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.ticketcommerce.ui.activities.TicketSalesActivity;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCommerceLauncher {
    private final Context context;
    private boolean screenshotEnabled = false;

    public TicketCommerceLauncher(Context context) {
        this.context = context;
    }

    public Intent buildTicketCommerceIntent(String str, String str2) {
        return TicketSalesActivity.createIntent(this.context, str, str2, isScreenshotEnabled());
    }

    public boolean isScreenshotEnabled() {
        return this.screenshotEnabled;
    }

    public TicketCommerceLauncher setScreenshotEnabled(boolean z) {
        this.screenshotEnabled = z;
        return this;
    }
}
