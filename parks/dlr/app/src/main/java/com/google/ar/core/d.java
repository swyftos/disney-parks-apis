package com.google.ar.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
final class d extends BroadcastReceiver {
    final /* synthetic */ m0 a;

    d(m0 m0Var) {
        this.a = m0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Bundle extras = intent.getExtras();
        if ("com.google.android.play.core.install.ACTION_INSTALL_STATUS".equals(action) && extras != null && extras.containsKey("install.status")) {
            int i = extras.getInt("install.status");
            if (i == 1 || i == 2 || i == 3) {
                this.a.a(n0.ACCEPTED);
            } else if (i == 4) {
                this.a.a(n0.COMPLETED);
            } else {
                if (i != 6) {
                    return;
                }
                this.a.a(n0.CANCELLED);
            }
        }
    }
}
