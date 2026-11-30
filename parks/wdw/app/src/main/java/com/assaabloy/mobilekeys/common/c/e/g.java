package com.assaabloy.mobilekeys.common.c.e;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.o;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    private static int b;
    private static short[] c;
    private static int d;
    private static int e;
    private static char[] f;
    private static long h;
    private static int i;
    private static int j;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r8 = 4 - r8
            int r7 = 111 - r7
            byte[] r0 = com.assaabloy.mobilekeys.common.c.e.g.$$a
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2d
        L15:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r8 = r8 + 1
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.e.g.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        i = 1;
        d = -1170781265;
        e = 1280141412;
        b = 94135508;
        a = new byte[]{-111, 112, -109, 117, -126, -5, -99, -2, -128, 44, 47, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -122, -123, -128, -15, -103, -48, -49, -110, -10, -6, -69, -122, -123, -128, -15, -103, -48, -49, -111, 46, SeosApduFactory.INS_SELECT_AID, -127, -21, -123, -22, -14, -2, -21, -63, -56, -16, SeosApduFactory.INS_RESPONSE, -30, -12, -23, 46, -1, -56, -22, 42, -7, 54, -11, -29, SeosApduFactory.INS_PUT_DATA, -21, 41, -41, -62, -99, 44, -29, -6, 29, -52, 33, -32, -50, 6, -10, 28, 10, SeosApduFactory.INS_CORE_ADMINISTRATION, 42, -59, -55, 74, -78, 6, 29, -11, 6, -49, 24, 49, -62, -13, -14, -55, 30, -10, 25, -18, 103, 2, 16, 108, 98, 2, 110, 23, 31, -111, -96, -42, -94, -15, -17, -62, SeosApduFactory.INS_REMOVE, -43, -11, -63, -35, 61, -115, -41, SeosApduFactory.INS_FS_OPS, -17, 120, SeosApduFactory.INS_SELECT_ADF, 64, 23, -76, 87, 89, 109, -79, 89, -25, 49, -105, 60, 56, -25, 61, 53, -32, SeosApduFactory.INS_REMOVE, SeosApduFactory.INS_RESPONSE, -36, 49, -105, 51, SeosApduFactory.INS_REMOVE, 59, -23, 60, -10, 50, 16, 35, 63, 96, 62, 54, 103, 110, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 111, 106, 56, -34, 79, -1, 103, 110, 103, 118, -10, 102, 104, 52, 62, 23, 35, 55, -90, 46, 8, 22, 52};
        f = new char[]{21477, 54880, 22757, 49988, 17871, 51303, 29352, 62728, 32668, 57860, 25713, 61180, 4435, 39872, 7781, 32956, 2842, 36245, 12315, 47659, 15599, 42780, 10635, 44157, 55025, 22793, 50134, 17989, 51255, 29385, 62809, 32724, 57889, 25762, 61242, 4501, 37910, 7781, 12647, 46308, 14853, 41423, 10098, 43654, 4098, 38825, 7485, 32958, 1672, 35962, 29673, 63856, 31893, 57873, 27112, 61189, 21221, 55535, 24146, 50662, 19298, 52873, 46109, 15262, 41316, 9373, 43665, 4199, 38867, 29998, 61615, 32311, 58775, 25368, 61152, 21631, 54147, 22876, 50398, 17069, 51233, 14210, 48407, 14591, 42547, 11756, 43854, 5853, 40113, 6706, 33169, 3855, 62628, 28968, 65451, 25657, 58010, 28518, 54780, 21056, 55508, 17752, 49922, 18872, 46597, 15508, 47456, 10228, 44113, 30451, 62322, 32234, 58954, 24773, 60733, 22434, 53342, 23169, 50947, 16752, 52220, 13407, 48842, 15138, 42478, 11778, 43153, 5440, 40776, 6635, 33367, 3277, 35121, 62373, 31785, 59059, 25353, 60788, 22501, 53329, 23237, 50976, 25609, 57740, 28425, 62632, 29301, 65494, 17746, 49890, 18534, 54767, 21382, 55565, 9906, 44155, 10692, 46932, 15601, 47737, 1969, 36266, 2846, 37047, 7715, 39880, 57685, 28372, 62572, 29176, 65439, 17680, 49793, 18480, 54720, 21337, 55504, 9851, 41954, 37683, 5810, 38954, 906, 34053, 2301, 45666, 13726, 48961, 8899, 42160, 11836, 53663, 23306, 57058, 16430, 52162, 19793, 61568, 31371, 64547, 26515, 59656, 27889, 5750, 39417, 844, 34509, 7972, 39592, 5163, 36794, 2318, 34023, 15997, 47556, 13136, 44745, 10391, 41580, 24027, 55109, 21207, 52323, 18378, 49475, 31964, 63136, 28715, 60292, 25883};
        h = 4927722811957277005L;
    }

    public static boolean b(Context context) throws Throwable {
        i = (j + 31) % 128;
        Object[] objArr = new Object[1];
        g((byte) (80 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), Color.rgb(0, 0, 0) - 1221659784, 159767676 - ImageFormat.getBitsPerPixel(0), (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') - 72, objArr);
        boolean zIsInteractive = ((PowerManager) context.getSystemService(((String) objArr[0]).intern())).isInteractive();
        i = (j + 91) % 128;
        return zIsInteractive;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 1675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.common.c.e.g.d(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void g(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j2;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(e)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getTouchSlop() >> 8) + 19, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 1), -1683136635, false, $$c(b3, (byte) (b3 | 11), b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                i5 = 1;
            } else {
                $11 = ($10 + 21) % 128;
                i5 = 0;
            }
            if (i5 != 0) {
                byte[] bArr = a;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    j2 = 0;
                    while (i15 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b4 = (byte) i14;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.getDefaultSize(i14, i14) + 1348, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i14) + 19, (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 40574), 174696306, false, $$c(b4, (byte) (b4 | 10), b4), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        i13 = i13;
                        i14 = i14;
                    }
                    bArr = bArr2;
                } else {
                    j2 = 0;
                }
                i10 = i13;
                int i16 = i14;
                if (bArr != null) {
                    $10 = ($11 + 109) % 128;
                    byte[] bArr3 = a;
                    Object[] objArr4 = new Object[2];
                    objArr4[i10] = Integer.valueOf(d);
                    objArr4[i16] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b5 = (byte) i16;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1143 - (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)), View.getDefaultSize(i16, i16) + 19, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i16, i16)), -1683136635, false, $$c(b5, (byte) (b5 | 11), b5), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) c[i3 + ((int) (((long) d) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) e) ^ (-4629929882874451924L))));
                }
            } else {
                i10 = 1;
                j2 = 0;
            }
            if (iIntValue > 0) {
                $10 = ($11 + 63) % 128;
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) d) ^ (-4629929882874451924L))) + i5;
                int i17 = b;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i17);
                objArr5[i10] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 21 - (Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 9700), 936435359, false, $$c(b10, (byte) (b10 | 13), b10), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = a;
                if (bArr4 != null) {
                    $10 = ($11 + 13) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i18 = 0; i18 < length2; i18++) {
                        bArr5[i18] = (byte) (((long) bArr4[i18]) ^ (-4629929882874451924L));
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $11 = ($10 + 39) % 128;
                    i12 = i10;
                    i11 = i12;
                } else {
                    i11 = i10;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        byte[] bArr6 = a;
                        int i19 = lVar.c;
                        lVar.c = i19 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i19]) ^ (-4629929882874451924L))) + s)) ^ b2));
                    } else {
                        short[] sArr = c;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i20]) ^ (-4629929882874451924L))) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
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

    static void init$0() {
        $$a = new byte[]{94, 48, -70, SeosApduFactory.INS_SELECT_ADF};
        $$b = 182;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0183  */
    /* JADX WARN: Code duplicated, block: B:36:0x0184  */
    private static void k(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        Throwable cause;
        int i4;
        int i5;
        o oVar = new o();
        long[] jArr = new long[i2];
        oVar.a = 0;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i2) {
                break;
            }
            $10 = ($11 + 55) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(f[i3 + i10])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i4 = -171558535;
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 + 1);
                    i5 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1217, 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1), 1794125508, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
                } else {
                    i4 = -171558535;
                    i5 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j2 = i10;
                long j3 = h;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[i5] = Long.valueOf(j3);
                objArr3[r10] = Long.valueOf(j2);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 2100;
                    int i11 = 19 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    char absoluteGravity = (char) (60986 - Gravity.getAbsoluteGravity(0, 0));
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    String str$$c = $$c(b4, b5, b5);
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i11, absoluteGravity, -386512572, false, str$$c, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i10] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i5];
                objArr4[1] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 2386, (ViewConfiguration.getEdgeSlop() >> 16) + 17, (char) (4678 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        while (true) {
            int i12 = oVar.a;
            if (i12 >= i2) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 125) % 128;
            cArr[i12] = (char) jArr[i12];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2385 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), 17 - Color.green(0), (char) (View.resolveSize(0, 0) + 4679), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $10 = ($11 + 73) % 128;
        }
    }
}
