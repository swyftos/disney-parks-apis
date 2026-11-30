package com.assaabloy.mobilekeys.api.hce;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import νεββρλνλοϕγώγθθ.αδδαααδ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class HceConnectionCallback extends αδδαααδ<HceConnectionListener> {

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.hce.HceConnectionCallback$1, reason: invalid class name */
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

    public HceConnectionCallback(Context context) {
        super(context, HceConnectionEvent.class, new αδδαααδ.EventReceivedCallback() { // from class: com.assaabloy.mobilekeys.api.hce.HceConnectionCallback$$ExternalSyntheticLambda0
            public final void eventReceived(Object obj, Object obj2) {
                HceConnectionCallback.lambda$new$0((HceConnectionListener) obj, obj2);
            }
        });
    }

    static /* synthetic */ void lambda$new$0(HceConnectionListener hceConnectionListener, Object obj) {
        HceConnectionEvent hceConnectionEvent = (HceConnectionEvent) obj;
        int iOrdinal = hceConnectionEvent.getEventType().ordinal();
        if (iOrdinal == 0) {
            hceConnectionListener.onHceSessionOpened();
        } else if (iOrdinal == 1) {
            hceConnectionListener.onHceSessionClosed(hceConnectionEvent.getStatus());
        } else {
            if (iOrdinal != 2) {
                return;
            }
            hceConnectionListener.onHceSessionInfo(hceConnectionEvent.getInfo());
        }
    }

    public void onEvent(Object obj) {
        super.onEvent(obj);
    }

    public void registerReceiver(HceConnectionListener hceConnectionListener) {
        super.registerReceiver(hceConnectionListener);
    }

    public void unregisterReceiver() {
        super.unregisterReceiver();
    }
}
