package org.altbeacon.beacon.startup;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import org.altbeacon.beacon.service.b;
import pn0.c;
import sn0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class StartupBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        e.a("StartupBroadcastReceiver", "onReceive called in startup broadcast receiver", new Object[0]);
        c cVarD = c.D(context.getApplicationContext());
        if (!cVarD.R() && !cVarD.O()) {
            cVarD.E();
            e.a("StartupBroadcastReceiver", "No consumers are bound.  Ignoring broadcast receiver.", new Object[0]);
            return;
        }
        int intExtra = intent.getIntExtra("android.bluetooth.le.extra.CALLBACK_TYPE", -1);
        if (intExtra == -1) {
            if (intent.getBooleanExtra("wakeup", false)) {
                e.a("StartupBroadcastReceiver", "got wake up intent", new Object[0]);
                return;
            } else {
                e.a("StartupBroadcastReceiver", "Already started.  Ignoring intent: %s of type: %s", intent, intent.getStringExtra("wakeup"));
                return;
            }
        }
        e.a("StartupBroadcastReceiver", "Passive background scan callback type: " + intExtra, new Object[0]);
        e.a("StartupBroadcastReceiver", "got Android background scan via intent", new Object[0]);
        int intExtra2 = intent.getIntExtra("android.bluetooth.le.extra.ERROR_CODE", -1);
        if (intExtra2 != -1) {
            e.h("StartupBroadcastReceiver", "Passive background scan failed.  Code; " + intExtra2, new Object[0]);
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT");
        cVarD.E();
        if (cVarD.O()) {
            b.g().i(context, parcelableArrayListExtra);
        }
    }
}
