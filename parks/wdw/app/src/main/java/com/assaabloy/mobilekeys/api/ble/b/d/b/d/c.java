package com.assaabloy.mobilekeys.api.ble.b.d.b.d;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattServer;
import android.content.Context;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.b.d.b.a;
import com.assaabloy.mobilekeys.api.ble.b.d.b.c.d;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@TargetApi(31)
public final class c extends d {
    private static final byte[] $$g = null;
    private static final int $$h = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int d;
    private static int[] e;

    @NotNull
    private final Log4KeysLogger b;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$i(short r6, short r7, int r8) {
        /*
            int r8 = r8 + 66
            int r7 = r7 * 2
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.b.d.c.$$g
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r6]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r6 = r6 + 1
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.b.d.c.$$i(short, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        d = 1;
        e = new int[]{1361178475, 1004310100, 1114982809, 1262570696, 435488663, 1780097708, -346630676, 1446838312, 500326329, 1562622354, 772300311, 1073766607, -931132143, 1447875137, -1633971197, -427491723, -1689567746, -258019319};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull h hVar, @NotNull Context context, @NotNull a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.e.d dVar) throws Throwable {
        super(hVar, context, aVar, dVar);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {c.class};
            Object objE = e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? e.a((ViewConfiguration.getTapTimeout() >> 16) + 704, 42 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (4770 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$g = new byte[]{62, -108, -41, 52};
        $$h = 0;
    }

    private static void r(int[] iArr, int i, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        n nVar = new n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = e;
        Class cls = Integer.TYPE;
        int i3 = 16;
        int i4 = 0;
        if (iArr3 != null) {
            $11 = ($10 + 85) % 128;
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i5 = 0;
            while (i5 < length2) {
                $11 = ($10 + 41) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i5])};
                    Object objE = e.e(451735595);
                    if (objE == null) {
                        int i10 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2216;
                        int defaultSize = 20 - View.getDefaultSize(i4, i4);
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        byte b = (byte) $$h;
                        byte b2 = b;
                        objE = e.a(i10, defaultSize, keyRepeatTimeout, -1131886286, false, $$i(b, b2, (byte) (b2 + 2)), new Class[]{cls});
                    }
                    iArr4[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i5++;
                    $11 = ($10 + 5) % 128;
                    i3 = i3;
                    i2 = i2;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int i11 = i2;
        int i12 = i3;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = e;
        if (iArr6 != null) {
            int i13 = $10;
            int i14 = i13 + 35;
            $11 = i14 % 128;
            if (i14 % 2 == 0) {
                length = iArr6.length;
                iArr2 = new int[length];
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
            }
            $11 = (i13 + 107) % 128;
            int i15 = 0;
            while (i15 < length) {
                Object[] objArr3 = {Integer.valueOf(iArr6[i15])};
                Object objE2 = e.e(451735595);
                if (objE2 == null) {
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 2217;
                    int pressedStateDuration = 20 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    byte b3 = (byte) $$h;
                    byte b4 = b3;
                    objE2 = e.a(windowTouchSlop, pressedStateDuration, tapTimeout, -1131886286, false, $$i(b3, b4, (byte) (b4 + 2)), new Class[]{cls});
                }
                iArr2[i15] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i15++;
                cArr = cArr;
                iArr6 = iArr6;
            }
            iArr6 = iArr2;
        }
        char[] cArr3 = cArr;
        char c2 = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        nVar.d = 0;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                break;
            }
            int i17 = iArr[i16];
            char c3 = (char) (i17 >> 16);
            cArr3[c2] = c3;
            char c4 = (char) i17;
            char c5 = 1;
            cArr3[1] = c4;
            char c10 = (char) (iArr[i16 + 1] >> 16);
            cArr3[i11] = c10;
            char c11 = (char) iArr[i16 + 1];
            cArr3[3] = c11;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c10 << 16) + c11;
            n.a(iArr5);
            int i18 = 0;
            while (i18 < i12) {
                int i19 = nVar.e ^ iArr5[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i11] = nVar;
                objArr4[c5] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = e.e(92779548);
                if (objE3 == null) {
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1199;
                    int capsMode = 18 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char c12 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte b5 = (byte) $$h;
                    byte b10 = b5;
                    objE3 = e.a(iKeyCodeFromString, capsMode, c12, -1545368315, false, $$i(b5, b10, b10), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                c5 = c5;
                i12 = 16;
            }
            char c13 = c5;
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            int i22 = i20 ^ iArr5[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr5[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[c13] = (char) i23;
            cArr3[i11] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            n.a(iArr5);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[c13];
            cArr2[(i24 * 2) + 2] = cArr3[i11];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            Object[] objArr5 = new Object[i11];
            objArr5[c13] = nVar;
            objArr5[0] = nVar;
            Object objE4 = e.e(1813404730);
            if (objE4 == null) {
                i12 = 16;
                int maximumFlingVelocity = 1199 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                int i25 = 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                byte b11 = (byte) $$h;
                byte b12 = b11;
                objE4 = e.a(maximumFlingVelocity, i25, scrollBarSize, -898472669, false, $$i(b11, b12, (byte) (b12 + 1)), new Class[]{Object.class, Object.class});
            } else {
                i12 = 16;
            }
            ((Method) objE4).invoke(null, objArr5);
            c2 = 0;
            i11 = 2;
        }
        String str = new String(cArr2, 0, i);
        int i26 = $10 + 123;
        $11 = i26 % 128;
        if (i26 % 2 == 0) {
            throw null;
        }
        objArr[0] = str;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.b.c.d
    public final boolean a(@NotNull BluetoothGattServer bluetoothGattServer, @NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull byte[] bArr) throws Throwable {
        d = (c + 17) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGattServer, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCharacteristic, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        int iNotifyCharacteristicChanged = bluetoothGattServer.notifyCharacteristicChanged(bluetoothDevice, bluetoothGattCharacteristic, false, bArr);
        Log4KeysLogger log4KeysLogger = this.b;
        Object[] objArr = new Object[1];
        r(new int[]{1860255630, -1466953748, 416601362, 174803489, -2092954060, -628596587, -17929380, 649900839, 756650014, -79346380, 1669150496, 918037861, -398197981, -104019930}, (KeyEvent.getMaxKeyCode() >> 16) + 26, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), Integer.valueOf(iNotifyCharacteristicChanged));
        if (iNotifyCharacteristicChanged != 0) {
            return false;
        }
        c = (d + 13) % 128;
        return true;
    }
}
