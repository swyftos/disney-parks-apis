package un0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class a implements Serializable {
    public a(String str) {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }

    public boolean a(Context context, String str, Bundle bundle) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), "org.altbeacon.beacon.BeaconIntentProcessor"));
        intent.putExtra(str, bundle);
        if (pn0.c.D(context).Y()) {
            sn0.e.a("Callback", "attempting callback via global broadcast intent: %s", intent.getComponent());
            try {
                context.startService(intent);
                return true;
            } catch (Exception e) {
                sn0.e.b("Callback", "Failed attempting to start service: " + intent.getComponent().flattenToString(), e);
            }
        } else {
            sn0.e.a("Callback", "attempting callback via direct method call", new Object[0]);
            new pn0.f().a(context, intent);
        }
        return false;
    }
}
