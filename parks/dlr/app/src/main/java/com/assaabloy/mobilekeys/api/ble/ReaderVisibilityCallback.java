package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ReaderVisibilityCallback implements EventReceiver {
    private final com.assaabloy.mobilekeys.api.internal.a.e broadcaster;
    private ReaderVisibilityListener readerVisibilityListener;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.ReaderVisibilityCallback$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$ReaderVisibilityEvent$ReaderVisibilityEventType;

        static {
            int[] iArr = new int[ReaderVisibilityEvent.ReaderVisibilityEventType.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$ReaderVisibilityEvent$ReaderVisibilityEventType = iArr;
            try {
                iArr[ReaderVisibilityEvent.ReaderVisibilityEventType.READER_APPEARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$ReaderVisibilityEvent$ReaderVisibilityEventType[ReaderVisibilityEvent.ReaderVisibilityEventType.READER_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$ReaderVisibilityEvent$ReaderVisibilityEventType[ReaderVisibilityEvent.ReaderVisibilityEventType.READER_DISAPPEARED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ReaderVisibilityCallback(Context context) {
        this.broadcaster = com.assaabloy.mobilekeys.api.internal.a.e.e(context.getApplicationContext());
    }

    @Override // com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        if (this.readerVisibilityListener != null) {
            ReaderVisibilityEvent readerVisibilityEvent = (ReaderVisibilityEvent) obj;
            int i = AnonymousClass1.$SwitchMap$com$assaabloy$mobilekeys$api$ble$ReaderVisibilityEvent$ReaderVisibilityEventType[readerVisibilityEvent.getEventType().ordinal()];
            if (i == 1) {
                this.readerVisibilityListener.onReaderAppeared(readerVisibilityEvent.getReader());
            } else if (i == 2) {
                this.readerVisibilityListener.onReaderUpdated(readerVisibilityEvent.getReader());
            } else {
                if (i != 3) {
                    return;
                }
                this.readerVisibilityListener.onReaderDisappeared(readerVisibilityEvent.getReader());
            }
        }
    }

    public void registerReceiver(ReaderVisibilityListener readerVisibilityListener) {
        this.readerVisibilityListener = readerVisibilityListener;
        com.assaabloy.mobilekeys.api.internal.a.e.a(this, ReaderVisibilityEvent.class);
    }

    public void unregisterReceiver() {
        this.readerVisibilityListener = null;
        com.assaabloy.mobilekeys.api.internal.a.e.c(this, ReaderVisibilityEvent.class);
    }
}
