package com.assaabloy.mobilekeys.api.network;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.internal.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class NetworkConnectionCallback extends f<NetworkConnectionListener> {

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
        super(context, NetworkConnectionEvent.class, new f.d() { // from class: com.assaabloy.mobilekeys.api.network.a
            @Override // com.assaabloy.mobilekeys.api.internal.f.d
            public final void eventReceived(Object obj, Object obj2) {
                NetworkConnectionCallback.a((NetworkConnectionListener) obj, obj2);
            }
        });
    }

    public static /* synthetic */ void a(NetworkConnectionListener networkConnectionListener, Object obj) {
        NetworkConnectionEvent networkConnectionEvent = (NetworkConnectionEvent) obj;
        int i = AnonymousClass1.$SwitchMap$com$assaabloy$mobilekeys$api$ReaderConnectionEventType[networkConnectionEvent.getEventType().ordinal()];
        if (i == 1) {
            networkConnectionListener.onNetworkSessionOpened(networkConnectionEvent.getIdentifier());
        } else if (i == 2) {
            networkConnectionListener.onNetworkSessionClosed(networkConnectionEvent.getIdentifier());
        } else {
            if (i != 3) {
                return;
            }
            networkConnectionListener.onNetworkSessionInfo(networkConnectionEvent.getIdentifier(), networkConnectionEvent.getInfo());
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f, com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(@NotNull Object obj) {
        super.onEvent(obj);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f
    public void unregisterReceiver() {
        super.unregisterReceiver();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f
    public void registerReceiver(NetworkConnectionListener networkConnectionListener) {
        super.registerReceiver(networkConnectionListener);
    }
}
