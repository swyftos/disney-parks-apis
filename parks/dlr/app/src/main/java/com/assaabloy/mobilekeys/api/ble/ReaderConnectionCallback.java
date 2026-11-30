package com.assaabloy.mobilekeys.api.ble;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;
import com.assaabloy.mobilekeys.api.ble.b.p;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ReaderConnectionCallback implements EventReceiver {
    private static final byte[] $$a = {19, -56, 36, 117, 16, 2, -59, 55, 22, 4, -14, 4, 5, 14, 7, 14, -71, 67, 6, -9, 11, 7, -3, 10, -2, 24, -2, -65, 55, 19, -3, -55, 56, 14, -3, -51, 56, -48, 70};
    private static final int $$b = 56;
    private final com.assaabloy.mobilekeys.api.internal.a.e broadcaster;
    private ReaderConnectionListener readerConnectionListener;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType;

        static {
            int[] iArr = new int[p.e.values().length];
            $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType = iArr;
            try {
                iArr[p.e.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType[p.e.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType[p.e.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ReaderConnectionCallback(Context context) {
        this.broadcaster = com.assaabloy.mobilekeys.api.internal.a.e.e(context.getApplicationContext());
    }

    private static void a(byte b, byte b2, byte b3, Object[] objArr) {
        int i = (b3 * 3) + 99;
        int i2 = b2 * 3;
        int i3 = 4 - (b * 2);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i2 + 36];
        int i4 = i2 + 35;
        int i5 = -1;
        if (bArr == null) {
            i3++;
            i = (i4 + i) - 4;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                byte b4 = bArr[i3];
                i3++;
                i = (i + b4) - 4;
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(Object obj) {
        if (this.readerConnectionListener != null) {
            p pVar = (p) obj;
            Reader readerB = pVar.b();
            int i = AnonymousClass1.$SwitchMap$com$assaabloy$mobilekeys$api$ble$internal$ReaderConnectionEvent$BleReaderConnectionEventType[pVar.d().ordinal()];
            if (i == 1) {
                this.readerConnectionListener.onReaderConnectionOpened(readerB, pVar.a());
            } else if (i == 2) {
                this.readerConnectionListener.onReaderConnectionClosed(readerB, pVar.e());
            } else {
                if (i != 3) {
                    return;
                }
                this.readerConnectionListener.onReaderConnectionFailed(readerB, pVar.a(), pVar.c());
            }
        }
    }

    public void registerReceiver(ReaderConnectionListener readerConnectionListener) {
        this.readerConnectionListener = readerConnectionListener;
        byte b = (byte) 0;
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        com.assaabloy.mobilekeys.api.internal.a.e.a(this, Class.forName((String) objArr[0]));
    }

    public void unregisterReceiver() {
        this.readerConnectionListener = null;
        byte b = (byte) 0;
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        com.assaabloy.mobilekeys.api.internal.a.e.c(this, Class.forName((String) objArr[0]));
    }
}
