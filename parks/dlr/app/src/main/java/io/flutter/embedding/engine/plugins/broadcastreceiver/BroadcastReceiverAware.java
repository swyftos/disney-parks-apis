package io.flutter.embedding.engine.plugins.broadcastreceiver;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface BroadcastReceiverAware {
    void onAttachedToBroadcastReceiver(BroadcastReceiverPluginBinding broadcastReceiverPluginBinding);

    void onDetachedFromBroadcastReceiver();
}
