package com.assaabloy.mobilekeys.api.internal.e;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.i;
import com.e.b.l;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class c extends a {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static final Log4KeysLogger d;
    private static short[] f;
    private static int g;
    private static int h;
    private static int i;
    private static byte[] j;
    private static int l;
    private static int m;
    private static int n;
    private final Semaphore a;
    private final Thread e;

    public class d implements Runnable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static boolean b;
        private static int c;
        private static boolean d;
        private static char[] e;
        private static int f;
        private static int h;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r5, short r6, int r7) {
            /*
                int r6 = r6 * 4
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.e.c.d.$$c
                int r7 = r7 * 4
                int r1 = r7 + 1
                int r5 = r5 * 4
                int r5 = r5 + 103
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r4 = r7
                r3 = r2
                goto L26
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r7) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L22:
                int r3 = r3 + 1
                r4 = r0[r6]
            L26:
                int r4 = -r4
                int r5 = r5 + r4
                int r6 = r6 + 1
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.e.c.d.$$e(byte, short, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            f = 0;
            h = 1;
            e = new char[]{10722, 10694, 10714, 10695, 10643, 10688, 10706, 10709, 10710, 10719, 10698, 10743, 10705, 10708, 10689, 10736, 10716, 10717, 10704, 10711, 10692, 10741, 10653, 10652, 10712, 10732, 10691, 10626};
            c = 359803315;
            b = true;
            d = true;
        }

        private d() {
        }

        /* JADX WARN: Code duplicated, block: B:52:0x03cc  */
        /* JADX WARN: Code duplicated, block: B:54:0x03d6 A[Catch: Exception -> 0x03d4, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x03d4, blocks: (B:50:0x03a7, B:54:0x03d6, B:56:0x03fc, B:58:0x0404, B:59:0x040a, B:55:0x03e0), top: B:94:0x03a7, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0432  */
        /* JADX WARN: Code duplicated, block: B:64:0x0434 A[Catch: Exception -> 0x0432, TRY_LEAVE, TryCatch #7 {Exception -> 0x0432, blocks: (B:61:0x040d, B:64:0x0434, B:66:0x045a, B:68:0x0462, B:69:0x0468, B:65:0x043e), top: B:97:0x040d, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x040d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] c(int i, int i2) throws Throwable {
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            FileReader fileReader2;
            BufferedReader bufferedReader2;
            try {
                Object[] objArr3 = new Object[1];
                g(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), null, "\u0094\u0089\u0084\u0093\u0089\u0092\u0092\u0091\u0090\u008f\u0089\u008e\u008e\u0082\u008d\u0089\u008c\u0086\u0083", objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                g(null, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + SignalFilter.MAX_RSSI, null, "\u008f\u0089\u008e\u008e\u0082\u008d\u0089\u008c\u008f\u0091\u0096\u008e\u0092\u0083\u0084\u0083\u0087\u0095", objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = ~i;
                        int i5 = i2 + (-601251924) + (((~((-8607977) | i4)) | (~((-719105469) | i))) * (-370)) + (((~(i4 | (-719105469))) | (~((-8607977) | i)) | (-719322621)) * (-370)) + 138602582;
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    Object[] objArr5 = new Object[1];
                    g(null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), null, "\u008e\u0082\u008d\u0089\u008c\u0097\u0086\u0091\u0097\u0094\u0083\u0091\u008f\u0094\u0092\u0087", objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        h = (f + 113) % 128;
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                        int iMyPid = Process.myPid();
                        int i12 = i2 + (-695383012) + (((~iMyPid) | 1017122471) * 1444) + (((~(iMyPid | (-179553618))) | (~(907267062 | iMyPid)) | 144704513) * (-1444)) + 76982848;
                        int i13 = (i12 << 13) ^ i12;
                        int i14 = i13 ^ (i13 >>> 17);
                        ((int[]) objArr[3])[0] = i14 ^ (i14 << 5);
                        h = (f + 79) % 128;
                        break;
                    }
                    i3++;
                }
            } catch (Exception unused) {
                objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                int i15 = ~i;
                int i16 = i2 + 347454596 + (((~(i15 | 191103970)) | 536609474) * (-1042)) + ((191103970 | i) * 521) + (((~(i15 | 536609762)) | (~((-536609475) | i)) | 191103682) * 521) + 16;
                int i17 = (i16 << 13) ^ i16;
                int i18 = i17 ^ (i17 >>> 17);
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int pressedStateDuration = 1915 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int fadingEdgeLength = 19 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 51163);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    i(b2, b3, (byte) (b3 - 1), objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, fadingEdgeLength, deadChar, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = -1770419540;
                long j2 = 220;
                long j3 = -1;
                long jActiveCount = Thread.activeCount();
                long j4 = jActiveCount ^ j3;
                long j5 = (((long) 221) * j) + (((long) (-219)) * jLongValue) + (((((j ^ j3) | (jLongValue ^ j3)) ^ j3) | (((j4 | j) | jLongValue) ^ j3)) * j2) + (((long) (-440)) * (j | ((j4 | jLongValue) ^ j3))) + ((jActiveCount | j | jLongValue) * j2) + ((long) 2119618363);
                int i19 = ~i;
                int i20 = ((int) (j5 >> 32)) & (501358106 + (((~((-885478728) | i19)) | 549650499) * 168) + ((~((-549650500) | i)) * 168) + (((~((-551747684) | i19)) | 2097184 | (~((-335828229) | i))) * 168));
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i21 = ~iElapsedRealtime;
                if ((i20 | (((int) j5) & ((-1138230879) + (((~((-1288254491) | i21)) | (-1569486396) | (~(1288254490 | iElapsedRealtime))) * (-564)) + ((~(iElapsedRealtime | (-285491746))) * 1128) + (((~((-1569486396) | i21)) | (-1573746236)) * 564)))) == 1) {
                    h = (f + 85) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i22 = i2 + ((((~((-537352363) | i19)) | (~(i | 190361082))) * 959) - 1324441325) + (((~((-537352363) | i)) | (~(190361082 | i19))) * 959) + 16;
                    int i23 = (i22 << 13) ^ i22;
                    int i24 = i23 ^ (i23 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i25 = i2 + 48396336 + ((~((-18874380) | i)) * (-301)) + (((~(322183439 | i)) | (~(1049896884 | i19))) * (-301)) + ((322183439 | (~((-1049896885) | i))) * 301);
                    int i26 = (i25 << 13) ^ i25;
                    int i27 = i26 ^ (i26 >>> 17);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    g(null, KeyEvent.normalizeMetaState(0) + SignalFilter.MAX_RSSI, null, "\u008f\u0089\u0093\u0087\u008f\u0084\u009a\u0084\u0092\u0089\u008f\u008f\u0082\u0093\u0098\u008e\u0092\u0083\u0093\u0087\u008f\u0084\u0098\u008e\u0082\u008d\u0089\u0094\u0098\u008a\u0089\u0092\u008f\u0089\u0099\u0098\u0086\u008b\u0086\u0098", objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    try {
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                g(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), null, "\u009b\u0091\u0092", objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    int i28 = h + 53;
                                    f = i28 % 128;
                                    if (i28 % 2 != 0) {
                                        fileReader3.close();
                                        bufferedReader3.close();
                                        int i29 = 5 / 0;
                                    } else {
                                        fileReader3.close();
                                        bufferedReader3.close();
                                    }
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                g(null, Color.rgb(0, 0, 0) + 16777343, null, "\u0094\u0089\u008a\u008d\u0087\u0092\u0089\u009a\u0089\u0093\u0087\u008f\u0084\u0088\u0098\u008a\u0089\u0092\u008f\u0089\u0099\u0098\u0086\u008b\u0086\u0098\u0093\u0091\u008f\u009b\u0098", objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        g(null, 127 - Color.argb(0, 0, 0, 0), null, "\u009c", objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    h = (f + 39) % 128;
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        g(null, (KeyEvent.getMaxKeyCode() >> 16) + SignalFilter.MAX_RSSI, null, "\u0092\u0091\u009a\u008e\u0092\u0083\u0093\u0087\u008f\u0084\u0098\u008e\u0092\u0083\u0093\u0087\u008f\u0084\u0098\u008e\u0082\u008d\u0089\u0094\u0098\u008a\u0089\u0092\u008f\u0089\u0099\u0098\u0086\u008b\u0086\u0098", objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                g(null, 127 - View.combineMeasuredStates(0, 0), null, "\u009c", objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th3) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th3;
                                            }
                                        } else {
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused2) {
                                        zEquals2 = false;
                                    }
                                    if (zEquals2 && str != null) {
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                                        int i30 = i2 + (-2131239800) + (((~(i19 | (-672819457))) | (~(721420259 | i))) * (-302)) + ((~((-672819457) | i)) * (-604)) + (((~(48600803 | i)) | 42307618) * 302) + 16;
                                        int i31 = i30 ^ (i30 << 13);
                                        int i32 = i31 ^ (i31 >>> 17);
                                        return objArr13;
                                    }
                                }
                                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                                int i33 = ~((-349279959) | i19);
                                int i34 = ~((-378433487) | i);
                                int i35 = i2 + (-1095689144) + ((i33 | i34) * 1150) + (((~(378433486 | i19)) | i34) * (-575)) + (((~(i | (-349279959))) | (~(349279958 | i19))) * 575);
                                int i36 = i35 ^ (i35 << 13);
                                int i37 = i36 ^ (i36 >>> 17);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        int i38 = h + 23;
                        f = i38 % 128;
                        if (i38 % 2 != 0) {
                            throw null;
                        }
                        Object[] objArr15 = new Object[1];
                        g(null, Color.rgb(0, 0, 0) + 16777343, null, "\u0094\u0089\u008a\u008d\u0087\u0092\u0089\u009a\u0089\u0093\u0087\u008f\u0084\u0088\u0098\u008a\u0089\u0092\u008f\u0089\u0099\u0098\u0086\u008b\u0086\u0098\u0093\u0091\u008f\u009b\u0098", objArr15);
                        file2 = new File(((String) objArr15[0]).intern());
                        if (file2.canRead()) {
                            h = (f + 39) % 128;
                            zEquals = false;
                        } else {
                            fileReader2 = new FileReader(file2);
                            bufferedReader2 = new BufferedReader(fileReader2);
                            String line4 = bufferedReader2.readLine();
                            Object[] objArr16 = new Object[1];
                            g(null, 127 - Color.argb(0, 0, 0, 0), null, "\u009c", objArr16);
                            zEquals = line4.equals(((String) objArr16[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        }
                    } catch (Exception unused3) {
                        zEquals = false;
                    }
                } catch (Exception unused4) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    g(null, (KeyEvent.getMaxKeyCode() >> 16) + SignalFilter.MAX_RSSI, null, "\u0092\u0091\u009a\u008e\u0092\u0083\u0093\u0087\u008f\u0084\u0098\u008e\u0092\u0083\u0093\u0087\u008f\u0084\u0098\u008e\u0082\u008d\u0089\u0094\u0098\u008a\u0089\u0092\u008f\u0089\u0099\u0098\u0086\u008b\u0086\u0098", objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        g(null, 127 - View.combineMeasuredStates(0, 0), null, "\u009c", objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i32 ^ (i32 << 5)}};
                        int i39 = i2 + (-2131239800) + (((~(i19 | (-672819457))) | (~(721420259 | i))) * (-302)) + ((~((-672819457) | i)) * (-604)) + (((~(48600803 | i)) | 42307618) * 302) + 16;
                        int i310 = i39 ^ (i39 << 13);
                        int i311 = i310 ^ (i310 >>> 17);
                        return objArr19;
                    }
                }
                Object[] objArr110 = {new int[]{i}, new int[]{i}, null, new int[]{i37 ^ (i37 << 5)}};
                int i312 = ~((-349279959) | i19);
                int i313 = ~((-378433487) | i);
                int i314 = i2 + (-1095689144) + ((i312 | i313) * 1150) + (((~(378433486 | i19)) | i313) * (-575)) + (((~(i | (-349279959))) | (~(349279958 | i19))) * 575);
                int i315 = i314 ^ (i314 << 13);
                int i316 = i315 ^ (i315 >>> 17);
                return objArr110;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        private static void g(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            String str3 = str2;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                $10 = ($11 + 85) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            i iVar = new i();
            char[] cArr2 = e;
            Class cls = Integer.TYPE;
            int i2 = 1;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                $10 = ($11 + 83) % 128;
                int i3 = 0;
                while (i3 < length) {
                    $10 = ($11 + i2) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                        if (objE == null) {
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 45 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) KeyEvent.normalizeMetaState(0), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3++;
                        i2 = i2;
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
            int i4 = i2;
            Object[] objArr3 = {Integer.valueOf(c)};
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
            if (objE2 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - ImageFormat.getBitsPerPixel(0), 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 8384), 716742762, false, $$e(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (d) {
                int i5 = $11 + 33;
                $10 = i5 % 128;
                int i10 = i5 % 2;
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    $11 = ($10 + 49) % 128;
                    cArr4[i11] = (char) (cArr2[bArr[(i12 - 1) - i11] + i] - iIntValue);
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = iVar;
                    objArr4[0] = iVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 236, 45 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) (ExpandableListView.getPackedPositionChild(0L) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (b) {
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    int i15 = $11 + 13;
                    $10 = i15 % 128;
                    if (i15 % 2 != 0) {
                        cArr5[i13] = (char) (cArr2[cArr[(i14 % 0) / i13] >> i] - iIntValue);
                        Object[] objArr5 = new Object[2];
                        objArr5[i4] = iVar;
                        objArr5[0] = iVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE4 == null) {
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(237 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 46, (char) (View.MeasureSpec.getMode(0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE4).invoke(null, objArr5);
                    } else {
                        cArr5[i13] = (char) (cArr2[cArr[(i14 - 1) - i13] - i] - iIntValue);
                        Object[] objArr6 = new Object[2];
                        objArr6[i4] = iVar;
                        objArr6[0] = iVar;
                        Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                        if (objE5 == null) {
                            objE5 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getWindowTouchSlop() >> 8), 46 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (View.getDefaultSize(0, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objE5).invoke(null, objArr6);
                    }
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i16 = iVar.a;
                    int i17 = iVar.d;
                    if (i16 >= i17) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i16] = (char) (cArr2[iArr[(i17 - 1) - i16] - i] - iIntValue);
                        iVar.a = i16 + 1;
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void i(int r6, short r7, byte r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 3
                int r0 = 1 - r6
                byte[] r1 = com.assaabloy.mobilekeys.api.internal.e.c.d.$$a
                int r8 = r8 + 4
                int r7 = r7 * 2
                int r7 = 99 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L17
                r3 = r1
                r4 = r2
                r1 = r8
                goto L30
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r8 = r8 + 1
                if (r3 != r6) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L27:
                int r3 = r3 + 1
                r4 = r1[r8]
                r5 = r1
                r1 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L30:
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.e.c.d.i(int, short, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{116, 29, -65, -81};
            $$b = 100;
        }

        static void init$1() {
            $$c = new byte[]{34, -4, 47, 77};
            $$d = 28;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            h = (f + 11) % 128;
            try {
                Log4KeysLogger log4KeysLoggerG = c.g();
                Object[] objArr = new Object[1];
                g(null, (ViewConfiguration.getKeyRepeatDelay() >> 16) + SignalFilter.MAX_RSSI, null, "\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
                log4KeysLoggerG.debug(((String) objArr[0]).intern());
                c.this.b.getLooper().quit();
                h = (f + 119) % 128;
            } catch (Exception unused) {
            }
        }

        /* synthetic */ d(c cVar, byte b2) {
            this();
        }
    }

    private static String $$f(short s, short s2, int i2) {
        int i3 = 101 - i2;
        int i4 = s2 * 4;
        int i5 = 3 - (s * 3);
        byte[] bArr = $$d;
        byte[] bArr2 = new byte[i4 + 1];
        int i10 = -1;
        if (bArr == null) {
            i3 = i5 + i3;
            i5 = i5;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i3;
            if (i11 == i4) {
                return new String(bArr2, 0);
            }
            int i12 = i5 + 1;
            byte[] bArr3 = bArr;
            i3 = bArr[i12] + i3;
            i5 = i12;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        n = 1;
        h = 0;
        m = 1;
        i();
        Intrinsics.checkNotNullParameter(c.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {c.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            if (objE == null) {
                objE = com.assaabloy.mobilekeys.api.internal.e.a(705 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 42 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (4770 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), -1006623861, false, "b", new Class[]{Class.class});
            }
            d = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
            l = (n + 109) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private c(String str) {
        Thread thread = new Thread() { // from class: com.assaabloy.mobilekeys.api.internal.e.c.4
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                Looper.prepare();
                c.this.b = new Handler();
                c.e(c.this).release();
                Looper.loop();
            }
        };
        this.e = thread;
        thread.setName(str);
        this.a = new Semaphore(0);
    }

    public static /* synthetic */ Object b(int i2, Object[] objArr, int i3, int i4, int i5, int i10, int i11) throws Throwable {
        int i12 = ~i3;
        int i13 = ~i5;
        int i14 = i12 | i2;
        int i15 = (~(i12 | i13)) | (~i14) | (~(i13 | i2));
        int i16 = (~(i5 | i2)) | (~(i12 | i5));
        int i17 = i14 | i13;
        int i18 = i2 + i3 + i4 + (988256597 * i11) + ((-695401848) * i10);
        int i19 = i18 * i18;
        int i20 = (((-880163897) * i2) - 1270611968) + ((-1462879173) * i3) + (i15 * 291357638) + (291357638 * i16) + ((-291357638) * i17) + ((-1171521536) * i4) + (479985664 * i11) + (1063256064 * i10) + (1273561088 * i19);
        int i21 = (i2 * (-1367684995)) + 376186498 + (i3 * (-1367684423)) + (i15 * (-286)) + (i16 * (-286)) + (i17 * 286) + (i4 * (-1367684709)) + (i11 * 1512018807) + (i10 * 1127043160) + (i19 * (-418185216));
        int i22 = i20 + (i21 * i21 * 1903099904);
        if (i22 == 1) {
            c cVar = (c) objArr[0];
            Runnable runnable = (Runnable) objArr[1];
            m = (h + 47) % 128;
            boolean zA = super.a(runnable);
            m = (h + 37) % 128;
            return Boolean.valueOf(zA);
        }
        if (i22 != 2) {
            h hVarH = new c((String) objArr[0]).h();
            m = (h + 51) % 128;
            return hVarH;
        }
        c cVar2 = (c) objArr[0];
        Runnable runnable2 = (Runnable) objArr[1];
        h = (m + 103) % 128;
        boolean zE = super.e(runnable2);
        h = (m + 105) % 128;
        return Boolean.valueOf(zE);
    }

    static /* synthetic */ Semaphore e(c cVar) {
        int i2 = h;
        m = (i2 + 3) % 128;
        Semaphore semaphore = cVar.a;
        m = (i2 + 19) % 128;
        return semaphore;
    }

    static /* synthetic */ Log4KeysLogger g() {
        int i2 = m + 35;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return d;
        }
        int i3 = 19 / 0;
        return d;
    }

    private h h() throws Throwable {
        int i2 = m + 105;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            this.e.start();
            int i3 = 8 / 0;
        } else {
            this.e.start();
        }
        while (this.b == null) {
            int i4 = m + 49;
            h = i4 % 128;
            if (i4 % 2 != 0) {
                this.a.tryAcquire();
                throw null;
            }
            if (!this.a.tryAcquire()) {
                Log4KeysLogger log4KeysLogger = d;
                Object[] objArr = new Object[1];
                o((byte) (Drawable.resolveOpacity(0, 0) + 38), 2121016534 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 1663676592 + (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (short) ((Process.myPid() >> 22) + 21), ImageFormat.getBitsPerPixel(0) - 104, objArr);
                log4KeysLogger.warn(((String) objArr[0]).intern());
            }
            h = (m + 23) % 128;
        }
        h = (m + 111) % 128;
        return this;
    }

    static void i() {
        c = -795138205;
        i = 1280141380;
        g = -841043120;
        j = new byte[]{-104, -24, SeosApduFactory.INS_FS_OPS, 60, 53, -28, 103, 83, -24, 39, -110, 52, -105, 59, -111, 33, 63, 35, 126, SeosApduFactory.INS_SELECT_AID, -20, 60, 32, -27, 56, -111, 53, 51};
    }

    static void init$0() {
        $$d = new byte[]{99, 85, 114, 58};
        $$e = 233;
    }

    private static void o(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j2;
        long j3;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i13 = 2;
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(i)};
            int i15 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollBarSize() >> 8) + 1142, 18 - ImageFormat.getBitsPerPixel(0), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1), -1683136635, false, $$f(b2, b3, (byte) (b3 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 29) % 128;
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i5 != 0) {
                byte[] bArr = j;
                if (bArr != null) {
                    j2 = 0;
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j3 = -4629929882874451924L;
                    while (i16 < length) {
                        int i17 = $10 + 123;
                        int i18 = i14;
                        $11 = i17 % 128;
                        if (i17 % i13 == 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                int iArgb = 1348 - Color.argb(i15, i15, i15, i15);
                                int iMyPid = 19 - (Process.myPid() >> 22);
                                char offsetBefore = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i15) + 40574);
                                byte b4 = (byte) i15;
                                byte b5 = b4;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, iMyPid, offsetBefore, 174696306, false, $$f(b4, b5, b5), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        } else {
                            Object[] objArr4 = {Integer.valueOf(bArr[i16])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE3 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 1348, 19 - ExpandableListView.getPackedPositionType(0L), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40574), 174696306, false, $$f(b10, b11, b11), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i16++;
                        }
                        i14 = i18;
                        i13 = 2;
                        i15 = 0;
                    }
                    bArr = bArr2;
                } else {
                    j2 = 0;
                    j3 = -4629929882874451924L;
                }
                i10 = i14;
                if (bArr != null) {
                    byte[] bArr3 = j;
                    Object[] objArr5 = new Object[2];
                    objArr5[i10] = Integer.valueOf(c);
                    objArr5[0] = Integer.valueOf(i3);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1142, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -1683136635, false, $$f(b12, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j3)) + ((int) (((long) i) ^ j3)));
                } else {
                    iIntValue = (short) (((short) (((long) f[i3 + ((int) (((long) c) ^ j3))]) ^ j3)) + ((int) (((long) i) ^ j3)));
                    $11 = ($10 + 47) % 128;
                }
            } else {
                i10 = 1;
                j2 = 0;
                j3 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) c) ^ j3)) + i5;
                int i19 = g;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i19);
                objArr6[i10] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b14 = (byte) 0;
                    byte b15 = b14;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionType(j2) + 2158, 20 - Color.alpha(0), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 9701), 936435359, false, $$f(b14, b15, (byte) (b15 + 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = j;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i20 = 0; i20 < length2; i20++) {
                        bArr5[i20] = (byte) (((long) bArr4[i20]) ^ j3);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $10 = ($11 + 23) % 128;
                    i11 = i10;
                    i12 = i11;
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
                        $11 = ($10 + 89) % 128;
                        byte[] bArr6 = j;
                        int i21 = lVar.c;
                        lVar.c = i21 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i21]) ^ j3)) + s)) ^ b));
                    } else {
                        short[] sArr = f;
                        int i22 = lVar.c;
                        lVar.c = i22 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i22]) ^ j3)) + s)) ^ b));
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

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    public final /* bridge */ /* synthetic */ boolean a() throws Throwable {
        int i2 = h + 65;
        m = i2 % 128;
        if (i2 % 2 != 0) {
            return super.a();
        }
        super.a();
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    public final /* bridge */ /* synthetic */ boolean c() {
        m = (h + 63) % 128;
        boolean zC = super.c();
        int i2 = h + 9;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 78 / 0;
        }
        return zC;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a, com.assaabloy.mobilekeys.api.internal.e.h
    public final /* bridge */ /* synthetic */ boolean d(Runnable runnable) throws Throwable {
        h = (m + 115) % 128;
        boolean zD = super.d(runnable);
        m = (h + 21) % 128;
        return zD;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a, com.assaabloy.mobilekeys.api.internal.e.h
    public final /* synthetic */ boolean a(Runnable runnable) {
        Object[] objArr = {this, runnable};
        int iMyUid = Process.myUid();
        return ((Boolean) b(392374571, objArr, -392374570, Process.myPid(), iMyUid, (int) Process.getElapsedCpuTime(), (int) Process.getStartElapsedRealtime())).booleanValue();
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a, com.assaabloy.mobilekeys.api.internal.e.h
    public final /* synthetic */ boolean c(Runnable runnable) throws Throwable {
        int i2 = h + 61;
        m = i2 % 128;
        int i3 = i2 % 2;
        boolean zC = super.c(runnable);
        if (i3 == 0) {
            int i4 = 82 / 0;
        }
        int i5 = m + 69;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return zC;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    public final /* bridge */ /* synthetic */ boolean d(Runnable runnable, long j2) throws Throwable {
        m = (h + 5) % 128;
        boolean zD = super.d(runnable, j2);
        m = (h + 81) % 128;
        return zD;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    public final /* bridge */ /* synthetic */ boolean e() {
        int i2 = m + 91;
        h = i2 % 128;
        int i3 = i2 % 2;
        boolean zE = super.e();
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return zE;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a, com.assaabloy.mobilekeys.api.internal.e.h
    public final /* synthetic */ boolean c(Runnable runnable, long j2) throws Throwable {
        m = (h + 49) % 128;
        boolean zC = super.c(runnable, j2);
        int i2 = m + 107;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return zC;
        }
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    protected final void d() {
        this.b.post(new d(this, (byte) 0));
        int i2 = h + 13;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 78 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    public final /* synthetic */ boolean e(Runnable runnable) {
        Object[] objArr = {this, runnable};
        int iNextInt = new Random().nextInt();
        return ((Boolean) b(-1363810187, objArr, 1363810189, Process.myPid(), iNextInt, (int) Thread.currentThread().getId(), (int) SystemClock.elapsedRealtime())).booleanValue();
    }

    public static final h d(String str) {
        Object[] objArr = {str};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (h) b(415056525, objArr, -415056525, Process.myTid(), elapsedCpuTime, Process.myTid(), Thread.currentThread().getPriority());
    }

    @Override // com.assaabloy.mobilekeys.api.internal.e.a
    public final /* bridge */ /* synthetic */ boolean b(Runnable runnable) throws Throwable {
        int i2 = m + 9;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return super.b(runnable);
        }
        super.b(runnable);
        throw null;
    }
}
