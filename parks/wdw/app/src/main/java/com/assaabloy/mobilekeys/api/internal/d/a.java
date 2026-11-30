package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class a implements Runnable {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static int e;
    private final e d;

    private static String $$e(byte b2, int i, int i2) {
        int i3 = b2 * 2;
        int i4 = 3 - (i2 * 3);
        byte[] bArr = $$c;
        int i5 = (i * 57) + 65;
        byte[] bArr2 = new byte[1 - i3];
        int i10 = 0 - i3;
        int i11 = -1;
        if (bArr == null) {
            i5 += i10;
        }
        while (true) {
            i11++;
            bArr2[i11] = (byte) i5;
            i4++;
            if (i11 == i10) {
                return new String(bArr2, 0);
            }
            i5 += bArr[i4];
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        b = 0;
        e = 1;
        a = 6871090033225548066L;
    }

    public a(e eVar) {
        this.d = eVar;
    }

    public static Object[] a(int i, int i2) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        try {
            Object[] objArr3 = new Object[1];
            c("뚞쪳仝숷䙉\udb91忚팑圪\ueb6a沒\ue0c5損\uf852綐\uf1ad痳褵്", 31798 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            c("뚀얛傄\uefa4窪觘Ӟ鏪⻰뷰젱䜝툉愫ﰦ\u0b53虂ᕘ", 29453 - KeyEvent.getDeadChar(0, 0), objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int startUptimeMillis = (int) Process.getStartUptimeMillis();
                    int i4 = ~startUptimeMillis;
                    int i5 = i2 + (-932463836) + (((~(i4 | 533311046)) | (~((-194402399) | i4)) | 1462296) * 464) + (((-192940103) | startUptimeMillis) * (-464)) + (((~(startUptimeMillis | 533311046)) | 1462296) * 464);
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    ((int[]) objArr[3])[0] = i11 ^ (i11 << 5);
                    break;
                }
                String str2 = strArr[i3];
                Object[] objArr5 = new Object[1];
                c("뚖⨎辽捀쓄롭ᴙﻸ删㟋ꬿ\u0cce\ue186䔾⛀驉", 40087 - Gravity.getAbsoluteGravity(0, 0), objArr5);
                Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                    b = (e + 89) % 128;
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                    int i12 = ~((~new Random().nextInt()) | (-11089427));
                    int i13 = i2 + (((-749289144) | i12) * (-970)) + 972529730 + ((i12 | 738199717) * 970) + 16;
                    int i14 = (i13 << 13) ^ i13;
                    int i15 = i14 ^ (i14 >>> 17);
                    ((int[]) objArr[3])[0] = i15 ^ (i15 << 5);
                    b = (e + 25) % 128;
                    break;
                }
                i3++;
            }
        } catch (Exception unused) {
            objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
            int iMyTid = Process.myTid();
            int i16 = i2 + 268417492 + (((~((-169869836) | iMyTid)) | 897583280) * (-756)) + (((~iMyTid) | (-169869836)) * 756) + 16;
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr[3])[0] = i18 ^ (i18 << 5);
        }
        if (i != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1915;
                int deadChar = 19 - KeyEvent.getDeadChar(0, 0);
                char modifierMetaStateMask = (char) (51162 - ((byte) KeyEvent.getModifierMetaStateMask()));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                f(b2, b3, b3, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(maximumFlingVelocity, deadChar, modifierMetaStateMask, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j = -1641718926;
            long j2 = -1;
            long j3 = jLongValue ^ j2;
            long elapsedCpuTime = ((long) ((int) Process.getElapsedCpuTime())) ^ j2;
            long j4 = 933;
            long j5 = (((long) 934) * j) + (((long) (-932)) * jLongValue) + (((long) (-933)) * (j3 | (((j ^ j2) | elapsedCpuTime) ^ j2))) + ((((j3 | elapsedCpuTime) ^ j2) | ((j3 | j) ^ j2)) * j4) + (j4 * (j2 ^ (j | jLongValue))) + ((long) 1990917749);
            int i19 = (~(899312824 | i)) | (-1975221693);
            int i20 = ~i;
            int i21 = ((int) (j5 >> 32)) & (1537498186 + (i19 * 992) + ((i19 | (~((-882519193) | i20))) * (-496)) + (((-1958428061) | i) * 496));
            int i22 = (int) j5;
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            if ((i21 | (i22 & ((-1458040248) + ((~((~iUptimeMillis) | (-94380066))) * 433) + (((~(1839494755 | iUptimeMillis)) | (-402268346)) * (-433)) + (((~(iUptimeMillis | (-402268346))) | 1745114690) * 433)))) == 1) {
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                int i23 = i2 + 557381126 + ((~(938721213 | i)) * 623) + ((5484544 | i20) * (-623)) + (((~(108246156 | i)) | (-938721214) | (~(835959601 | i))) * 623) + 16;
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i26 = i2 + (-13343148) + (((~(i | 405004072)) | (-322709373)) * (-668)) + ((405004072 | (~((-322709373) | i))) * 1336) + (((-52174933) | i) * 668);
                int i27 = (i26 << 13) ^ i26;
                int i28 = i27 ^ (i27 >>> 17);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                int i29 = e + 87;
                b = i29 % 128;
                if (i29 % 2 == 0) {
                    return objArr2;
                }
                throw null;
            }
            try {
                Object[] objArr7 = new Object[1];
                c("뛘₫髐琉\uee64塷㎈귌ߡ\uf135歍식벧ᛱ耇穃푠俇㧍鏸ഺ\ue74f应좠ꋸᱏ\uf652恷\udba1뗖⼐館獣\ueaa7䒽㻨ꠊɟﱨ垬", Color.alpha(0) + 38447, objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        c("뚙ꏽ鱍", 5477 - (ViewConfiguration.getScrollBarSize() >> 8), objArr8);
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
                c("뛘ⱀ茋曍\udd88댻ᘮ跿悼옧뵚ဟ\uf7d1檂쁰Ꜳ᪨\uf1a6坽쩀ꄚӇﮈ光㐺꯶ຠ\ue468孟㸙闁", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 39624, objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        c("뛆", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 30012, objArr10);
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
                zEquals = false;
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    c("뛘\u0e73읠鱡唄⩏\ue358롄無㘽輽䑅ᴇ툙\uab17惻㧠ﺿ럝\u0cd0엚髗厤⢨\ue1b8ꛇ羕㒈趒䕯ᩬ퍰ꡰ慿♖｜", 47351 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            c("뛆", 30011 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr12);
                            zEquals2 = line3.equals(((String) objArr12[0]).intern());
                            fileReader3.close();
                            bufferedReader3.close();
                        } catch (Throwable th4) {
                            fileReader3.close();
                            bufferedReader3.close();
                            throw th4;
                        }
                    } else {
                        e = (b + 51) % 128;
                        zEquals2 = false;
                    }
                } catch (Exception unused4) {
                }
                if (zEquals2 && str != null) {
                    Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                    int i30 = i2 + (-1269060860) + (((~((-268691079) | i20)) | 268443654) * 168) + ((~((-268443655) | i)) * 168) + (((~((-459022367) | i20)) | 190578712 | (~(i | (-247425)))) * 168) + 16;
                    int i31 = i30 ^ (i30 << 13);
                    int i32 = i31 ^ (i31 >>> 17);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iMyPid = Process.myPid();
            int i33 = ~iMyPid;
            int i34 = i2 + 1987536644 + (((~((-59005402) | i33)) | 786718846) * (-328)) + ((iMyPid | 786718846) * 164) + (((~(iMyPid | 59005401)) | 744497190 | (~(i33 | (-16783746)))) * 164);
            int i35 = i34 ^ (i34 << 13);
            int i36 = i35 ^ (i35 >>> 17);
            ((int[]) objArr14[3])[0] = i36 ^ (i36 << 5);
            b = (e + 37) % 128;
            return objArr14;
        } catch (Throwable th5) {
            Throwable cause = th5.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0145  */
    /* JADX WARN: Code duplicated, block: B:33:0x0146  */
    private static void c(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        int i2;
        if (str != null) {
            $10 = ($11 + 119) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 7) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        while (true) {
            int i3 = jVar.d;
            if (i3 >= cArr.length) {
                break;
            }
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i3]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    i2 = -1500649909;
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 + 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.makeMeasureSpec(0, 0) + 1236, 19 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 699471353, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    i2 = -1500649909;
                }
                jArr[i3] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (a ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 18, (char) ((ViewConfiguration.getTouchSlop() >> 8) + 8784), 15327058, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 31) % 128;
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
            int i4 = jVar.d;
            if (i4 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            cArr2[i4] = (char) jArr[i4];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - View.MeasureSpec.makeMeasureSpec(0, 0), 19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (8784 - (KeyEvent.getMaxKeyCode() >> 16)), 15327058, false, $$e(b10, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void f(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.d.a.$$a
            int r8 = r8 * 4
            int r8 = r8 + 99
            int r7 = r7 * 4
            int r7 = 3 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            int r7 = r7 + 1
            r3 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2e:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.a.f(short, int, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{10, -106, 126, 55};
        $$b = 179;
    }

    static void init$1() {
        $$c = new byte[]{22, 24, 61, 57};
        $$d = 171;
    }

    @Override // java.lang.Runnable
    public void run() {
        b = (e + 31) % 128;
        this.d.a();
        b = (e + 115) % 128;
    }
}
