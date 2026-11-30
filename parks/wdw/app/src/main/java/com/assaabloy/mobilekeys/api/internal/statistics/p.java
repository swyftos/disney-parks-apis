package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class p extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;

    @NotNull
    private static final String b;

    @NotNull
    private static final String c;
    private static char[] d;

    @NotNull
    private static final String e;
    private static boolean f;
    private static int g;
    private static boolean h;
    private static int j;

    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long b;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0028  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(short r6, byte r7, byte r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.p.e.$$c
                int r7 = r7 * 4
                int r7 = r7 + 4
                int r8 = r8 * 2
                int r1 = 1 - r8
                int r6 = r6 + 107
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L17
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2e
            L17:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L1b:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L28:
                r3 = r0[r6]
                r5 = r0
                r0 = r6
                r6 = r3
                r3 = r5
            L2e:
                int r6 = -r6
                int r7 = r7 + r6
                int r6 = r0 + 1
                r0 = r3
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.p.e.$$e(short, byte, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            a = 1;
            b = 5126359455644284754L;
        }

        private e() {
        }

        public static Object[] a(int i, int i2) throws Throwable {
            long j;
            Object[] objArr;
            Object[] objArr2;
            int i3;
            String str;
            boolean zEquals;
            boolean zEquals2;
            a = (d + 71) % 128;
            long j2 = 0;
            try {
                Object[] objArr3 = new Object[1];
                c("䉱䈘ଳ믌壭࣒᳒\uf3b0ಧꤧ䶥䄎\udf7c穀ｍ郒긃㒔⣟\uef92磕蔫如", 1 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                c("翻羌泵랳㼹\ue28fႀ᧼ㄦ컺䇚ꭲ\ue2fc鶒\uf335窅鎅卉⒢\u05cb䕎\ue2fa", 1 - Color.green(0), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i4 = 0;
                while (true) {
                    if (i4 >= 2) {
                        j = j2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                        int i5 = i2 + 1985365444 + (((-727708947) | iElapsedRealtime) * 376) + (((~((~iElapsedRealtime) | 168463833)) | (-727711196)) * (-376)) + (((~(iElapsedRealtime | (-168463834))) | 559249611) * 376);
                        int i10 = (i5 << 13) ^ i5;
                        int i11 = i10 ^ (i10 >>> 17);
                        ((int[]) objArr[3])[0] = i11 ^ (i11 << 5);
                        break;
                    }
                    String str2 = strArr[i4];
                    int packedPositionType = 1 - ExpandableListView.getPackedPositionType(j2);
                    j = j2;
                    try {
                        Object[] objArr5 = new Object[1];
                        c("묭뭌襱脬\udab2耥☒筐\uf5f6⭹睆즰☪砗엀\u180e坔뛚ሯ条", packedPositionType, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            d = (a + 67) % 128;
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i12 = ~i;
                            int i13 = i2 + 1975213853 + ((~((-56443217) | i12)) * (-783)) + (((~(i12 | 671267502)) | (-56445943)) * 783) + 16;
                            int i14 = (i13 << 13) ^ i13;
                            int i15 = i14 ^ (i14 >>> 17);
                            break;
                        }
                        i4++;
                        j2 = j;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                        int i16 = i2 + (((~((-361510271) | i)) | 6284376) * 262) + 1711740320 + (((~((-361510271) | (~i))) | 6284376) * 262) + 16;
                        int i17 = (i16 << 13) ^ i16;
                        int i18 = i17 ^ (i17 >>> 17);
                    }
                }
            } catch (Exception unused2) {
                j = j2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                d = (a + 9) % 128;
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int i19 = (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 1914;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 19;
                    char c = (char) (51164 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    f(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i19, iIndexOf, c, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j3 = -1386389428;
                long j4 = -1;
                long j5 = j3 ^ j4;
                long jMaxMemory = (int) Runtime.getRuntime().maxMemory();
                long j10 = (j5 | jMaxMemory) ^ j4;
                long j11 = 140;
                long j12 = jLongValue ^ j4;
                long j13 = (((long) 141) * j3) + (((long) (-139)) * jLongValue) + ((((j5 | jLongValue) ^ j4) | j10) * ((long) (-280))) + ((j10 | ((j12 | jMaxMemory) ^ j4)) * j11);
                long j14 = ((j5 | j12) | jMaxMemory) ^ j4;
                long j15 = jMaxMemory ^ j4;
                long j16 = j13 + (j11 * (j14 | (((j5 | j15) | jLongValue) ^ j4) | (((j15 | j12) | j3) ^ j4))) + ((long) 1735588251);
                int i20 = (int) (j16 >> 32);
                int i21 = ~i;
                int i22 = (~(1372507221 | i21)) | (-1506729472);
                int i23 = ~((-1351011414) | i);
                if (((i20 & (973275562 + ((i22 | i23) * (-502)) + (((~((-134222251) | i21)) | i23) * 502))) | (((int) j16) & ((-1705224640) + (((-2091258749) | i) * (-859)) + (((~((-2091258749) | i21)) | (~((-39431299) | i))) * 859) + (((~((-654032339) | i21)) | 614601040) * 859)))) == 1) {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                    int iMyUid = Process.myUid();
                    int i24 = ~iMyUid;
                    int i25 = ~(568747947 | i24);
                    int i26 = i2 + 1020385172 + ((135895120 | i25) * (-712)) + (((~(iMyUid | 704643067)) | (~(i24 | (-135895121)))) * (-712)) + (((-158965498) | i25) * 712) + 16;
                    int i27 = (i26 << 13) ^ i26;
                    int i28 = i27 ^ (i27 >>> 17);
                    ((int[]) objArr2[3])[0] = i28 ^ (i28 << 5);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i29 = i2 + 1494934382 + (((~(i | 452907186)) | (-274806259)) * (-465)) + ((452907186 | (~((-274806259) | i))) * 930) + (((-75073) | i) * 465);
                    int i30 = (i29 << 13) ^ i29;
                    int i31 = i30 ^ (i30 >>> 17);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    int i32 = a + 9;
                    d = i32 % 128;
                    if (i32 % 2 != 0) {
                        int i33 = 25 / 0;
                    }
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    c("筧筈꒒燣\uf74c瀍훀譹㗼ژ螈㧄\ue661嗢㕍\ue84d霟鬾\ue2f7靛䇐⫀鎽䖨\uf282秀䅔\uf4e8ꌸ轘ฒꍇ巹\ude79뿀冐ຳ涀浭Ø뽒볰ᨨ켤", 1 - View.resolveSize(0, 0), objArr7);
                    File file = new File(((String) objArr7[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr8 = new Object[1];
                            c("茅荫镁䁅욃뾖\ue76f", 1 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                i3 = a + 111;
                                d = i3 % 128;
                                str = null;
                            } else {
                                int i34 = a + 85;
                                d = i34 % 128;
                                if (i34 % 2 != 0) {
                                    fileReader.close();
                                    bufferedReader.close();
                                    throw null;
                                }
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
                        i3 = a + 103;
                        d = i3 % 128;
                        str = null;
                    }
                } catch (Exception unused3) {
                }
                try {
                    Object[] objArr9 = new Object[1];
                    c("Ｕ：肋擫ꪎ垱쏃곙뇢嬝銖ṳ戮ࡩ⁂쾻\u135b웴\uf7f8냾엊睈蚵戔盐␁呐퍥❨틘ᬘ蓬\ud9b5莯\uaac9", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1, objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            c("\ue349\ue378摢팫À", Color.argb(0, 0, 0, 0) + 1, objArr10);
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
                        c("\u192cᤃ셬彭銲ꨰ\uf84e兄垷捦꤆\ue3f9萪〜ᯃ㉰\uf554ﻀ챹䵦⎛伾봳龕郉᰾濚⻕셳\ueaa6₋祽㾡뮖酂训泫ࡾ䏸\udaf9", 1 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr11);
                        File file3 = new File(((String) objArr11[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr12 = new Object[1];
                                c("\ue349\ue378摢팫À", View.MeasureSpec.makeMeasureSpec(0, 0) + 1, objArr12);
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
                        zEquals2 = false;
                    }
                    if (zEquals2) {
                        d = (a + 69) % 128;
                        if (str != null) {
                            Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                            int i35 = i2 + (((~(i | (-341279361))) * 521) - 185132212) + (((~((-341279361) | i21)) | (-1073216488)) * 521) + 16;
                            int i36 = i35 ^ (i35 << 13);
                            int i37 = i36 ^ (i36 >>> 17);
                            return objArr13;
                        }
                    }
                }
                Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i38 = i2 + 1080417312 + ((i | 710927962) * 614) + (((~((-14390904) | i21)) | 5998162 | (~(713322541 | i21))) * (-1228)) + (((~((-8392742) | i21)) | (~(719320703 | i21))) * 614);
                int i39 = i38 ^ (i38 << 13);
                int i40 = i39 ^ (i39 >>> 17);
                return objArr14;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        private static void c(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.q qVar = new com.e.b.q();
            char[] cArrA = com.e.b.q.a(b ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            $11 = ($10 + 125) % 128;
            while (true) {
                int i2 = qVar.b;
                if (i2 >= cArrA.length) {
                    break;
                }
                int i3 = i2 - 4;
                qVar.e = i3;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int scrollBarFadeDuration = 1982 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int iRed = Color.red(0) + 19;
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        byte b2 = (byte) ($$d & 7);
                        byte b3 = (byte) (b2 - 1);
                        String str$$e = $$e(b2, b3, b3);
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iRed, scrollBarSize, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                    }
                    cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2079 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 20, (char) (56877 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), 1600006126, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            String str2 = new String(cArrA, 4, cArrA.length - 4);
            int i4 = $10 + 51;
            $11 = i4 % 128;
            if (i4 % 2 != 0) {
                objArr[0] = str2;
            } else {
                int i5 = 47 / 0;
                objArr[0] = str2;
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
        private static void f(byte r5, byte r6, int r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.p.e.$$a
                int r7 = r7 * 3
                int r1 = r7 + 1
                int r5 = r5 * 4
                int r5 = r5 + 99
                int r6 = r6 * 4
                int r6 = r6 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L17
                r4 = r5
                r5 = r7
                r3 = r2
                goto L29
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r7) goto L25
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L25:
                int r3 = r3 + 1
                r4 = r0[r6]
            L29:
                int r6 = r6 + 1
                int r5 = r5 + r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.p.e.f(byte, byte, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{114, 93, -12, 44};
            $$b = 209;
        }

        static void init$1() {
            $$c = new byte[]{108, -28, 44, 28};
            $$d = 201;
        }

        public /* synthetic */ e(byte b2) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, int r6, int r7) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = r6 + 4
            int r5 = r5 * 4
            int r5 = 103 - r5
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.statistics.p.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r6 = r6 + 1
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            r3 = r1[r6]
        L26:
            int r3 = -r3
            int r5 = r5 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.p.$$c(byte, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        j = 1;
        c();
        new e((byte) 0);
        Object[] objArr = new Object[1];
        k(null, (ViewConfiguration.getPressedStateDuration() >> 16) + SignalFilter.MAX_RSSI, null, "\u008a\u0089\u0087\u0088\u0087\u0081", objArr);
        e = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        k(null, 127 - (KeyEvent.getMaxKeyCode() >> 16), null, "\u008a\u008d\u008c\u0088\u0087\u0082\u008b", objArr2);
        b = ((String) objArr2[0]).intern();
        SystemClock.currentThreadTimeMillis();
        Object[] objArr3 = new Object[1];
        k(null, 127 - View.MeasureSpec.getMode(0), null, "\u0082\u0094\u0090\u0095\u0084\u0091\u0090\u008c\u0087\u0088\u0087\u008c\u0097\u0091\u008c\u0084\u0094\u0082\u008d\u008c\u0088\u0096", objArr3);
        c = ((String) objArr3[0]).intern();
        j = (g + 21) % 128;
    }

    private p(@Nullable MobileKeysException mobileKeysException, @Nullable Integer num, @Nullable String str) throws Throwable {
        String string;
        Pair[] pairArr;
        MobileKeysApiErrorCode errorCode;
        String strName;
        String strD;
        String string2;
        MobileKeysApiErrorCode errorCode2;
        String strName2;
        String strD2;
        z.b bVar = z.b.j;
        String str2 = ResidentOffersDataFactory.EMPTY_STRING;
        if (str == null) {
            String str3 = b;
            StringBuilder sb = new StringBuilder();
            if (num == null) {
                string2 = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr = new Object[1];
                k(null, (ViewConfiguration.getTouchSlop() >> 8) + SignalFilter.MAX_RSSI, null, "\u0084\u0085\u0084\u0083\u0082\u0081", objArr);
                sb2.append(((String) objArr[0]).intern());
                sb2.append(num);
                Object[] objArr2 = new Object[1];
                k(null, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 126, null, "\u0084\u0086", objArr2);
                sb2.append(((String) objArr2[0]).intern());
                string2 = sb2.toString();
            }
            sb.append(string2);
            sb.append((mobileKeysException == null || (strD2 = com.assaabloy.mobilekeys.api.internal.util.h.d(mobileKeysException)) == null) ? ResidentOffersDataFactory.EMPTY_STRING : strD2);
            Pair pair = TuplesKt.to(str3, sb.toString());
            String str4 = e;
            if (mobileKeysException != null && (errorCode2 = mobileKeysException.getErrorCode()) != null && (strName2 = errorCode2.name()) != null) {
                str2 = strName2;
            }
            pairArr = new Pair[]{pair, TuplesKt.to(str4, str2)};
        } else {
            String str5 = b;
            StringBuilder sb3 = new StringBuilder();
            if (num == null) {
                string = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                StringBuilder sb4 = new StringBuilder();
                Object[] objArr3 = new Object[1];
                k(null, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 126, null, "\u0084\u0085\u0084\u0083\u0082\u0081", objArr3);
                sb4.append(((String) objArr3[0]).intern());
                sb4.append(num);
                Object[] objArr4 = new Object[1];
                k(null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), null, "\u0084\u0086", objArr4);
                sb4.append(((String) objArr4[0]).intern());
                string = sb4.toString();
            }
            sb3.append(string);
            sb3.append((mobileKeysException == null || (strD = com.assaabloy.mobilekeys.api.internal.util.h.d(mobileKeysException)) == null) ? ResidentOffersDataFactory.EMPTY_STRING : strD);
            Pair pair2 = TuplesKt.to(str5, sb3.toString());
            String str6 = e;
            if (mobileKeysException != null && (errorCode = mobileKeysException.getErrorCode()) != null && (strName = errorCode.name()) != null) {
                str2 = strName;
            }
            pairArr = new Pair[]{pair2, TuplesKt.to(str6, str2), TuplesKt.to(c, str)};
        }
        super(bVar, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    static void c() {
        d = new char[]{10645, 10635, 10743, 10304, 10686, 10316, 10740, 10631, 10747, 10741, 10660, 10639, 10636, 10640, 10742, 10737, 10738, 10750, 10634, 10628, 10629, 10666, 10746};
        a = 359802976;
        h = true;
        f = true;
    }

    static void init$0() {
        $$a = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
        $$b = 78;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    private static void k(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        boolean z = true;
        int i2 = $10 + 1;
        $11 = i2 % 128;
        int i3 = 2;
        Object bytes = str3;
        if (i2 % 2 == 0) {
            int i4 = 62 / 0;
            if (str3 != null) {
                bytes = str3;
                bytes = str3.getBytes("ISO-8859-1");
            }
        } else if (str3 != null) {
            bytes = str3;
            bytes = str3.getBytes("ISO-8859-1");
        }
        bytes = str3;
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = d;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 282, 46 - View.combineMeasuredStates(0, 0), (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    z = z;
                    i3 = i3;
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
        boolean z2 = z;
        int i10 = i3;
        Object[] objArr3 = {Integer.valueOf(a)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = (byte) (b2 - 1);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (ExpandableListView.getPackedPositionGroup(0L) + 8384), 716742762, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (f) {
            $11 = ($10 + 63) % 128;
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
                int i13 = $11 + 83;
                $10 = i13 % 128;
                if (i13 % 2 != 0) {
                    cArr3[i11] = (char) (cArr[bArr[i12 % i11] / i] - iIntValue);
                    Object[] objArr4 = new Object[i10];
                    objArr4[z2 ? 1 : 0] = iVar;
                    objArr4[0] = iVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (Process.myPid() >> 22), 45 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (41137 - View.MeasureSpec.getMode(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr3[i11] = (char) (cArr[bArr[(i12 - 1) - i11] + i] - iIntValue);
                    Object[] objArr5 = new Object[2];
                    objArr5[z2 ? 1 : 0] = iVar;
                    objArr5[0] = iVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - Color.red(0), 46 - View.MeasureSpec.getMode(0), (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 41138), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                i10 = 2;
            }
        } else if (h) {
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
                int i16 = $10 + 79;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr4[i14] = (char) (cArr[charArray[(i15 % 1) % i14] >>> i] << iIntValue);
                    Object[] objArr6 = new Object[2];
                    objArr6[z2 ? 1 : 0] = iVar;
                    objArr6[0] = iVar;
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 236, 45 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (char) ((-16736079) - Color.rgb(0, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                } else {
                    cArr4[i14] = (char) (cArr[charArray[(i15 - 1) - i14] - i] - iIntValue);
                    Object[] objArr7 = new Object[2];
                    objArr7[z2 ? 1 : 0] = iVar;
                    objArr7[0] = iVar;
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 46 - View.resolveSize(0, 0), (char) (41137 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE6).invoke(null, objArr7);
                }
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i17 = iVar.a;
                int i18 = iVar.d;
                if (i17 >= i18) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i17] = (char) (cArr[iArr[(i18 - 1) - i17] - i] - iIntValue);
                    iVar.a = i17 + 1;
                }
            }
        }
    }

    public p(@Nullable MobileKeysException mobileKeysException, @Nullable String str) {
        this(mobileKeysException, (Integer) null, str);
    }

    public p(@Nullable ApiException apiException, @Nullable String str) {
        this(apiException, (Integer) null, str);
    }

    public p(@Nullable ApiException apiException, @Nullable Integer num, @Nullable String str) {
        this(new MobileKeysException(apiException != null ? apiException.getErrorCode() : null, apiException != null ? apiException.getCause() : null, apiException != null ? apiException.getErrorStatus() : null, apiException != null ? apiException.getAdditionalErrorCode() : null), num, str);
    }
}
