package io.flutter.embedding.engine.plugins.broadcastreceiver;

import android.content.BroadcastReceiver;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface BroadcastReceiverControlSurface {
    void attachToBroadcastReceiver(BroadcastReceiver broadcastReceiver, u uVar);

    void detachFromBroadcastReceiver();
}
