package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;
import νεββρλνλοϕγώγθθ.κϐκκκϐϐ;
import νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ReaderConnectionCallback implements EventReceiver {
    private final ϖϖχϖϖϖχ broadcaster;
    private ReaderConnectionListener readerConnectionListener;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType;

        static {
            int[] iArr = new int[κϐκκκϐϐ.κκϐκκϐϐ.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType = iArr;
            try {
                iArr[κϐκκκϐϐ.κκϐκκϐϐ.ѹѹ047904790479ѹ0479.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType[κϐκκκϐϐ.κκϐκκϐϐ.ѹ0479047904790479ѹ0479.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType[κϐκκκϐϐ.κκϐκκϐϐ.ѹѹѹѹѹ04790479.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ReaderConnectionCallback(Context context) {
        this.broadcaster = ϖϖχϖϖϖχ.Њ040AЊЊЊ040AЊ(context.getApplicationContext());
    }

    @Override // com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        if (this.readerConnectionListener != null) {
            κϐκκκϐϐ r4 = (κϐκκκϐϐ) obj;
            Reader reader = r4.Н041DН041D041D041D041D();
            int iOrdinal = r4.Н041DНН041D041D041D().ordinal();
            if (iOrdinal == 0) {
                this.readerConnectionListener.onReaderConnectionOpened(reader, r4.ННН041D041D041D041D());
            } else if (iOrdinal == 1) {
                this.readerConnectionListener.onReaderConnectionClosed(reader, r4.НН041DН041D041D041D());
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                this.readerConnectionListener.onReaderConnectionFailed(reader, r4.ННН041D041D041D041D(), r4.Н041D041DН041D041D041D());
            }
        }
    }

    public void registerReceiver(ReaderConnectionListener readerConnectionListener) {
        this.readerConnectionListener = readerConnectionListener;
        this.broadcaster.ЊЊ040AЊЊ040AЊ(this, κϐκκκϐϐ.class);
    }

    public void unregisterReceiver() {
        this.readerConnectionListener = null;
        this.broadcaster.ЊЊЊ040AЊ040AЊ(this, κϐκκκϐϐ.class);
    }
}
