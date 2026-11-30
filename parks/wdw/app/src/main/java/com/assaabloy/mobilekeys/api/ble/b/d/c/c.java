package com.assaabloy.mobilekeys.api.ble.b.d.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.j;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public abstract class c implements Runnable {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static long c;
    private static int e;
    private final b a;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r7, byte r8, short r9) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 1
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.c.c.$$c
            int r9 = r9 * 57
            int r9 = 122 - r9
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L18
            r3 = r0
            r5 = r2
            r0 = r9
            r9 = r8
            goto L2f
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            int r8 = r8 + 1
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2f:
            int r8 = r8 + r0
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.c.c.$$e(short, byte, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        b = 1;
        c = 508273676135125109L;
    }

    public c(b bVar) {
        this.a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x03c4 A[Catch: Exception -> 0x03fd, TRY_LEAVE, TryCatch #1 {Exception -> 0x03fd, blocks: (B:44:0x039e, B:47:0x03c4, B:49:0x03ee, B:51:0x03f6, B:52:0x03fc, B:48:0x03ce), top: B:82:0x039e, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0427  */
    /* JADX WARN: Code duplicated, block: B:58:0x0429 A[Catch: Exception -> 0x0427, TRY_LEAVE, TryCatch #5 {Exception -> 0x0427, blocks: (B:55:0x0400, B:58:0x0429, B:60:0x0455, B:62:0x045d, B:63:0x0463, B:59:0x0433), top: B:88:0x0400, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0466  */
    /* JADX WARN: Code duplicated, block: B:67:0x0472 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0474  */
    /* JADX WARN: Code duplicated, block: B:71:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:88:0x0400 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Object[] e(int i, int i2) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        int i3;
        File file;
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file2;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        b = (e + 25) % 128;
        try {
            Object[] objArr3 = new Object[1];
            k("⟉펆콎ךּ\uf696\ue27c鸹覔蕭넯겱塨吲侟筣眸抄Ṡਾ", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 62550, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            k("⟗\ue908멛䮏᳭⸣ｱ肙冇拃㐾앦隮\ua7e0椹㨀쭕鲋", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 52937, objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i4 = 0;
            while (true) {
                if (i4 >= 2) {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i5 = i2 + 276915348 + (((~((-277168386) | i)) | 277168384) * (-140)) + ((~((-2) | i)) * 70) + (((~(1004881830 | i)) | (-727713448)) * 70);
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    break;
                }
                String str2 = strArr[i4];
                Object[] objArr5 = new Object[1];
                k("⟁ꃡ⦚뉟㭳萢ೞ闇ặ\ue774恘\ue8e1燱瑱䍇찆", Color.argb(0, 0, 0, 0) + 34607, objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                    int i12 = i2 + ((((-2006018988) + (((~(174456031 | i)) | (-902169477)) * (-948))) + ((~((-897712897) | (~i))) * (-948))) - 1491106340);
                    int i13 = (i12 << 13) ^ i12;
                    int i14 = i13 ^ (i13 >>> 17);
                    break;
                }
                i4++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
            int i15 = ~i;
            int i16 = i2 + 1001558056 + (((~((-489199785) | i15)) | 238513660) * 519) + (((~(i15 | (-285773825))) | (~(524287484 | i))) * (-519)) + (((~(i | 238513660)) | 489199784) * 519) + 16;
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
        }
        if (i != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int i19 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1914;
                int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 20;
                char packedPositionGroup = (char) (51163 - ExpandableListView.getPackedPositionGroup(0L));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                l(b2, b3, b3, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(i19, iLastIndexOf, packedPositionGroup, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = 286523819;
            long j2 = -1;
            long j3 = j ^ j2;
            long j4 = i;
            long j5 = j4 ^ j2;
            long j10 = 904;
            long j11 = jLongValue ^ j2;
            long j12 = j5 | j;
            long j13 = (((long) 905) * j) + (((long) (-903)) * jLongValue) + (((long) (-1808)) * (((j3 | j4) ^ j2) | ((j5 | jLongValue) ^ j2))) + (((((j3 | j11) | j4) ^ j2) | ((j12 | jLongValue) ^ j2)) * j10) + (j10 * (((j11 | j4) ^ j2) | ((j3 | jLongValue) ^ j2) | (j12 ^ j2))) + ((long) 62675004);
            int iMyUid = Process.myUid();
            int i20 = ((int) (j13 >> 32)) & ((-2072279902) + ((~((~iMyUid) | (-8399639))) * (-116)) + ((1585352929 | iMyUid) * 116) + (((~(iMyUid | 148126518)) | 1445626049) * 116));
            int i21 = (-635053948) + (((-270615686) | i) * (-627)) + (((~(837143695 | i)) | (-600082715)) * (-627));
            int i22 = ~i;
            if ((i20 | (((int) j13) & (i21 + (((~((-600082715) | i)) | (~((-837143696) | i22))) * 627)))) == 1) {
                e = (b + 115) % 128;
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[1]};
                int priority = Thread.currentThread().getPriority();
                int i23 = ~((-34890251) | priority);
                int i24 = i2 + 585351372 + ((269190224 | i23) * (-476)) + (i23 * 952) + ((~((~priority) | (-34890251))) * 476) + 16;
                int i25 = (i24 << 13) ^ i24;
                int i26 = i25 ^ (i25 >>> 17);
                ((int[]) objArr2[3])[0] = i26 ^ (i26 << 5);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i27 = i2 + (-476780596) + (((~((-56627238) | i22)) | (-671086208) | (~(593777789 | i))) * (-68)) + ((~((-77308419) | i22)) * (-68)) + (((~((-593777790) | i22)) | (-133935656)) * 68);
                int i28 = (i27 << 13) ^ i27;
                int i29 = i28 ^ (i28 >>> 17);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                int i30 = e + 69;
                b = i30 % 128;
                if (i30 % 2 != 0) {
                    return objArr2;
                }
                throw null;
            }
            try {
                try {
                    Object[] objArr7 = new Object[1];
                    k("➏늦ള\ue78c牛첂Ꝼ㇡豦曘\uf15e䮈⚸넴த\ue60e炗쭊ꗮぽ諥敚ￇ䩍┿뿢ਡ\ue482缞즓ꑳ㻥襴揪﹞䤭⎵븪࢛\ue301", 38261 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr7);
                    File file3 = new File(((String) objArr7[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line = bufferedReader3.readLine();
                            Object[] objArr8 = new Object[1];
                            k("⟎镎䋒", ((Process.getThreadPriority(0) + 20) >> 6) + 45697, objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader3.close();
                                bufferedReader3.close();
                            } else {
                                b = (e + 53) % 128;
                                fileReader3.close();
                                bufferedReader3.close();
                                str = line;
                            }
                            Object[] objArr9 = new Object[1];
                            k("➏綋鍤⣞亯\ue448㧱徤\uf50b઼ꁅ올ᮖ녑휿沙舿⟍網錓⣝亴\ue417㧒彍\uf52d૿ꁛ옸ᮊ녮", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 23132, objArr9);
                            file2 = new File(((String) objArr9[0]).intern());
                            if (file2.canRead()) {
                                fileReader2 = new FileReader(file2);
                                bufferedReader2 = new BufferedReader(fileReader2);
                                try {
                                    String line2 = bufferedReader2.readLine();
                                    Object[] objArr10 = new Object[1];
                                    k("➑", View.resolveSizeAndState(0, 0, 0) + 22013, objArr10);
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
                                    k("➏쇈\uebef閂뿣奌䍧浯\u1716ㄶ\udac2쒦\uee80袚늸局䙷恄ਲ㏓\udddd쟴\ue19b讣땏弬祪挋വ㛌탣懲\ue4a7躄ꡙ剿", 58908 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr11);
                                    file = new File(((String) objArr11[0]).intern());
                                    if (file.canRead()) {
                                        fileReader = new FileReader(file);
                                        bufferedReader = new BufferedReader(fileReader);
                                        try {
                                            String line3 = bufferedReader.readLine();
                                            Object[] objArr12 = new Object[1];
                                            k("➑", 22013 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr12);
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
                                }
                                if (zEquals2) {
                                    i3 = b + 11;
                                    e = i3 % 128;
                                    if (i3 % 2 == 0) {
                                        throw null;
                                    }
                                    if (str != null) {
                                        Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                                        int i31 = i2 + 1590169988 + ((~(i | 793361468)) * 216) + ((803847615 | i22) * (-216)) + (((~(793361468 | i22)) | (-65648024)) * 216) + 16;
                                        int i32 = i31 ^ (i31 << 13);
                                        int i33 = i32 ^ (i32 >>> 17);
                                        return objArr13;
                                    }
                                }
                            }
                            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                            int i34 = i2 + 263975226 + ((~((-274362515) | i22)) * 433) + (((~(276460274 | i)) | (-1004173720)) * (-433)) + (((~(i | (-1004173720))) | 2097760) * 433);
                            int i35 = i34 ^ (i34 << 13);
                            int i36 = i35 ^ (i35 >>> 17);
                            return objArr14;
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    }
                    e = (b + 59) % 128;
                } catch (Exception unused3) {
                }
                Object[] objArr15 = new Object[1];
                k("➏綋鍤⣞亯\ue448㧱徤\uf50b઼ꁅ올ᮖ녑휿沙舿⟍網錓⣝亴\ue417㧒彍\uf52d૿ꁛ옸ᮊ녮", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 23132, objArr15);
                file2 = new File(((String) objArr15[0]).intern());
                if (file2.canRead()) {
                    zEquals = false;
                } else {
                    fileReader2 = new FileReader(file2);
                    bufferedReader2 = new BufferedReader(fileReader2);
                    String line4 = bufferedReader2.readLine();
                    Object[] objArr16 = new Object[1];
                    k("➑", View.resolveSizeAndState(0, 0, 0) + 22013, objArr16);
                    zEquals = line4.equals(((String) objArr16[0]).intern());
                    fileReader2.close();
                    bufferedReader2.close();
                }
            } catch (Exception unused4) {
                zEquals = false;
            }
            str = null;
            if (zEquals) {
                Object[] objArr17 = new Object[1];
                k("➏쇈\uebef閂뿣奌䍧浯\u1716ㄶ\udac2쒦\uee80袚늸局䙷恄ਲ㏓\udddd쟴\ue19b讣땏弬祪挋വ㛌탣懲\ue4a7躄ꡙ剿", 58908 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr17);
                file = new File(((String) objArr17[0]).intern());
                if (file.canRead()) {
                    zEquals2 = false;
                } else {
                    fileReader = new FileReader(file);
                    bufferedReader = new BufferedReader(fileReader);
                    String line5 = bufferedReader.readLine();
                    Object[] objArr18 = new Object[1];
                    k("➑", 22013 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr18);
                    zEquals2 = line5.equals(((String) objArr18[0]).intern());
                    fileReader.close();
                    bufferedReader.close();
                }
                if (zEquals2) {
                    i3 = b + 11;
                    e = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    if (str != null) {
                        Object[] objArr19 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i33 ^ (i33 << 5)}};
                        int i37 = i2 + 1590169988 + ((~(i | 793361468)) * 216) + ((803847615 | i22) * (-216)) + (((~(793361468 | i22)) | (-65648024)) * 216) + 16;
                        int i38 = i37 ^ (i37 << 13);
                        int i39 = i38 ^ (i38 >>> 17);
                        return objArr19;
                    }
                }
            }
            Object[] objArr110 = {new int[]{i}, new int[]{i}, null, new int[]{i36 ^ (i36 << 5)}};
            int i310 = i2 + 263975226 + ((~((-274362515) | i22)) * 433) + (((~(276460274 | i)) | (-1004173720)) * (-433)) + (((~(i | (-1004173720))) | 2097760) * 433);
            int i311 = i310 ^ (i310 << 13);
            int i312 = i311 ^ (i311 >>> 17);
            return objArr110;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    static void init$0() {
        $$a = new byte[]{42, 38, 105, -54};
        $$b = 139;
    }

    static void init$1() {
        $$c = new byte[]{31, -41, 1, -40};
        $$d = 8;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x013f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0140  */
    private static void k(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i2;
        if (str != null) {
            $10 = ($11 + 97) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        j jVar = new j();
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
                    int modifierMetaStateMask = 1235 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int deadChar = 19 - KeyEvent.getDeadChar(i3, i3);
                    char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(i3));
                    i2 = -1500649909;
                    byte b2 = (byte) ($$c[2] - 1);
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, deadChar, bitsPerPixel, 699471353, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (c ^ (-7096014240360990763L));
                Object[] objArr3 = new Object[2];
                objArr3[1] = jVar;
                objArr3[i3] = jVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    int i5 = i3;
                    int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i5, i5) + 977;
                    int iArgb = 19 - Color.argb(i5, i5, i5, i5);
                    char cAlpha = (char) (8784 - Color.alpha(i5));
                    byte b4 = $$c[2];
                    byte b5 = (byte) (b4 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iArgb, cAlpha, 15327058, false, $$e(b5, b5, b4), new Class[]{Object.class, Object.class});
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
            int i10 = jVar.d;
            if (i10 >= cArr.length) {
                break;
            }
            cArr2[i10] = (char) jArr[i10];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                int iBlue = 976 - Color.blue(0);
                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                char offsetBefore = (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 8784);
                byte b10 = $$c[2];
                byte b11 = (byte) (b10 - 1);
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, iKeyCodeFromString, offsetBefore, 15327058, false, $$e(b11, b11, b10), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
        String str2 = new String(cArr2);
        int i11 = $11 + 47;
        $10 = i11 % 128;
        if (i11 % 2 == 0) {
            objArr[0] = str2;
        } else {
            int i12 = 19 / 0;
            objArr[0] = str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void l(short r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 2
            int r8 = 99 - r8
            int r9 = r9 * 2
            int r9 = 3 - r9
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.d.c.c.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r9
            goto L2f
        L17:
            r3 = r2
        L18:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L29
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L29:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2f:
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.d.c.c.l(short, int, int, java.lang.Object[]):void");
    }

    public abstract void c() throws com.assaabloy.mobilekeys.api.ble.b.a.c;

    @Override // java.lang.Runnable
    public void run() {
        b = (e + 79) % 128;
        try {
            c();
            int i = b + 105;
            e = i % 128;
            if (i % 2 != 0) {
                int i2 = 80 / 0;
            }
        } catch (com.assaabloy.mobilekeys.api.ble.b.a.c e2) {
            this.a.b(e2);
        }
    }
}
