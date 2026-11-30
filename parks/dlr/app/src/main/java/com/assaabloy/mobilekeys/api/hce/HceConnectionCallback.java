package com.assaabloy.mobilekeys.api.hce;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.internal.f;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class HceConnectionCallback extends f<HceConnectionListener> {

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
        super(context, HceConnectionEvent.class, new f.d() { // from class: com.assaabloy.mobilekeys.api.hce.a
            @Override // com.assaabloy.mobilekeys.api.internal.f.d
            public final void eventReceived(Object obj, Object obj2) {
                HceConnectionCallback.a((HceConnectionListener) obj, obj2);
            }
        });
    }

    public static /* synthetic */ void a(HceConnectionListener hceConnectionListener, Object obj) {
        HceConnectionEvent hceConnectionEvent = (HceConnectionEvent) obj;
        int i = AnonymousClass1.$SwitchMap$com$assaabloy$mobilekeys$api$ReaderConnectionEventType[hceConnectionEvent.getEventType().ordinal()];
        if (i == 1) {
            hceConnectionListener.onHceSessionOpened();
        } else if (i == 2) {
            hceConnectionListener.onHceSessionClosed(hceConnectionEvent.getStatus());
        } else {
            if (i != 3) {
                return;
            }
            hceConnectionListener.onHceSessionInfo(hceConnectionEvent.getInfo());
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f, com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        super.onEvent(obj);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f
    public void unregisterReceiver() {
        super.unregisterReceiver();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.f
    public void registerReceiver(HceConnectionListener hceConnectionListener) {
        super.registerReceiver(hceConnectionListener);
    }
}
