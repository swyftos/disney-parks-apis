package Lb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: Callback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class a implements Serializable {
    public a(String str) {
    }

    public boolean a(Context context, String str, Bundle bundle) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), "org.altbeacon.beacon.BeaconIntentProcessor"));
        intent.putExtra(str, bundle);
        if (BeaconManager.E(context).X()) {
            Jb.d.a("Callback", "attempting callback via global broadcast intent: %s", intent.getComponent());
            try {
                context.startService(intent);
                return true;
            } catch (Exception e10) {
                Jb.d.b("Callback", "Failed attempting to start service: " + intent.getComponent().flattenToString(), e10);
            }
        } else {
            Jb.d.a("Callback", "attempting callback via direct method call", new Object[0]);
            new org.altbeacon.beacon.d().a(context, intent);
        }
        return false;
    }
}
