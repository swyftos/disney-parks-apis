package com.assaabloy.mobilekeys.api.ble.b.c.d.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int f;
    private static int g;
    private static byte[] h;
    private static short[] i;
    private static int j;
    private static int l;
    private static int o;
    private final SignalFilter a;
    private long b;
    private final Queue<Long> c;
    private int d;
    private int e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r7, short r8, int r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.b.e.$$c
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r9 = 101 - r9
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r9
            r9 = r7
            goto L2b
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r7 = -r7
            int r9 = r9 + 1
            int r7 = r7 + r0
            r0 = r9
            r9 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.b.e.$$e(short, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        o = 0;
        l = 1;
        f = -1528053329;
        g = 1280141333;
        j = 1125998785;
        h = new byte[]{-9, 26, -12, 109, -10, 7, 24, -79, 109, 124, -12, 109, -10, 103, 56, 33, -14, -15, -16, 101, -3, 96, -69, SeosApduFactory.INS_SELECT_AID, SeosApduFactory.INS_AUTHENTICATE, 73, -83, -90, 87, -79, -82, -86, -81, -88, -68, -99, 127, -67, -82, -4, 45, -104, 50, -42, -1, 40, -54, -41, -45, -48, -47, -11, -122, -54, 52, -48, -69, 19, -1, -4, 36, -1, -42, -31, -24, 35, -46, -45, -48, -25, 47, -32, -95, -65, -88, -65, 47, 124, -9, 39, 54, 63, 38, 56, 46, 13, 43, 63, 17, -9, 39, 41, 56, 107, -27, 53, 37, 35, 102, -12, -39, 57, 18, 31, -84, -89, 28, -90, 20, -75, 27, -89, 80, -39, 27, 44, 44, 44, 44, 44, 44, 44};
    }

    public e(SignalFilter signalFilter) {
        this.c = new ArrayDeque(50);
        this.a = signalFilter;
        this.d = SignalFilter.MIN_RSSI;
    }

    static void init$0() {
        $$a = new byte[]{73, -52, -54, SeosApduFactory.INS_SELECT_ADF};
        $$b = 51;
    }

    static void init$1() {
        $$c = new byte[]{22, 69, 123, -67};
        $$d = 103;
    }

    private static void k(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        long j2;
        int i10;
        int i11;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i12 = 2;
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(g)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1143 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) KeyEvent.normalizeMetaState(0), -1683136635, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i15 = iIntValue == -1 ? 1 : 0;
            if (i15 != 0) {
                $10 = ($11 + 103) % 128;
                byte[] bArr = h;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j2 = -4629929882874451924L;
                    while (i16 < length) {
                        int i17 = $11 + 37;
                        int i18 = i13;
                        $10 = i17 % 128;
                        if (i17 % i12 != 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, i14) + 1348;
                                int iCombineMeasuredStates = View.combineMeasuredStates(i14, i14) + 19;
                                char threadPriority = (char) (40574 - ((Process.getThreadPriority(i14) + 20) >> 6));
                                byte b4 = (byte) i14;
                                byte b5 = b4;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iCombineMeasuredStates, threadPriority, 174696306, false, $$e(b4, b5, b5), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            Object[] objArr4 = {Integer.valueOf(bArr[i16])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE3 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1349, 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 40575), 174696306, false, $$e(b10, b11, b11), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i16++;
                        }
                        i13 = i18;
                        i12 = 2;
                        i14 = 0;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i13;
                if (bArr != null) {
                    byte[] bArr3 = h;
                    Object[] objArr5 = new Object[2];
                    objArr5[i5] = Integer.valueOf(f);
                    objArr5[0] = Integer.valueOf(i3);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1143, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20, (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), -1683136635, false, $$e(b12, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j2)) + ((int) (((long) g) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) i[i3 + ((int) (((long) f) ^ j2))]) ^ j2)) + ((int) (((long) g) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) f) ^ j2)) + i15;
                int i19 = j;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i19);
                objArr6[i5] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b14 = (byte) 0;
                    byte b15 = b14;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(0, 0) + 2158, ImageFormat.getBitsPerPixel(0) + 21, (char) (Color.alpha(0) + 9700), 936435359, false, $$e(b14, b15, (byte) (b15 + 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = h;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i20 = 0; i20 < length2; i20++) {
                        bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $11 = ($10 + 53) % 128;
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    $11 = ($10 + 85) % 128;
                    if (i11 != 0) {
                        byte[] bArr6 = h;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i21]) ^ j2)) + s)) ^ b));
                    } else {
                        short[] sArr = i;
                        int i22 = lVar.c;
                        lVar.c = i22 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i22]) ^ j2)) + s)) ^ b));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 + 4
            int r7 = 100 - r7
            int r6 = r6 * 3
            int r6 = 1 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.b.e.$$a
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L13
            r4 = r7
            r3 = r2
            r7 = r6
            goto L27
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r7
            int r5 = r5 + 1
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            r4 = r0[r5]
        L27:
            int r7 = r7 + r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.b.e.m(short, byte, short, java.lang.Object[]):void");
    }

    public final int a() {
        int i2 = o + 103;
        int i3 = i2 % 128;
        l = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.d;
        int i5 = i3 + 115;
        o = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 75 / 0;
        }
        return i4;
    }

    public final long c() {
        int i2 = o + 37;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            return this.b;
        }
        long j2 = this.b;
        int i3 = 28 / 0;
        return j2;
    }

    public final int d() {
        int i2 = l;
        int i3 = this.e;
        o = (i2 + 59) % 128;
        return i3;
    }

    public final Collection<Long> e() {
        int i2 = (o + 23) % 128;
        l = i2;
        Queue<Long> queue = this.c;
        o = (i2 + 105) % 128;
        return queue;
    }

    public final void e(int i2, long j2, RssiSensitivity rssiSensitivity) {
        l = (o + 53) % 128;
        this.b = j2;
        this.d = ((int) this.a.filter(i2)) + rssiSensitivity.value();
        this.e = i2;
        this.c.add(Long.valueOf(j2));
        if (this.c.size() > 50) {
            o = (l + 95) % 128;
            this.c.remove();
        }
    }

    public e() {
        this(new AmnesiacArmaSignalFilter(0.6d, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME));
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 1618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.b.e.e(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
