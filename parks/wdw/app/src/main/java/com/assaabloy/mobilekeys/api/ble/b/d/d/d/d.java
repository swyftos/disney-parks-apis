package com.assaabloy.mobilekeys.api.ble.b.d.d.d;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.b.d.d.a;
import com.assaabloy.mobilekeys.api.ble.b.d.d.b;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.api.internal.e.h;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.m;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class d extends b {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static char[] b;
    private static int c;
    private static boolean d;
    private static int e;
    private static int f;
    private static boolean i;
    private static int j;

    @NotNull
    private final Log4KeysLogger a;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$f(short r5, int r6, byte r7) {
        /*
            int r5 = r5 * 3
            int r0 = r5 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.d.d.d.$$d
            int r6 = 104 - r6
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r5
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r3 = r1[r7]
        L24:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.d.d.d.$$f(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        f = 1;
        e = -2108220274;
        b = new char[]{10338, 10359, 10358, 10337, 10356};
        c = 359803116;
        d = true;
        i = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Context context, @NotNull h hVar, @NotNull Map<UUID, UUID> map, @NotNull a aVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d dVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.a.d.a aVar2) throws Throwable {
        super(context, hVar, map, aVar, dVar, aVar2);
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(hVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar2, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {d.class};
            Object objE = e.e(1650727570);
            this.a = (Log4KeysLogger) ((Method) (objE == null ? e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 705, 42 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (4770 - View.MeasureSpec.makeMeasureSpec(0, 0)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x015a  */
    /* JADX WARN: Code duplicated, block: B:39:0x015b  */
    private static void A(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        int i5;
        Throwable cause;
        int i10;
        int i11 = ($11 + 3) % 128;
        $10 = i11;
        if (str != null) {
            $11 = (i11 + 93) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        m mVar = new m();
        char[] cArr2 = new char[i3];
        int i12 = 0;
        mVar.d = 0;
        while (true) {
            int i13 = mVar.d;
            if (i13 >= i3) {
                break;
            }
            char c2 = cArr[i13];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i13] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(e);
                objArr2[i12] = Integer.valueOf(c3);
                Object objE = e.e(-1799938123);
                if (objE == null) {
                    int i14 = 1275 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char mode = (char) View.MeasureSpec.getMode(i12);
                    i10 = 224540892;
                    byte b2 = (byte) i12;
                    byte b3 = (byte) (b2 + 2);
                    String str$$f = $$f(b2, b3, (byte) (b3 - 2));
                    Class cls = Integer.TYPE;
                    objE = e.a(i14, trimmedLength, mode, 852698796, false, str$$f, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr2[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i12] = mVar;
                Object objE2 = e.e(i10);
                if (objE2 == null) {
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1162;
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                    int i15 = i12;
                    char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i15) + 4786);
                    byte b4 = (byte) i15;
                    byte b5 = b4;
                    objE2 = e.a(gidForName, jumpTapTimeout, cIndexOf, -1425669691, false, $$f(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i12 = 0;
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
        if (i2 > 0) {
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i16 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i16, i16);
            int i17 = mVar.c;
            System.arraycopy(cArr3, i17, cArr2, 0, i3 - i17);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i18 = mVar.d;
                if (i18 >= i3) {
                    break;
                }
                cArr4[i18] = cArr2[(i3 - i18) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = e.e(224540892);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objE3 = e.a((ViewConfiguration.getTapTimeout() >> 16) + 1161, (ViewConfiguration.getLongPressTimeout() >> 16) + 19, (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 4787), -1425669691, false, $$f(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    private static void B(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        i iVar = new i();
        char[] cArr = b;
        Class cls = Integer.TYPE;
        long j2 = 0;
        if (cArr != null) {
            $10 = ($11 + 57) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                $11 = ($10 + 45) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 282, 46 - ExpandableListView.getPackedPositionType(j2), (char) Gravity.getAbsoluteGravity(0, 0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                    j2 = j2;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        long j3 = j2;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = (byte) (b2 + 1);
            objE2 = e.a(1678 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 20, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8383), 716742762, false, $$f(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (i) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = e.e(451187971);
                if (objE3 == null) {
                    objE3 = e.a(Color.red(0) + 236, 45 - ImageFormat.getBitsPerPixel(0), (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (d) {
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i12 = $10 + 33;
                $11 = i12 % 128;
                if (i12 % 2 == 0) {
                    cArr4[i10] = (char) (cArr[charArray[i11 * i10] >>> i2] / iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(237 - (SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 46, (char) (41185 - AndroidCharacter.getMirror('0')), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                } else {
                    cArr4[i10] = (char) (cArr[charArray[(i11 - 1) - i10] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = e.e(451187971);
                    if (objE5 == null) {
                        objE5 = e.a((Process.getElapsedCpuTime() > j3 ? 1 : (Process.getElapsedCpuTime() == j3 ? 0 : -1)) + 235, (ViewConfiguration.getScrollBarSize() >> 8) + 46, (char) (View.MeasureSpec.getMode(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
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
                    cArr5[i13] = (char) (cArr[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
    }

    private final void e(BluetoothGatt bluetoothGatt) throws Throwable {
        int i2 = j + 87;
        f = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Class<?> cls = bluetoothGatt.getClass();
                Object[] objArr = new Object[1];
                B(null, Color.green(0) + SignalFilter.MAX_RSSI, null, "\u0085\u0084\u0082\u0081\u0083\u0082\u0081", objArr);
                cls.getMethod(((String) objArr[0]).intern(), null).invoke(bluetoothGatt, null);
                return;
            }
            Class<?> cls2 = bluetoothGatt.getClass();
            Object[] objArr2 = new Object[1];
            B(null, 123 / Color.green(0), null, "\u0085\u0084\u0082\u0081\u0083\u0082\u0081", objArr2);
            cls2.getMethod(((String) objArr2[0]).intern(), new Class[1]).invoke(bluetoothGatt, new Object[1]);
        } catch (Exception unused) {
            Log4KeysLogger log4KeysLogger = this.a;
            Object[] objArr3 = new Object[1];
            A((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 16, false, "\u0004\u0005\u0011\u0004\u0012\u0007\b\r\u0006\uffbf\u0003\u0004\u0015\b\u0002\u0004￠\r\uffbf\u0004\u0017\u0002\u0004\u000f\u0013\b\u000e\r\uffbf\u000e\u0002\u0002\u0014\u0011\u0004\u0003\uffbf\u0016\u0007\b\u000b\u0004\uffbf\u0011", 44 - Drawable.resolveOpacity(0, 0), View.getDefaultSize(0, 0) + 135, objArr3);
            log4KeysLogger.warn(((String) objArr3[0]).intern());
        }
    }

    static void init$0() {
        $$d = new byte[]{57, -58, 124, 45};
        $$e = 37;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.b
    public void a(@NotNull BluetoothGatt bluetoothGatt, int i2) throws Throwable {
        Log4KeysLogger log4KeysLogger;
        Object obj;
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        if (i2 != -1) {
            int i3 = j + 125;
            f = i3 % 128;
            if (i3 % 2 == 0) {
                log4KeysLogger = this.a;
                Object[] objArr = new Object[1];
                A(118 % View.MeasureSpec.getSize(1), false, "\u0014\t￫\uffc0\u000e\u000f\uffc0\u0005\f\u0002\u0001\f\t\u0001\u0016\u0001\uffc0\u0014\u000f\u000e\uffc0\u0013\t\uffc0\u0005\u0014\u0001\u0004\u0010\u0015\uffc0\u0019\u0014\t\u0012\u000f\t\u0012\u0010\uffc0\u000e\u000f\t\u0014\u0003\u0005\u000e\u000e\u000f\u0003\uffc0\u0007\u000e\t\u0014\u0013\u0005\u0015\u0011\u0005\ufff2\u0017\u000f\f\u0005\u0002\uffc0\u0004\u000e\u0001\uffc0\u0014\u0001￫", ExpandableListView.getPackedPositionChild(1L) + 90, 29343 - KeyEvent.getDeadChar(0, 0), objArr);
                obj = objArr[0];
            } else {
                log4KeysLogger = this.a;
                Object[] objArr2 = new Object[1];
                A(61 - View.MeasureSpec.getSize(0), true, "\u0014\t￫\uffc0\u000e\u000f\uffc0\u0005\f\u0002\u0001\f\t\u0001\u0016\u0001\uffc0\u0014\u000f\u000e\uffc0\u0013\t\uffc0\u0005\u0014\u0001\u0004\u0010\u0015\uffc0\u0019\u0014\t\u0012\u000f\t\u0012\u0010\uffc0\u000e\u000f\t\u0014\u0003\u0005\u000e\u000e\u000f\u0003\uffc0\u0007\u000e\t\u0014\u0013\u0005\u0015\u0011\u0005\ufff2\u0017\u000f\f\u0005\u0002\uffc0\u0004\u000e\u0001\uffc0\u0014\u0001￫", 73 - ExpandableListView.getPackedPositionChild(0L), 134 - KeyEvent.getDeadChar(0, 0), objArr2);
                obj = objArr2[0];
            }
            log4KeysLogger.warn(((String) obj).intern());
            f = (j + 73) % 128;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.b
    public boolean a(@NotNull BluetoothGatt bluetoothGatt) {
        int i2 = j + 29;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
            return false;
        }
        Intrinsics.checkNotNullParameter(bluetoothGatt, ResidentOffersDataFactory.EMPTY_STRING);
        return false;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.b
    @Nullable
    public BluetoothGatt a(@NotNull BluetoothDevice bluetoothDevice, @NotNull BluetoothGattCallback bluetoothGattCallback) throws Throwable {
        j = (f + 67) % 128;
        Intrinsics.checkNotNullParameter(bluetoothDevice, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(bluetoothGattCallback, ResidentOffersDataFactory.EMPTY_STRING);
        BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(b(), c().autoConnect(), bluetoothGattCallback);
        Intrinsics.checkNotNullExpressionValue(bluetoothGattConnectGatt, ResidentOffersDataFactory.EMPTY_STRING);
        e(bluetoothGattConnectGatt);
        j = (f + 37) % 128;
        return bluetoothGattConnectGatt;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.d.d.b
    public void a(int i2) throws Throwable {
        Log4KeysLogger log4KeysLogger = this.a;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        A(14 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), false, "\f\u0003\u0015￫\u0012\u0013\ufff0\u0003\u0001\u0003\u0007\u0014\u0003\u0002ￆ\u0013\f\u0003\u0016\u000e\u0003\u0001\u0012\u0003\u0002ﾾ\u0007\f\u0014\r\u0001\uffff\u0012\u0007\r\fﾾ￥\uffff\u0012\u0012￡\n\u0007\u0003\f\u0012\uffd8\uffd8", (ViewConfiguration.getWindowTouchSlop() >> 8) + 49, AndroidCharacter.getMirror('0') + 'X', objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(i2);
        sb.append(')');
        log4KeysLogger.warn(sb.toString());
        f = (j + 61) % 128;
    }
}
