package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ac extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static int d;

    @NotNull
    private static final String e;

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static int d;
        private static char e;
        private static int f;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r5, byte r6, byte r7) {
            /*
                int r6 = r6 * 3
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ac.c.$$c
                int r7 = r7 * 4
                int r1 = 1 - r7
                int r5 = r5 * 2
                int r5 = r5 + 114
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L19
                r4 = r6
                r5 = r7
                r3 = r2
                goto L29
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r7) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L25:
                r4 = r0[r6]
                int r3 = r3 + 1
            L29:
                int r6 = r6 + 1
                int r5 = r5 + r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ac.c.$$e(byte, byte, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            f = 1;
            b = 'V';
            a = (char) 18367;
            c = (char) 37113;
            e = (char) 21430;
        }

        private c() {
        }

        public static Object[] e(int i, int i2) throws Throwable {
            int i3;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            try {
                Object[] objArr3 = new Object[1];
                g("ꎩڮ쭊옷ᱰ堹쮐痚뭎얉\ue0d7텥뤓ᓥ⪦\ue6f6\uebff쥠ണ杍", Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 20, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                g("ꈵ北\uf6e9砝쬣⾏䠐\ue88c쮿砉쭊옷ᱰ堹쮐痚뭎얉", 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i4 = 0;
                while (true) {
                    if (i4 >= 2) {
                        i3 = 1165417060;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int iActiveCount = Thread.activeCount();
                        int i5 = ~iActiveCount;
                        int i10 = i2 + 521530980 + (((~(i5 | 465454888)) | (~((-262258557) | i5)) | 67221588) * 464) + (((-195036969) | iActiveCount) * (-464)) + (((~(iActiveCount | 465454888)) | 67221588) * 464);
                        int i11 = (i10 << 13) ^ i10;
                        int i12 = i11 ^ (i11 >>> 17);
                        ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                        break;
                    }
                    String str2 = strArr[i4];
                    Object[] objArr5 = new Object[1];
                    g("䯼䧱\udfb0霧ꭵ⚙\ue0c6钾\u074b籀䤼ꖸ慆苸쇹ᷘ", 15 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        int[] iArr = new int[1];
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, iArr};
                        int i13 = ~i;
                        i3 = 1165417060;
                        int i14 = i2 + 622794226 + (((~((-805308455) | i13)) | (~((-22286417) | i)) | (~(905189879 | i))) * 765) + ((805308454 | (~((-827594871) | i13))) * 1530) + (((~(i13 | 905189879)) | (~((-827594871) | i))) * 765) + 16;
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        iArr[0] = i16 ^ (i16 << 5);
                        break;
                    }
                    try {
                        i3 = 1165417060;
                        i4++;
                    } catch (Exception unused) {
                    }
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                    int i17 = i3 + (((~((-254512230) | i)) | 203425829 | (~((-473201216) | i))) * (-880));
                    int i18 = (~((-254512230) | (~i))) | 473201215;
                    int i19 = ~(254512229 | i);
                    int i20 = i2 + i17 + ((i18 | i19) * (-880)) + (i19 * 880) + 16;
                    int i21 = (i20 << 13) ^ i20;
                    int i22 = i21 ^ (i21 >>> 17);
                }
            } catch (Exception unused2) {
                i3 = 1165417060;
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int i23 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1914;
                    int i24 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 18;
                    char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 51163);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    h(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i23, i24, touchSlop, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = 290499664;
                long j2 = 371;
                long j3 = (j2 * j) + (j2 * jLongValue);
                long j4 = -370;
                long j5 = -1;
                long j10 = jLongValue ^ j5;
                long j11 = i;
                long j12 = j11 ^ j5;
                long j13 = j ^ j5;
                long j14 = j3 + ((((j10 | j12) ^ j5) | ((j13 | j11) ^ j5)) * j4);
                long j15 = ((j13 | j12) ^ j5) | ((j10 | j11) ^ j5);
                long j16 = j5 ^ (j | jLongValue);
                long j17 = j14 + (j4 * (j15 | j16)) + (((long) 370) * j16) + ((long) 58699159);
                int i25 = (int) (j17 >> 32);
                int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
                if (((i25 & (1346983478 + (((~((-369895633) | startElapsedRealtime)) | (~((~startElapsedRealtime) | 1067330778))) * (-318)) + (((~(387853528 | startElapsedRealtime)) | 679477250) * (-318)) + (((~(startElapsedRealtime | (-387853529))) | (-1049372883)) * 318))) | (((int) j17) & (551885197 + (((~((-873974743) | i)) | 563251667) * (-668)) + (((-873974743) | (~(563251667 | i))) * 1336) + (((-335888901) | i) * 668)))) == 1) {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int iActiveCount2 = Thread.activeCount();
                    int i26 = i2 + (((~((-503932993) | iActiveCount2)) | 302604288) * (-566)) + 203048612 + ((~(iActiveCount2 | (-201328705))) * 566) + 16;
                    int i27 = (i26 << 13) ^ i26;
                    int i28 = i27 ^ (i27 >>> 17);
                    ((int[]) objArr2[3])[0] = i28 ^ (i28 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i29 = i2 + (-134567650) + (((~((-813699078) | (~i))) | 85985632) * (-591)) + (((-813699078) | i) * 591);
                    int i30 = (i29 << 13) ^ i29;
                    int i31 = i30 ^ (i30 >>> 17);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    g("䥌ᾱ賋ᧅ\uf6a7ၔ뭎얉랆짒쮷\ue46b\uf4e9끢ᱰ堹ꏥផ룊㐤햞축쬣⾏ꏥផ䃙䤑缢琖鋀됊櫃䙌룊㐤햞축뭎얉", 40 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr7);
                    File file = new File(((String) objArr7[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr8 = new Object[1];
                            g("촭ᕏ㥓ౘ", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2, objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                str = null;
                            } else {
                                fileReader.close();
                                bufferedReader.close();
                                f = (d + 51) % 128;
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
                    g("ꪘ璻畖ࣶ\uf4b8怜뗍ﳔ\uaa3eࡊꑤ믣앹吙\ue8beﮗꍰ釉룊㐤햞축꯸炩鋀됊✵㈡\ud8ea⏖ണ杍", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 31, objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            g("⸞\ueb2f", 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr10);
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
                } catch (Exception unused4) {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        g("䥌ᾱ賋ᧅ\uf6a7ၔ뭎얉랆짒쮷\ue46b\uf4e9끢ᱰ堹ꏥផ룊㐤햞축쬣⾏ꏥផ룊㐤햞축쬣⾏➐썕\uf22b浦", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 36, objArr11);
                        File file3 = new File(((String) objArr11[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr12 = new Object[1];
                                g("⸞\ueb2f", -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr12);
                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                fileReader3.close();
                                bufferedReader3.close();
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        } else {
                            int i32 = d + 95;
                            f = i32 % 128;
                            zEquals2 = i32 % 2 == 0;
                        }
                    } catch (Exception unused5) {
                    }
                    if (zEquals2 && str != null) {
                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[1]};
                        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                        int i33 = i3 + (((~((-1000691764) | iFreeMemory)) | 731908145 | (~(272978318 | iFreeMemory))) * (-880));
                        int i34 = (~((-1000691764) | (~iFreeMemory))) | (-272978319);
                        int i35 = ~(iFreeMemory | 1000691763);
                        int i36 = i2 + i33 + ((i34 | i35) * (-880)) + (i35 * 880) + 16;
                        int i37 = i36 ^ (i36 << 13);
                        int i38 = i37 ^ (i37 >>> 17);
                        ((int[]) objArr13[r6])[0] = i38 ^ (i38 << 5);
                        return objArr13;
                    }
                }
                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int iActiveCount3 = Thread.activeCount();
                int i39 = ~((-105784196) | iActiveCount3);
                int i40 = ~iActiveCount3;
                int i41 = i2 + (-2010947404) + ((i39 | (~(621929249 | i40))) * (-1808)) + (((~((-67117826) | iActiveCount3)) | (~(i40 | 660595619))) * 904) + (((~(iActiveCount3 | (-621929250))) | 38666370 | (~(105784195 | i40))) * 904);
                int i42 = i41 ^ (i41 << 13);
                int i43 = i42 ^ (i42 >>> 17);
                ((int[]) objArr14[r6])[0] = i43 ^ (i43 << 5);
                return objArr14;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        private static void g(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = $10;
            int i3 = i2 + 101;
            $11 = i3 % 128;
            int i4 = 2;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (str != null) {
                int i5 = i2 + 27;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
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
            int i10 = 0;
            kVar.c = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i11 = kVar.c;
                if (i11 >= cArr.length) {
                    break;
                }
                $11 = ($10 + 65) % 128;
                cArr3[i10] = cArr[i11];
                char c2 = 1;
                cArr3[1] = cArr[i11 + 1];
                int i12 = 58224;
                int i13 = i10;
                while (i13 < 16) {
                    $10 = ($11 + 75) % 128;
                    char c3 = cArr3[c2];
                    char c4 = cArr3[i10];
                    char c5 = c2;
                    int i14 = (c4 + i12) ^ ((c4 << 4) + ((char) (((long) c) ^ (-6802317001536085062L))));
                    int i15 = c4 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(e);
                        objArr2[i4] = Integer.valueOf(i15);
                        objArr2[c5] = Integer.valueOf(i14);
                        objArr2[i10] = Integer.valueOf(c3);
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        Class cls = Integer.TYPE;
                        if (objE == null) {
                            byte b2 = (byte) i10;
                            byte b3 = b2;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(2002 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 36922), -1173732311, false, $$e(b2, b3, b3), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        cArr3[c5] = cCharValue;
                        char c10 = cArr3[i10];
                        int i16 = (cCharValue + i12) ^ ((cCharValue << 4) + ((char) (((long) b) ^ (-6802317001536085062L))));
                        int i17 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(a);
                        objArr3[i4] = Integer.valueOf(i17);
                        objArr3[c5] = Integer.valueOf(i16);
                        objArr3[i10] = Integer.valueOf(c10);
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(477003056);
                        if (objE2 == null) {
                            int i18 = i10;
                            byte b4 = (byte) i18;
                            byte b5 = b4;
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 2000, 18 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i18, i18), (char) (36921 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1173732311, false, $$e(b4, b5, b5), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                        i12 -= 40503;
                        i13++;
                        c2 = c5;
                        i4 = i4;
                        i10 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                int i19 = i4;
                char c11 = c2;
                int i20 = kVar.c;
                cArr2[i20] = cArr3[0];
                cArr2[i20 + 1] = cArr3[c11];
                Object[] objArr4 = new Object[i19];
                objArr4[c11] = kVar;
                objArr4[0] = kVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-295223994);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(873 - (ViewConfiguration.getDoubleTapTimeout() >> 16), View.MeasureSpec.getSize(0) + 16, (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 52121), 1208157279, false, "t", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 59) % 128;
                i4 = 2;
                i10 = 0;
            }
            String str2 = new String(cArr2, 0, i);
            int i21 = $11 + 107;
            $10 = i21 % 128;
            if (i21 % 2 == 0) {
                objArr[0] = str2;
            } else {
                int i22 = 23 / 0;
                objArr[0] = str2;
            }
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
        private static void h(byte r6, short r7, short r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 2
                int r7 = 99 - r7
                int r6 = r6 * 2
                int r6 = r6 + 4
                int r8 = r8 * 3
                int r8 = 1 - r8
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ac.c.$$a
                byte[] r1 = new byte[r8]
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
                if (r4 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L26:
                r3 = r0[r6]
            L28:
                int r6 = r6 + 1
                int r7 = r7 + r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ac.c.h(byte, short, short, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{110, -46, -31, -15};
            $$b = 111;
        }

        static void init$1() {
            $$c = new byte[]{34, -4, 47, 77};
            $$d = 69;
        }

        public /* synthetic */ c(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, byte r6, short r7) {
        /*
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.ac.$$a
            int r6 = r6 * 3
            int r1 = 1 - r6
            int r5 = r5 * 57
            int r5 = r5 + 65
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L18
            r3 = r6
            r4 = r2
            goto L28
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            r3 = r0[r7]
        L28:
            int r3 = -r3
            int r7 = r7 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.ac.$$c(byte, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        b = 1;
        e();
        new c((byte) 0);
        Object[] objArr = new Object[1];
        f("\udadd\ued3a땽緭ב찔鑕岇撪", 14280 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr);
        e = ((String) objArr[0]).intern();
        int i = b + 55;
        d = i % 128;
        if (i % 2 != 0) {
            int i2 = 53 / 0;
        }
    }

    public ac(int i) {
        super(z.b.i, TuplesKt.to(e, Integer.valueOf(i)));
    }

    static void e() {
        a = 7189352364216397123L;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0142  */
    /* JADX WARN: Code duplicated, block: B:33:0x0143  */
    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i2;
        if (str != null) {
            $10 = ($11 + 75) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 5) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        int i3 = 0;
        jVar.d = 0;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= cArr.length) {
                break;
            }
            char c2 = cArr[i4];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = jVar;
                objArr2[1] = jVar;
                objArr2[i3] = Integer.valueOf(c2);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    int iGreen = Color.green(i3) + 1236;
                    int modifierMetaStateMask = 18 - ((byte) KeyEvent.getModifierMetaStateMask());
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(i3);
                    i2 = -1500649909;
                    byte b2 = (byte) ($$b & 5);
                    byte b3 = (byte) (b2 - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, modifierMetaStateMask, cNormalizeMetaState, 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (a ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i3] = jVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) i3;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 976, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) (8784 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING)), 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i3 = 0;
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                break;
            }
            cArr2[i5] = (char) jArr[i5];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 976, (ViewConfiguration.getEdgeSlop() >> 16) + 19, (char) (8785 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 15327058, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
        String str2 = new String(cArr2);
        int i10 = $11 + 85;
        $10 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    static void init$0() {
        $$a = new byte[]{73, -52, -54, SeosApduFactory.INS_SELECT_ADF};
        $$b = 131;
    }
}
