package com.assaabloy.mobilekeys.api.ble.b.d.d.e;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.ble.b.d.d.a;
import com.assaabloy.mobilekeys.api.ble.b.d.d.d.d;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.o;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class b extends d {
    private static final byte[] $$g = null;
    private static final int $$h = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int c;
    private static long d;
    private static char[] e;
    private static int f;
    private static int g;
    private static boolean h;
    private static boolean i;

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
    private static java.lang.String $$i(short r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.d.e.b.$$g
            int r8 = 111 - r8
            int r7 = r7 * 4
            int r1 = r7 + 1
            int r6 = r6 * 4
            int r6 = 3 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            int r6 = r6 + 1
            r1[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.e.b.$$i(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        f = 1;
        e = new char[]{62609, 5271, 13520, 21541, 29794, 37957, 46481, 54708, 62783, 5397, 13577, 22189, 30463, 38618, 46604, 54888, 63414, 6050, 14332, 22324, 30530, 37116, 45269, 53471, 61478};
        d = 6889241641393853682L;
        a = new char[]{10433, 10294, 10274, 10278, 10272, 10279, 10298, 10301, 10292, 10483, 10288, 10300, 10275, 10273, 10282, 10473, 10280, 10286};
        c = 359803027;
        h = true;
        i = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, @NotNull h hVar, @NotNull Map<UUID, UUID> map, @NotNull a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d dVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.a aVar2) throws Throwable {
        super(context, hVar, map, aVar, dVar, aVar2);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar2, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {b.class};
            Object objE = e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? e.a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 704, ExpandableListView.getPackedPositionChild(0L) + 43, (char) (4770 - (ViewConfiguration.getPressedStateDuration() >> 16)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01d7  */
    private static void C(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i2) {
                break;
            }
            $10 = ($11 + 61) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(e[i3 + i5])};
                Object objE = e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    byte b = (byte) 0;
                    byte b2 = b;
                    objE = e.a(1216 - ImageFormat.getBitsPerPixel(0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 20, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 1794125508, false, $$i(b, b2, (byte) (b2 + 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                Object[] objArr3 = {l, Long.valueOf(i5), Long.valueOf(d), Integer.valueOf(c2)};
                Object objE2 = e.e(1318219869);
                if (objE2 == null) {
                    int i10 = (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 2098;
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char keyRepeatTimeout = (char) (60986 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    String str$$i = $$i(b3, b4, b4);
                    Class cls2 = Long.TYPE;
                    objE2 = e.a(i10, capsMode, keyRepeatTimeout, -386512572, false, str$$i, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {oVar, oVar};
                Object objE3 = e.e(i4);
                if (objE3 == null) {
                    objE3 = e.a(ExpandableListView.getPackedPositionChild(r15) + 2387, 16 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (4679 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            } catch (Throwable th2) {
                cause = th2.getCause();
                if (cause != null) {
                    throw th2;
                }
                throw cause;
            }
            cause = th2.getCause();
            if (cause != null) {
                throw th2;
            }
            throw cause;
        }
        char[] cArr = new char[i2];
        oVar.a = 0;
        $10 = ($11 + 67) % 128;
        while (true) {
            int i11 = oVar.a;
            if (i11 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            int i12 = $11 + 67;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                cArr[i11] = (char) jArr[i11];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = e.e(-171558535);
                if (objE4 == null) {
                    objE4 = e.a(View.combineMeasuredStates(0, 0) + 2386, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 18, (char) ((Process.myPid() >> 22) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                throw null;
            }
            cArr[i11] = (char) jArr[i11];
            Object[] objArr6 = {oVar, oVar};
            Object objE5 = e.e(-171558535);
            if (objE5 == null) {
                objE5 = e.a(View.getDefaultSize(0, 0) + 2386, 16 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (char) (4679 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
        }
    }

    private static void D(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char c2;
        int length;
        char[] cArr;
        int i3;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            $11 = ($10 + 101) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int i4 = $10 + 101;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(282 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (Process.myTid() >> 22) + 46, (char) Gravity.getAbsoluteGravity(0, 0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            c2 = 1;
            objE2 = e.a(1677 - ImageFormat.getBitsPerPixel(0), 20 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 8384), 716742762, false, $$i(b, b2, (byte) (b2 | 8)), new Class[]{cls});
        } else {
            c2 = 1;
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (i) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i5] = (char) (cArr2[bArr[(i10 - 1) - i5] + i2] - iIntValue);
                Object[] objArr4 = new Object[2];
                objArr4[c2] = iVar;
                objArr4[0] = iVar;
                Object objE3 = e.e(451187971);
                if (objE3 == null) {
                    objE3 = e.a(236 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 45, (char) (ExpandableListView.getPackedPositionGroup(0L) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 33) % 128;
            }
        } else if (h) {
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i11 = iVar.a;
                int i12 = iVar.d;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                $10 = ($11 + 117) % 128;
                cArr4[i11] = (char) (cArr2[charArray[(i12 - 1) - i11] - i2] - iIntValue);
                Object[] objArr5 = new Object[2];
                objArr5[c2] = iVar;
                objArr5[0] = iVar;
                Object objE4 = e.e(451187971);
                if (objE4 == null) {
                    objE4 = e.a(Color.blue(0) + 236, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 46, (char) (41137 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i13] = (char) (cArr2[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$g = new byte[]{44, -120, 57, -35};
        $$h = 97;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.d.d, com.assaabloy.mobilekeys.api.ble.b.d.d.b
    @Nullable
    public BluetoothGatt a(@NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattCallback bluetoothGattCallback) {
        BluetoothGatt bluetoothGattConnectGatt;
        int i2 = f + 31;
        g = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bluetoothGattCallback, ResidentOffersDataFactory.EMPTY_STRING);
            bluetoothGattConnectGatt = bluetoothDevice.connectGatt(b(), c().autoConnect(), bluetoothGattCallback);
            int i3 = 18 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
            Intrinsics.checkNotNullParameter(bluetoothGattCallback, ResidentOffersDataFactory.EMPTY_STRING);
            bluetoothGattConnectGatt = bluetoothDevice.connectGatt(b(), c().autoConnect(), bluetoothGattCallback);
        }
        int i4 = g + 107;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            return bluetoothGattConnectGatt;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.d.d, com.assaabloy.mobilekeys.api.ble.b.d.d.b
    public final boolean a(@NotNull BluetoothGatt bluetoothGatt) throws Throwable {
        f = (g + 103) % 128;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        if (!c().shouldNegotiateMtu()) {
            return false;
        }
        Log4KeysLogger log4KeysLogger = this.b;
        Object[] objArr = new Object[1];
        C(25 - View.MeasureSpec.getSize(0), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), 1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), (Object) 517);
        e(SessionState.REQUESTING_MTU_UPDATE);
        boolean zRequestMtu = bluetoothGatt.requestMtu(517);
        g = (f + 19) % 128;
        return zRequestMtu;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.d.d, com.assaabloy.mobilekeys.api.ble.b.d.d.b
    public final void a(@NotNull BluetoothGatt bluetoothGatt, int i2) throws Throwable {
        int i3 = g + 53;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            int i4 = 92 / 0;
            if (i2 == -1) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            if (i2 == -1) {
                return;
            }
        }
        Log4KeysLogger log4KeysLogger = this.b;
        Object[] objArr = new Object[1];
        D(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 128, null, "\u0092\u0091\u008a\u0090\u008f\u0086\u0087\u008e\u008c\u0087\u008e\u008d\u008a\u0088\u008c\u0087\u0086\u008b\u0082\u0088\u0088\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0082\u0084\u0083\u0082\u0081", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern(), GattErrors.connectionPriorityToString(i2));
        e(SessionState.REQUEST_CONNECTION_PRIORITY);
        bluetoothGatt.requestConnectionPriority(i2);
        f = (g + 109) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.d.d, com.assaabloy.mobilekeys.api.ble.b.d.d.b
    public final void a(int i2) {
        f = (g + 43) % 128;
        com.assaabloy.mobilekeys.api.ble.b.a.e eVarE = e();
        if (eVarE != null) {
            int i3 = g + 59;
            f = i3 % 128;
            if (i3 % 2 != 0) {
                eVarE.d(i2);
            } else {
                eVarE.d(i2);
                throw null;
            }
        }
    }
}
