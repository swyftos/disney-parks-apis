package com.assaabloy.seos.c.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.domain.AccessListObject;
import com.assaabloy.seos.access.domain.AdfChangedFlag;
import com.assaabloy.seos.access.domain.DataObjectRaw;
import com.assaabloy.seos.access.domain.Oid;
import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.domain.WritableSeosObject;
import com.assaabloy.seos.access.util.SeosException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class y implements z {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static final List<Integer> c;
    private static final List<Integer> d;
    private static int e;
    private static int h;
    private static int i;
    private static int j;
    private final byte[] b;

    public static class d implements ac<y> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int[] b;
        private static int c;
        private static int d;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(int r6, byte r7, int r8) {
            /*
                int r6 = r6 * 4
                int r0 = r6 + 1
                int r8 = r8 + 4
                byte[] r1 = com.assaabloy.seos.c.b.y.d.$$c
                int r7 = r7 + 66
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L13
                r3 = r1
                r4 = r2
                r1 = r8
                goto L29
            L13:
                r3 = r2
            L14:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L23:
                r3 = r1[r8]
                r5 = r1
                r1 = r8
                r8 = r3
                r3 = r5
            L29:
                int r7 = r7 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.y.d.$$e(int, byte, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            c = 1;
            b = new int[]{102476845, 1922972786, 1916575362, -377077408, -777866490, 628025303, -1190707610, 672442467, -638426375, 125691238, 1686335664, -78202635, 911225393, 1231126747, 1452612667, 2020967686, 2103730511, -1195983160};
        }

        /* JADX WARN: Code duplicated, block: B:109:0x0451 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x0403  */
        /* JADX WARN: Code duplicated, block: B:66:0x0475  */
        /* JADX WARN: Code duplicated, block: B:67:0x0477 A[Catch: Exception -> 0x0475, TRY_LEAVE, TryCatch #9 {Exception -> 0x0475, blocks: (B:64:0x0451, B:67:0x0477, B:69:0x04a0, B:71:0x04a8, B:72:0x04ae, B:68:0x0481), top: B:109:0x0451, inners: #8 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x04b1  */
        /* JADX WARN: Code duplicated, block: B:76:0x04bd  */
        /* JADX WARN: Code duplicated, block: B:79:0x04c3 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:96:0x040f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x04c0, code lost:
        
            if (r7 != null) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x04c3, code lost:
        
            if (r7 != null) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x04c5, code lost:
        
            r2 = new java.lang.Object[]{new int[]{r26}, new int[]{r26 ^ 20}, r7, new int[]{r0 ^ (r0 << 5)}};
            r0 = ~r26;
            r0 = r27 + ((((295076880 + (((~((-342110783) | r0)) | (~((-385602663) | r0))) * (-867))) + ((((~((-342110783) | r26)) | 341839910) | (~((-385602663) | r26))) * (-1734))) + ((((~(r0 | (-341839911))) | (~((-270873) | r26))) | (~(r26 | (-43762753)))) * 867)) + 16);
            r0 = r0 ^ (r0 << 13);
            r0 = r0 ^ (r0 >>> 17);
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0525, code lost:
        
            return r2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Object[] a(int i, int i2) throws Throwable {
            float f;
            Object[] objArr;
            Object[] objArr2;
            String line;
            boolean zEquals;
            boolean zEquals2;
            int i3;
            File file;
            FileReader fileReader;
            BufferedReader bufferedReader;
            File file2;
            FileReader fileReader2;
            BufferedReader bufferedReader2;
            c = (d + 115) % 128;
            float f2 = 0.0f;
            try {
                Object[] objArr3 = new Object[1];
                f(new int[]{837213198, -1714158634, 1791611073, 2047986318, 890753493, 2140567946, -1457561278, 1129851750, -1835887031, 346068724}, TextUtils.getCapsMode("", 0, 0) + 19, objArr3);
                String strIntern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                f(new int[]{317774653, -191791957, 744419376, -1431977244, 366017121, -1900458318, 1791611073, 2047986318, 1724731348, -1211296467}, 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr4);
                String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                int i4 = 0;
                while (true) {
                    if (i4 >= 2) {
                        f = f2;
                        objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                        int i5 = ~((-369076032) | i);
                        int i10 = ~i;
                        int i11 = i2 + 1574289524 + ((i5 | (~(358637413 | i10))) * (-1808)) + (((~((-358614822) | i)) | (~(i10 | 369098623))) * 904) + (((~((-358637414) | i)) | 10461210 | (~(369076031 | i10))) * 904);
                        int i12 = (i11 << 13) ^ i11;
                        int i13 = i12 ^ (i12 >>> 17);
                        break;
                    }
                    String str = strArr[i4];
                    f = f2;
                    try {
                        Object[] objArr5 = new Object[1];
                        f(new int[]{1044423697, 900557256, -824262571, -1032337764, -778675510, -766929660, 1494171022, -104916321}, (ViewConfiguration.getWindowTouchSlop() >> 8) + 16, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i14 = ~((-1037047373) | i);
                            int i15 = ~i;
                            int i16 = i2 + (-1914303420) + ((i14 | (~((-309333928) | i15))) * (-1808)) + (((~((-763367497) | i)) | (~(i15 | (-35654052)))) * 904) + (((~(309333927 | i)) | 273679876 | (~(1037047372 | i15))) * 904) + 16;
                            int i17 = (i16 << 13) ^ i16;
                            int i18 = i17 ^ (i17 >>> 17);
                            break;
                        }
                        i4++;
                        f2 = f;
                    } catch (Exception unused) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                        int startUptimeMillis = (int) Process.getStartUptimeMillis();
                        int i19 = i2 + (-647801200) + (((~((-55814903) | startUptimeMillis)) | 34840722) * (-140)) + ((~((-20974181) | startUptimeMillis)) * 70) + (((~(startUptimeMillis | 783528347)) | (-769661806)) * 70) + 16;
                        int i20 = (i19 << 13) ^ i19;
                        int i21 = i20 ^ (i20 >>> 17);
                        ((int[]) objArr[3])[0] = i21 ^ (i21 << 5);
                    }
                }
            } catch (Exception unused2) {
                f = f2;
            }
            if (i != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1915;
                    int iMakeMeasureSpec = 19 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    char c2 = (char) (51164 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1)));
                    byte b2 = $$a[0];
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    g(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, iMakeMeasureSpec, c2, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j = -658988509;
                long j2 = -755;
                long j3 = -1;
                long j4 = ((j ^ j3) | (jLongValue ^ j3)) ^ j3;
                long j5 = (j2 * j) + (j2 * jLongValue) + (((long) 1512) * j4);
                long j10 = jLongValue | j;
                long j11 = i;
                long j12 = j5 + (((long) (-756)) * (j4 | ((j10 | j11) ^ j3))) + (((long) 756) * (j10 | (j11 ^ j3))) + ((long) 1008187332);
                int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i22 = (-1751888398) + (((~(1710761596 | iElapsedRealtime)) | 1146979288) * (-318));
                int i23 = ~(1146979288 | iElapsedRealtime);
                int i24 = ~iElapsedRealtime;
                int i25 = ((int) (j12 >> 32)) & (i22 + (((~(i24 | (-1146618457))) | i23) * 318) + (((~((-564143141) | i24)) | (~(iElapsedRealtime | (-1146618457)))) * 318));
                int i26 = (int) Runtime.getRuntime().totalMemory();
                int i27 = ~i26;
                if (((((int) j12) & ((-984661374) + (((~(i27 | 674137640)) | (-2111364051)) * (-1042)) + ((674137640 | i26) * 521) + (((~(i26 | 2111364050)) | 2491432 | (~(i27 | (-1439717843)))) * 521))) | i25) == 1) {
                    d = (c + 15) % 128;
                    objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i28 = ~i;
                    int i29 = (~((-438905909) | i28)) | 270534704;
                    int i30 = ~(457178740 | i);
                    int i31 = i2 + ((i29 | i30) * (-252)) + 182982116 + (((~(i28 | (-168371205))) | i30) * 252) + 16;
                    int i32 = (i31 << 13) ^ i31;
                    int i33 = i32 ^ (i32 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int id = (int) Thread.currentThread().getId();
                    int i34 = i2 + ((((-889962088) + (((-134377473) | id) * (-381))) + (((~((~id) | 299732948)) | (-140507397)) * 381)) - 341790720);
                    int i35 = (i34 << 13) ^ i34;
                    int i36 = i35 ^ (i35 >>> 17);
                    ((int[]) objArr2[3])[0] = i36 ^ (i36 << 5);
                }
                if (i != ((int[]) objArr2[1])[0]) {
                    return objArr2;
                }
                try {
                    try {
                        Object[] objArr7 = new Object[1];
                        f(new int[]{-1232822338, 768480952, 380541250, -1238223335, 799487851, -670478549, -300516798, 1969430688, -958404712, -2026674128, -1811374771, 888924003, -1370872195, 123748760, 142173330, 448515864, -631723325, -107563718, 1935697286, 468890542}, 41 - (ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1)), objArr7);
                        File file3 = new File(((String) objArr7[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                line = bufferedReader3.readLine();
                                Object[] objArr8 = new Object[1];
                                f(new int[]{1906904086, -1429572704}, TextUtils.lastIndexOf("", '0', 0) + 4, objArr8);
                                if (line.equals(((String) objArr8[0]).intern())) {
                                    fileReader3.close();
                                    bufferedReader3.close();
                                } else {
                                    int i37 = d + 15;
                                    c = i37 % 128;
                                    if (i37 % 2 == 0) {
                                        fileReader3.close();
                                        bufferedReader3.close();
                                        throw null;
                                    }
                                    fileReader3.close();
                                    bufferedReader3.close();
                                }
                                Object[] objArr9 = new Object[1];
                                f(new int[]{-1939225784, -170701028, 1802367927, -1137143464, 218077866, -1118447468, 944305909, 1745199426, 1163605972, -452561163, -447755631, -2119130510, 970463186, -1986157850, -1259105666, 193595966}, ExpandableListView.getPackedPositionChild(0L) + 32, objArr9);
                                file2 = new File(((String) objArr9[0]).intern());
                                if (file2.canRead()) {
                                    try {
                                        fileReader2 = new FileReader(file2);
                                        bufferedReader2 = new BufferedReader(fileReader2);
                                        try {
                                            String line2 = bufferedReader2.readLine();
                                            try {
                                                Object[] objArr10 = new Object[1];
                                                f(new int[]{-194584821, -2127607364}, 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr10);
                                                zEquals = line2.equals(((String) objArr10[0]).intern());
                                                fileReader2.close();
                                                bufferedReader2.close();
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileReader2.close();
                                                bufferedReader2.close();
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Exception unused3) {
                                        zEquals = false;
                                    }
                                } else {
                                    c = (d + 75) % 128;
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    try {
                                        Object[] objArr11 = new Object[1];
                                        f(new int[]{-1232822338, 768480952, 380541250, -1238223335, 799487851, -670478549, -300516798, 1969430688, -958404712, -2026674128, -1811374771, 888924003, -958404712, -2026674128, -1811374771, 888924003, -814056485, 844395316}, 35 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr11);
                                        file = new File(((String) objArr11[0]).intern());
                                        if (file.canRead()) {
                                            fileReader = new FileReader(file);
                                            bufferedReader = new BufferedReader(fileReader);
                                            try {
                                                String line3 = bufferedReader.readLine();
                                                Object[] objArr12 = new Object[1];
                                                f(new int[]{-194584821, -2127607364}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr12);
                                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                                fileReader.close();
                                                bufferedReader.close();
                                            } catch (Throwable th4) {
                                                fileReader.close();
                                                bufferedReader.close();
                                                throw th4;
                                            }
                                        } else {
                                            zEquals2 = false;
                                        }
                                    } catch (Exception unused4) {
                                        zEquals2 = false;
                                    }
                                    if (zEquals2) {
                                        i3 = d + 97;
                                        c = i3 % 128;
                                        if (i3 % 2 == 0) {
                                            int i38 = 87 / 0;
                                        }
                                    }
                                }
                                Object[] objArr13 = {new int[]{i}, new int[]{i}, null, new int[1]};
                                int id2 = (int) Thread.currentThread().getId();
                                int i39 = i2 + 1185516760 + ((~(719323028 | id2)) * (-301)) + (((~((-43564821) | id2)) | (~((~id2) | 684148624))) * (-301)) + (((~(id2 | (-684148625))) | (-43564821)) * 301);
                                int i40 = i39 ^ (i39 << 13);
                                int i41 = i40 ^ (i40 >>> 17);
                                ((int[]) objArr13[3])[0] = i41 ^ (i41 << 5);
                                return objArr13;
                            } catch (Throwable th5) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th5;
                            }
                        }
                        c = (d + 19) % 128;
                    } catch (Exception unused5) {
                    }
                    Object[] objArr14 = new Object[1];
                    f(new int[]{-1939225784, -170701028, 1802367927, -1137143464, 218077866, -1118447468, 944305909, 1745199426, 1163605972, -452561163, -447755631, -2119130510, 970463186, -1986157850, -1259105666, 193595966}, ExpandableListView.getPackedPositionChild(0L) + 32, objArr14);
                    file2 = new File(((String) objArr14[0]).intern());
                    if (file2.canRead()) {
                        c = (d + 75) % 128;
                        zEquals = false;
                    } else {
                        fileReader2 = new FileReader(file2);
                        bufferedReader2 = new BufferedReader(fileReader2);
                        String line4 = bufferedReader2.readLine();
                        Object[] objArr15 = new Object[1];
                        f(new int[]{-194584821, -2127607364}, 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr15);
                        zEquals = line4.equals(((String) objArr15[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                    }
                } catch (Exception unused6) {
                }
                line = null;
                if (zEquals) {
                    Object[] objArr16 = new Object[1];
                    f(new int[]{-1232822338, 768480952, 380541250, -1238223335, 799487851, -670478549, -300516798, 1969430688, -958404712, -2026674128, -1811374771, 888924003, -958404712, -2026674128, -1811374771, 888924003, -814056485, 844395316}, 35 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr16);
                    file = new File(((String) objArr16[0]).intern());
                    if (file.canRead()) {
                        zEquals2 = false;
                    } else {
                        fileReader = new FileReader(file);
                        bufferedReader = new BufferedReader(fileReader);
                        String line5 = bufferedReader.readLine();
                        Object[] objArr17 = new Object[1];
                        f(new int[]{-194584821, -2127607364}, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr17);
                        zEquals2 = line5.equals(((String) objArr17[0]).intern());
                        fileReader.close();
                        bufferedReader.close();
                    }
                    if (zEquals2) {
                        i3 = d + 97;
                        c = i3 % 128;
                        if (i3 % 2 == 0) {
                            int i310 = 87 / 0;
                        }
                    }
                }
                Object[] objArr18 = {new int[]{i}, new int[]{i}, null, new int[1]};
                int id3 = (int) Thread.currentThread().getId();
                int i311 = i2 + 1185516760 + ((~(719323028 | id3)) * (-301)) + (((~((-43564821) | id3)) | (~((~id3) | 684148624))) * (-301)) + (((~(id3 | (-684148625))) | (-43564821)) * 301);
                int i42 = i311 ^ (i311 << 13);
                int i43 = i42 ^ (i42 >>> 17);
                ((int[]) objArr18[3])[0] = i43 ^ (i43 << 5);
                return objArr18;
            } catch (Throwable th6) {
                Throwable cause = th6.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th6;
            }
        }

        private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
            int i2;
            char[] cArr;
            int i3;
            com.e.b.n nVar = new com.e.b.n();
            char[] cArr2 = new char[4];
            int i4 = 2;
            char[] cArr3 = new char[iArr.length * 2];
            int[] iArr2 = b;
            Class cls = Integer.TYPE;
            int i5 = 0;
            if (iArr2 != null) {
                int length = iArr2.length;
                int[] iArr3 = new int[length];
                int i10 = 0;
                i2 = 451735595;
                while (i10 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i10])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            int packedPositionType = 2217 - ExpandableListView.getPackedPositionType(0L);
                            int iKeyCodeFromString = 20 - KeyEvent.keyCodeFromString("");
                            char cIndexOf = (char) TextUtils.indexOf("", "", i5, i5);
                            byte b2 = (byte) i5;
                            byte b3 = (byte) (b2 + 2);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionType, iKeyCodeFromString, cIndexOf, -1131886286, false, $$e(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                        }
                        iArr3[i10] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i10++;
                        i4 = i4;
                        i5 = i5;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                iArr2 = iArr3;
            } else {
                i2 = 451735595;
            }
            int i11 = i4;
            int i12 = i5;
            int length2 = iArr2.length;
            int[] iArr4 = new int[length2];
            int[] iArr5 = b;
            int i13 = 16;
            if (iArr5 != null) {
                int length3 = iArr5.length;
                int[] iArr6 = new int[length3];
                int i14 = i12;
                while (i14 < length3) {
                    Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE2 == null) {
                        byte b4 = (byte) i12;
                        byte b5 = (byte) (b4 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (ViewConfiguration.getFadingEdgeLength() >> i13), View.MeasureSpec.getSize(i12) + 20, (char) (ViewConfiguration.getScrollBarSize() >> 8), -1131886286, false, $$e(b4, b5, (byte) (b5 - 3)), new Class[]{cls});
                    }
                    iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i14++;
                    i13 = i13;
                    cArr2 = cArr2;
                    iArr5 = iArr5;
                    i12 = 0;
                }
                cArr = cArr2;
                i3 = i13;
                $10 = ($11 + 93) % 128;
                iArr5 = iArr6;
            } else {
                cArr = cArr2;
                i3 = 16;
            }
            System.arraycopy(iArr5, 0, iArr4, 0, length2);
            nVar.d = 0;
            while (true) {
                int i15 = nVar.d;
                if (i15 >= iArr.length) {
                    objArr[0] = new String(cArr3, 0, i);
                    return;
                }
                $11 = ($10 + 85) % 128;
                int i16 = iArr[i15];
                char c2 = (char) (i16 >> 16);
                cArr[0] = c2;
                char c3 = (char) i16;
                char c4 = 1;
                cArr[1] = c3;
                char c5 = (char) (iArr[i15 + 1] >> 16);
                cArr[i11] = c5;
                char c10 = (char) iArr[i15 + 1];
                cArr[3] = c10;
                nVar.e = (c2 << 16) + c3;
                nVar.b = (c5 << 16) + c10;
                com.e.b.n.a(iArr4);
                $11 = ($10 + 59) % 128;
                int i17 = 0;
                while (i17 < i3) {
                    int i18 = nVar.e ^ iArr4[i17];
                    nVar.e = i18;
                    int iD = com.e.b.n.d(i18);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i11] = nVar;
                    objArr4[c4] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1198 - ((byte) KeyEvent.getModifierMetaStateMask()), 19 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -1545368315, false, $$e(b10, b11, (byte) (b11 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i17++;
                    c4 = c4;
                    i3 = 16;
                }
                char c11 = c4;
                int i19 = nVar.e;
                int i20 = nVar.b;
                nVar.e = i20;
                nVar.b = i19;
                i3 = 16;
                int i21 = i19 ^ iArr4[16];
                nVar.b = i21;
                int i22 = i20 ^ iArr4[17];
                nVar.e = i22;
                cArr[0] = (char) (i22 >>> 16);
                cArr[c11] = (char) i22;
                cArr[i11] = (char) (i21 >>> 16);
                cArr[3] = (char) i21;
                com.e.b.n.a(iArr4);
                int i23 = nVar.d;
                cArr3[i23 * 2] = cArr[0];
                cArr3[(i23 * 2) + 1] = cArr[c11];
                cArr3[(i23 * 2) + 2] = cArr[i11];
                cArr3[(i23 * 2) + 3] = cArr[3];
                int i24 = i11;
                Object[] objArr5 = new Object[i24];
                objArr5[c11] = nVar;
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
                if (objE4 == null) {
                    byte b12 = (byte) 0;
                    byte b13 = (byte) (b12 + 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1200 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 18, (char) (TextUtils.lastIndexOf("", '0', 0) + 1), -898472669, false, $$e(b12, b13, (byte) (-b13)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                $10 = ($11 + 87) % 128;
                i11 = i24;
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0029  */
        /* JADX WARN: Code duplicated, block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(int r6, int r7, int r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 4
                int r6 = 99 - r6
                int r8 = r8 * 2
                int r8 = 3 - r8
                byte[] r0 = com.assaabloy.seos.c.b.y.d.$$a
                int r7 = r7 * 4
                int r1 = 1 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L19
                r3 = r0
                r4 = r2
                r0 = r8
                goto L32
            L19:
                r3 = r2
            L1a:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r8 = r8 + 1
                if (r3 != r7) goto L29
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L29:
                r4 = r0[r8]
                int r3 = r3 + 1
                r5 = r0
                r0 = r8
                r8 = r4
                r4 = r3
                r3 = r5
            L32:
                int r8 = -r8
                int r6 = r6 + r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.b.y.d.g(int, int, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{0, -12, -24, SeosApduFactory.INS_PUT_DATA};
            $$b = 244;
        }

        static void init$1() {
            $$c = new byte[]{51, -105, -29, -17};
            $$d = 14;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b() {
            int i = d + 93;
            int i2 = i % 128;
            c = i2;
            boolean z = i % 2 != 0;
            d = (i2 + 79) % 128;
            return z;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            int i = c + 119;
            d = i % 128;
            if (i % 2 == 0) {
                return b(bVar, bArr);
            }
            y yVarB = b(bVar, bArr);
            int i2 = 90 / 0;
            return yVarB;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            d = (c + 105) % 128;
            if (bVar.n()) {
                int i = d + 17;
                c = i % 128;
                if (i % 2 == 0) {
                    if (bVar.c() == 104) {
                        return true;
                    }
                } else if (bVar.c() == -37) {
                    return true;
                }
            }
            c = (d + 87) % 128;
            return false;
        }

        private static y b(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            d = (c + 53) % 128;
            if (bVar.b() == 63 && bVar.a() == -1) {
                y yVar = new y(bArr);
                d = (c + 113) % 128;
                return yVar;
            }
            throw com.assaabloy.seos.c.j.x.a(bVar.b(), bVar.a());
        }
    }

    private static String $$c(short s, short s2, byte b) {
        int i2 = 104 - (s2 * 2);
        byte[] bArr = $$a;
        int i3 = b + 4;
        int i4 = s * 3;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 = (-i2) + i4;
            i3 = i3;
            bArr = bArr;
            i5 = -1;
        }
        while (true) {
            int i10 = i5 + 1;
            int i11 = i3 + 1;
            bArr2[i10] = (byte) i2;
            if (i10 == i4) {
                return new String(bArr2, 0);
            }
            i2 = (-bArr[i11]) + i2;
            i3 = i11;
            bArr = bArr;
            i5 = i10;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        j = 1;
        a = 0;
        i = 1;
        d();
        c = Arrays.asList(57184, 57185, 57186, 57187, 57188, 57189, 57190, 57191);
        d = Collections.singletonList(6);
        h = (j + 117) % 128;
    }

    y(byte[] bArr) {
        this.b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(WritableSeosObject writableSeosObject) {
        int i2 = a + 91;
        i = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrSeosData = writableSeosObject.seosData();
        if (i3 != 0) {
            return Arrays.equals(bArrSeosData, new byte[]{0});
        }
        int i4 = 60 / 0;
        return Arrays.equals(bArrSeosData, new byte[]{0});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a e() throws Throwable {
        Object obj;
        int i2 = i + 55;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = new Object[1];
            f(5 >> (AudioTrack.getMinVolume() > 1.0f ? 1 : (AudioTrack.getMinVolume() == 1.0f ? 0 : -1)), true, "\u0013\b\u001d\u0015\ufff0\b\u001b\b\u000bￇ\ufffb￼\ufff7ￇ\u000b\u0010", (ViewConfiguration.getGlobalActionKeyTimeout() > 1L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 1L ? 0 : -1)) + 9, ExpandableListView.getPackedPositionChild(1L) + 31745, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            f((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 5, true, "\u0013\b\u001d\u0015\ufff0\b\u001b\b\u000bￇ\ufffb￼\ufff7ￇ\u000b\u0010", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 15, ExpandableListView.getPackedPositionChild(0L) + 147, objArr2);
            obj = objArr2[0];
        }
        com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(((String) obj).intern());
        a = (i + 29) % 128;
        return aVarA;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0158  */
    /* JADX WARN: Code duplicated, block: B:38:0x0159  */
    private static void f(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i5;
        if (str != null) {
            $11 = ($10 + 55) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i3];
        mVar.d = 0;
        while (true) {
            int i10 = mVar.d;
            if (i10 >= i3) {
                break;
            }
            char c2 = cArr[i10];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i10] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i11 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 1274;
                    int iIndexOf = 19 - TextUtils.indexOf("", "");
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte b = (byte) 0;
                    i5 = 224540892;
                    byte b2 = (byte) (b + 1);
                    String str$$c = $$c(b, b2, (byte) (-b2));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i11, iIndexOf, cMyTid, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i5 = 224540892;
                }
                cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getTouchSlop() >> 8) + 1161, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19, (char) (4786 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1425669691, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
        if (i2 > 0) {
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i12 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i12, i12);
            int i13 = mVar.c;
            System.arraycopy(cArr3, i13, cArr2, 0, i3 - i13);
        }
        if (z) {
            $10 = ($11 + 65) % 128;
            char[] cArr4 = new char[i3];
            mVar.d = 0;
            while (true) {
                int i14 = mVar.d;
                if (i14 >= i3) {
                    break;
                }
                cArr4[i14] = cArr2[(i3 - i14) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.resolveSize(0, 0), 20 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (4786 - TextUtils.getOffsetBefore("", 0)), -1425669691, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        String str2 = new String(cArr2);
        int i15 = $11 + 89;
        $10 = i15 % 128;
        if (i15 % 2 == 0) {
            objArr[0] = str2;
        } else {
            int i16 = 67 / 0;
            objArr[0] = str2;
        }
    }

    static void init$0() {
        $$a = new byte[]{24, -39, -118, 27};
        $$b = 69;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(SeosTag seosTag, com.assaabloy.seos.c.c.g gVar, com.assaabloy.seos.c.d.a aVar, com.assaabloy.seos.c.g gVar2, WritableSeosObject writableSeosObject) throws Throwable {
        gVar.a(aVar, new DataObjectRaw(seosTag, new byte[]{-1}));
        gVar2.a(gVar);
        a = (i + 63) % 128;
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(final com.assaabloy.seos.c.g gVar) throws Throwable {
        boolean z;
        WritableSeosObject writableSeosObject;
        com.assaabloy.seos.c.j.d.c.a aVarC = com.assaabloy.seos.c.j.d.c.d(this.b, 0).c(new com.assaabloy.seos.c.j.q() { // from class: com.assaabloy.seos.c.b.j1
            @Override // com.assaabloy.seos.c.j.q
            public final Object get() {
                return y.e();
            }
        });
        if (aVarC.e != this.b.length) {
            Object[] objArr = new Object[1];
            f(13 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), true, "ￂ\u0016\u0010\u0007\u0016\u0015\u000b\u0015\u0010\u0011\u0005\u0010￫\u0003\u0016\u0003\u0006ￂ\ufff6\ufff7\ufff2ￂ\u0010\u000bￂ\n\u0016\t\u0010\u0007\u000e", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 31, 150 - ImageFormat.getBitsPerPixel(0), objArr);
            throw com.assaabloy.seos.c.j.x.e(((String) objArr[0]).intern());
        }
        SeosTag seosTag = new SeosTag(aVarC.d);
        if (d(gVar.i(), seosTag.tag()) || !com.assaabloy.seos.c.b.d.b(gVar, gVar.i(), seosTag, AccessListObject.AccessType.PUT)) {
            Object[] objArr2 = new Object[1];
            f(14 - KeyEvent.normalizeMetaState(0), true, "\u0001\u0012\u0007\uffc0\u0014\u000f\u000e\uffc0\u0013\u0013\u0005\u0003\u0003￡\u0004\u0005\u0014\u000e", 18 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 152, objArr2);
            throw com.assaabloy.seos.c.j.x.d(((String) objArr2[0]).intern());
        }
        if (aVarC.a == 0) {
            i = (a + 109) % 128;
            z = true;
        } else {
            z = false;
        }
        final com.assaabloy.seos.c.d.a aVarI = gVar.i();
        final com.assaabloy.seos.c.c.g gVarH = gVar.h();
        if (z) {
            gVarH.b(aVarI, seosTag);
        } else {
            try {
                SeosInputStream seosInputStreamE = com.assaabloy.seos.c.j.t.e(new SeosInputStream(this.b), gVar.g().e(), gVar.e(), gVar.b().c());
                try {
                    SeosObject object = seosInputStreamE.readObject();
                    if (object == null) {
                        int i2 = a + 3;
                        i = i2 % 128;
                        if (i2 % 2 == 0) {
                            Object[] objArr3 = new Object[1];
                            f(115 >> Color.blue(0), false, "\u0017\u0017\u000b\u0018\u000eￊ\u000e\u000b\u001e\u000bￊ\u0013\u0018ￊ\ufffa\uffff\ufffeￊ￮￫\ufffe￫\ufff3\u0018 \u000b\u0016\u0013\u000eￊ\r\u0019", 64 / (ViewConfiguration.getTouchSlop() / 101), 16227 / (ExpandableListView.getPackedPositionForGroup(0) > 1L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 1L ? 0 : -1)), objArr3);
                            throw com.assaabloy.seos.c.j.x.a(((String) objArr3[0]).intern());
                        }
                        Object[] objArr4 = new Object[1];
                        f(22 - Color.blue(0), false, "\u0017\u0017\u000b\u0018\u000eￊ\u000e\u000b\u001e\u000bￊ\u0013\u0018ￊ\ufffa\uffff\ufffeￊ￮￫\ufffe￫\ufff3\u0018 \u000b\u0016\u0013\u000eￊ\r\u0019", 32 - (ViewConfiguration.getTouchSlop() >> 8), 143 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr4);
                        throw com.assaabloy.seos.c.j.x.a(((String) objArr4[0]).intern());
                    }
                    if (seosInputStreamE.available() != 0) {
                        Object[] objArr5 = new Object[1];
                        f(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 10, true, "\u0014\u0013\t\u0013\u000e\u000f\u0003\u000e￩\u0001\u0014\u0001\u0004\uffc0\u000e\t\uffc0\u0007\u0001\u0014\uffc0\b\u0014\u0007\u000e\u0005\f\uffc0\u0014\u000e\u0005", 32 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), ((byte) KeyEvent.getModifierMetaStateMask()) + 154, objArr5);
                        throw com.assaabloy.seos.c.j.x.e(((String) objArr5[0]).intern());
                    }
                    if ((object instanceof Oid) && ((Oid) object).oidState() != Oid.State.ENABLED) {
                        object = new DataObjectRaw(Oid.stateAwareOid((Oid) object).seosTag(), object.seosData());
                    }
                    seosInputStreamE.close();
                    i = (a + 99) % 128;
                    final SeosTag seosTag2 = AdfChangedFlag.ADF_CHANGED_FLAG;
                    if (object instanceof WritableSeosObject) {
                        writableSeosObject = (WritableSeosObject) object;
                    } else {
                        DataObjectRaw dataObjectRaw = new DataObjectRaw(seosTag, object.seosData());
                        a = (i + 23) % 128;
                        writableSeosObject = dataObjectRaw;
                    }
                    if (!aVarI.e(com.assaabloy.seos.c.j.r.a(writableSeosObject))) {
                        throw ((com.assaabloy.seos.c.a) com.assaabloy.seos.c.j.x.e(1300331398, Thread.activeCount(), new Object[0], (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Process.myUid(), -1300331397));
                    }
                    if (!seosTag.equals(seosTag2)) {
                        i = (a + 47) % 128;
                        com.assaabloy.seos.c.j.r.c((int) SystemClock.uptimeMillis(), 1545912277, (int) Process.getElapsedCpuTime(), new Object[]{aVarI.getDataForTag(seosTag2).e(new com.assaabloy.seos.c.j.s() { // from class: com.assaabloy.seos.c.b.k1
                            @Override // com.assaabloy.seos.c.j.s
                            public final boolean test(Object obj) {
                                return y.d((WritableSeosObject) obj);
                            }
                        }), new com.assaabloy.seos.c.j.h() { // from class: com.assaabloy.seos.c.b.l1
                            @Override // com.assaabloy.seos.c.j.h
                            public final void accept(Object obj) throws Throwable {
                                y.d(seosTag2, gVarH, aVarI, gVar, (WritableSeosObject) obj);
                            }
                        }}, -1545912276, (int) Runtime.getRuntime().freeMemory(), (int) Runtime.getRuntime().freeMemory());
                    }
                    gVarH.a(aVarI, writableSeosObject);
                } catch (Throwable th2) {
                    if (seosInputStreamE == null) {
                        throw th2;
                    }
                    try {
                        seosInputStreamE.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (SeosException | IOException | IllegalArgumentException e2) {
                throw com.assaabloy.seos.c.j.x.a(e2.getMessage());
            }
        }
        gVar.a(gVarH);
        return new com.assaabloy.seos.c.g.c();
    }

    private static boolean d(com.assaabloy.seos.c.d.a aVar, int i2) {
        if (d.contains(Integer.valueOf(i2))) {
            return true;
        }
        int i3 = i + 33;
        a = i3 % 128;
        if (i3 % 2 == 0) {
            if (c.contains(Integer.valueOf(i2)) && aVar.a(new SeosTag(i2)) == 2) {
                return true;
            }
            a = (i + 69) % 128;
            return false;
        }
        c.contains(Integer.valueOf(i2));
        throw null;
    }

    static void d() {
        e = -2108220271;
    }
}
