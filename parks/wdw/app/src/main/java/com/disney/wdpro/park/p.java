package com.disney.wdpro.park;

import android.content.Context;
import android.os.Bundle;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes22.dex */
public class p implements l60.i.b {
    public static final String DB_RESET_TAG = "DB_RESET";
    private static final String LOG_MESSAGE = "Silent notification for corruption recovery received, recreating defined databases";
    private im0.a<com.disney.wdpro.dash.couchbase.m> dbManager;

    @Inject
    public p(im0.a<com.disney.wdpro.dash.couchbase.m> aVar) {
        this.dbManager = aVar;
    }

    public void respondToSilentNotification(Context context, Bundle bundle) {
        ((com.disney.wdpro.dash.couchbase.m) this.dbManager.get()).c();
    }
}
