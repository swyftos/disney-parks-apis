package com.google.ar.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: InstallServiceImpl.java */
/* JADX INFO: loaded from: classes6.dex */
final class ac extends BroadcastReceiver {
    final /* synthetic */ v a;

    ac(v vVar) {
        this.a = vVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Bundle extras = intent.getExtras();
        if ("com.google.android.play.core.install.ACTION_INSTALL_STATUS".equals(action) && extras != null && extras.containsKey("install.status")) {
            int i = extras.getInt("install.status");
            if (i == 1 || i == 2 || i == 3) {
                this.a.a(w.ACCEPTED);
            } else if (i == 4) {
                this.a.a(w.COMPLETED);
            } else {
                if (i != 6) {
                    return;
                }
                this.a.a(w.CANCELLED);
            }
        }
    }
}
