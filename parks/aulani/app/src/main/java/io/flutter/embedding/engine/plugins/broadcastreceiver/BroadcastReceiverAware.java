package io.flutter.embedding.engine.plugins.broadcastreceiver;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface BroadcastReceiverAware {
    void onAttachedToBroadcastReceiver(BroadcastReceiverPluginBinding broadcastReceiverPluginBinding);

    void onDetachedFromBroadcastReceiver();
}
