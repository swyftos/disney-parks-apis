package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;
import νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ReaderVisibilityCallback implements EventReceiver {
    private final ϖϖχϖϖϖχ broadcaster;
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
        this.broadcaster = ϖϖχϖϖϖχ.Њ040AЊЊЊ040AЊ(context.getApplicationContext());
    }

    @Override // com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        if (this.readerVisibilityListener != null) {
            ReaderVisibilityEvent readerVisibilityEvent = (ReaderVisibilityEvent) obj;
            int iOrdinal = readerVisibilityEvent.getEventType().ordinal();
            if (iOrdinal == 0) {
                this.readerVisibilityListener.onReaderAppeared(readerVisibilityEvent.getReader());
            } else if (iOrdinal == 1) {
                this.readerVisibilityListener.onReaderUpdated(readerVisibilityEvent.getReader());
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                this.readerVisibilityListener.onReaderDisappeared(readerVisibilityEvent.getReader());
            }
        }
    }

    public void registerReceiver(ReaderVisibilityListener readerVisibilityListener) {
        this.readerVisibilityListener = readerVisibilityListener;
        this.broadcaster.ЊЊ040AЊЊ040AЊ(this, ReaderVisibilityEvent.class);
    }

    public void unregisterReceiver() {
        this.readerVisibilityListener = null;
        this.broadcaster.ЊЊЊ040AЊ040AЊ(this, ReaderVisibilityEvent.class);
    }
}
