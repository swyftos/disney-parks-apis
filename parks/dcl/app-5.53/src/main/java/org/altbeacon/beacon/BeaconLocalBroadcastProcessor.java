package org.altbeacon.beacon;

import android.content.Context;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BeaconLocalBroadcastProcessor {
    private static BeaconLocalBroadcastProcessor mInstance;
    private Context mContext;
    int registerCallCount = 0;

    public static synchronized BeaconLocalBroadcastProcessor getInstance(Context context) {
        try {
            if (mInstance == null) {
                mInstance = new BeaconLocalBroadcastProcessor(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    private BeaconLocalBroadcastProcessor() {
    }

    private BeaconLocalBroadcastProcessor(Context context) {
        this.mContext = context;
    }

    public void register() {
        this.registerCallCount++;
        LogManager.d("BeaconLocalBroadcastProcessor", "Register calls: global=" + this.registerCallCount, new Object[0]);
        unregister();
    }

    public void unregister() {
        this.registerCallCount--;
    }
}
