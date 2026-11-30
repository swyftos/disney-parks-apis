package com.assaabloy.mobilekeys.api.network;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import νεββρλνλοϕγώγθθ.αδδαααδ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class NetworkConnectionCallback extends αδδαααδ<NetworkConnectionListener> {

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.network.NetworkConnectionCallback$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ReaderConnectionEventType;

        static {
            int[] iArr = new int[ReaderConnectionEventType.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ReaderConnectionEventType = iArr;
            try {
                iArr[ReaderConnectionEventType.OPENED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ReaderConnectionEventType[ReaderConnectionEventType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ReaderConnectionEventType[ReaderConnectionEventType.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public NetworkConnectionCallback(Context context) {
        super(context, NetworkConnectionEvent.class, new αδδαααδ.EventReceivedCallback() { // from class: com.assaabloy.mobilekeys.api.network.NetworkConnectionCallback$$ExternalSyntheticLambda0
            public final void eventReceived(Object obj, Object obj2) {
                NetworkConnectionCallback.lambda$new$0((NetworkConnectionListener) obj, obj2);
            }
        });
    }

    static /* synthetic */ void lambda$new$0(NetworkConnectionListener networkConnectionListener, Object obj) {
        NetworkConnectionEvent networkConnectionEvent = (NetworkConnectionEvent) obj;
        int iOrdinal = networkConnectionEvent.getEventType().ordinal();
        if (iOrdinal == 0) {
            networkConnectionListener.onNetworkSessionOpened(networkConnectionEvent.getIdentifier());
        } else if (iOrdinal == 1) {
            networkConnectionListener.onNetworkSessionClosed(networkConnectionEvent.getIdentifier());
        } else {
            if (iOrdinal != 2) {
                return;
            }
            networkConnectionListener.onNetworkSessionInfo(networkConnectionEvent.getIdentifier(), networkConnectionEvent.getInfo());
        }
    }

    public void onEvent(Object obj) {
        super.onEvent(obj);
    }

    public void registerReceiver(NetworkConnectionListener networkConnectionListener) {
        super.registerReceiver(networkConnectionListener);
    }

    public void unregisterReceiver() {
        super.unregisterReceiver();
    }
}
