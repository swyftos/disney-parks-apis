package io.flutter.embedding.engine.plugins.broadcastreceiver;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface BroadcastReceiverAware {
    void onAttachedToBroadcastReceiver(BroadcastReceiverPluginBinding broadcastReceiverPluginBinding);

    void onDetachedFromBroadcastReceiver();
}
