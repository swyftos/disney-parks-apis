package com.assaabloy.mobilekeys.api.analytics.c.b;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] d;
    private static int[] e;
    private static int f;
    private static int i;

    @NotNull
    private final List<c> a;

    @NotNull
    private final String b;

    @NotNull
    private final String[] c;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r6, short r7, short r8) {
        /*
            int r7 = 120 - r7
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.b.b.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r6]
        L24:
            int r3 = -r3
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.b.b.$$e(int, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        f = 0;
        i = 1;
        d = new char[]{31681, 31638, 31646, 31622, 31618, 31638, 31639, 31639, 31668, 31676, 31618, 31618, 31616, 31660, 31654, 31638, 31636, 31642, 31619, 31644, 31657, 31632, 31643, 31638, 31646, 31622, 31618, 31638, 31639, 31655, 31695, 31649, 31638, 31636, 31642, 31619, 31644, 31657, 31632, 31682, 31663, 31626, 31570, 31575, 31578, 31573, 31570, 31578, 31596, 31596, 31580, 31574, 31572, 31571, 31611, 31684, 31646, 31659, 31652, 31635, 31643, 31646, 31639, 31638, 31643, 31658, 31657, 31646, 31646, 31641, 31636, 31643, 31644, 31636, 31682, 31635, 31643, 31646, 31636, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31678, 31617, 31648, 31689, 31693, 31659, 31655, 31618, 31617, 31625, 31628, 31657, 31663, 31601, 31623, 31616, 31620, 31625, 31624, 31657, 31655, 31626, 31601, 31600, 31625, 31623, 31631, 31623, 31623, 31601, 31623, 31616, 31618, 31625, 31662, 31663, 31604, 31604, 31663, 31659, 31622, 31625, 31630, 31623, 31624, 31488, 31519, 31720, 31719, 31649, 31622, 31622, 31649, 31677, 31640, 31643, 31616, 31641, 31640, 31677, 31673, 31636, 31635, 31643, 31646, 31675, 31649, 31619, 31641, 31634, 31638, 31643, 31642, 31675, 31649, 31619, 31641, 31634, 31638, 31643, 31642, 31635, 31639, 31646};
        e = new int[]{-1756536230, -2005875992, -435541108, -907874922, -960687128, 521915267, 1410445285, 226119598, 647071251, -1734887509, 1260755758, 88494622, -889571455, 723083395, -1163033158, -1500177611, -1379632914, 2067996129};
    }

    public b(@NotNull List<c> list, @NotNull String str, @NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(strArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = list;
        this.b = str;
        this.c = strArr;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x03da  */
    /* JADX WARN: Code duplicated, block: B:56:0x03e4 A[Catch: Exception -> 0x03e2, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x03e2, blocks: (B:52:0x03b0, B:56:0x03e4, B:58:0x0408, B:60:0x0410, B:61:0x0416, B:57:0x03ee), top: B:102:0x03b0, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x043c  */
    /* JADX WARN: Code duplicated, block: B:66:0x043e A[Catch: Exception -> 0x043c, TRY_LEAVE, TryCatch #3 {Exception -> 0x043c, blocks: (B:63:0x0419, B:66:0x043e, B:68:0x0462, B:70:0x046a, B:71:0x0470, B:67:0x0448), top: B:94:0x0419, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:94:0x0419 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Object[] a(int i2, int i3) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        int i4;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file2;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        char c = 19;
        try {
            Object[] objArr3 = new Object[1];
            g(false, "\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{55, 19, 0, 0}, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            h(new int[]{652719372, 2057413444, -1421304631, 2142745761, -1638073407, -226313831, 1986582652, -1430565675, -701327714, -305725231}, 17 - ImageFormat.getBitsPerPixel(0), objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i5 = 0;
            while (true) {
                if (i5 >= 2) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                    int i10 = ~i2;
                    int i11 = i3 + (((~(i10 | 251326975)) | (~((-476386470) | i10)) | 268764160) * (-397)) + 556830226 + ((312468826 | i2) * 397);
                    int i12 = i11 ^ (i11 << 13);
                    int i13 = i12 ^ (i12 >>> 17);
                    break;
                }
                String str2 = strArr[i5];
                char c2 = c;
                try {
                    Object[] objArr5 = new Object[1];
                    g(false, "\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{74, 16, 0, 4}, objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        f = (i + 123) % 128;
                        objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                        int i14 = ~i2;
                        int i15 = i3 + (-1328965368) + ((526382692 | i14) * (-369)) + (((~((-240686145) | i14)) | 487027300) * (-369)) + (((~(i14 | (-39355393))) | (~(240686144 | i2)) | 285696548) * 369) + 16;
                        int i16 = (i15 << 13) ^ i15;
                        int i17 = i16 ^ (i16 >>> 17);
                        break;
                    }
                    i5++;
                    i = (f + 89) % 128;
                    c = c2;
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[1]};
                    int iNextInt = new Random().nextInt();
                    int i18 = ~(896247485 | iNextInt);
                    int i19 = i3 + (-1792557940) + ((761880 | i18) * (-476)) + (i18 * 952) + ((~((~iNextInt) | 896247485)) * 476) + 16;
                    int i20 = (i19 << 13) ^ i19;
                    int i21 = i20 ^ (i20 >>> 17);
                    ((int[]) objArr[3])[0] = i21 ^ (i21 << 5);
                }
            }
        } catch (Exception unused2) {
        }
        if (i2 != ((int[]) objArr[1])[0]) {
            i = (f + 15) % 128;
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1916;
                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19;
                char cIndexOf = (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 51163);
                byte b = (byte) 0;
                byte b2 = b;
                Object[] objArr6 = new Object[1];
                j(b, b2, b2, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, minimumFlingVelocity, cIndexOf, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = 279357002;
            long j2 = 979;
            long j3 = -1;
            long j4 = jLongValue ^ j3;
            long j5 = i2;
            long j10 = j5 ^ j3;
            long j11 = (((long) 980) * j) + (((long) (-978)) * jLongValue) + (((j4 | j10) ^ j3) * j2) + (((long) (-979)) * (j | j5)) + (j2 * (((j4 | j5) ^ j3) | (j3 ^ (j10 | j)))) + ((long) 69841821);
            int i22 = 850577494 + (((-1165931877) | i2) * 140);
            int i23 = ~i2;
            if (((((int) (j11 >> 32)) & (i22 + (((~((-1165931877) | i23)) | 19398916) * (-280)) + (((~((-1691809009) | i23)) | 545276048 | (~((-19398917) | i2))) * 140))) | (((int) j11) & ((-64289911) + (((~((-1784193932) | i23)) | (-1073546955) | (~(1784193931 | i2))) * (-564)) + ((~((-363136065) | i2)) * 1128) + (((~((-1073546955) | i23)) | (-2147329996)) * 564)))) == 1) {
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[1]};
                int i24 = ~((int) Process.getElapsedCpuTime());
                int i25 = i3 + 213797932 + (((-318898713) | i24) * 494) + (((~(i24 | (-329415577))) | 748747173) * 494) + 16;
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
                ((int[]) objArr2[3])[0] = i27 ^ (i27 << 5);
                f = (i + 103) % 128;
            } else {
                objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                int iMyPid = Process.myPid();
                int i28 = ~iMyPid;
                int i29 = i3 + (((~((-533955622) | i28)) | (~((-193757824) | iMyPid)) | (~(i28 | 193757823))) * 959) + 352321480 + (((~(iMyPid | 193757823)) | (~(i28 | (-193757824))) | (~((-533955622) | iMyPid))) * 959);
                int i30 = (i29 << 13) ^ i29;
                int i31 = i30 ^ (i30 >>> 17);
                ((int[]) objArr2[3])[0] = i31 ^ (i31 << 5);
            }
            if (i2 != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                g(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001", new int[]{90, 40, 14, 30}, objArr7);
                File file3 = new File(((String) objArr7[0]).intern());
                try {
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line = bufferedReader3.readLine();
                            Object[] objArr8 = new Object[1];
                            g(true, "\u0001\u0001\u0001", new int[]{130, 3, 129, 0}, objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader3.close();
                                bufferedReader3.close();
                            } else {
                                int i32 = i + 43;
                                f = i32 % 128;
                                if (i32 % 2 != 0) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                    int i33 = 78 / 0;
                                } else {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                }
                                str = line;
                            }
                            Object[] objArr9 = new Object[1];
                            h(new int[]{-1422214109, 1734981504, 1717093988, 991986090, -781665203, 1101676081, -617853141, -1504093546, 1492051461, 635832556, 1513816203, -1193018734, -672707336, 1780239787, 552196406, 2009560660}, 31 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr9);
                            file2 = new File(((String) objArr9[0]).intern());
                            if (file2.canRead()) {
                                fileReader2 = new FileReader(file2);
                                bufferedReader2 = new BufferedReader(fileReader2);
                                try {
                                    String line2 = bufferedReader2.readLine();
                                    Object[] objArr10 = new Object[1];
                                    g(true, "\u0001", new int[]{133, 1, 0, 0}, objArr10);
                                    zEquals = line2.equals(((String) objArr10[0]).intern());
                                    fileReader2.close();
                                    bufferedReader2.close();
                                } catch (Throwable th2) {
                                    fileReader2.close();
                                    bufferedReader2.close();
                                    throw th2;
                                }
                            } else {
                                f = (i + 21) % 128;
                                zEquals = false;
                            }
                            if (zEquals) {
                                try {
                                    Object[] objArr11 = new Object[1];
                                    g(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{134, 36, 0, 0}, objArr11);
                                    file = new File(((String) objArr11[0]).intern());
                                    if (file.canRead()) {
                                        fileReader = new FileReader(file);
                                        bufferedReader = new BufferedReader(fileReader);
                                        try {
                                            String line3 = bufferedReader.readLine();
                                            Object[] objArr12 = new Object[1];
                                            g(true, "\u0001", new int[]{133, 1, 0, 0}, objArr12);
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
                                    f = (i + 27) % 128;
                                    Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                                    int iMyTid = Process.myTid();
                                    int i34 = ~iMyTid;
                                    int i35 = i3 + (-1522028600) + (((~((-1030386469) | i34)) | 302673023) * (-865)) + ((~(iMyTid | 1030386468)) * 865) + (((~(302673023 | i34)) | (~(i34 | 1030386468))) * 865) + 16;
                                    int i36 = i35 ^ (i35 << 13);
                                    int i37 = i36 ^ (i36 >>> 17);
                                    ((int[]) objArr13[3])[0] = i37 ^ (i37 << 5);
                                    i4 = f + 47;
                                    i = i4 % 128;
                                    if (i4 % 2 == 0) {
                                        int i38 = 80 / 0;
                                    }
                                    return objArr13;
                                }
                            }
                            Object[] objArr14 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                            int i39 = ~((-76404982) | i23);
                            int i40 = i3 + ((575808778 | i39 | (~(76404981 | i2))) * (-338)) + 2077552088 + (((~(i2 | 652213759)) | i39) * 338);
                            int i41 = i40 ^ (i40 << 13);
                            int i42 = i41 ^ (i41 >>> 17);
                            return objArr14;
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    }
                    i = (f + 57) % 128;
                    Object[] objArr15 = new Object[1];
                    h(new int[]{-1422214109, 1734981504, 1717093988, 991986090, -781665203, 1101676081, -617853141, -1504093546, 1492051461, 635832556, 1513816203, -1193018734, -672707336, 1780239787, 552196406, 2009560660}, 31 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr15);
                    file2 = new File(((String) objArr15[0]).intern());
                    if (file2.canRead()) {
                        f = (i + 21) % 128;
                        zEquals = false;
                    } else {
                        fileReader2 = new FileReader(file2);
                        bufferedReader2 = new BufferedReader(fileReader2);
                        String line4 = bufferedReader2.readLine();
                        Object[] objArr16 = new Object[1];
                        g(true, "\u0001", new int[]{133, 1, 0, 0}, objArr16);
                        zEquals = line4.equals(((String) objArr16[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    }
                } catch (Exception unused4) {
                }
            } catch (Exception unused5) {
            }
            str = null;
            if (zEquals) {
                Object[] objArr17 = new Object[1];
                g(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{134, 36, 0, 0}, objArr17);
                file = new File(((String) objArr17[0]).intern());
                if (file.canRead()) {
                    zEquals2 = false;
                } else {
                    fileReader = new FileReader(file);
                    bufferedReader = new BufferedReader(fileReader);
                    String line5 = bufferedReader.readLine();
                    Object[] objArr18 = new Object[1];
                    g(true, "\u0001", new int[]{133, 1, 0, 0}, objArr18);
                    zEquals2 = line5.equals(((String) objArr18[0]).intern());
                    fileReader.close();
                    bufferedReader.close();
                }
                if (zEquals2) {
                    f = (i + 27) % 128;
                    Object[] objArr19 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                    int iMyTid2 = Process.myTid();
                    int i310 = ~iMyTid2;
                    int i311 = i3 + (-1522028600) + (((~((-1030386469) | i310)) | 302673023) * (-865)) + ((~(iMyTid2 | 1030386468)) * 865) + (((~(302673023 | i310)) | (~(i310 | 1030386468))) * 865) + 16;
                    int i312 = i311 ^ (i311 << 13);
                    int i313 = i312 ^ (i312 >>> 17);
                    ((int[]) objArr19[3])[0] = i313 ^ (i313 << 5);
                    i4 = f + 47;
                    i = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i314 = 80 / 0;
                    }
                    return objArr19;
                }
            }
            Object[] objArr110 = {new int[]{i2}, new int[]{i2}, null, new int[]{i42 ^ (i42 << 5)}};
            int i315 = ~((-76404982) | i23);
            int i43 = i3 + ((575808778 | i315 | (~(76404981 | i2))) * (-338)) + 2077552088 + (((~(i2 | 652213759)) | i315) * 338);
            int i44 = i43 ^ (i43 << 13);
            int i45 = i44 ^ (i44 >>> 17);
            return objArr110;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    private static void g(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        byte[] bArr;
        char c;
        long j;
        int i2;
        char[] cArr;
        char c2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        s sVar = new s();
        int i3 = 0;
        int i4 = iArr[0];
        char c3 = 1;
        int i5 = iArr[1];
        int i10 = 2;
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr2 = d;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            j = 0;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i13 = 0;
            while (i13 < length) {
                try {
                    char c4 = c3;
                    Object[] objArr2 = {Integer.valueOf(cArr2[i13])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i3;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1934, View.getDefaultSize(i3, i3) + 20, (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), -1365535612, false, $$e(b, b2, b2), new Class[]{cls});
                    }
                    cArr3[i13] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i13++;
                    c3 = c4;
                    bArr2 = bArr2;
                    i3 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            bArr = bArr2;
            c = c3;
            $11 = ($10 + 73) % 128;
            cArr2 = cArr3;
        } else {
            bArr = bArr2;
            c = 1;
            j = 0;
        }
        char[] cArr4 = new char[i5];
        System.arraycopy(cArr2, i4, cArr4, 0, i5);
        if (bArr != null) {
            int i14 = $10 + 3;
            $11 = i14 % 128;
            if (i14 % 2 == 0) {
                cArr = new char[i5];
                sVar.e = 0;
                c2 = c;
            } else {
                cArr = new char[i5];
                sVar.e = 0;
                c2 = 0;
            }
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i5) {
                    break;
                }
                $10 = ($11 + 55) % 128;
                char c5 = c;
                if (bArr[i15] == c5) {
                    char c10 = cArr4[i15];
                    Object[] objArr3 = new Object[i10];
                    objArr3[c5] = Integer.valueOf(c2);
                    objArr3[0] = Integer.valueOf(c10);
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        int scrollBarFadeDuration = 1659 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int i16 = 19 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                        byte b3 = (byte) (-$$c[1]);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, i16, tapTimeout, 1956421081, false, $$e((byte) 0, b3, (byte) (b3 - 2)), new Class[]{cls, cls});
                    }
                    cArr[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) + 1620, 18 - View.resolveSizeAndState(0, 0, 0), (char) (1 - (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1))), -1206098790, false, $$e(b4, b5, (byte) (b5 - 3)), new Class[]{cls, cls});
                    }
                    cArr[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - View.MeasureSpec.makeMeasureSpec(0, 0), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 55, (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                i10 = 2;
                c = 1;
            }
            cArr4 = cArr;
        }
        if (i12 > 0) {
            $10 = ($11 + 121) % 128;
            char[] cArr5 = new char[i5];
            i2 = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i5);
            int i17 = i5 - i12;
            System.arraycopy(cArr5, 0, cArr4, i17, i12);
            System.arraycopy(cArr5, i12, cArr4, 0, i17);
        } else {
            i2 = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            sVar.e = i2;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i5) {
                    break;
                }
                $11 = ($10 + 47) % 128;
                cArr6[i18] = cArr4[(i5 - i18) - 1];
                sVar.e = i18 + 1;
            }
            cArr4 = cArr6;
        }
        if (i11 > 0) {
            $10 = ($11 + 53) % 128;
            sVar.e = 0;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i5) {
                    break;
                }
                cArr4[i19] = (char) (cArr4[i19] - iArr[2]);
                sVar.e = i19 + 1;
            }
        }
        String str3 = new String(cArr4);
        $11 = ($10 + 47) % 128;
        objArr[0] = str3;
    }

    private static void h(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        int i4;
        char c;
        long j;
        int length;
        int[] iArr2;
        int i5;
        n nVar = new n();
        char[] cArr = new char[4];
        int i10 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = e;
        Class cls = Integer.TYPE;
        int i11 = 0;
        if (iArr3 != null) {
            int i12 = $10 + 47;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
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
                        byte b = (byte) 0;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (Process.myTid() >> 22), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 21, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1131886286, false, $$e(b, (byte) (b | 52), b), new Class[]{cls});
                    }
                    iArr2[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i5++;
                    i10 = i10;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i3 = i10;
            c = 1;
            j = 0;
            $10 = ($11 + 77) % 128;
            iArr3 = iArr2;
        } else {
            i3 = 2;
            i4 = 451735595;
            c = 1;
            j = 0;
        }
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = e;
        char c2 = '0';
        if (iArr5 != null) {
            $11 = ($10 + 49) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b2 = (byte) i11;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i11, i11) + 2218, 20 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) - 1), -1131886286, false, $$e(b2, (byte) (b2 | 52), b2), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i13++;
                cArr = cArr;
                c2 = '0';
                i11 = 0;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        int i14 = i11;
        System.arraycopy(iArr5, i14, iArr4, i14, length2);
        nVar.d = i14;
        while (true) {
            int i15 = nVar.d;
            if (i15 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i16 = iArr[i15];
            char c3 = (char) (i16 >> 16);
            cArr3[i14] = c3;
            char c4 = (char) i16;
            cArr3[c] = c4;
            char c5 = (char) (iArr[i15 + 1] >> 16);
            cArr3[i3] = c5;
            char c10 = (char) iArr[i15 + 1];
            cArr3[3] = c10;
            nVar.e = (c3 << 16) + c4;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            for (int i17 = 0; i17 < 16; i17++) {
                int i18 = nVar.e ^ iArr4[i17];
                nVar.e = i18;
                int iD = n.d(i18);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i3] = nVar;
                objArr4[c] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b3 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - ExpandableListView.getPackedPositionChild(j), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 19, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), -1545368315, false, $$e(b3, (byte) (b3 | 54), b3), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
            }
            int i19 = nVar.e;
            int i20 = nVar.b;
            nVar.e = i20;
            nVar.b = i19;
            int i21 = i19 ^ iArr4[16];
            nVar.b = i21;
            int i22 = i20 ^ iArr4[17];
            nVar.e = i22;
            cArr3[0] = (char) (i22 >>> 16);
            cArr3[c] = (char) i22;
            cArr3[i3] = (char) (i21 >>> 16);
            cArr3[3] = (char) i21;
            n.a(iArr4);
            int i23 = nVar.d;
            cArr2[i23 * 2] = cArr3[0];
            cArr2[(i23 * 2) + 1] = cArr3[c];
            cArr2[(i23 * 2) + 2] = cArr3[i3];
            cArr2[(i23 * 2) + 3] = cArr3[3];
            int i24 = i3;
            Object[] objArr5 = new Object[i24];
            objArr5[c] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b4 = (byte) 0;
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - Drawable.resolveOpacity(0, 0), 17 - ExpandableListView.getPackedPositionChild(j), (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), -898472669, false, $$e(b4, (byte) (b4 | 53), b4), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i3 = i24;
            i14 = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{111, -13, -89, -32};
        $$b = 219;
    }

    static void init$1() {
        $$c = new byte[]{60, -2, 33, -93};
        $$d = 19;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void j(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r6 = 1 - r6
            int r7 = r7 * 2
            int r7 = 99 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.b.b.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r8]
        L28:
            int r3 = -r3
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.b.b.j(int, short, int, java.lang.Object[]):void");
    }

    @NotNull
    public final String c() {
        int i2 = f;
        String str = this.b;
        int i3 = i2 + 3;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 20 / 0;
        }
        return str;
    }

    @NotNull
    public final String[] d() {
        int i2 = f + 75;
        i = i2 % 128;
        int i3 = i2 % 2;
        String[] strArr = this.c;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return strArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            int i2 = (i + 59) % 128;
            f = i2;
            i = (i2 + 1) % 128;
            return true;
        }
        if (!(obj instanceof b)) {
            i = (f + 23) % 128;
            return false;
        }
        b bVar = (b) obj;
        if (!Intrinsics.areEqual(this.a, bVar.a)) {
            return false;
        }
        if (Intrinsics.areEqual(this.b, bVar.b)) {
            return Intrinsics.areEqual(this.c, bVar.c);
        }
        f = (i + 29) % 128;
        return false;
    }

    public final int hashCode() {
        int i2 = f + 13;
        i = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.a.hashCode() >> 16) - this.b.hashCode()) >>> 33) % Arrays.hashCode(this.c) : (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Arrays.hashCode(this.c);
        f = (i + 57) % 128;
        return iHashCode;
    }

    @NotNull
    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        g(true, "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000", new int[]{0, 39, 0, 30}, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.a);
        Object[] objArr2 = new Object[1];
        g(false, "\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000", new int[]{39, 16, 57, 0}, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.b);
        Object[] objArr3 = new Object[1];
        h(new int[]{1533965683, -1892799632, 317839519, 950169567, 559303203, 345090991}, 12 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr3);
        sb.append(((String) objArr3[0]).intern());
        sb.append(Arrays.toString(this.c));
        sb.append(')');
        String string = sb.toString();
        int i2 = f + 41;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return string;
    }
}
