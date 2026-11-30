package com.assaabloy.mobilekeys.api.internal.util;

import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int b;
    private static int c;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r6, short r7, byte r8) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.util.a.$$c
            int r7 = r7 * 3
            int r1 = r7 + 1
            int r6 = r6 + 117
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r6 = r6 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.a.$$e(int, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        b = 1;
        a = new char[]{31667, 31606, 31614, 31613, 31606, 31611, 31584, 31584, 31627, 31628, 31613, 31608, 31609, 31584, 31613, 31605, 31622, 31629, 31584, 31684, 31637, 31644, 31620, 31643, 31638, 31639, 31646, 31643, 31635, 31652, 31659, 31616, 31658, 31654, 31642, 31643, 31646, 31683, 31636, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31678, 31617, 31648, 31689, 31652, 31635, 31643, 31654, 31550, 31491, 31491, 31550, 31546, 31509, 31512, 31517, 31510, 31509, 31546, 31542, 31505, 31504, 31512, 31515, 31544, 31550, 31488, 31510, 31535, 31507, 31512, 31511, 31544, 31542, 31513, 31488, 31519, 31512, 31510, 31518, 31510, 31510, 31488, 31510, 31535, 31505, 31512, 31608, 31457, 31458, 31682, 31636, 31640, 31639, 31633, 31639, 31641, 31634, 31634, 31636, 31634, 31641, 31619, 31645, 31674, 31677, 31640, 31641, 31616, 31643, 31640, 31677, 31649, 31622, 31622, 31649, 31673, 31641, 31616, 31617, 31679, 31720, 31586, 31444, 31469, 31465, 31440, 31441, 31468, 31464, 31471, 31449, 31479, 31473, 31440, 31441, 31468, 31464, 31471, 31449, 31479, 31473, 31444, 31441, 31465, 31466, 31503, 31475, 31470, 31471, 31446, 31441, 31470, 31475, 31479, 31452, 31452, 31479};
    }

    public static boolean a() {
        int i = b + 39;
        c = i % 128;
        return i % 2 != 0;
    }

    private static void d(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        char[] cArr;
        String str2 = str;
        $10 = ($11 + 113) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i10 = 3;
        int i11 = iArr[3];
        char[] cArr2 = a;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i12 = 0;
            while (i12 < length) {
                try {
                    int i13 = i2;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 - 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1934 - Color.red(i13), (ViewConfiguration.getEdgeSlop() >> 16) + 20, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1365535612, false, $$e(b2, b3, b3), new Class[]{cls});
                    }
                    cArr3[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i12++;
                    i2 = i13;
                    bArr = bArr;
                    i10 = i10;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        byte[] bArr2 = bArr;
        int i14 = i2;
        char[] cArr4 = new char[i4];
        System.arraycopy(cArr2, i3, cArr4, i14, i4);
        if (bArr2 != null) {
            int i15 = ($11 + 53) % 128;
            $10 = i15;
            char[] cArr5 = new char[i4];
            sVar.e = i14;
            $11 = (i15 + 39) % 128;
            char c2 = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i4) {
                    break;
                }
                long j = 0;
                if (bArr2[i16] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr4[i16]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        int edgeSlop = 1659 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int iNormalizeMetaState = 19 - KeyEvent.normalizeMetaState(0);
                        char c3 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        byte b4 = (byte) ($$d & 7);
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, iNormalizeMetaState, c3, 1956421081, false, $$e(b4, b5, b5), new Class[]{cls, cls});
                    }
                    cArr5[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    j = 0;
                    Object[] objArr4 = {Integer.valueOf(cArr4[i16]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTapTimeout() >> 16) + 1621, 18 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -1206098790, false, $$e(b10, b11, b11), new Class[]{cls, cls});
                    }
                    cArr5[i16] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr5[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)), 54 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((Process.getThreadPriority(0) + 20) >> 6), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr4 = cArr5;
        }
        if (i11 > 0) {
            $11 = ($10 + 91) % 128;
            char[] cArr6 = new char[i4];
            System.arraycopy(cArr4, 0, cArr6, 0, i4);
            int i17 = i4 - i11;
            System.arraycopy(cArr6, 0, cArr4, i17, i11);
            System.arraycopy(cArr6, i11, cArr4, 0, i17);
        }
        if (z) {
            int i18 = $11 + 99;
            $10 = i18 % 128;
            if (i18 % 2 != 0) {
                cArr = new char[i4];
                i = 0;
            } else {
                i = 0;
                cArr = new char[i4];
            }
            sVar.e = i;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i4) {
                    break;
                }
                cArr[i19] = cArr4[(i4 - i19) - 1];
                sVar.e = i19 + 1;
                $11 = ($10 + 75) % 128;
            }
            cArr4 = cArr;
        }
        if (i5 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i4) {
                    break;
                }
                $11 = ($10 + 3) % 128;
                cArr4[i20] = (char) (cArr4[i20] - iArr[2]);
                sVar.e = i20 + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    public static boolean e(Context context) {
        b = (c + 71) % 128;
        if ((context.getApplicationInfo().flags & 2) == 0) {
            return false;
        }
        int i = c + 103;
        b = i % 128;
        if (i % 2 != 0) {
            return true;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(int r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r5 = r5 * 4
            int r5 = 99 - r5
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.util.a.$$a
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L16
            r3 = r6
            r5 = r7
            goto L2b
        L16:
            r4 = r7
            r7 = r5
            r5 = r4
        L19:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r1[r2] = r3
            if (r2 != r6) goto L29
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            r8[r6] = r5
            return
        L29:
            r3 = r0[r5]
        L2b:
            int r3 = -r3
            int r7 = r7 + r3
            int r5 = r5 + 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.util.a.f(int, byte, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{42, 38, 105, -54};
        $$b = 91;
    }

    static void init$1() {
        $$c = new byte[]{54, -75, 23, 102};
        $$d = 25;
    }

    public static Object[] a(int i, int i2) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        c = (b + 1) % 128;
        char c2 = 19;
        try {
            Object[] objArr3 = new Object[1];
            d(true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{0, 19, 34, 0}, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            d(true, "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{19, 18, 0, 3}, objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i4 = ~i;
                    int i5 = i2 + (-930767060) + (((-996149932) | i) * 614) + (((~((-929106089) | i4)) | 67174400 | (~((-201392644) | i4))) * (-1228)) + (((~(i4 | (-134218244))) | (~((-861931689) | i4))) * 614);
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    break;
                }
                String str2 = strArr[i3];
                char c3 = c2;
                try {
                    Object[] objArr5 = new Object[1];
                    d(false, "\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{37, 16, 0, 1}, objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                        int i12 = i2 + ((((~((-856772607) | i)) | 51464536) * (-283)) - 1887692052) + ((~((-805308071) | i)) * 283) + 16;
                        int i13 = i12 ^ (i12 << 13);
                        int i14 = i13 ^ (i13 >>> 17);
                        c = (b + 45) % 128;
                        break;
                    }
                    i3++;
                    c = (b + 109) % 128;
                    c2 = c3;
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                    int i15 = (~((-621834583) | i)) | 67113286;
                    int i16 = ~i;
                    int i17 = i2 + (-1823129880) + ((i15 | (~(i16 | 660600158))) * 886) + (((~(621834582 | i16)) | 105878862) * (-1772)) + ((~(i16 | 105878862)) * 886) + 16;
                    int i18 = (i17 << 13) ^ i17;
                    int i19 = i18 ^ (i18 >>> 17);
                }
            }
        } catch (Exception unused2) {
        }
        if (i != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1915;
                int i20 = 19 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                char edgeSlop = (char) (51163 - (ViewConfiguration.getEdgeSlop() >> 16));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                f(b2, b3, b3, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, i20, edgeSlop, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = -1645832618;
            long j2 = -964;
            long j3 = (((long) (-963)) * j) + j2 + (((long) 965) * jLongValue);
            long j4 = -1;
            long j5 = jLongValue ^ j4;
            long j10 = (int) Runtime.getRuntime().totalMemory();
            long j11 = j3 + (((j ^ j4) | ((j5 | j10) ^ j4)) * j2) + (j2 * ((((j10 ^ j4) | j5) ^ j4) | ((j5 | j) ^ j4))) + ((long) 1995031441);
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i21 = ((int) (j11 >> 32)) & ((-2088991750) + (((-556411299) | elapsedCpuTime) * 376) + (((~((~elapsedCpuTime) | 443170340)) | (-996818855)) * (-376)) + (((~(elapsedCpuTime | (-443170341))) | 994056070) * 376));
            int iMyUid = Process.myUid();
            int i22 = ~iMyUid;
            if ((i21 | (((int) j11) & (574057179 + (((~(1190907338 | i22)) | (~(246319071 | iMyUid))) * 210) + (((~(iMyUid | (-134480406))) | (~(i22 | (-1079068673)))) * 210)))) == 1) {
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                int iMyTid = Process.myTid();
                int i23 = ~iMyTid;
                int i24 = i2 + (-1508870332) + ((~(285323035 | i23)) * (-560)) + ((~(iMyTid | (-173953153))) * (-560)) + (((~(442390409 | i23)) | 16885778) * 560) + 16;
                int i25 = (i24 << 13) ^ i24;
                int i26 = i25 ^ (i25 >>> 17);
                ((int[]) objArr2[3])[0] = i26 ^ (i26 << 5);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int iActiveCount = Thread.activeCount();
                int i27 = ~((-608295303) | iActiveCount);
                int i28 = 451039108 + ((541184128 | i27) * (-280)) + ((i27 | (~((-119418143) | iActiveCount))) * 140);
                int i29 = ~((-67111175) | iActiveCount);
                int i30 = ~iActiveCount;
                int i31 = i2 + i28 + (((~(i30 | (-52306969))) | i29 | (~((-541184129) | i30))) * 140);
                int i32 = (i31 << 13) ^ i31;
                int i33 = i32 ^ (i32 >>> 17);
                ((int[]) objArr2[3])[0] = i33 ^ (i33 << 5);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                d(false, "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{53, 40, 125, 0}, objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        d(false, "\u0001\u0001\u0001", new int[]{93, 3, 163, 0}, objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            str = null;
                        } else {
                            b = (c + 91) % 128;
                            fileReader.close();
                            bufferedReader.close();
                            str = line;
                        }
                    } catch (Throwable th2) {
                        fileReader.close();
                        bufferedReader.close();
                        throw th2;
                    }
                } else {
                    str = null;
                }
            } catch (Exception unused3) {
            }
            try {
                Object[] objArr9 = new Object[1];
                d(true, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{96, 31, 0, 0}, objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        d(false, "\u0001", new int[]{SignalFilter.MAX_RSSI, 1, 0, 0}, objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    int i34 = c + 9;
                    b = i34 % 128;
                    zEquals = i34 % 2 == 0;
                }
            } catch (Exception unused4) {
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    d(true, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{128, 36, 182, 0}, objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            d(false, "\u0001", new int[]{SignalFilter.MAX_RSSI, 1, 0, 0}, objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader3.close();
                            bufferedReader3.close();
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        b = (c + 105) % 128;
                        zEquals2 = false;
                    }
                } catch (Exception unused5) {
                }
                if (zEquals2 && str != null) {
                    b = (c + 21) % 128;
                    Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                    int i35 = (int) Runtime.getRuntime().totalMemory();
                    int i36 = ~i35;
                    int i37 = i2 + 103507550 + (((~(i36 | (-93069539))) | 820782983) * (-1042)) + (((-93069539) | i35) * 521) + (((~(i35 | (-820782984))) | 811599621 | (~(i36 | (-83886177)))) * 521) + 16;
                    int i38 = i37 ^ (i37 << 13);
                    int i39 = i38 ^ (i38 >>> 17);
                    ((int[]) objArr13[3])[0] = i39 ^ (i39 << 5);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
            int i40 = ~i;
            int i41 = i2 + (-1285226076) + ((17319450 | i40) * (-192)) + (((~(27807610 | i40)) | 738201605) * (-384)) + (((~(i | (-10488161))) | (~(i40 | 766009215)) | (~((-738201606) | i))) * 192);
            int i42 = i41 ^ (i41 << 13);
            int i43 = i42 ^ (i42 >>> 17);
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }
}
