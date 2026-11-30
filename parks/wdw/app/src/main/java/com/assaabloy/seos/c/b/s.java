package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class s implements ac<z> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static int c;
    private static char[] d;

    private static String $$e(byte b2, short s, short s2) {
        int i = b2 + 4;
        int i2 = s2 * 3;
        byte[] bArr = $$c;
        int i3 = s + 110;
        byte[] bArr2 = new byte[i2 + 1];
        int i4 = -1;
        if (bArr == null) {
            i3 += -i2;
        }
        while (true) {
            i4++;
            i++;
            bArr2[i4] = (byte) i3;
            if (i4 == i2) {
                return new String(bArr2, 0);
            }
            i3 += -bArr[i];
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        b = 1;
        d = new char[]{62634, 43558, 18859, 61284, 36601, 11352, 49952, 25278, 22, 42999, 17756, 58590, 39845, 14643, 55442, 32362, 7639, 45904, 21035, 58427, 47803, 22793, 65530, 40573, 15564, 54191, 29200, 4243, 46968, 21972, 62555, 35622, 10663, 51231, 28385, 3401, 41928, 62626, 43579, 18827, 61299, 36596, 11332, 49955, 25335, 28, 42998, 17713, 58613, 39854, 14655, 55426, 32366, 62700, 43558, 18838, 61298, 36532, 11334, 49954, 25259, 29, 42976, 17779, 58526, 39855, 14648, 55445, 32380, 7620, 45850, 21051, 61843, 38682, 14062, 54350, 35799, 10932, 51274, 28572, 3428, 44249, 16975, 57650, 32903, 9847, 50634, 31579, 6707, 47546, 24334, 65250, 40043, 6848, 17495, 42994, 62700, 43557, 18845, 61294, 36600, 11266, 49972, 25248, 0, 42922, 17780, 58580, 39865, 14643, 55442, 32357, 7564, 45907, 21051, 61843, 38682, 14062, 54338, 35814, 10934, 51211, 28574, 3443, 44231, 16984, 57651, 62706, 62700, 43558, 18838, 61298, 36532, 11334, 49954, 25259, 29, 42976, 17779, 58526, 39855, 14648, 55445, 32380, 7620, 45850, 21051, 61843, 38682, 14062, 54350, 35799, 10932, 51274, 28555, 3427, 44234, 16990, 57662, 32903, 9828, 50634, 31552, 6703};
        a = -8275989512362218923L;
    }

    public static Object[] e(int i, int i2) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        b = (c + 27) % 128;
        try {
            Object[] objArr3 = new Object[1];
            f(19 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), Color.alpha(0), objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            f(18 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (4239 - View.getDefaultSize(0, 0)), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19, objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i4 = ~i;
                    int i5 = i2 + ((((-27574076) + (((~(i4 | (-1160201))) | (~((-344867473) | i4))) * (-184))) + (((190842886 | (~((-535710359) | i4))) | (~((-192003087) | i4))) * 184)) - 65136);
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    break;
                }
                String str2 = strArr[i3];
                Object[] objArr5 = new Object[1];
                f(16 - View.getDefaultSize(0, 0), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 37 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                    int i12 = ~i;
                    int i13 = (~((-440760669) | i12)) | 268437832;
                    int i14 = ~(459275612 | i);
                    int i15 = i2 + (-1955448364) + ((i13 | i14) * (-502)) + (((~(i12 | (-172322837))) | i14) * 502) + 16;
                    int i16 = (i15 << 13) ^ i15;
                    int i17 = i16 ^ (i16 >>> 17);
                    break;
                }
                i3++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
            int i18 = ~Process.myTid();
            int i19 = i2 + ((((~((-580571706) | i18)) | 8392745) * (-241)) - 623371493) + (((~(i18 | (-572178961))) | 138748994) * 241) + 16;
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr[3])[0] = i21 ^ (i21 << 5);
        }
        if (i != ((int[]) objArr[1])[0]) {
            b = (c + 9) % 128;
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int i22 = 1916 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                int i23 = 19 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                char mirror = (char) (51211 - AndroidCharacter.getMirror('0'));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                g(b2, b3, (byte) (b3 - 1), objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(i22, i23, mirror, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = 232155554;
            long j2 = -518;
            long j3 = (j2 * j) + (j2 * jLongValue);
            long j4 = 519;
            long j5 = -1;
            long jFreeMemory = (int) Runtime.getRuntime().freeMemory();
            long j10 = (j ^ j5) | (jFreeMemory ^ j5);
            long j11 = j3 + ((jLongValue | (j10 ^ j5)) * j4) + (((long) (-519)) * (((j10 | jLongValue) ^ j5) | (((j | jLongValue) | jFreeMemory) ^ j5))) + ((j | ((jLongValue | jFreeMemory) ^ j5)) * j4) + ((long) 117043269);
            int i24 = (-1680487902) + (((~(1402416026 | i)) | 34810384) * (-756));
            int i25 = ~i;
            int i26 = ((int) (j11 >> 32)) & (i24 + ((1402416026 | i25) * 756));
            int iMyUid = Process.myUid();
            int i27 = ~iMyUid;
            if (((((int) j11) & (48825629 + (((~(219113522 | i27)) | (-1874853375)) * 184) + ((iMyUid | 600080) * (-184)) + ((~(1656339932 | i27)) * 184))) | i26) == 1) {
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                int iMyUid2 = Process.myUid();
                int i28 = ~iMyUid2;
                int i29 = i2 + 1001558056 + (((~((-390593470) | i28)) | 337119975) * 519) + (((~(i28 | (-55046425))) | (~(392166399 | iMyUid2))) * (-519)) + (((~(iMyUid2 | 337119975)) | 390593469) * 519) + 16;
                int i30 = (i29 << 13) ^ i29;
                int i31 = i30 ^ (i30 >>> 17);
                ((int[]) objArr2[3])[0] = i31 ^ (i31 << 5);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int iActiveCount = Thread.activeCount();
                int i32 = i2 + 1270541380 + ((~(800718815 | iActiveCount)) * 623) + (((~iActiveCount) | 68797568) * (-623)) + (((~(iActiveCount | 798614914)) | (~(70901469 | iActiveCount)) | (-800718816)) * 623);
                int i33 = (i32 << 13) ^ i32;
                int i34 = i33 ^ (i33 >>> 17);
                ((int[]) objArr2[r6])[0] = i34 ^ (i34 << 5);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                f((ViewConfiguration.getPressedStateDuration() >> 16) + 40, (char) (ViewConfiguration.getTouchSlop() >> 8), 53 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        f(3 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (61037 - View.resolveSize(0, 0)), 93 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr8);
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
            } catch (Exception unused2) {
            }
            try {
                Object[] objArr9 = new Object[1];
                f((ViewConfiguration.getScrollBarSize() >> 8) + 31, (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 97, objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        f(-TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 128, objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    zEquals = false;
                }
            } catch (Exception unused3) {
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    f((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 35, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 128 - View.getDefaultSize(0, 0), objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            f(1 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) Drawable.resolveOpacity(0, 0), 127 - ((Process.getThreadPriority(0) + 20) >> 6), objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader3.close();
                            bufferedReader3.close();
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        b = (c + 1) % 128;
                        zEquals2 = false;
                    }
                } catch (Exception unused4) {
                }
                if (zEquals2 && str != null) {
                    Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                    int iNextInt = new Random().nextInt();
                    int i35 = ~iNextInt;
                    int i36 = i2 + (-41471101) + (((~((-731908434) | i35)) | (~((-1111041) | iNextInt)) | (~(737214461 | iNextInt))) * 765) + (((~((-733019474) | i35)) | 731908433) * 1530) + (((~(iNextInt | (-733019474))) | (~(i35 | 737214461))) * 765) + 16;
                    int i37 = i36 ^ (i36 << 13);
                    int i38 = i37 ^ (i37 >>> 17);
                    ((int[]) objArr13[r6])[0] = i38 ^ (i38 << 5);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
            int i39 = i2 + (-1109429802) + (((~(32633734 | i25)) | (~((-10486149) | i))) * (-831)) + ((~(770833327 | i)) * (-1662)) + (((~(i | (-32633735))) | (~((-760347180) | i25)) | (~(760347179 | i))) * 831);
            int i40 = i39 ^ (i39 << 13);
            int i41 = i40 ^ (i40 >>> 17);
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0180  */
    /* JADX WARN: Code duplicated, block: B:36:0x0181  */
    private static void f(int i, char c2, int i2, Object[] objArr) throws Throwable {
        Throwable cause;
        int i3;
        char c3;
        int i4;
        com.e.b.o oVar = new com.e.b.o();
        long[] jArr = new long[i];
        oVar.a = 0;
        while (true) {
            int i5 = oVar.a;
            if (i5 >= i) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(d[i2 + i5])};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    i3 = -171558535;
                    byte b2 = (byte) (-1);
                    c3 = 1;
                    byte b3 = (byte) (b2 + 1);
                    i4 = 2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1217, 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) View.MeasureSpec.getSize(0), 1794125508, false, $$e(b2, b3, b3), new Class[]{cls});
                } else {
                    i3 = -171558535;
                    c3 = 1;
                    i4 = 2;
                }
                Long l = (Long) ((Method) objE).invoke(null, objArr2);
                l.longValue();
                long j = i5;
                long j2 = a;
                Object[] objArr3 = new Object[4];
                objArr3[3] = Integer.valueOf(c2);
                objArr3[i4] = Long.valueOf(j2);
                objArr3[c3] = Long.valueOf(j);
                objArr3[0] = l;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                if (objE2 == null) {
                    int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 2099;
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20;
                    char scrollBarSize = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 60986);
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (-b4);
                    String str$$e = $$e(b4, b5, (byte) (b5 - 1));
                    Class cls2 = Long.TYPE;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(touchSlop, iIndexOf, scrollBarSize, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                }
                jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = new Object[i4];
                objArr4[c3] = oVar;
                objArr4[0] = oVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(0) + 2387, 18 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (4679 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i];
        oVar.a = 0;
        $10 = ($11 + 83) % 128;
        while (true) {
            int i10 = oVar.a;
            if (i10 >= i) {
                objArr[0] = new String(cArr);
                return;
            }
            $11 = ($10 + 85) % 128;
            cArr[i10] = (char) jArr[i10];
            Object[] objArr5 = {oVar, oVar};
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
            if (objE4 == null) {
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2386, 17 - Gravity.getAbsoluteGravity(0, 0), (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            $10 = ($11 + 43) % 128;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 99
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.seos.c.b.s.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r7
            r4 = r2
            goto L29
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            int r8 = r8 + 1
            if (r4 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r8]
        L29:
            int r6 = r6 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.s.g(int, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{123, 37, 23, 109};
        $$b = 55;
    }

    static void init$1() {
        $$c = new byte[]{17, -32, 61, -42};
        $$d = 96;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0049, code lost:
    
        if (r1.contains(java.lang.Byte.valueOf(r4)) != false) goto L10;
     */
    @Override // com.assaabloy.seos.c.b.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(com.assaabloy.seos.c.d.b r5) {
        /*
            r4 = this;
            byte r4 = r5.c()
            r0 = 21
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            r1 = -91
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            java.lang.Byte[] r0 = new java.lang.Byte[]{r0, r1}
            java.util.List r0 = java.util.Arrays.asList(r0)
            r1 = -121(0xffffffffffffff87, float:NaN)
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            boolean r2 = r5.l()
            r3 = 0
            if (r2 == 0) goto L33
            java.lang.Byte r2 = java.lang.Byte.valueOf(r4)
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L4b
        L33:
            boolean r5 = r5.o()
            if (r5 == 0) goto L5c
            int r5 = com.assaabloy.seos.c.b.s.b
            int r5 = r5 + 71
            int r5 = r5 % 128
            com.assaabloy.seos.c.b.s.c = r5
            java.lang.Byte r4 = java.lang.Byte.valueOf(r4)
            boolean r4 = r1.contains(r4)
            if (r4 == 0) goto L5c
        L4b:
            int r4 = com.assaabloy.seos.c.b.s.c
            int r4 = r4 + 57
            int r5 = r4 % 128
            com.assaabloy.seos.c.b.s.b = r5
            int r4 = r4 % 2
            r5 = 1
            if (r4 != 0) goto L5b
            r4 = 12
            int r4 = r4 / r3
        L5b:
            return r5
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.s.b(com.assaabloy.seos.c.d.b):boolean");
    }

    @Override // com.assaabloy.seos.c.b.ac
    public final z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
        b = (c + 93) % 128;
        throw com.assaabloy.seos.c.j.x.a(bVar.b());
    }
}
