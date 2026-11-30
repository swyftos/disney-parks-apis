package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;
import νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ScanStateCallback implements EventReceiver {
    private final ϖϖχϖϖϖχ broadcaster;
    private ScanStateListener scanStateListener;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.ScanStateCallback$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$ScanStateEvent$ScanStateEventType;

        static {
            int[] iArr = new int[ScanStateEvent.ScanStateEventType.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$ScanStateEvent$ScanStateEventType = iArr;
            try {
                iArr[ScanStateEvent.ScanStateEventType.SCANNING_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$ScanStateEvent$ScanStateEventType[ScanStateEvent.ScanStateEventType.SCANNING_STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ScanStateCallback(Context context) {
        this.broadcaster = ϖϖχϖϖϖχ.Њ040AЊЊЊ040AЊ(context.getApplicationContext());
    }

    @Override // com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        if (this.scanStateListener != null) {
            int iOrdinal = ((ScanStateEvent) obj).getEventType().ordinal();
            if (iOrdinal == 0) {
                this.scanStateListener.onScanningStarted();
            } else {
                if (iOrdinal != 1) {
                    return;
                }
                this.scanStateListener.onScanningStopped();
            }
        }
    }

    public void registerReceiver(ScanStateListener scanStateListener) {
        this.scanStateListener = scanStateListener;
        this.broadcaster.ЊЊ040AЊЊ040AЊ(this, ScanStateEvent.class);
    }

    public void unregisterReceiver() {
        this.scanStateListener = null;
        this.broadcaster.ЊЊЊ040AЊ040AЊ(this, ScanStateEvent.class);
    }
}
