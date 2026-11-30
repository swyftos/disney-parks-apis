package com.assaabloy.mobilekeys.api.ble.b.c.d;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.api.ble.Movement;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class b extends Device {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int MOVEMENT_THRESHOLD = 15;
    private static int a;
    private static boolean b;
    private static int c;
    private static char[] d;
    private static boolean e;
    private static int f;
    private int lastMovementRssi;
    private com.assaabloy.mobilekeys.api.ble.b.c.d.a.e mAdvertisementPackage;
    private Movement movement;
    private final com.assaabloy.mobilekeys.api.ble.b.c.d.b.e scanRssiHolder;
    private boolean servicesDiscovered;

    private static String $$e(int i, short s, int i2) {
        int i3 = i * 2;
        int i4 = i2 + 4;
        byte[] bArr = $$c;
        int i5 = (s * 3) + 103;
        byte[] bArr2 = new byte[1 - i3];
        int i10 = 0 - i3;
        int i11 = -1;
        if (bArr == null) {
            i5 += -i4;
            i4 = i4;
            bArr = bArr;
            i11 = -1;
        }
        while (true) {
            int i12 = i11 + 1;
            bArr2[i12] = (byte) i5;
            int i13 = i4 + 1;
            if (i12 == i10) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i5 += -bArr[i13];
            i4 = i13;
            bArr = bArr3;
            i11 = i12;
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        f = 1;
        d = new char[]{10670, 10649, 10643, 10653, 10648, 10646, 10329, 10668, 10627, 10642, 10316, 10631, 10640, 10318, 10655, 10651, 10678, 10641, 10650, 10652, 10328, 10644, 10330, 10669, 10626, 10334};
        a = 359802895;
        b = true;
        e = true;
    }

    public b(String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar) {
        this(str, str2, eVar, new AmnesiacArmaSignalFilter(0.6d, AmnesiacArmaSignalFilter.SIGNAL_FILTER_RESET_TIME));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0669  */
    /* JADX WARN: Code duplicated, block: B:101:0x066d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0340  */
    /* JADX WARN: Code duplicated, block: B:51:0x0350  */
    /* JADX WARN: Code duplicated, block: B:53:0x035c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0383 A[Catch: all -> 0x03be, TryCatch #5 {all -> 0x03be, blocks: (B:55:0x0376, B:57:0x0383, B:60:0x03c1), top: B:123:0x0376, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x046c A[Catch: Exception -> 0x0610, TRY_LEAVE, TryCatch #1 {Exception -> 0x0610, blocks: (B:48:0x0348, B:54:0x035e, B:64:0x0464, B:66:0x046a, B:67:0x046b, B:68:0x046c, B:76:0x0553, B:80:0x0579, B:82:0x057f, B:83:0x0580, B:84:0x0581, B:91:0x05e8, B:92:0x0608, B:94:0x060e, B:95:0x060f, B:85:0x0599, B:87:0x05a6, B:90:0x05e2, B:69:0x0482, B:71:0x048f, B:74:0x04cf, B:55:0x0376, B:57:0x0383, B:60:0x03c1), top: B:116:0x0348, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x048f A[Catch: all -> 0x04ca, TryCatch #3 {all -> 0x04ca, blocks: (B:69:0x0482, B:71:0x048f, B:74:0x04cf), top: B:119:0x0482, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0572  */
    /* JADX WARN: Code duplicated, block: B:79:0x0575  */
    /* JADX WARN: Code duplicated, block: B:84:0x0581 A[Catch: Exception -> 0x0610, TRY_LEAVE, TryCatch #1 {Exception -> 0x0610, blocks: (B:48:0x0348, B:54:0x035e, B:64:0x0464, B:66:0x046a, B:67:0x046b, B:68:0x046c, B:76:0x0553, B:80:0x0579, B:82:0x057f, B:83:0x0580, B:84:0x0581, B:91:0x05e8, B:92:0x0608, B:94:0x060e, B:95:0x060f, B:85:0x0599, B:87:0x05a6, B:90:0x05e2, B:69:0x0482, B:71:0x048f, B:74:0x04cf, B:55:0x0376, B:57:0x0383, B:60:0x03c1), top: B:116:0x0348, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x05a6 A[Catch: all -> 0x05e0, TryCatch #0 {all -> 0x05e0, blocks: (B:85:0x0599, B:87:0x05a6, B:90:0x05e2), top: B:114:0x0599, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0613  */
    public static Object[] a(Context context, int i, int i2, int i3) throws Throwable {
        Object[] objArr;
        char c2;
        boolean zEquals;
        Object objE;
        int i4;
        Object objE2;
        int i5;
        int i10;
        int i11;
        Object objE3;
        long j;
        int i12;
        int i13;
        int i14;
        int i15 = 4;
        if (context == null) {
            Object[] objArr2 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int i16 = (int) Runtime.getRuntime().totalMemory();
            int i17 = ~i16;
            int i18 = i3 + (-124775622) + (((~((-23070471) | i17)) | (~((-143009929) | i16)) | (~((-538562577) | i16))) * 765) + (((~((-166080399) | i17)) | 23070470) * 1530) + (((~(i16 | (-166080399))) | (~(i17 | (-538562577)))) * 765);
            int i19 = i18 ^ (i18 << 13);
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr2[3])[0] = i20 ^ (i20 << 5);
            f = (c + 5) % 128;
            return objArr2;
        }
        try {
            Object[] objArr3 = new Object[1];
            g(null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, null, "\u0089\u008c\u008a\u0089\u0082\u0085\u008b\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            g(null, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 126, null, "\u0085\u0092\u0082\u0091\u0082\u0085\u0086\u0089\u0081\u0088\u0086\u0090\u008f\u008f\u008e\u0089\u008a\u008d", objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            char c3 = 16;
            Object[] objArr5 = new Object[1];
            g(null, (ViewConfiguration.getEdgeSlop() >> 16) + SignalFilter.MAX_RSSI, null, "\u0085\u0092\u0082\u0091\u0082\u0085\u0086\u0089\u0081\u0088\u0086\u0090\u008f\u008f\u008e\u0087\u0093\u008f\u0087\u0089\u0082\u008a\u0089\u0082\u0085\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            g(null, View.MeasureSpec.getMode(0) + SignalFilter.MAX_RSSI, null, "\u0094\u008d\u0081\u0090\u0092", objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                f = (c + 37) % 128;
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                int i21 = ~((-695895227) | i);
                int i22 = ~i;
                int i23 = i21 | (~(31818218 | i22));
                int i24 = ~(695895226 | i22);
                int i25 = i3 + (-205934108) + ((i23 | i24) * (-516)) + (((~((-23101611) | i)) | (~(i22 | (-8716609)))) * 516) + ((8716608 | i24) * 516) + 16;
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
            } else {
                objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i28 = ~i;
                int i29 = i3 + 1766003332 + (((~(i28 | 956943342)) | 77595649) * (-160)) + (((~(i28 | 229229897)) | 956943342) * 160);
                int i30 = (i29 << 13) ^ i29;
                int i31 = i30 ^ (i30 >>> 17);
            }
            if (((int[]) objArr[1])[0] != i) {
                return objArr;
            }
            try {
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                if (objE4 == null) {
                    int mode = 1796 - View.MeasureSpec.getMode(0);
                    int i32 = 21 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    char c4 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    byte b2 = $$a[2];
                    byte b3 = (byte) (b2 - 1);
                    byte b4 = b2;
                    Object[] objArr7 = new Object[1];
                    h(b3, b4, (byte) (b4 - 1), objArr7);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(mode, i32, c4, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE4).invoke(null, null);
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                if (objE5 == null) {
                    int size = 1796 - View.MeasureSpec.getSize(0);
                    int i33 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21;
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                    byte b5 = (byte) ($$a[2] - 1);
                    byte b10 = b5;
                    Object[] objArr8 = new Object[1];
                    h(b5, b10, b10, objArr8);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(size, i33, packedPositionType, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE5).get(null))) {
                    int i34 = f + 91;
                    c = i34 % 128;
                    if (i34 % 2 != 0) {
                        Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                        if (objE6 == null) {
                            int modifierMetaStateMask = 1795 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int fadingEdgeLength = 20 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                            char c5 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                            byte b11 = (byte) ($$a[2] - 1);
                            byte b12 = (byte) (b11 + 2);
                            Object[] objArr9 = new Object[1];
                            h(b11, b12, (byte) (b12 - 2), objArr9);
                            objE6 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, fadingEdgeLength, c5, 827385589, false, (String) objArr9[0], null);
                        }
                        set.contains(((Field) objE6).get(null));
                        throw null;
                    }
                    Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                    if (objE7 == null) {
                        int iRgb = (-16775420) - Color.rgb(0, 0, 0);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21;
                        char c10 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                        byte b13 = (byte) ($$a[r4] - 1);
                        byte b14 = (byte) (b13 + 2);
                        Object[] objArr10 = new Object[1];
                        h(b13, b14, (byte) (b14 - 2), objArr10);
                        objE7 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, iLastIndexOf, c10, 827385589, false, (String) objArr10[0], null);
                    }
                    if (set.contains(((Field) objE7).get(null))) {
                    }
                    if ((i2 & 32) == 0) {
                        f = (c + 13) % 128;
                        try {
                            if (Build.VERSION.SDK_INT > 33) {
                                i4 = c + 45;
                                f = i4 % 128;
                                if (i4 % 2 == 0) {
                                    Object[] objArr11 = new Object[1];
                                    g(null, 15 << ExpandableListView.getPackedPositionType(1L), null, "\u0088\u0084\u0087\u008a\u0090\u0098\u0081\u008d\u008d\u0099\u0098\u008a\u0083\u0097\u0083\u0096\u0090\u0090\u0095\u0089\u0086\u0082\u0086\u0095\u0088\u0089\u008a\u0095", objArr11);
                                    try {
                                        Object[] objArr12 = {((String) objArr11[0]).intern()};
                                        objE3 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                        if (objE3 == null) {
                                            int i35 = 2099 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                            int iAxisFromString = 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                            char cRed = (char) (60986 - Color.red(0));
                                            byte b15 = $$a[r4];
                                            byte b16 = (byte) (b15 - 1);
                                            byte b17 = b15;
                                            Object[] objArr13 = new Object[1];
                                            h(b16, b17, (byte) (b17 - 1), objArr13);
                                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i35, iAxisFromString, cRed, -2008793813, false, (String) objArr13[0], new Class[]{String.class});
                                        }
                                        long jLongValue = ((Long) ((Method) objE3).invoke(null, objArr12)).longValue();
                                        long j2 = 738059131;
                                        long j3 = -1;
                                        long j4 = jLongValue ^ j3;
                                        long j5 = 494;
                                        long j10 = j2 ^ j3;
                                        long j11 = ((long) i) ^ j3;
                                        j = (((long) 495) * j2) + (((long) (-493)) * jLongValue) + (((long) (-988)) * (j2 | j4)) + ((jLongValue | j10 | j11) * j5) + (j5 * (((j10 | j4) ^ j3) | ((j11 | jLongValue) ^ j3) | ((j2 | jLongValue) ^ j3))) + ((long) 170475317);
                                        i12 = ~i;
                                        i13 = ((int) (j << c3)) & ((-1733446186) + (((~((-239952971) | i12)) | (~((-1197273441) | i))) * 217) + (((~((-239952971) | i)) | 105668672) * 217) + (((~((-1197273441) | i12)) | 239952970) * 217));
                                        i14 = ~(969698555 | i12);
                                        if ((i13 | (((int) j) & ((-411487603) + ((1073811712 | i14) * (-712)) + (((~(i12 | (-1073811713))) | (~(2043510267 | i))) * (-712)) + (((-1888042331) | i14) * 712)))) == 1) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } catch (Throwable th2) {
                                        Throwable cause = th2.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                        throw th2;
                                    }
                                } else {
                                    Object[] objArr14 = new Object[1];
                                    g(null, 127 - ExpandableListView.getPackedPositionType(0L), null, "\u0088\u0084\u0087\u008a\u0090\u0098\u0081\u008d\u008d\u0099\u0098\u008a\u0083\u0097\u0083\u0096\u0090\u0090\u0095\u0089\u0086\u0082\u0086\u0095\u0088\u0089\u008a\u0095", objArr14);
                                    try {
                                        Object[] objArr15 = {((String) objArr14[0]).intern()};
                                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                        if (objE2 == null) {
                                            int iResolveOpacity = 2099 - Drawable.resolveOpacity(0, 0);
                                            int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                            char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 60986);
                                            byte b18 = $$a[r4];
                                            byte b19 = (byte) (b18 - 1);
                                            byte b20 = b18;
                                            Object[] objArr16 = new Object[1];
                                            h(b19, b20, (byte) (b20 - 1), objArr16);
                                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity, maximumDrawingCacheSize, touchSlop, -2008793813, false, (String) objArr16[0], new Class[]{String.class});
                                        }
                                        long jLongValue2 = ((Long) ((Method) objE2).invoke(null, objArr15)).longValue();
                                        long j12 = -515888405;
                                        long j13 = -272;
                                        long j14 = -1;
                                        long j15 = j12 ^ j14;
                                        long j16 = i;
                                        long j17 = (((long) 273) * j12) + (((long) (-271)) * jLongValue2) + (((((j15 | (jLongValue2 ^ j14)) | (j16 ^ j14)) ^ j14) | (((j12 | jLongValue2) | j16) ^ j14)) * j13) + (j13 * (((j15 | jLongValue2) ^ j14) | ((j15 | j16) ^ j14))) + (((long) 272) * (jLongValue2 | ((j12 | j16) ^ j14))) + ((long) 1424422853);
                                        int i36 = ~i;
                                        i5 = ((int) (j17 >> 32)) & ((-253581906) + ((i | 553649568) * 988) + (((~(923053473 | i36)) | 144769032) * (-1976)) + ((553649568 | (~((-514172938) | i)) | (~(i36 | 514172937))) * 988));
                                        i10 = (int) j17;
                                        i11 = ~(((int) SystemClock.uptimeMillis()) | (-2130310489));
                                        if ((i5 | (i10 & (((((-1471572727) | i11) * (-658)) - 1437225753) + ((i11 | 675910920) * 658)))) == 1) {
                                            zEquals = true;
                                        } else {
                                            zEquals = false;
                                        }
                                    } catch (Throwable th3) {
                                        Throwable cause2 = th3.getCause();
                                        if (cause2 != null) {
                                            throw cause2;
                                        }
                                        throw th3;
                                    }
                                }
                            } else {
                                Object[] objArr17 = new Object[1];
                                g(null, Color.green(0) + SignalFilter.MAX_RSSI, null, "\u008a\u0090\u0098\u0081\u008d\u008d\u0099\u0098\u008a\u0083\u0087\u0085\u0084", objArr17);
                                try {
                                    Object[] objArr18 = {((String) objArr17[0]).intern()};
                                    objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                    if (objE == null) {
                                        int iCombineMeasuredStates = 976 - View.combineMeasuredStates(0, 0);
                                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                                        char cIndexOf = (char) (8783 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                                        byte b21 = (byte) ($$a[r4] - 1);
                                        byte b22 = b21;
                                        Object[] objArr19 = new Object[1];
                                        h(b21, b22, b22, objArr19);
                                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates, jumpTapTimeout, cIndexOf, 396302935, false, (String) objArr19[0], new Class[]{String.class});
                                    }
                                    Object objInvoke2 = ((Method) objE).invoke(null, objArr18);
                                    Object[] objArr20 = new Object[1];
                                    g(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u009a", objArr20);
                                    zEquals = objInvoke2.equals(((String) objArr20[0]).intern());
                                } catch (Throwable th4) {
                                    Throwable cause3 = th4.getCause();
                                    if (cause3 != null) {
                                        throw cause3;
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Exception unused) {
                            zEquals = false;
                        }
                        if (zEquals) {
                            Object[] objArr21 = {new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                            int i37 = ~i;
                            int i38 = i3 + (-27574076) + (((~(i37 | (-538689537))) | (~((-189019739) | i37))) * (-184)) + ((2085 | (~((-189021824) | i37)) | (~((-538691622) | i37))) * 184) + 754903896;
                            int i39 = i38 ^ (i38 << 13);
                            int i40 = i39 ^ (i39 >>> 17);
                            return objArr21;
                        }
                        c2 = 0;
                        i15 = 4;
                    } else {
                        c2 = 0;
                    }
                    Object[] objArr22 = new Object[i15];
                    int[] iArr = new int[1];
                    objArr22[c2] = iArr;
                    int[] iArr2 = new int[1];
                    objArr22[1] = iArr2;
                    objArr22[r3] = new int[1];
                    iArr[c2] = i;
                    iArr2[c2] = i;
                    objArr22[r4] = null;
                    int iNextInt = new Random().nextInt();
                    int i41 = ~iNextInt;
                    int i42 = i3 + 1855982270 + (((~((-504403644) | i41)) | (~((-223309802) | iNextInt))) * 210) + (((~(iNextInt | (-303075347))) | (~(i41 | (-21981505)))) * 210);
                    int i43 = i42 ^ (i42 << 13);
                    int i44 = i43 ^ (i43 >>> 17);
                    ((int[]) objArr22[r3])[0] = i44 ^ (i44 << 5);
                    return objArr22;
                }
                c3 = 16;
                if (Build.VERSION.SDK_INT == 30) {
                    c = (f + 79) % 128;
                    Object[] objArr23 = {new int[]{i}, new int[]{i}, null, new int[1]};
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i45 = i3 + 946820488 + (((~(startUptimeMillis | 840778941)) | 113065496) * (-668)) + ((840778941 | (~(113065496 | startUptimeMillis))) * 1336) + ((startUptimeMillis | 918388413) * 668);
                    int i46 = i45 ^ (i45 << 13);
                    int i47 = i46 ^ (i46 >>> 17);
                    ((int[]) objArr23[r3])[0] = i47 ^ (i47 << 5);
                    return objArr23;
                }
                if ((i2 & 32) == 0) {
                    f = (c + 13) % 128;
                    if (Build.VERSION.SDK_INT > 33) {
                        i4 = c + 45;
                        f = i4 % 128;
                        if (i4 % 2 == 0) {
                            Object[] objArr110 = new Object[1];
                            g(null, 15 << ExpandableListView.getPackedPositionType(1L), null, "\u0088\u0084\u0087\u008a\u0090\u0098\u0081\u008d\u008d\u0099\u0098\u008a\u0083\u0097\u0083\u0096\u0090\u0090\u0095\u0089\u0086\u0082\u0086\u0095\u0088\u0089\u008a\u0095", objArr110);
                            Object[] objArr111 = {((String) objArr110[0]).intern()};
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                            if (objE3 == null) {
                                int i310 = 2099 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                                int iAxisFromString2 = 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                char cRed2 = (char) (60986 - Color.red(0));
                                byte b110 = $$a[r4];
                                byte b111 = (byte) (b110 - 1);
                                byte b112 = b110;
                                Object[] objArr112 = new Object[1];
                                h(b111, b112, (byte) (b112 - 1), objArr112);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i310, iAxisFromString2, cRed2, -2008793813, false, (String) objArr112[0], new Class[]{String.class});
                            }
                            long jLongValue3 = ((Long) ((Method) objE3).invoke(null, objArr111)).longValue();
                            long j18 = 738059131;
                            long j19 = -1;
                            long j20 = jLongValue3 ^ j19;
                            long j21 = 494;
                            long j110 = j18 ^ j19;
                            long j111 = ((long) i) ^ j19;
                            j = (((long) 495) * j18) + (((long) (-493)) * jLongValue3) + (((long) (-988)) * (j18 | j20)) + ((jLongValue3 | j110 | j111) * j21) + (j21 * (((j110 | j20) ^ j19) | ((j111 | jLongValue3) ^ j19) | ((j18 | jLongValue3) ^ j19))) + ((long) 170475317);
                            i12 = ~i;
                            i13 = ((int) (j << c3)) & ((-1733446186) + (((~((-239952971) | i12)) | (~((-1197273441) | i))) * 217) + (((~((-239952971) | i)) | 105668672) * 217) + (((~((-1197273441) | i12)) | 239952970) * 217));
                            i14 = ~(969698555 | i12);
                            if ((i13 | (((int) j) & ((-411487603) + ((1073811712 | i14) * (-712)) + (((~(i12 | (-1073811713))) | (~(2043510267 | i))) * (-712)) + (((-1888042331) | i14) * 712)))) == 1) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else {
                            Object[] objArr113 = new Object[1];
                            g(null, 127 - ExpandableListView.getPackedPositionType(0L), null, "\u0088\u0084\u0087\u008a\u0090\u0098\u0081\u008d\u008d\u0099\u0098\u008a\u0083\u0097\u0083\u0096\u0090\u0090\u0095\u0089\u0086\u0082\u0086\u0095\u0088\u0089\u008a\u0095", objArr113);
                            Object[] objArr114 = {((String) objArr113[0]).intern()};
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                            if (objE2 == null) {
                                int iResolveOpacity2 = 2099 - Drawable.resolveOpacity(0, 0);
                                int maximumDrawingCacheSize2 = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                char touchSlop2 = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 60986);
                                byte b113 = $$a[r4];
                                byte b114 = (byte) (b113 - 1);
                                byte b23 = b113;
                                Object[] objArr115 = new Object[1];
                                h(b114, b23, (byte) (b23 - 1), objArr115);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iResolveOpacity2, maximumDrawingCacheSize2, touchSlop2, -2008793813, false, (String) objArr115[0], new Class[]{String.class});
                            }
                            long jLongValue4 = ((Long) ((Method) objE2).invoke(null, objArr114)).longValue();
                            long j112 = -515888405;
                            long j113 = -272;
                            long j114 = -1;
                            long j115 = j112 ^ j114;
                            long j116 = i;
                            long j117 = (((long) 273) * j112) + (((long) (-271)) * jLongValue4) + (((((j115 | (jLongValue4 ^ j114)) | (j116 ^ j114)) ^ j114) | (((j112 | jLongValue4) | j116) ^ j114)) * j113) + (j113 * (((j115 | jLongValue4) ^ j114) | ((j115 | j116) ^ j114))) + (((long) 272) * (jLongValue4 | ((j112 | j116) ^ j114))) + ((long) 1424422853);
                            int i311 = ~i;
                            i5 = ((int) (j117 >> 32)) & ((-253581906) + ((i | 553649568) * 988) + (((~(923053473 | i311)) | 144769032) * (-1976)) + ((553649568 | (~((-514172938) | i)) | (~(i311 | 514172937))) * 988));
                            i10 = (int) j117;
                            i11 = ~(((int) SystemClock.uptimeMillis()) | (-2130310489));
                            if ((i5 | (i10 & (((((-1471572727) | i11) * (-658)) - 1437225753) + ((i11 | 675910920) * 658)))) == 1) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        }
                    } else {
                        Object[] objArr116 = new Object[1];
                        g(null, Color.green(0) + SignalFilter.MAX_RSSI, null, "\u008a\u0090\u0098\u0081\u008d\u008d\u0099\u0098\u008a\u0083\u0087\u0085\u0084", objArr116);
                        Object[] objArr117 = {((String) objArr116[0]).intern()};
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                        if (objE == null) {
                            int iCombineMeasuredStates2 = 976 - View.combineMeasuredStates(0, 0);
                            int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 19;
                            char cIndexOf2 = (char) (8783 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                            byte b24 = (byte) ($$a[r4] - 1);
                            byte b25 = b24;
                            Object[] objArr118 = new Object[1];
                            h(b24, b25, b25, objArr118);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iCombineMeasuredStates2, jumpTapTimeout2, cIndexOf2, 396302935, false, (String) objArr118[0], new Class[]{String.class});
                        }
                        Object objInvoke3 = ((Method) objE).invoke(null, objArr117);
                        Object[] objArr24 = new Object[1];
                        g(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u009a", objArr24);
                        zEquals = objInvoke3.equals(((String) objArr24[0]).intern());
                    }
                    if (zEquals) {
                        Object[] objArr25 = {new int[]{i}, new int[]{i ^ 10}, null, new int[]{i40 ^ (i40 << 5)}};
                        int i312 = ~i;
                        int i313 = i3 + (-27574076) + (((~(i312 | (-538689537))) | (~((-189019739) | i312))) * (-184)) + ((2085 | (~((-189021824) | i312)) | (~((-538691622) | i312))) * 184) + 754903896;
                        int i314 = i313 ^ (i313 << 13);
                        int i48 = i314 ^ (i314 >>> 17);
                        return objArr25;
                    }
                    c2 = 0;
                    i15 = 4;
                } else {
                    c2 = 0;
                }
                Object[] objArr26 = new Object[i15];
                int[] iArr3 = new int[1];
                objArr26[c2] = iArr3;
                int[] iArr4 = new int[1];
                objArr26[1] = iArr4;
                objArr26[r3] = new int[1];
                iArr3[c2] = i;
                iArr4[c2] = i;
                objArr26[r4] = null;
                int iNextInt2 = new Random().nextInt();
                int i49 = ~iNextInt2;
                int i410 = i3 + 1855982270 + (((~((-504403644) | i49)) | (~((-223309802) | iNextInt2))) * 210) + (((~(iNextInt2 | (-303075347))) | (~(i49 | (-21981505)))) * 210);
                int i411 = i410 ^ (i410 << 13);
                int i412 = i411 ^ (i411 >>> 17);
                ((int[]) objArr26[r3])[0] = i412 ^ (i412 << 5);
                return objArr26;
            } catch (Throwable th5) {
                Throwable cause4 = th5.getCause();
                if (cause4 != null) {
                    throw cause4;
                }
                throw th5;
            }
        } catch (Throwable th6) {
            Throwable cause5 = th6.getCause();
            if (cause5 != null) {
                throw cause5;
            }
            throw th6;
        }
    }

    private static void g(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        int length;
        char[] cArr;
        int i2;
        String str3 = str2;
        $10 = ($11 + 11) % 128;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 23) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr3 = d;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i3 = $10 + 61;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                length = cArr3.length;
                cArr = new char[length];
                i2 = 1;
            } else {
                length = cArr3.length;
                cArr = new char[length];
                i2 = 0;
            }
            while (i2 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i2])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 283, (KeyEvent.getMaxKeyCode() >> 16) + 46, (char) (ViewConfiguration.getLongPressTimeout() >> 16), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i2++;
                    $11 = ($10 + 11) % 128;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr;
        }
        Object[] objArr3 = {Integer.valueOf(a)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1678 - (Process.myPid() >> 22), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 21, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 8384), 716742762, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (e) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                $11 = ($10 + 93) % 128;
                cArr4[i4] = (char) (cArr3[bArr[(i5 - 1) - i4] + i] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 47 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (View.getDefaultSize(0, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (b) {
            int length3 = cArr2.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i10] = (char) (cArr3[cArr2[(i11 - 1) - i10] - i] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(0) + 236, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 45, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            $11 = ($10 + 109) % 128;
            while (true) {
                int i12 = iVar.a;
                int i13 = iVar.d;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    $11 = ($10 + 73) % 128;
                    cArr6[i12] = (char) (cArr3[iArr[(i13 - 1) - i12] - i] - iIntValue);
                    iVar.a = i12 + 1;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void h(int r7, byte r8, short r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 4
            int r9 = 3 - r9
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.c.d.b.$$a
            int r8 = r8 + 98
            int r7 = r7 * 4
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r8 = r9
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L2c:
            int r9 = r9 + r3
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.b.h(int, byte, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{31, -41, 1, -40};
        $$b = 124;
    }

    static void init$1() {
        $$c = new byte[]{49, 8, 92, -15};
        $$d = 201;
    }

    private void updateDirection(int i) {
        int i2 = (f + 33) % 128;
        c = i2;
        int i3 = i - this.lastMovementRssi;
        if (i3 > 15) {
            this.movement = Movement.TOWARDS;
            this.lastMovementRssi = i;
            return;
        }
        if (i3 < -15) {
            f = (i2 + 1) % 128;
            this.movement = Movement.AWAY;
            this.lastMovementRssi = i;
        } else {
            this.movement = Movement.STATIC;
            int i4 = c + 49;
            f = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 94 / 0;
            }
        }
    }

    private void updateRssi(int i, long j, RssiSensitivity rssiSensitivity) {
        f = (c + 67) % 128;
        if (i < 0) {
            this.scanRssiHolder.e(i, j, rssiSensitivity);
            updateDirection(this.scanRssiHolder.a());
            c = (f + 121) % 128;
        }
    }

    public boolean equals(Object obj) {
        c = (f + 77) % 128;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        boolean zEquals = super.address().equals(((b) obj).address());
        f = (c + 7) % 128;
        return zEquals;
    }

    protected com.assaabloy.mobilekeys.api.ble.b.c.d.a.e getAdvertisementPackage() {
        int i = f;
        int i2 = i + 69;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar = this.mAdvertisementPackage;
        c = (i + 123) % 128;
        return eVar;
    }

    protected Movement getPeripheralMovement() {
        int i = f;
        Movement movement = this.movement;
        c = (i + 123) % 128;
        return movement;
    }

    protected com.assaabloy.mobilekeys.api.ble.b.c.d.b.e getScanRssiHolder() {
        int i = c;
        int i2 = i + 99;
        f = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.ble.b.c.d.b.e eVar = this.scanRssiHolder;
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        int i5 = i + 11;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return eVar;
        }
        throw null;
    }

    public int hashCode() {
        c = (f + 21) % 128;
        int iHashCode = address().hashCode();
        int i = f + 107;
        c = i % 128;
        if (i % 2 != 0) {
            int i2 = 56 / 0;
        }
        return iHashCode;
    }

    boolean isServicesDiscovered() {
        int i = (c + 39) % 128;
        f = i;
        boolean z = this.servicesDiscovered;
        int i2 = i + 65;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return z;
    }

    void servicesDiscovered() {
        int i = (c + 55) % 128;
        f = i;
        this.servicesDiscovered = true;
        c = (i + 13) % 128;
    }

    protected void update(i iVar, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar, RssiSensitivity rssiSensitivity) {
        c = (f + 45) % 128;
        int i = iVar.d;
        long j = iVar.c;
        this.mAdvertisementPackage = eVar;
        setName(eVar.d);
        updateRssi(i, j, rssiSensitivity);
        int i2 = f + 29;
        c = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
    }

    public b(String str, String str2, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar, SignalFilter signalFilter) {
        super(str, str2);
        this.servicesDiscovered = false;
        this.movement = Movement.STATIC;
        this.lastMovementRssi = Integer.MIN_VALUE;
        this.mAdvertisementPackage = eVar;
        this.scanRssiHolder = new com.assaabloy.mobilekeys.api.ble.b.c.d.b.e(signalFilter);
    }
}
