package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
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
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class ah extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int[] k;
    private static char l;
    private static char[] m;
    private static int n;
    private static int o;
    private static int p;
    private static int t;

    @NotNull
    private final String a;
    private final long b;
    private final int c;
    private final long d;

    @NotNull
    private final ae e;
    private final long f;

    @NotNull
    private final String g;
    private final long h;

    @Nullable
    private final Integer i;

    @Nullable
    private final Integer j;

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static long b;
        private static char[] c;
        private static int d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, short r7, byte r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ah.c.$$c
                int r8 = 111 - r8
                int r6 = r6 * 2
                int r1 = r6 + 1
                int r7 = r7 * 2
                int r7 = r7 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r8 = r7
                r3 = r0
                r4 = r2
                r0 = r6
                goto L2c
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r8
                r1[r3] = r4
                if (r3 != r6) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r4 = r0[r7]
                int r3 = r3 + 1
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L2c:
                int r7 = -r7
                int r7 = r7 + r0
                int r8 = r8 + 1
                r0 = r8
                r8 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ah.c.$$e(short, short, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            e = 1;
            c = new char[]{62634, 13693, 30493, 45505, 62357, 15799, 32362, 47167, 64206, 9348, 26242, 42851, 57649, 9156, 28048, 44963, 59495, 10811, 21709, 62644, 13679, 30512, 45520, 62366, 15788, 32362, 47134, 64196, 9348, 26245, 42857, 57661, 9183, 28050, 44967, 59510, 10796, 63458, 13856, 29821, 45718, 61656, 16107, 32041, 47926, 63876, 10181, 26031, 41992, 57978, 8328, 28352, 44263, 62700, 13693, 30496, 45527, 62424, 15785, 32360, 47146, 64197, 9363, 26285, 42787, 57659, 9167, 28055, 44981, 59508, 10865, 21725, 38534, 53414, 4465, 21300, 40390, 57244, 6633, 23154, 33833, 50909, 136, 17056, 33662, 52503, 4081, 18829, 35766, 46198, 62977, 12488, 29322, 37139, 20703, 4759, 62700, 13694, 30507, 45515, 62356, 15853, 32382, 47137, 64216, 9433, 26282, 42857, 57645, 9156, 28048, 44972, 59452, 10808, 21725, 38534, 53414, 4465, 21304, 40439, 57246, 6568, 23152, 33854, 50883, 159, 17057, 62706, 65298, 16003, 31966, 47657, 63526, 13911, 30102, 46036, 61755, 12141, 27987, 44253, 60101, 10289, 26217, 42059, 58250, 8591, 24355, 40312, 56152, 6799, 22730, 38456, 54370, 4631, 20891, 36816, 52528, 2919, 18770, 34944, 50938, 1039, 17000, 32852};
            b = 991073844811740430L;
        }

        private c() {
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0177  */
        /* JADX WARN: Code duplicated, block: B:36:0x0178  */
        private static void a(int i, char c2, int i2, Object[] objArr) throws Throwable {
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
                $11 = ($10 + 85) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(c[i2 + i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-862709795);
                    Class cls = Integer.TYPE;
                    if (objE == null) {
                        i3 = -171558535;
                        byte b2 = (byte) 0;
                        c3 = 1;
                        byte b3 = b2;
                        i4 = 2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1216 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getJumpTapTimeout() >> 16) + 19, (char) Color.red(0), 1794125508, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    } else {
                        i3 = -171558535;
                        c3 = 1;
                        i4 = 2;
                    }
                    Long l = (Long) ((Method) objE).invoke(null, objArr2);
                    l.longValue();
                    long j = i5;
                    long j2 = b;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c2);
                    objArr3[i4] = Long.valueOf(j2);
                    objArr3[c3] = Long.valueOf(j);
                    objArr3[0] = l;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1318219869);
                    if (objE2 == null) {
                        int iIndexOf = 2098 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                        int i10 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18;
                        char pressedStateDuration = (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 60986);
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        String str$$e = $$e(b4, b5, b5);
                        Class cls2 = Long.TYPE;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i10, pressedStateDuration, -386512572, false, str$$e, new Class[]{cls2, cls2, cls2, cls});
                    }
                    jArr[i5] = ((Long) ((Method) objE2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[i4];
                    objArr4[c3] = oVar;
                    objArr4[0] = oVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getEdgeSlop() >> 16) + 2386, AndroidCharacter.getMirror('0') - 31, (char) (4679 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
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
            while (true) {
                int i11 = oVar.a;
                if (i11 >= i) {
                    break;
                }
                $10 = ($11 + 47) % 128;
                cArr[i11] = (char) jArr[i11];
                Object[] objArr5 = {oVar, oVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-171558535);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2386 - (Process.myPid() >> 22), TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 18, (char) (4679 - View.getDefaultSize(0, 0)), 1403125856, false, "m", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            String str = new String(cArr);
            int i12 = $10 + 29;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
            objArr[0] = str;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x0405  */
        /* JADX WARN: Code duplicated, block: B:53:0x0407 A[Catch: Exception -> 0x0405, TRY_LEAVE, TryCatch #6 {Exception -> 0x0405, blocks: (B:50:0x03d5, B:53:0x0407, B:55:0x043b, B:57:0x0443, B:58:0x0449, B:54:0x0411), top: B:95:0x03d5, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0480  */
        /* JADX WARN: Code duplicated, block: B:63:0x0482 A[Catch: Exception -> 0x0480, TRY_LEAVE, TryCatch #0 {Exception -> 0x0480, blocks: (B:60:0x044c, B:63:0x0482, B:65:0x04b2, B:67:0x04ba, B:68:0x04c0, B:64:0x048c), top: B:84:0x044c, inners: #4 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x044c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public static Object[] d(int i, int i2) throws Throwable {
            long j;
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
            long j2 = 0;
            try {
                Object[] objArr3 = new Object[1];
                a(20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) Color.argb(0, 0, 0, 0), ViewConfiguration.getMaximumFlingVelocity() >> 16, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                a(18 - Gravity.getAbsoluteGravity(0, 0), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 19 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        j = j2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i4 = ~i;
                        int i5 = i2 + 157662396 + (((~(272203449 | i4)) | (~((-2128546) | i))) * (-831)) + ((~(1002045439 | i)) * (-1662)) + (((~(i4 | (-999916895))) | (~(999916894 | i)) | (~((-272203450) | i))) * 831);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        break;
                    }
                    String str2 = strArr[i3];
                    j = j2;
                    try {
                        Object[] objArr5 = new Object[1];
                        a((SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1)) + 15, (char) (832 - (KeyEvent.getMaxKeyCode() >> 16)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 37, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                            int id = (int) Thread.currentThread().getId();
                            int i12 = i2 + 1774512428 + (((~((-209717553) | id)) | (~((~id) | 517995892))) * (-318)) + (((~(517531956 | id)) | 463936) * (-318)) + (((~(id | (-517531957))) | (-210181489)) * 318) + 16;
                            int i13 = (i12 << 13) ^ i12;
                            int i14 = i13 ^ (i13 >>> 17);
                            ((int[]) objArr[3])[0] = i14 ^ (i14 << 5);
                            d = (e + 63) % 128;
                            break;
                        }
                        i3++;
                        j2 = j;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                        int i15 = i2 + (((~((-68043089) | i)) | (-804146176)) * 501) + 148173076 + ((~((-68043089) | (~i))) * 501) + 16;
                        int i16 = (i15 << 13) ^ i15;
                        int i17 = i16 ^ (i16 >>> 17);
                    }
                }
            } catch (Exception unused2) {
                j = j2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                e = (d + 111) % 128;
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int maximumFlingVelocity = 1915 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int i18 = 20 - (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1));
                    char cRed = (char) (Color.red(0) + 51163);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    f(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, i18, cRed, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j3 = -1597703304;
                long j4 = -1;
                long j5 = ((j3 ^ j4) | jLongValue) ^ j4;
                long startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                long j10 = startElapsedRealtime ^ j4;
                long j11 = (((long) 595) * j3) + (((long) (-1187)) * jLongValue) + (((long) (-1188)) * (j5 | ((j10 | jLongValue) ^ j4)));
                long j12 = 594;
                long j13 = jLongValue ^ j4;
                long j14 = j5 | ((j13 | startElapsedRealtime) ^ j4);
                long j15 = (j10 | j3) ^ j4;
                long j16 = j11 + ((j14 | j15) * j12) + (j12 * (((j13 | j10) ^ j4) | ((j13 | j3) ^ j4) | j15)) + ((long) 1946902127);
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i19 = (-1553291670) + ((~(502907577 | iElapsedRealtime)) * 216);
                int i20 = ~iElapsedRealtime;
                int i21 = ((int) (j16 >> 32)) & (i19 + (((-570429505) | i20) * (-216)) + (((~(i20 | 502907577)) | 934318833) * 216));
                int i22 = ~i;
                if ((i21 | (((int) j16) & (2072280017 + ((~((-29566411) | i22)) * (-116)) + (((-1373841376) | i) * 116) + (((~(63385034 | i)) | (-1407660000)) * 116)))) == 1) {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i23 = ~((-610616357) | i22);
                    int i24 = ~((-117097089) | i);
                    int i25 = i2 + (-1095689144) + ((i23 | i24) * 1150) + (((~(117097088 | i22)) | i24) * (-575)) + (((~((-610616357) | i)) | (~(610616356 | i22))) * 575) + 16;
                    int i26 = (i25 << 13) ^ i25;
                    int i27 = i26 ^ (i26 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i28 = i2 + (((~((-486358813) | i22)) | (~(i | 241354632))) * 959) + 1991907063 + (((~((-486358813) | i)) | (~(241354632 | i22))) * 959);
                    int i29 = (i28 << 13) ^ i28;
                    int i30 = i29 ^ (i29 >>> 17);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    a(Color.blue(0) + 40, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) + 52, objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    try {
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                a(View.MeasureSpec.makeMeasureSpec(0, 0) + 3, (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 26046), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 94, objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    d = (e + 123) % 128;
                                    str = line;
                                }
                                Object[] objArr9 = new Object[1];
                                a(ExpandableListView.getPackedPositionChild(j) + 32, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 96 - (KeyEvent.getMaxKeyCode() >> 16), objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    fileReader2 = new FileReader(file2);
                                    bufferedReader2 = new BufferedReader(fileReader2);
                                    try {
                                        String line2 = bufferedReader2.readLine();
                                        Object[] objArr10 = new Object[1];
                                        a(KeyEvent.getDeadChar(0, 0) + 1, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 127 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr10);
                                        zEquals = line2.equals(((String) objArr10[0]).intern());
                                        fileReader2.close();
                                        bufferedReader2.close();
                                    } catch (Throwable th2) {
                                        fileReader2.close();
                                        bufferedReader2.close();
                                        throw th2;
                                    }
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 35, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 3070), 127 - (ExpandableListView.getPackedPositionForChild(0, 0) > j ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j ? 0 : -1)), objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), Drawable.resolveOpacity(0, 0) + SignalFilter.MAX_RSSI, objArr12);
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
                                    } catch (Exception unused3) {
                                    }
                                    if (zEquals2 && str != null) {
                                        e = (d + 107) % 128;
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                                        int i31 = ~((int) Runtime.getRuntime().totalMemory());
                                        int i32 = i2 + 526898407 + ((~((-134996101) | i31)) * (-783)) + (((~(i31 | (-220981992))) | (-948695437)) * 783) + 16;
                                        int i33 = i32 ^ (i32 << 13);
                                        int i34 = i33 ^ (i33 >>> 17);
                                        ((int[]) objArr13[3])[0] = i34 ^ (i34 << 5);
                                        return objArr13;
                                    }
                                }
                                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                                int i35 = (~((-655204788) | i)) | (~(72508657 | i22));
                                int i36 = ~(655204787 | i22);
                                int i37 = i2 + 751205804 + ((i35 | i36) * (-516)) + (((~(i | (-67117234))) | (~((-5391425) | i22))) * 516) + ((5391424 | i36) * 516);
                                int i38 = i37 ^ (i37 << 13);
                                int i39 = i38 ^ (i38 >>> 17);
                                return objArr14;
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        }
                        int i40 = d + 83;
                        e = i40 % 128;
                        if (i40 % 2 == 0) {
                            throw null;
                        }
                        Object[] objArr15 = new Object[1];
                        a(ExpandableListView.getPackedPositionChild(j) + 32, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 96 - (KeyEvent.getMaxKeyCode() >> 16), objArr15);
                        file2 = new File(((String) objArr15[0]).intern());
                        if (file2.canRead()) {
                            zEquals = false;
                        } else {
                            fileReader2 = new FileReader(file2);
                            bufferedReader2 = new BufferedReader(fileReader2);
                            String line4 = bufferedReader2.readLine();
                            Object[] objArr16 = new Object[1];
                            a(KeyEvent.getDeadChar(0, 0) + 1, (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 127 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr16);
                            zEquals = line4.equals(((String) objArr16[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        }
                    } catch (Exception unused4) {
                        zEquals = false;
                    }
                } catch (Exception unused5) {
                }
                str = null;
                if (zEquals) {
                    Object[] objArr17 = new Object[1];
                    a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 35, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 3070), 127 - (ExpandableListView.getPackedPositionForChild(0, 0) > j ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j ? 0 : -1)), objArr17);
                    file = new File(((String) objArr17[0]).intern());
                    if (file.canRead()) {
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr18 = new Object[1];
                        a(KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), Drawable.resolveOpacity(0, 0) + SignalFilter.MAX_RSSI, objArr18);
                        zEquals2 = line5.equals(((String) objArr18[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        e = (d + 107) % 128;
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int i310 = ~((int) Runtime.getRuntime().totalMemory());
                        int i311 = i2 + 526898407 + ((~((-134996101) | i310)) * (-783)) + (((~(i310 | (-220981992))) | (-948695437)) * 783) + 16;
                        int i312 = i311 ^ (i311 << 13);
                        int i313 = i312 ^ (i312 >>> 17);
                        ((int[]) objArr19[3])[0] = i313 ^ (i313 << 5);
                        return objArr19;
                    }
                }
                Object[] objArr110 = {new int[]{i}, new int[]{i}, null, new int[]{i39 ^ (i39 << 5)}};
                int i314 = (~((-655204788) | i)) | (~(72508657 | i22));
                int i315 = ~(655204787 | i22);
                int i316 = i2 + 751205804 + ((i314 | i315) * (-516)) + (((~(i | (-67117234))) | (~((-5391425) | i22))) * 516) + ((5391424 | i315) * 516);
                int i317 = i316 ^ (i316 << 13);
                int i318 = i317 ^ (i317 >>> 17);
                return objArr110;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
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
        private static void f(int r7, byte r8, short r9, java.lang.Object[] r10) {
            /*
                int r8 = r8 * 4
                int r8 = 99 - r8
                int r9 = r9 * 4
                int r9 = 1 - r9
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ah.c.$$a
                int r7 = r7 * 3
                int r7 = 4 - r7
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L17
                r8 = r7
                r3 = r9
                r5 = r2
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r9) goto L27
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L27:
                r3 = r0[r7]
                r6 = r8
                r8 = r7
                r7 = r6
            L2c:
                int r3 = -r3
                int r7 = r7 + r3
                int r8 = r8 + 1
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r5
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ah.c.f(int, byte, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{93, 52, 28, 114};
            $$b = 27;
        }

        static void init$1() {
            $$c = new byte[]{15, 18, 78, -115};
            $$d = 41;
        }

        public /* synthetic */ c(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, byte r7, byte r8) {
        /*
            int r6 = 70 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ah.$$a
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ah.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        p = 0;
        t = 1;
        o = 0;
        n = 1;
        a();
        ExpandableListView.getPackedPositionType(0L);
        Process.getElapsedCpuTime();
        ImageFormat.getBitsPerPixel(0);
        Gravity.getAbsoluteGravity(0, 0);
        TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
        Process.getThreadPriority(0);
        Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING);
        KeyEvent.getMaxKeyCode();
        ViewConfiguration.getJumpTapTimeout();
        TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0');
        View.MeasureSpec.getMode(0);
        Color.alpha(0);
        ExpandableListView.getPackedPositionForGroup(0);
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        Process.getThreadPriority(0);
        AudioTrack.getMinVolume();
        PointF.length(0.0f, 0.0f);
        View.resolveSize(0, 0);
        SystemClock.elapsedRealtime();
        Color.rgb(0, 0, 0);
        SystemClock.elapsedRealtime();
        Drawable.resolveOpacity(0, 0);
        new c((byte) 0);
        int i = t + 123;
        p = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ah(@NotNull ae aeVar, int i, long j, @NotNull String str, long j2, long j3, long j4, @NotNull String str2, @Nullable Integer num, @Nullable Integer num2) throws Throwable {
        Intrinsics.checkNotNullParameter(aeVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        z.b bVar = z.b.b;
        Object[] objArr = new Object[1];
        q((byte) (44 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 12 - Drawable.resolveOpacity(0, 0), "\u0011\u0005\u0003\u0007\u001b\u0007\u001a\u001e\u000b\u000e\u001f\u0005", objArr);
        Pair pair = TuplesKt.to(((String) objArr[0]).intern(), aeVar.name());
        Object[] objArr2 = new Object[1];
        q((byte) ('[' - AndroidCharacter.getMirror('0')), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 3, "\u001d\u0003\u0000\u0017", objArr2);
        Pair pair2 = TuplesKt.to(((String) objArr2[0]).intern(), Integer.valueOf(i));
        Object[] objArr3 = new Object[1];
        q((byte) (18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 16 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0002 \u001a\n\u000f\u0002\u001e\u0002\u0018\u001b\u000f\u0007\u001b\u0006\u001b", objArr3);
        Pair pair3 = TuplesKt.to(((String) objArr3[0]).intern(), Long.valueOf(j));
        Object[] objArr4 = new Object[1];
        q((byte) ((Process.myPid() >> 22) + 103), 7 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0013\u0004\t\u0014\u001c\u0001㙐", objArr4);
        Pair pair4 = TuplesKt.to(((String) objArr4[0]).intern(), str);
        Object[] objArr5 = new Object[1];
        q((byte) (View.MeasureSpec.getSize(0) + 5), (ViewConfiguration.getLongPressTimeout() >> 16) + 17, "\u001d\u0003\u0000\u0017!\u0002\u0014\t\u0002\u001f\u0014\u000f\u0002\u0004\u0012\u001b㘄", objArr5);
        Pair pair5 = TuplesKt.to(((String) objArr5[0]).intern(), Long.valueOf(j2));
        Object[] objArr6 = new Object[1];
        r(new int[]{130223479, -1507021979, -67142310, -734586701, 212349839, -1684287709, -505313091, -1036933890, 1407718156, -1070371821, -358671723, -487652647, 158284900, 1421639338}, 28 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr6);
        Pair pair6 = TuplesKt.to(((String) objArr6[0]).intern(), Long.valueOf(j3));
        Object[] objArr7 = new Object[1];
        q((byte) (80 - Color.green(0)), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19, "\u001d\u0003\u0000\u0017!\u0002\u0014\t\u0002\u001f\u000f\u0013\"!\r\u0004\u0003\u0016㘳", objArr7);
        Pair pair7 = TuplesKt.to(((String) objArr7[0]).intern(), Long.valueOf(j4));
        Object[] objArr8 = new Object[1];
        r(new int[]{-638476110, 740991513, -1506237542, 543755501, 212240697, 741168174, 224985508, 1322879622, 1014536087, 705691371}, Color.blue(0) + 18, objArr8);
        Pair pair8 = TuplesKt.to(((String) objArr8[0]).intern(), str2);
        Object[] objArr9 = new Object[1];
        q((byte) (81 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 24 - View.MeasureSpec.makeMeasureSpec(0, 0), "\u0015\u000b\u001b\u0002\u0017\u0005\u000e\u0002\u0017\u0001\"\u000e!\u0004\u0014\t\u001a\u0013\b!\r\u000e\u0004\u0018", objArr9);
        Pair pair9 = TuplesKt.to(((String) objArr9[0]).intern(), Integer.valueOf(num != null ? num.intValue() : -1));
        Object[] objArr10 = new Object[1];
        q((byte) (ImageFormat.getBitsPerPixel(0) + 96), Color.red(0) + 25, "\u0007\u0000\u0004\u0001\u0018\u0001\u000e\u0002\u0003\u0007\u001b\u0002\u0017\u0005\u0007\u0002\u000e\"\u0017\u0001\u001e\u000e\f\u0001㘒", objArr10);
        super(bVar, pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, TuplesKt.to(((String) objArr10[0]).intern(), Integer.valueOf(num2 != null ? num2.intValue() : -1)));
        this.e = aeVar;
        this.c = i;
        this.d = j;
        this.a = str;
        this.b = j2;
        this.h = j3;
        this.f = j4;
        this.g = str2;
        this.j = num;
        this.i = num2;
    }

    static void a() {
        m = new char[]{62944, 62966, 62894, 62945, 62975, 62912, 62915, 62911, 62951, 62973, 62965, 62940, 62907, 62974, 62949, 62942, 62967, 62954, 62938, 62933, 62972, 62962, 62935, 62934, 62964, 62970, 62960, 62913, 62906, 62946, 62968, 62930, 62899, 62955, 62950, 62947};
        l = (char) 49167;
        k = new int[]{-117305240, -513582210, 580943713, -1798539846, -132765370, 536339076, -1189384409, 1336568795, -1023068046, -1770048839, -2086874042, 197959321, 574144543, -1411285060, -2030964464, 963980667, -518082774, -2084581194};
    }

    @NotNull
    private static ah b(@NotNull ae aeVar, int i, long j, @NotNull String str, long j2, long j3, long j4, @NotNull String str2, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(aeVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
        ah ahVar = new ah(aeVar, i, j, str, j2, j3, j4, str2, num, num2);
        int i2 = n + 57;
        o = i2 % 128;
        if (i2 % 2 == 0) {
            return ahVar;
        }
        throw null;
    }

    public static /* synthetic */ ah c(ah ahVar, Integer num, Integer num2) {
        o = (n + 111) % 128;
        ah ahVarB = b(ahVar.e, ahVar.c, ahVar.d, ahVar.a, ahVar.b, ahVar.h, ahVar.f, ahVar.g, num, num2);
        int i = n + 75;
        o = i % 128;
        if (i % 2 != 0) {
            int i2 = 12 / 0;
        }
        return ahVarB;
    }

    static void init$0() {
        $$a = new byte[]{24, -42, 58, -116};
        $$b = 213;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private static void q(byte b, int i, String str, Object[] objArr) throws Throwable {
        Object charArray;
        int i2;
        char c2;
        int i3 = $11 + 61;
        $10 = i3 % 128;
        char c3 = 2;
        int i4 = 0;
        if (i3 % 2 != 0) {
            int i5 = 44 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = m;
        Class cls = Integer.TYPE;
        int i10 = -725354824;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                    if (objE == null) {
                        byte b2 = (byte) i4;
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSizeAndState(i4, i4, i4) + 2118, View.getDefaultSize(i4, i4) + 20, (char) (15338 - (ViewConfiguration.getPressedStateDuration() >> 16)), 1923600289, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                    }
                    cArr3[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    i10 = i10;
                    c3 = c3;
                    i4 = 0;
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
        char c4 = c3;
        int i12 = i10;
        Object[] objArr3 = {Integer.valueOf(l)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
        if (objE2 == null) {
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (Process.myPid() >> 22), View.combineMeasuredStates(0, 0) + 20, (char) (ExpandableListView.getPackedPositionGroup(0L) + 15338), 1923600289, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        char c5 = 1;
        if (i2 > 1) {
            fVar.a = 0;
            while (true) {
                int i13 = fVar.a;
                if (i13 >= i2) {
                    break;
                }
                int i14 = $11;
                $10 = (i14 + 99) % 128;
                char c10 = cArr[i13];
                fVar.c = c10;
                char c11 = cArr[i13 + 1];
                fVar.d = c11;
                if (c10 == c11) {
                    cArr4[i13] = (char) (c10 - b);
                    cArr4[i13 + 1] = (char) (c11 - b);
                    $10 = (i14 + 105) % 128;
                    c2 = c5;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[c4] = Integer.valueOf(cCharValue);
                    objArr4[c5] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    c2 = c5;
                    if (objE3 == null) {
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 2386;
                        int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 17;
                        char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(windowTouchSlop, offsetAfter, absoluteGravity, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i15 = fVar.j;
                    if (iIntValue == i15) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c4] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iIndexOf = 1199 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18;
                            char cBlue = (char) Color.blue(0);
                            byte b10 = (byte) ($$b & 3);
                            byte b11 = (byte) (-b10);
                            String str$$c = $$c(b10, b11, (byte) (b11 + 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, doubleTapTimeout, cBlue, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i16 = (fVar.e * cCharValue) + fVar.j;
                        int i17 = fVar.a;
                        cArr4[i17] = cArr2[iIntValue2];
                        cArr4[i17 + 1] = cArr2[i16];
                    } else {
                        int i18 = fVar.b;
                        int i19 = fVar.e;
                        if (i18 == i19) {
                            $10 = ($11 + 39) % 128;
                            int i20 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i20;
                            int i21 = ((i15 + cCharValue) - 1) % cCharValue;
                            fVar.j = i21;
                            int i22 = (i19 * cCharValue) + i21;
                            int i23 = fVar.a;
                            cArr4[i23] = cArr2[(i18 * cCharValue) + i20];
                            cArr4[i23 + 1] = cArr2[i22];
                        } else {
                            int i24 = (i18 * cCharValue) + i15;
                            int i25 = (i19 * cCharValue) + fVar.h;
                            int i26 = fVar.a;
                            cArr4[i26] = cArr2[i24];
                            cArr4[i26 + 1] = cArr2[i25];
                        }
                    }
                }
                fVar.a += 2;
                c5 = c2;
            }
        }
        $11 = ($10 + 87) % 128;
        for (int i27 = 0; i27 < i; i27++) {
            $11 = ($10 + 115) % 128;
            cArr4[i27] = (char) (cArr4[i27] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    private static void r(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i4 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = k;
        int i5 = 451735595;
        Class cls = Integer.TYPE;
        int i10 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i11 = 0;
            while (i11 < length) {
                $11 = ($10 + 15) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE == null) {
                        byte b = (byte) i4;
                        byte b2 = (byte) (b - 3);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(i10, i10) + 2217, 20 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), -1131886286, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i5 = i5;
                    i10 = i10;
                    i4 = 2;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i2 = i5;
            i3 = i10;
            $10 = ($11 + 61) % 128;
            iArr2 = iArr3;
        } else {
            i2 = 451735595;
            i3 = 0;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = k;
        int i12 = 16;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            $11 = ($10 + 119) % 128;
            int i13 = i3;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    int iMyPid = (Process.myPid() >> 22) + 2217;
                    int size = View.MeasureSpec.getSize(i3) + 20;
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> i12);
                    byte b3 = (byte) 2;
                    byte b4 = (byte) (b3 - 3);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, size, pressedStateDuration, -1131886286, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i13++;
                i12 = i12;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        int i14 = i12;
        int i15 = i3;
        System.arraycopy(iArr5, i15, iArr4, i15, length2);
        nVar.d = i15;
        $10 = ($11 + 79) % 128;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i17 = iArr[i16];
            char c2 = (char) (i17 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i17;
            char c4 = 1;
            cArr3[1] = c3;
            char c5 = (char) (iArr[i16 + 1] >> 16);
            cArr3[2] = c5;
            char c10 = (char) iArr[i16 + 1];
            cArr3[3] = c10;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c5 << 16) + c10;
            com.e.b.n.a(iArr4);
            $11 = ($10 + 9) % 128;
            int i18 = 0;
            while (i18 < i14) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = com.e.b.n.d(i19);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[2] = nVar;
                objArr4[c4] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1199;
                    int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    byte length4 = (byte) $$a.length;
                    byte b5 = (byte) (length4 - 5);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, gidForName, cRgb, -1545368315, false, $$c(length4, b5, (byte) (b5 + 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                c4 = c4;
                i14 = 16;
            }
            char c11 = c4;
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[c11] = (char) i23;
            cArr3[2] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            com.e.b.n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[c11];
            cArr2[(i24 * 2) + 2] = cArr3[2];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            Object[] objArr5 = new Object[2];
            objArr5[c11] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                i14 = 16;
                byte b10 = (byte) 3;
                byte b11 = (byte) (b10 - 4);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 19 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (ViewConfiguration.getLongPressTimeout() >> 16), -898472669, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
            } else {
                i14 = 16;
            }
            ((Method) objE4).invoke(null, objArr5);
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            o = (n + 37) % 128;
            return true;
        }
        if (!(obj instanceof ah)) {
            return false;
        }
        ah ahVar = (ah) obj;
        if (this.e != ahVar.e || this.c != ahVar.c) {
            return false;
        }
        if (this.d != ahVar.d) {
            n = (o + 43) % 128;
            return false;
        }
        if (!Intrinsics.areEqual(this.a, ahVar.a)) {
            return false;
        }
        if (this.b != ahVar.b) {
            o = (n + 69) % 128;
            return false;
        }
        if (this.h == ahVar.h) {
            return this.f == ahVar.f && Intrinsics.areEqual(this.g, ahVar.g) && Intrinsics.areEqual(this.j, ahVar.j) && Intrinsics.areEqual(this.i, ahVar.i);
        }
        n = (o + 1) % 128;
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((((((((((((((this.e.hashCode() * 31) + Integer.hashCode(this.c)) * 31) + Long.hashCode(this.d)) * 31) + this.a.hashCode()) * 31) + Long.hashCode(this.b)) * 31) + Long.hashCode(this.h)) * 31) + Long.hashCode(this.f)) * 31) + this.g.hashCode()) * 31;
        Integer num = this.j;
        int iHashCode3 = 0;
        if (num == null) {
            o = (n + 19) % 128;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        int i = (iHashCode2 + iHashCode) * 31;
        Integer num2 = this.i;
        if (num2 == null) {
            n = (o + 11) % 128;
        } else {
            iHashCode3 = num2.hashCode();
        }
        return i + iHashCode3;
    }

    @NotNull
    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        r(new int[]{-1033439110, 1281651087, 574013500, 2044321316, 1214154593, 1694366815, -399396365, -1275299148, 852374771, 638306793}, KeyEvent.getDeadChar(0, 0) + 17, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.e);
        Object[] objArr2 = new Object[1];
        q((byte) (AndroidCharacter.getMirror('0') - 19), (ViewConfiguration.getFadingEdgeLength() >> 16) + 7, "\b\u001f\u0004\u0001\u0001\u0018㗄", objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.c);
        Object[] objArr3 = new Object[1];
        q((byte) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 79), 18 - ExpandableListView.getPackedPositionGroup(0L), "\b\u001f\u0001\u0002 \u001a\n\u000f\u0001\u0000\u001b\u0014㙃㙃\u001b\u0007\u001a\u0000", objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(this.d);
        Object[] objArr4 = new Object[1];
        q((byte) (KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 121), 10 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\b\u001f\u0013\u0007㙢㙢\u0012\u001b\u0002\u0003", objArr4);
        sb.append(((String) objArr4[0]).intern());
        sb.append(this.a);
        Object[] objArr5 = new Object[1];
        q((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 125), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 10, "\b\u001f\u0004\u0001\u0001\u0018 \r\u001a\u0000", objArr5);
        sb.append(((String) objArr5[0]).intern());
        sb.append(this.b);
        Object[] objArr6 = new Object[1];
        r(new int[]{-1316230752, 1412435834, -812817140, 2114094136, -2117590197, -1686275625}, 11 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr6);
        sb.append(((String) objArr6[0]).intern());
        sb.append(this.h);
        Object[] objArr7 = new Object[1];
        q((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 49), View.MeasureSpec.makeMeasureSpec(0, 0) + 15, "\b\u001f\u0004\u0001\u0001\u0018\u0015\u001b\"\u0015\u0002\u0005\u0017\u000f㗘", objArr7);
        sb.append(((String) objArr7[0]).intern());
        sb.append(this.f);
        Object[] objArr8 = new Object[1];
        q((byte) (15 - Color.argb(0, 0, 0, 0)), 18 - ImageFormat.getBitsPerPixel(0), "\b\u001f\u0002\u0018\u001b\u000f\u0019\u0003\u0005\u001e\u0015\b\u0001\u0002\u0017\u0016\t\u0014㖶", objArr8);
        sb.append(((String) objArr8[0]).intern());
        sb.append(this.g);
        Object[] objArr9 = new Object[1];
        q((byte) (12 - Color.green(0)), 21 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\b\u001f\u0003\u0007\u001b\u0002\u0017\u0005\u0007\u0014\u0004\u0012!\u0004\u0014\t\u001a\u0013\b\u0003", objArr9);
        sb.append(((String) objArr9[0]).intern());
        sb.append(this.j);
        Object[] objArr10 = new Object[1];
        q((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 69), (ViewConfiguration.getScrollBarSize() >> 8) + 20, "\b\u001f\u001f\u0005\u0004\u0001\u0018\u0001\u0007\u0014\u0004\u0012!\u0004\u0014\t\u001a\u0013\b\u0003", objArr10);
        sb.append(((String) objArr10[0]).intern());
        sb.append(this.i);
        sb.append(')');
        String string = sb.toString();
        o = (n + 25) % 128;
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ah(@NotNull ae aeVar, int i, long j, @NotNull String str, long j2, long j3, long j4, @NotNull String str2) {
        this(aeVar, i, j, str, j2, j3, j4, str2, null, null);
        Intrinsics.checkNotNullParameter(aeVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str2, ResidentOffersDataFactory.EMPTY_STRING);
    }
}
