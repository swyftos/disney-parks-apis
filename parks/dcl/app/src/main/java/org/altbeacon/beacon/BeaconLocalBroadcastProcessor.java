package org.altbeacon.beacon;

import android.content.Context;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: classes7.dex */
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
