package com.assaabloy.mobilekeys.api.ble.b.d.c;

import android.bluetooth.BluetoothGatt;
import android.graphics.Color;
import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public abstract class d implements Runnable {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final byte[] $$h = null;
    private static final int $$i = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int[] c;
    private static int d;
    private final BluetoothGatt b;
    private final e e;

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$j(short r6, byte r7, int r8) {
        /*
            int r7 = 68 - r7
            int r8 = r8 * 3
            int r0 = 1 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.d.c.d.$$h
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r7 = r6
            r4 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.c.d.$$j(short, byte, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        a = 1;
        c = new int[]{208685722, 174534905, 1085037742, -871158781, -623346336, -467248530, -1968119267, -726718316, -1919319741, -2119963876, 320453123, -1401971444, -491774897, -1317435000, 1245428098, -487015902, 1600245454, 1116256568};
    }

    public d(BluetoothGatt bluetoothGatt, e eVar) {
        this.e = eVar;
        this.b = bluetoothGatt;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(android.content.Context r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 1650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.c.d.c(android.content.Context, int, int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$d = new byte[]{101, -123, 127, -3};
        $$e = 10;
    }

    static void init$1() {
        $$h = new byte[]{38, SeosApduFactory.INS_GET_DATA, -39, 62};
        $$i = 46;
    }

    private static void n(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        char c2;
        int i3;
        int i4;
        char c3;
        char[] cArr;
        int length;
        int[] iArr2;
        int i5;
        n nVar = new n();
        char[] cArr2 = new char[4];
        int i10 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = c;
        char c4 = '0';
        Class cls = Integer.TYPE;
        int i11 = 16;
        int i12 = 0;
        if (iArr3 != null) {
            int i13 = $10 + 81;
            $11 = i13 % 128;
            if (i13 % 2 == 0) {
                length = iArr3.length;
                iArr2 = new int[length];
                i5 = 1;
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
                i5 = 0;
            }
            i4 = 451735595;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        int fadingEdgeLength = 2217 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int iBlue = Color.blue(i12) + 20;
                        char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c4) + 1);
                        byte b = (byte) i12;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, iBlue, cIndexOf, -1131886286, false, $$j(b, b2, b2), new Class[]{cls});
                    }
                    iArr2[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i5++;
                    i10 = i10;
                    c4 = c4;
                    i11 = i11;
                    i12 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i2 = i10;
            c2 = c4;
            i3 = i11;
            c3 = 1;
            $10 = ($11 + 29) % 128;
            iArr3 = iArr2;
        } else {
            i2 = 2;
            c2 = '0';
            i3 = 16;
            i4 = 451735595;
            c3 = 1;
        }
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = c;
        if (iArr5 != null) {
            $11 = ($10 + 103) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 2217, KeyEvent.getDeadChar(0, 0) + 20, (char) (AndroidCharacter.getMirror(c2) - '0'), -1131886286, false, $$j(b3, b4, b4), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                cArr2 = cArr2;
            }
            cArr = cArr2;
            $10 = ($11 + 117) % 128;
            iArr5 = iArr6;
        } else {
            cArr = cArr2;
        }
        char c5 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i);
                return;
            }
            int i16 = iArr[i15];
            char c10 = (char) (i16 >> 16);
            cArr[c5] = c10;
            char c11 = (char) i16;
            cArr[c3] = c11;
            char c12 = (char) (iArr[i15 + 1] >> 16);
            cArr[i2] = c12;
            char c13 = (char) iArr[i15 + 1];
            cArr[3] = c13;
            nVar.e = (c10 << 16) + c11;
            nVar.b = (c12 << 16) + c13;
            n.a(iArr4);
            int i17 = 0;
            while (i17 < i3) {
                int i18 = nVar.e ^ iArr4[i17];
                nVar.e = i18;
                int iD = n.d(i18);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i2] = nVar;
                objArr4[c3] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 + 2);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) View.MeasureSpec.getMode(0), -1545368315, false, $$j(b5, b10, (byte) (b10 - 2)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i17++;
                i3 = 16;
            }
            int i19 = nVar.e;
            int i20 = nVar.b;
            nVar.e = i20;
            nVar.b = i19;
            int i21 = i19 ^ iArr4[16];
            nVar.b = i21;
            int i22 = i20 ^ iArr4[17];
            nVar.e = i22;
            cArr[0] = (char) (i22 >>> 16);
            cArr[c3] = (char) i22;
            cArr[i2] = (char) (i21 >>> 16);
            cArr[3] = (char) i21;
            n.a(iArr4);
            int i23 = nVar.d;
            cArr3[i23 * 2] = cArr[0];
            cArr3[(i23 * 2) + 1] = cArr[c3];
            cArr3[(i23 * 2) + 2] = cArr[i2];
            cArr3[(i23 * 2) + 3] = cArr[3];
            int i24 = i2;
            Object[] objArr5 = new Object[i24];
            objArr5[c3] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                i3 = 16;
                byte b11 = (byte) 0;
                byte b12 = (byte) (b11 + 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 1199, (ViewConfiguration.getLongPressTimeout() >> 16) + 18, (char) KeyEvent.normalizeMetaState(0), -898472669, false, $$j(b11, b12, (byte) (b12 - 1)), new Class[]{Object.class, Object.class});
            } else {
                i3 = 16;
            }
            ((Method) objE4).invoke(null, objArr5);
            i2 = i24;
            c5 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void o(int r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r9 = 100 - r9
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.c.d.$$d
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r5 = r2
            r0 = r8
            goto L2b
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r7]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2b:
            int r9 = -r9
            int r9 = r9 + r0
            int r7 = r7 + 1
            r0 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.c.d.o(int, short, short, java.lang.Object[]):void");
    }

    public abstract void a(BluetoothGatt bluetoothGatt) throws com.assaabloy.mobilekeys.api.ble.b.a.c;

    @Override // java.lang.Runnable
    public void run() {
        a = (d + 33) % 128;
        try {
            a(this.b);
            int i = a + 17;
            d = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        } catch (com.assaabloy.mobilekeys.api.ble.b.a.c e) {
            this.e.a(this.b, e);
        }
    }
}
