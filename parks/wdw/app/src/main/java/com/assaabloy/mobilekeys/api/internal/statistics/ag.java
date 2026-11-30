package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class ag extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;

    @NotNull
    private static final String a;

    @NotNull
    private static final String b;

    @NotNull
    private static final String c;

    @NotNull
    private static final String d;
    private static char e;
    private static char f;
    private static int g;
    private static char h;
    private static int i;
    private static char j;
    private static int k;
    private static int l;
    private static short[] m;
    private static int n;
    private static byte[] o;

    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] a;
        private static boolean b;
        private static boolean c;
        private static int d;
        private static int e;
        private static int g;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, short r7, short r8) {
            /*
                int r6 = r6 * 4
                int r6 = 4 - r6
                int r7 = r7 * 2
                int r7 = 103 - r7
                int r8 = r8 * 2
                int r0 = r8 + 1
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.ag.b.$$c
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L17
                r7 = r6
                r4 = r8
                r3 = r2
                goto L2d
            L17:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                r4 = r1[r7]
                int r3 = r3 + 1
                r5 = r7
                r7 = r6
                r6 = r5
            L2d:
                int r6 = r6 + 1
                int r7 = r7 + r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ag.b.$$e(byte, short, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            e = 0;
            g = 1;
            a = new char[]{10291, 10297, 10472, 10447, 10442, 10303, 10445, 10298, 10473, 10293, 10294, 10441, 10296, 10440, 10301, 10443, 10478, 10486, 10485, 10275, 10289, 10288, 10437, 10292, 10446, 10491};
            d = 359803044;
            b = true;
            c = true;
        }

        private b() {
        }

        public static Object[] a(int i, int i2) throws Throwable {
            long j;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            long j2 = 0;
            try {
                Object[] objArr3 = new Object[1];
                f(null, View.getDefaultSize(0, 0) + SignalFilter.MAX_RSSI, null, "\u008e\u0084\u008d\u008c\u0084\u008b\u008b\u008a\u0089\u0088\u0084\u0087\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                f(null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), null, "\u0088\u0084\u0087\u0087\u0086\u0085\u0084\u0083\u0088\u008a\u0091\u0087\u008b\u0081\u008d\u0081\u0090\u008f", objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        j = j2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = ~i;
                        int i5 = i2 + 1001558056 + (((~((-808071817) | i4)) | (-80358372)) * 519) + (((~(i4 | (-664193))) | (~((-79694180) | i))) * (-519)) + (((~(i | (-80358372))) | 808071816) * 519);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    j = j2;
                    try {
                        Object[] objArr5 = new Object[1];
                        f(null, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 128, null, "\u0087\u0086\u0085\u0084\u0083\u0092\u0082\u008a\u0092\u008e\u0081\u008a\u0088\u008e\u008b\u0090", objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i12 = ~i;
                            int i13 = i2 + (-1925789868) + (((~((-201328297) | i12)) | (~((-17635397) | i)) | (~((-307421457) | i))) * 765) + ((201328296 | (~((-218963693) | i12))) * 1530) + (((~(i12 | (-307421457))) | (~((-218963693) | i))) * 765) + 16;
                            int i14 = (i13 << 13) ^ i13;
                            int i15 = i14 ^ (i14 >>> 17);
                            break;
                        }
                        i3++;
                        j2 = j;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                        int i16 = ~i;
                        int i17 = i2 + (-562167242) + (((~((-874683439) | i16)) | (-146969994)) * (-602)) + (((~((-874683439) | i)) | 874514470 | (~((-146801026) | i16))) * (-301)) + ((~(i16 | (-146969994))) * 301) + 16;
                        int i18 = i17 ^ (i17 << 13);
                        int i19 = i18 ^ (i18 >>> 17);
                    }
                }
            } catch (Exception unused2) {
                j = j2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int defaultSize = 1915 - View.getDefaultSize(0, 0);
                    int iGreen = Color.green(0) + 19;
                    char modifierMetaStateMask = (char) (51162 - ((byte) KeyEvent.getModifierMetaStateMask()));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    h(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(defaultSize, iGreen, modifierMetaStateMask, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j3 = -1116881990;
                long j4 = 988;
                long j5 = -1;
                long j10 = jLongValue ^ j5;
                long j11 = i;
                long j12 = j11 ^ j5;
                long j13 = (((long) 989) * j3) + (((long) (-987)) * jLongValue) + (((((j10 | j12) | j3) ^ j5) | (((j3 | jLongValue) | j11) ^ j5)) * j4) + (((long) (-988)) * (j3 | j10)) + (j4 * (((j10 | j11) ^ j5) | (((j3 ^ j5) | j10) ^ j5) | (j5 ^ ((j12 | j3) | jLongValue)))) + ((long) 1466080813);
                int i20 = ~i;
                int i21 = ((int) (j13 >> 32)) & (1738041050 + (((~(476653986 | i20)) | 1645368909 | (~((-1913880398) | i20))) * (-1136)) + (((~(476653986 | i)) | (~((-1913880398) | i)) | (~((-208142499) | i20))) * (-568)) + (((~(i20 | 1913880397)) | (~((-476653987) | i20)) | (~((-1645368910) | i))) * 568));
                int iNextInt = new Random().nextInt();
                int i22 = ~((-595437529) | iNextInt);
                int i23 = ~iNextInt;
                if ((i21 | (((int) j13) & ((-750414931) + ((i22 | (~((-2032663939) | i23))) * (-1808)) + (((~((-39322201) | iNextInt)) | (~(i23 | (-1476548611)))) * 904) + (((~(iNextInt | 2032663938)) | 556115328 | (~(595437528 | i23))) * 904)))) == 1) {
                    g = (e + 61) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int iUptimeMillis = (int) SystemClock.uptimeMillis();
                    int i24 = i2 + (((~((-353183975) | iUptimeMillis)) | 17637440) * (-283)) + 1424141668 + ((~(iUptimeMillis | (-335546535))) * 283) + 16;
                    int i25 = (i24 << 13) ^ i24;
                    int i26 = i25 ^ (i25 >>> 17);
                    ((int[]) objArr2[3])[0] = i26 ^ (i26 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                    int i27 = i2 + ((((~((-134479889) | iMaxMemory)) | 35382272) * 449) - 1232723308) + (((~((~iMaxMemory) | (-134479889))) | 35382272) * 449);
                    int i28 = (i27 << 13) ^ i27;
                    int i29 = i28 ^ (i28 >>> 17);
                    ((int[]) objArr2[3])[0] = i29 ^ (i29 << 5);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    f(null, View.resolveSize(0, 0) + SignalFilter.MAX_RSSI, null, "\u0088\u0084\u008c\u0090\u0088\u008d\u0097\u008d\u008b\u0084\u0088\u0088\u0086\u008c\u0093\u0087\u008b\u0081\u008c\u0090\u0088\u008d\u0093\u0087\u0086\u0085\u0084\u008e\u0093\u0096\u0084\u008b\u0088\u0084\u0095\u0093\u0082\u0094\u0082\u0093", objArr7);
                    File file = new File(((String) objArr7[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr8 = new Object[1];
                            f(null, 127 - View.MeasureSpec.getMode(0), null, "\u0098\u008a\u008b", objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                str = null;
                            } else {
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
                    f(null, 126 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), null, "\u008e\u0084\u0096\u0085\u0090\u008b\u0084\u0097\u0084\u008c\u0090\u0088\u008d\u0099\u0093\u0096\u0084\u008b\u0088\u0084\u0095\u0093\u0082\u0094\u0082\u0093\u008c\u008a\u0088\u0098\u0093", objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            f(null, 127 - ExpandableListView.getPackedPositionGroup(j), null, "\u009a", objArr10);
                            zEquals = line2.equals(((String) objArr10[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        } catch (Throwable th3) {
                            fileReader2.close();
                            bufferedReader2.close();
                            throw th3;
                        }
                    } else {
                        e = (g + 53) % 128;
                        zEquals = false;
                    }
                } catch (Exception unused4) {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        f(null, 127 - (Process.myPid() >> 22), null, "\u008b\u008a\u0097\u0087\u008b\u0081\u008c\u0090\u0088\u008d\u0093\u0087\u008b\u0081\u008c\u0090\u0088\u008d\u0093\u0087\u0086\u0085\u0084\u008e\u0093\u0096\u0084\u008b\u0088\u0084\u0095\u0093\u0082\u0094\u0082\u0093", objArr11);
                        File file3 = new File(((String) objArr11[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr12 = new Object[1];
                                f(null, 128 - (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)), null, "\u009a", objArr12);
                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                fileReader3.close();
                                bufferedReader3.close();
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        } else {
                            zEquals2 = false;
                        }
                    } catch (Exception unused5) {
                    }
                    if (zEquals2) {
                        e = (g + 1) % 128;
                        if (str != null) {
                            Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                            int i30 = ~Thread.currentThread().getPriority();
                            int i31 = i2 + (-1952575476) + ((~((-33561101) | i30)) * 52) + (((~(761308593 | i30)) | (~(33595148 | i30)) | (-794869694)) * (-52)) + (((~(i30 | (-761308594))) | 34048) * 52) + 16;
                            int i32 = i31 ^ (i31 << 13);
                            int i33 = i32 ^ (i32 >>> 17);
                            ((int[]) objArr13[3])[0] = i33 ^ (i33 << 5);
                            return objArr13;
                        }
                    }
                }
                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iNextInt2 = new Random().nextInt();
                int i34 = i2 + 1737509456 + (((-303743051) | iNextInt2) * (-627)) + (((~((-220537654) | iNextInt2)) | 507175791) * (-627)) + (((~(iNextInt2 | 507175791)) | (~((~iNextInt2) | 220537653))) * 627);
                int i35 = i34 ^ (i34 << 13);
                int i36 = i35 ^ (i35 >>> 17);
                ((int[]) objArr14[3])[0] = i36 ^ (i36 << 5);
                return objArr14;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        private static void f(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            String str3 = str2;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr = a;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                for (int i2 = 0; i2 < length; i2++) {
                    $10 = ($11 + 39) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i2])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(283 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 47 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() >> 16), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr2[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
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
            Object[] objArr3 = {Integer.valueOf(d)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1678, KeyEvent.getDeadChar(0, 0) + 20, (char) (8384 - (ViewConfiguration.getWindowTouchSlop() >> 8)), 716742762, false, $$e(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (c) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr3 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i3 = iVar.a;
                    int i4 = iVar.d;
                    if (i3 >= i4) {
                        objArr[0] = new String(cArr3);
                        return;
                    }
                    $11 = ($10 + 73) % 128;
                    cArr3[i3] = (char) (cArr[bArr[(i4 - 1) - i3] + i] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 236, 46 - View.resolveSize(0, 0), (char) (41136 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (b) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i5 = iVar.a;
                    int i10 = iVar.d;
                    if (i5 >= i10) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    int i11 = $11 + 39;
                    $10 = i11 % 128;
                    if (i11 % 2 != 0) {
                        cArr4[i5] = (char) (cArr[charArray[i10 - i5] - i] + iIntValue);
                        Object[] objArr5 = {iVar, iVar};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE4 == null) {
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 46 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (41137 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    } else {
                        cArr4[i5] = (char) (cArr[charArray[(i10 - 1) - i5] - i] - iIntValue);
                        Object[] objArr6 = {iVar, iVar};
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE5 == null) {
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 237, (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 47, (char) (Color.blue(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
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
                    int i12 = iVar.a;
                    int i13 = iVar.d;
                    if (i12 >= i13) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    int i14 = $11 + 93;
                    $10 = i14 % 128;
                    if (i14 % 2 != 0) {
                        cArr5[i12] = (char) (cArr[iArr[i13 / i12] >>> i] % iIntValue);
                    } else {
                        cArr5[i12] = (char) (cArr[iArr[(i13 - 1) - i12] - i] - iIntValue);
                        i12++;
                    }
                    iVar.a = i12;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void h(short r5, short r6, short r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ag.b.$$a
                int r7 = r7 * 4
                int r7 = 99 - r7
                int r6 = r6 * 3
                int r6 = r6 + 4
                int r5 = r5 * 3
                int r1 = r5 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r4 = r7
                r3 = r2
                r7 = r5
                goto L29
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r5) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L25:
                r4 = r0[r6]
                int r3 = r3 + 1
            L29:
                int r7 = r7 + r4
                int r6 = r6 + 1
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ag.b.h(short, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{88, 110, 96, -36};
            $$b = 9;
        }

        static void init$1() {
            $$c = new byte[]{37, 18, -90, 120};
            $$d = 31;
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int A;
        private static int C;
        public static final d a;
        public static final d b;
        public static final d c;
        public static final d d;
        public static final d e;
        private static d f;
        public static final d g;
        public static final d h;
        private static d i;
        private static d j;
        private static d k;
        private static d l;
        private static d m;
        private static d n;
        private static d o;
        private static char p;
        private static char q;
        private static char r;
        private static char s;
        private static final /* synthetic */ d[] t;
        private static boolean u;
        private static char[] v;
        private static int w;
        private static boolean x;
        private static int y;
        private static int z;

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r7, int r8, byte r9) {
            /*
                int r9 = r9 * 2
                int r9 = 1 - r9
                int r8 = r8 * 11
                int r8 = r8 + 103
                int r7 = r7 * 4
                int r7 = 3 - r7
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ag.d.$$a
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L17
                r8 = r7
                r3 = r9
                r4 = r2
                goto L2c
            L17:
                r3 = r2
            L18:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                int r7 = r7 + 1
                if (r4 != r9) goto L27
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L27:
                r3 = r0[r7]
                r6 = r8
                r8 = r7
                r7 = r6
            L2c:
                int r7 = r7 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ag.d.$$c(byte, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            A = 0;
            C = 1;
            y = 0;
            z = 1;
            d();
            Object[] objArr = new Object[1];
            B("ꀏ欔쳞濤껑\uecda抧ὸ䧣\u0b0d搙֏颙ᱤ쏃\ueb8d䇻䴲ᡭ䁴맚뮘㿠ꏑ鰨\uf80d犤\ud81fⰮ퍠", 30 - Color.argb(0, 0, 0, 0), objArr);
            i = new d(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            D(null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), null, "\u0081\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr2);
            b = new d(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            D(null, Color.red(0) + SignalFilter.MAX_RSSI, null, "\u008e\u008d\u008c\u008b\u0084\u0086\u0081\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0086\u0084\u008a\u0082\u0089\u0084\u0085", objArr3);
            d = new d(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            B("닫胷\uebdb餧끛ퟙꋭ뮚ﾗ趤Ⱞ퍠쟴坝킆藅鹊픎楳뻬֎뇿", Gravity.getAbsoluteGravity(0, 0) + 21, objArr4);
            c = new d(((String) objArr4[0]).intern(), 3);
            Object[] objArr5 = new Object[1];
            D(null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), null, "\u0081\u0091\u0084\u0083\u0090\u008b\u008c\u008f\u0086\u0081\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0086\u0084\u008a\u0082\u0089\u0084\u0085", objArr5);
            e = new d(((String) objArr5[0]).intern(), 4);
            Object[] objArr6 = new Object[1];
            D(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u0084\u008d\u0092\u0086\u0081\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0086\u008c\u0084\u0085\u008b\u0084\u008c", objArr6);
            a = new d(((String) objArr6[0]).intern(), 5);
            Object[] objArr7 = new Object[1];
            D(null, (ViewConfiguration.getJumpTapTimeout() >> 16) + SignalFilter.MAX_RSSI, null, "\u0088\u0085\u0093\u008b\u0086\u0081\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0086\u008c\u0084\u0085\u008b\u0084\u008c", objArr7);
            h = new d(((String) objArr7[0]).intern(), 6);
            Object[] objArr8 = new Object[1];
            D(null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), null, "\u0081\u0091\u0084\u0083\u0090\u008b\u008c\u008f\u0086\u0081\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081\u0086\u008c\u0084\u0085\u008b\u0084\u008c", objArr8);
            g = new d(((String) objArr8[0]).intern(), 7);
            Object[] objArr9 = new Object[1];
            D(null, (ViewConfiguration.getTapTimeout() >> 16) + SignalFilter.MAX_RSSI, null, "\u0084\u0090\u0091\u008b\u008c\u0086\u008f\u0087\u0086\u0081\u0088\u0087", objArr9);
            j = new d(((String) objArr9[0]).intern(), 8);
            Object[] objArr10 = new Object[1];
            D(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), null, "\u008e\u0094\u0088\u0092", objArr10);
            f = new d(((String) objArr10[0]).intern(), 9);
            Object[] objArr11 = new Object[1];
            B("Ꮺ⊇複ꂆौ賮\ue764䈚抧ὸ㿦䠧꽁Ⓧ呰쌭슪陝Ⱞ퍠", 19 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr11);
            l = new d(((String) objArr11[0]).intern(), 10);
            Object[] objArr12 = new Object[1];
            D(null, 127 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), null, "\u0085\u0084\u0081\u008c\u0087\u0093\u0093\u0088\u0094\u0086\u0081\u0087\u0091\u0086\u0093\u008b\u0081", objArr12);
            o = new d(((String) objArr12[0]).intern(), 11);
            Object[] objArr13 = new Object[1];
            B("塆鍿变䷞ᳵ\uebd5Ⱞ퍠", (ViewConfiguration.getLongPressTimeout() >> 16) + 8, objArr13);
            k = new d(((String) objArr13[0]).intern(), 12);
            Object[] objArr14 = new Object[1];
            B("塆鍿ഉ\uf31d飛ຏ鹊픎風㹨瀳裑꺮켶\uddb6ᦋ佇꯱뱺嘆", 20 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr14);
            m = new d(((String) objArr14[0]).intern(), 13);
            Object[] objArr15 = new Object[1];
            B("塆鍿ഉ\uf31d飛ຏ㿮꛳邦㩄⍝\uf849塆鍿", 14 - View.MeasureSpec.getMode(0), objArr15);
            n = new d(((String) objArr15[0]).intern(), 14);
            t = c();
            int i2 = A + 49;
            C = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 55 / 0;
            }
        }

        private d(String str, int i2) {
            super(str, i2);
        }

        private static void B(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                $11 = ($10 + 85) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            com.e.b.k kVar = new com.e.b.k();
            char[] cArr2 = new char[cArr.length];
            int i3 = 0;
            kVar.c = 0;
            int i4 = 2;
            char[] cArr3 = new char[2];
            while (true) {
                int i5 = kVar.c;
                if (i5 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i2);
                    return;
                }
                int i10 = $10 + 121;
                $11 = i10 % 128;
                int i11 = 58224;
                char c2 = 1;
                if (i10 % i4 == 0) {
                    cArr3[1] = cArr[i5];
                    cArr3[i3] = cArr[i5];
                } else {
                    cArr3[i3] = cArr[i5];
                    cArr3[1] = cArr[i5 + 1];
                }
                int i12 = i3;
                while (i12 < 16) {
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i3];
                    int i13 = i4;
                    char[] cArr4 = cArr3;
                    int i14 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) s) ^ (-6802317001536085062L))));
                    int i15 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(r);
                        objArr2[i13] = Integer.valueOf(i15);
                        objArr2[c2] = Integer.valueOf(i14);
                        objArr2[i3] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i3;
                            byte b3 = (byte) (b2 + 1);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2001 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), View.resolveSize(i3, i3) + 19, (char) (36921 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), -1173732311, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr4[c2] = cCharValue;
                        char c5 = cArr4[i3];
                        int i16 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) p) ^ (-6802317001536085062L))));
                        int i17 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(q);
                        objArr3[i13] = Integer.valueOf(i17);
                        objArr3[c2] = Integer.valueOf(i16);
                        objArr3[i3] = Integer.valueOf(c5);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 2001;
                            int iIndexOf = 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                            int i18 = i3;
                            char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i18) + 36922);
                            byte b4 = (byte) i18;
                            byte b5 = (byte) (b4 + 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(fadingEdgeLength, iIndexOf, cLastIndexOf, -1173732311, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr4[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i11 -= 40503;
                        i12++;
                        $10 = ($11 + 41) % 128;
                        i4 = i13;
                        cArr3 = cArr4;
                        c2 = c2;
                        i3 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i19 = i4;
                char[] cArr5 = cArr3;
                char c10 = c2;
                int i20 = kVar.c;
                cArr2[i20] = cArr5[0];
                cArr2[i20 + 1] = cArr5[c10];
                Object[] objArr4 = new Object[i19];
                objArr4[c10] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 873, 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                i4 = i19;
                cArr3 = cArr5;
                i3 = 0;
            }
        }

        private static void D(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
            String str3 = str2;
            int i3 = $11 + 109;
            $10 = i3 % 128;
            int i4 = 2;
            Object bytes = str3;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.i iVar = new com.e.b.i();
            char[] cArr = v;
            Class cls = Integer.TYPE;
            char c2 = '0';
            if (cArr != null) {
                $10 = ($11 + 7) % 128;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i5 = 0;
                while (i5 < length) {
                    int i10 = $10 + 53;
                    $11 = i10 % 128;
                    if (i10 % 2 == 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                            if (objE == null) {
                                objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getEdgeSlop() >> 16) + 46, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, 0, 0)), 392785538, false, "i", new Class[]{cls});
                            }
                            cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                            i5 %= 1;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr[i5])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE2 == null) {
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 282, (-16777170) - Color.rgb(0, 0, 0), (char) ((Process.getThreadPriority(0) + 20) >> 6), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr2[i5] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i5++;
                    }
                    c2 = '0';
                }
                cArr = cArr2;
            }
            Object[] objArr4 = {Integer.valueOf(w)};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE3 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myPid() >> 22) + 1678, 21 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 8384), 716742762, false, $$c(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
            if (x) {
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr3 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr3);
                        return;
                    }
                    int i13 = $11 + 15;
                    $10 = i13 % 128;
                    if (i13 % 2 != 0) {
                        cArr3[i11] = (char) (cArr[bArr[(i12 >> 1) << i11] << i2] % iIntValue);
                        Object[] objArr5 = new Object[i4];
                        objArr5[1] = iVar;
                        objArr5[0] = iVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE4 == null) {
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 236, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 47, (char) (41137 - View.combineMeasuredStates(0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    } else {
                        cArr3[i11] = (char) (cArr[bArr[(i12 - 1) - i11] + i2] - iIntValue);
                        Object[] objArr6 = {iVar, iVar};
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE5 == null) {
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(284 - AndroidCharacter.getMirror('0'), 46 - Color.red(0), (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE5).invoke(null, objArr6);
                    }
                    $10 = ($11 + 45) % 128;
                    i4 = 2;
                }
            } else if (u) {
                int length3 = charArray.length;
                iVar.d = length3;
                char[] cArr4 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i14 = iVar.a;
                    int i15 = iVar.d;
                    if (i14 >= i15) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i14] = (char) (cArr[charArray[(i15 - 1) - i14] - i2] - iIntValue);
                    Object[] objArr7 = {iVar, iVar};
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 236, Color.rgb(0, 0, 0) + 16777262, (char) ((Process.myPid() >> 22) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr5 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i16 = iVar.a;
                    int i17 = iVar.d;
                    if (i16 >= i17) {
                        objArr[0] = new String(cArr5);
                        return;
                    } else {
                        $10 = ($11 + 67) % 128;
                        cArr5[i16] = (char) (cArr[iArr[(i17 - 1) - i16] - i2] - iIntValue);
                        iVar.a = i16 + 1;
                    }
                }
            }
        }

        private static final /* synthetic */ d[] c() {
            int i2 = z;
            d[] dVarArr = {i, b, d, c, e, a, h, g, j, f, l, o, k, m, n};
            int i3 = i2 + 61;
            y = i3 % 128;
            if (i3 % 2 == 0) {
                return dVarArr;
            }
            throw null;
        }

        static void d() {
            p = (char) 3162;
            q = (char) 12818;
            s = (char) 10902;
            r = (char) 1059;
            v = new char[]{10245, 10264, 10268, 10260, 10261, 10354, 10242, 10244, 10251, 10262, 10256, 10247, 10269, 10248, 10267, 10266, 10243, 10263, 10241, 10246};
            w = 359803089;
            u = true;
            x = true;
        }

        static void init$0() {
            $$a = new byte[]{102, -78, -63, -96};
            $$b = 121;
        }

        public static d valueOf(String str) {
            y = (z + 99) % 128;
            d dVar = (d) Enum.valueOf(d.class, str);
            z = (y + 45) % 128;
            return dVar;
        }

        public static d[] values() {
            int i2 = z + 57;
            y = i2 % 128;
            if (i2 % 2 == 0) {
                return (d[]) t.clone();
            }
            int i3 = 65 / 0;
            return (d[]) t.clone();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r7, int r8, byte r9) {
        /*
            int r8 = 114 - r8
            int r9 = r9 * 4
            int r9 = 4 - r9
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ag.$$a
            byte[] r1 = new byte[r7]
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
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r8 = -r8
            int r8 = r8 + r9
            int r9 = r0 + 1
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ag.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        n = 1;
        c();
        new b((byte) 0);
        Object[] objArr = new Object[1];
        p("溢盺呌廉㤩먁", 5 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), objArr);
        b = ((String) objArr[0]).intern();
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        Object[] objArr2 = new Object[1];
        p("溢盺呌廉ﾙ\ue414쉂ᆫꡔ蜅㶂ग़", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 11, objArr2);
        c = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        q((byte) KeyEvent.normalizeMetaState(0), 21801 - AndroidCharacter.getMirror('0'), (-129152733) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (short) (30 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), (Process.myTid() >> 22) - 15, objArr3);
        a = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        q((byte) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 1575594743, View.getDefaultSize(0, 0) - 129152727, (short) (View.MeasureSpec.getMode(0) - 75), (-16) - ((byte) KeyEvent.getModifierMetaStateMask()), objArr4);
        d = ((String) objArr4[0]).intern();
        int i2 = n + 41;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ag(@NotNull ae aeVar, int i2, @NotNull d dVar, @NotNull com.assaabloy.mobilekeys.api.internal.util.i.a aVar, long j2, @NotNull String str, long j3, long j4, long j5, long j10, @NotNull String str2, @Nullable String str3) throws Throwable {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(aeVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        z.b bVar = z.b.c;
        if (str3 == null) {
            Object[] objArr = new Object[1];
            p("\ue38f揨讠儈䁐ト琿\uda0bꅣ儳Თ\uf33d", (ViewConfiguration.getScrollBarSize() >> 8) + 12, objArr);
            Object[] objArr2 = new Object[1];
            p("蹋㗇簠椾", 3 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr2);
            Object[] objArr3 = new Object[1];
            p("흳ፎ㢊餖ꠑ澭몌楟샫棶䐇㍾▁晑\ue56b瀷", (ViewConfiguration.getFadingEdgeLength() >> 16) + 16, objArr3);
            Object[] objArr4 = new Object[1];
            p("蹋㗇簠椾\u0a7aꨟȗ၂댊셑짴ᬠ뫯䅝ξវ㶂ग़", ImageFormat.getBitsPerPixel(0) + 18, objArr4);
            Object[] objArr5 = new Object[1];
            q((byte) View.resolveSize(0, 0), (-1575594746) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), View.MeasureSpec.getSize(0) - 129152781, (short) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 113), (-16) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), objArr5);
            Object[] objArr6 = new Object[1];
            q((byte) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (-1575594745) - View.resolveSize(0, 0), (-129152754) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (short) ((-59) - (ViewConfiguration.getWindowTouchSlop() >> 8)), (-15) - Color.green(0), objArr6);
            Object[] objArr7 = new Object[1];
            p("쥕ꮳ䐇㍾\u0a7aꨟ\ue1b2矴\ue117篽ധ蒬댊셑넮䷝ﵒ硐", (ViewConfiguration.getEdgeSlop() >> 16) + 18, objArr7);
            pairArr = new Pair[]{TuplesKt.to(((String) objArr[0]).intern(), aeVar.name()), TuplesKt.to(((String) objArr2[0]).intern(), Integer.valueOf(i2)), TuplesKt.to(b, dVar.name()), TuplesKt.to(((String) objArr3[0]).intern(), Long.valueOf(j2)), TuplesKt.to(c, aVar.name()), TuplesKt.to(a, str), TuplesKt.to(d, Long.valueOf(j10)), TuplesKt.to(((String) objArr4[0]).intern(), Long.valueOf(j3)), TuplesKt.to(((String) objArr5[0]).intern(), Long.valueOf(j4)), TuplesKt.to(((String) objArr6[0]).intern(), Long.valueOf(j5)), TuplesKt.to(((String) objArr7[0]).intern(), str2)};
        } else {
            Object[] objArr8 = new Object[1];
            p("\ue38f揨讠儈䁐ト琿\uda0bꅣ儳Თ\uf33d", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 13, objArr8);
            Object[] objArr9 = new Object[1];
            p("蹋㗇簠椾", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4, objArr9);
            Object[] objArr10 = new Object[1];
            p("흳ፎ㢊餖ꠑ澭몌楟샫棶䐇㍾▁晑\ue56b瀷", 16 - Drawable.resolveOpacity(0, 0), objArr10);
            Object[] objArr11 = new Object[1];
            p("蹋㗇簠椾\u0a7aꨟȗ၂댊셑짴ᬠ뫯䅝ξវ㶂ग़", 17 - View.resolveSizeAndState(0, 0, 0), objArr11);
            Object[] objArr12 = new Object[1];
            q((byte) ('0' - AndroidCharacter.getMirror('0')), (-1575594745) - ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getTouchSlop() >> 8) - 129152781, (short) (112 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), (ViewConfiguration.getPressedStateDuration() >> 16) - 15, objArr12);
            Object[] objArr13 = new Object[1];
            q((byte) ExpandableListView.getPackedPositionType(0L), (-1575594745) - View.combineMeasuredStates(0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 129152753, (short) ((-60) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), (-14) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr13);
            Object[] objArr14 = new Object[1];
            p("쥕ꮳ䐇㍾\u0a7aꨟ\ue1b2矴\ue117篽ധ蒬댊셑넮䷝ﵒ硐", 18 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr14);
            Object[] objArr15 = new Object[1];
            p("㋦\ue4ce⩐툉ﵒ硐挶刂垰楖\ue7f0▁ᡒ䶵㶂ग़", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 16, objArr15);
            pairArr = new Pair[]{TuplesKt.to(((String) objArr8[0]).intern(), aeVar.name()), TuplesKt.to(((String) objArr9[0]).intern(), Integer.valueOf(i2)), TuplesKt.to(b, dVar.name()), TuplesKt.to(((String) objArr10[0]).intern(), Long.valueOf(j2)), TuplesKt.to(c, aVar.name()), TuplesKt.to(a, str), TuplesKt.to(d, Long.valueOf(j10)), TuplesKt.to(((String) objArr11[0]).intern(), Long.valueOf(j3)), TuplesKt.to(((String) objArr12[0]).intern(), Long.valueOf(j4)), TuplesKt.to(((String) objArr13[0]).intern(), Long.valueOf(j5)), TuplesKt.to(((String) objArr14[0]).intern(), str2), TuplesKt.to(((String) objArr15[0]).intern(), str3)};
        }
        super(bVar, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    static void c() {
        e = (char) 58750;
        j = (char) 48980;
        f = (char) 15604;
        h = (char) 33020;
        i = 1275060001;
        g = 1280141346;
        k = 296010599;
        o = new byte[]{34, -93, -70, -87, -113, SeosApduFactory.INS_SELECT_AID, -81, -115, -67, -8, 96, -82, -115, -95, -86, -79, 81, -67, -49, 103, -83, -113, 83, -50, 75, -86, -68, -67, 41, 127, 28, 110, 16, 83, -49, 126, 3, SeosApduFactory.INS_SELECT_AID, -38, 0, 98, 6, -95, 62, 29, 23, 16, -43, -58, -54, -57, -4, -34, 40, 56, 104, 124, 106, 120, 108, 96, -74, -45, 110, 118, 18, 103, 117, 97, 103, SeosApduFactory.INS_CORE_ADMINISTRATION, 97, -78, SeosApduFactory.INS_PUT_DATA, 96, 113, 108, -69, 42, 97, 108, 124, 109, -78, 42, 111, 99, 76};
    }

    static void init$0() {
        $$a = new byte[]{85, 29, 8, -33};
        $$b = 163;
    }

    private static void p(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Object obj = null;
        int i3 = 2;
        if (str != null) {
            int i4 = $11 + 49;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.k kVar = new com.e.b.k();
        char[] cArr2 = new char[cArr.length];
        int i5 = 0;
        kVar.c = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = kVar.c;
            if (i10 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $11 = ($10 + 53) % 128;
            cArr3[i5] = cArr[i10];
            char c2 = 1;
            cArr3[1] = cArr[i10 + 1];
            int i11 = 58224;
            int i12 = i5;
            while (i12 < 16) {
                $10 = ($11 + 95) % 128;
                char c3 = cArr3[c2];
                char c4 = cArr3[i5];
                char c5 = c2;
                int i13 = i3;
                char[] cArr4 = cArr;
                int i14 = (c4 + i11) ^ ((c4 << 4) + ((char) (((long) f) ^ (-6802317001536085062L))));
                int i15 = c4 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(h);
                    objArr2[i13] = Integer.valueOf(i15);
                    objArr2[c5] = Integer.valueOf(i14);
                    objArr2[i5] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        byte b2 = (byte) i5;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2000 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getFadingEdgeLength() >> 16) + 19, (char) (36921 - (Process.myTid() >> 22)), -1173732311, false, $$c(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) objE).invoke(obj, objArr2)).charValue();
                    cArr3[c5] = cCharValue;
                    char c10 = cArr3[i5];
                    int i16 = (cCharValue + i11) ^ ((cCharValue << 4) + ((char) (((long) e) ^ (-6802317001536085062L))));
                    int i17 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(j);
                    objArr3[i13] = Integer.valueOf(i17);
                    objArr3[c5] = Integer.valueOf(i16);
                    objArr3[i5] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                    if (objE2 == null) {
                        int i18 = i5;
                        int iMakeMeasureSpec = 2001 - View.MeasureSpec.makeMeasureSpec(i18, i18);
                        int iMyTid = (Process.myTid() >> 22) + 19;
                        char cLastIndexOf = (char) (36920 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i18, i18));
                        byte b4 = (byte) i18;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, iMyTid, cLastIndexOf, -1173732311, false, $$c(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i11 -= 40503;
                    i12++;
                    c2 = c5;
                    i3 = i13;
                    cArr = cArr4;
                    obj = null;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i19 = i3;
            char[] cArr5 = cArr;
            char c11 = c2;
            int i20 = kVar.c;
            cArr2[i20] = cArr3[0];
            cArr2[i20 + 1] = cArr3[c11];
            Object[] objArr4 = new Object[i19];
            objArr4[c11] = kVar;
            objArr4[0] = kVar;
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
            if (objE3 == null) {
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (Color.red(0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
            i3 = i19;
            obj = null;
            cArr = cArr5;
            i5 = 0;
        }
    }

    private static void q(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        float f2;
        long j2;
        int i10;
        int i11;
        int i12;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(g)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            float f3 = 0.0f;
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b3 = (byte) 0;
                objE = com.assaabloy.mobilekeys.api.internal.e.a(1141 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), 20 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), -1683136635, false, $$c(b3, (byte) (b3 | 14), b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 43) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr = o;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i15 = 0;
                    while (i15 < length) {
                        float f4 = f3;
                        $10 = ($11 + 75) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr[i15])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b4 = (byte) i14;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1348, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (40574 - (ViewConfiguration.getEdgeSlop() >> 16)), 174696306, false, $$c(b4, (byte) (b4 | 13), b4), new Class[]{cls});
                        }
                        bArr2[i15] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i15++;
                        $10 = ($11 + 31) % 128;
                        f3 = f4;
                        i13 = i13;
                        i14 = i14;
                    }
                    bArr = bArr2;
                }
                i5 = i13;
                int i16 = i14;
                f2 = f3;
                j2 = -4629929882874451924L;
                if (bArr != null) {
                    $11 = ($10 + 31) % 128;
                    byte[] bArr3 = o;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(i);
                    objArr4[i16] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        byte b5 = (byte) i16;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -1683136635, false, $$c(b5, (byte) (b5 | 14), b5), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ (-4629929882874451924L))) + ((int) (((long) g) ^ (-4629929882874451924L))));
                } else {
                    iIntValue = (short) (((short) (((long) m[i3 + ((int) (((long) i) ^ (-4629929882874451924L)))]) ^ (-4629929882874451924L))) + ((int) (((long) g) ^ (-4629929882874451924L))));
                }
            } else {
                i5 = 1;
                f2 = 0.0f;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i17 = ((i3 + iIntValue) - 2) + ((int) (((long) i) ^ j2));
                if (z) {
                    $11 = ($10 + 1) % 128;
                    i10 = i5;
                } else {
                    i10 = 0;
                }
                lVar.c = i17 + i10;
                int i18 = k;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i18);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2158 - (TypedValue.complexToFloat(0) > f2 ? 1 : (TypedValue.complexToFloat(0) == f2 ? 0 : -1)), View.getDefaultSize(0, 0) + 20, (char) (9700 - ExpandableListView.getPackedPositionType(0L)), 936435359, false, $$c(b10, (byte) (b10 | 16), b10), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = o;
                if (bArr4 != null) {
                    $10 = ($11 + 71) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i19 = 0; i19 < length2; i19++) {
                        bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $11 = ($10 + 93) % 128;
                    i11 = i5;
                    i12 = i11;
                } else {
                    i11 = i5;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        $11 = ($10 + 111) % 128;
                        byte[] bArr6 = o;
                        int i20 = lVar.c;
                        lVar.c = i20 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i20]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = m;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i21]) ^ j2)) + s)) ^ b2));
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
}
