package com.assaabloy.mobilekeys.api.internal.l;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int b;
    private static int d;
    private static int e;
    private final List<ApduCommand> c = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, short r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = 104 - r8
            int r6 = r6 * 4
            int r6 = 3 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.b.$$c
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L1a
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r6
            goto L32
        L1a:
            r3 = r2
        L1b:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L32:
            int r6 = r6 + r0
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.b.$$e(short, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        e = 0;
        d = 1;
        b = -2108220208;
    }

    private void b(ApduCommand apduCommand) {
        e = (d + 39) % 128;
        this.c.add(apduCommand);
        int i = d + 119;
        e = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d9  */
    private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] cArr;
        Throwable cause;
        int i4;
        if (str != null) {
            $11 = ($10 + 57) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        m mVar = new m();
        char[] cArr3 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i5 = mVar.d;
            if (i5 >= i2) {
                break;
            }
            $11 = ($10 + 91) % 128;
            char c = cArr2[i5];
            mVar.e = c;
            char c2 = (char) (i3 + c);
            cArr3[i5] = c2;
            try {
                Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(b)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int iBlue = 1274 - Color.blue(0);
                    int threadPriority = 19 - ((Process.getThreadPriority(0) + 20) >> 6);
                    char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    byte b2 = (byte) 0;
                    i4 = 224540892;
                    byte b3 = b2;
                    String str$$e = $$e(b2, b3, (byte) (b3 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iBlue, threadPriority, cIndexOf, 852698796, false, str$$e, new Class[]{cls, cls});
                } else {
                    i4 = 224540892;
                }
                cArr3[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.MeasureSpec.getMode(0), 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (4786 - ((Process.getThreadPriority(0) + 20) >> 6)), -1425669691, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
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
        if (i > 0) {
            $11 = ($10 + 11) % 128;
            mVar.c = i;
            char[] cArr4 = new char[i2];
            System.arraycopy(cArr3, 0, cArr4, 0, i2);
            int i10 = mVar.c;
            System.arraycopy(cArr4, 0, cArr3, i2 - i10, i10);
            int i11 = mVar.c;
            System.arraycopy(cArr4, i11, cArr3, 0, i2 - i11);
            $10 = ($11 + 73) % 128;
        }
        if (z) {
            int i12 = $10 + 9;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                cArr = new char[i2];
                mVar.d = 1;
            } else {
                cArr = new char[i2];
                mVar.d = 0;
            }
            while (true) {
                int i13 = mVar.d;
                if (i13 >= i2) {
                    break;
                }
                int i14 = $10 + 83;
                $11 = i14 % 128;
                if (i14 % 2 == 0) {
                    cArr[i13] = cArr3[i2 / i13];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - View.MeasureSpec.getMode(0), 20 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 4786), -1425669691, false, $$e(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr[i13] = cArr3[(i2 - i13) - 1];
                    Object[] objArr5 = {mVar, mVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1162, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, (char) (4785 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), -1425669691, false, $$e(b12, b13, b13), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
            cArr3 = cArr;
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0028
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void g(int r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.l.b.$$a
            int r8 = r8 * 2
            int r8 = r8 + 4
            int r6 = r6 * 4
            int r6 = 99 - r6
            int r7 = r7 * 3
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r0
            r4 = r2
            r0 = r8
            goto L31
        L17:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L28:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r0
            r0 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L31:
            int r6 = -r6
            int r8 = r8 + r6
            int r6 = r0 + 1
            r0 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.l.b.g(int, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
        $$b = 164;
    }

    static void init$1() {
        $$c = new byte[]{104, -108, 33, 122};
        $$d = 196;
    }

    public final List<ApduCommand> a() {
        int i = d + 99;
        e = i % 128;
        int i2 = i % 2;
        List<ApduCommand> list = this.c;
        if (i2 != 0) {
            Collections.unmodifiableList(list);
            throw null;
        }
        List<ApduCommand> listUnmodifiableList = Collections.unmodifiableList(list);
        e = (d + 55) % 128;
        return listUnmodifiableList;
    }

    public static b a(List<String> list) {
        b bVar = new b();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            e = (d + 103) % 128;
            bVar.b(ApduCommand.parseHexString(it.next()));
            e = (d + 75) % 128;
        }
        e = (d + 103) % 128;
        return bVar;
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
            f(3 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), true, "\uffde\r\u0003\ufffe\uffff\u000e�\uffff\b\b\t\uffdd\f\uffff\u0001\u0001\u000f￼\uffff", (ViewConfiguration.getLongPressTimeout() >> 16) + 19, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 222, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            f((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 3, false, "\u0000\u0000\ufffe\u000b\u0010\ufffa\u0002\r\u0002\u0007\u0000\uffdf\b\u000b\uffdd\ufffe\ufffb\u000e", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 18, Color.green(0) + 223, objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            e = (d + 125) % 128;
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    j = j2;
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                    int i4 = ~i;
                    int i5 = i2 + (-312182732) + (((~((-59128927) | i4)) | 42336258) * 184) + (((-803635040) | i) * (-184)) + ((~(i4 | (-786842372))) * 184);
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    break;
                }
                d = (e + 81) % 128;
                String str2 = strArr[i3];
                j = j2;
                try {
                    Object[] objArr5 = new Object[1];
                    f(Color.argb(0, 0, 0, 0) + 14, true, "\u0002\u0005￤ￎ\u0013\u000fￎ\u0004\t\u000f\u0012\u0004\u000e\u0001\u0007\u0015", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 17, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 216, objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[1]};
                        int id = (int) Thread.currentThread().getId();
                        int i12 = ~id;
                        int i13 = i2 + 295076880 + (((~((-552854227) | i12)) | (~((-174859219) | i12))) * (-867)) + (((~((-552854227) | id)) | 6300370 | (~((-174859219) | id))) * (-1734)) + (((~(id | (-168558849))) | (~(i12 | (-6300371))) | (~((-546553857) | id))) * 867) + 16;
                        int i14 = (i13 << 13) ^ i13;
                        int i15 = i14 ^ (i14 >>> 17);
                        ((int[]) objArr[3])[0] = i15 ^ (i15 << 5);
                        break;
                    }
                    i3++;
                    j2 = j;
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[1]};
                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                    int i16 = ~iMaxMemory;
                    int i17 = i2 + (-1203675644) + (((~(685399372 | i16)) | 33923088) * 184) + ((iMaxMemory | 677008388) * (-184)) + ((~((-42314073) | i16)) * 184) + 16;
                    int i18 = (i17 << 13) ^ i17;
                    int i19 = i18 ^ (i18 >>> 17);
                    ((int[]) objArr[3])[0] = i19 ^ (i19 << 5);
                }
            }
        } catch (Exception unused2) {
            j = j2;
        }
        if (i != ((int[]) objArr[1])[0]) {
            int i20 = e + 35;
            d = i20 % 128;
            if (i20 % 2 != 0) {
                return objArr;
            }
            throw null;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int iLastIndexOf = 1914 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0);
                int iArgb = Color.argb(0, 0, 0, 0) + 19;
                char capsMode = (char) (51163 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0));
                byte b2 = (byte) 0;
                byte b3 = b2;
                Object[] objArr6 = new Object[1];
                g(b2, b3, b3, objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, iArgb, capsMode, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j3 = -624197902;
            long j4 = -1;
            long j5 = j3 ^ j4;
            long jUptimeMillis = (int) SystemClock.uptimeMillis();
            long j10 = jUptimeMillis ^ j4;
            long j11 = 904;
            long j12 = jLongValue ^ j4;
            long j13 = j10 | j3;
            long j14 = (((long) 905) * j3) + (((long) (-903)) * jLongValue) + (((long) (-1808)) * (((j5 | jUptimeMillis) ^ j4) | ((j10 | jLongValue) ^ j4))) + (((((j5 | j12) | jUptimeMillis) ^ j4) | ((j13 | jLongValue) ^ j4)) * j11) + (j11 * (((j5 | jLongValue) ^ j4) | ((jUptimeMillis | j12) ^ j4) | (j13 ^ j4))) + ((long) 973396725);
            int i21 = (int) (j14 >> 32);
            int i22 = ~i;
            if (((i21 & (260129482 + (((~((-1950982169) | i22)) | 336134152 | (~(i22 | (-513755758)))) * 464) + (((-1614848017) | i) * (-464)) + (((~((-513755758) | i)) | 336134152) * 464))) | (((int) j14) & (((((~(492064036 | i)) | (-1929290447)) * 56) - 767243379) + ((492064036 | (~((-1929290447) | i22))) * 56)))) == 1) {
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                int i23 = i2 + 23435006 + (((~(618088559 | i22)) | 34125328) * (-108)) + (((~((-109624886) | i)) | 542589002 | (~(109624885 | i22))) * 54) + ((i | 542589002) * 54) + 16;
                int i24 = (i23 << 13) ^ i23;
                int i25 = i24 ^ (i24 >>> 17);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                int i26 = ~((int) Runtime.getRuntime().freeMemory());
                int i27 = i2 + 53852036 + (((~(i26 | 95647856)) | (-633339509)) * (-160)) + (((~(i26 | (-632065589))) | 95647856) * 160);
                int i28 = (i27 << 13) ^ i27;
                int i29 = i28 ^ (i28 >>> 17);
                ((int[]) objArr2[3])[0] = i29 ^ (i29 << 5);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                d = (e + 27) % 128;
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                f(View.resolveSize(0, 0) + 28, true, "\u0012\u0000ￌ\u0004\u000b\u0006\u0000\ufffe\u000f\u0011ￌ\u0004\u0012\uffff\u0002\u0001ￌ\t\u0002\u000b\u000f\u0002\bￌ\u0010\u0016\u0010ￌ\u000f\u0002\u0000\ufffe\u000f\u0011￼\u0011\u000b\u0002\u000f\u000f", View.resolveSize(0, 0) + 40, (Process.myTid() >> 22) + 219, objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        f((ViewConfiguration.getKeyRepeatDelay() >> 16) + 2, false, "\u0000\u0001\uffff", (Process.myPid() >> 22) + 3, Color.alpha(0) + 231, objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            d = (e + 107) % 128;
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
                f((ViewConfiguration.getScrollDefaultDelay() >> 16) + 19, false, "\u0010\f\u0003\nￍ\u0004\u0012\u0010\uffff\u0001\u0003�\u0003\f\uffff\u0000\n\u0003\u0002ￍ\u000e\u0010\r\u0001ￍ\u0011\u0017\u0011ￍ\t\u0003", 31 - (ViewConfiguration.getTapTimeout() >> 16), 218 - View.resolveSizeAndState(0, 0, 0), objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        f(Color.green(0) + 1, true, "\u0000", -ImageFormat.getBitsPerPixel(0), 169 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), objArr10);
                        zEquals = line2.equals(((String) objArr10[0]).intern());
                        fileReader2.close();
                        bufferedReader2.close();
                        e = (d + 113) % 128;
                    } catch (Throwable th3) {
                        fileReader2.close();
                        bufferedReader2.close();
                        throw th3;
                    }
                } else {
                    zEquals = false;
                }
            } catch (Exception unused4) {
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    f(12 - (ViewConfiguration.getTapTimeout() >> 16), true, "ￍ\n\u0003\f\u0010\u0003\tￍ\u0011\u0017\u0011ￍ\f\r�\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\f\u0007\u0001\uffff\u0010\u0012ￍ\u0005\u0013\u0000\u0003\u0002", 36 - (ViewConfiguration.getPressedStateDuration() >> 16), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 217, objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            f(View.getDefaultSize(0, 0) + 1, true, "\u0000", (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)), 169 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr12);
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
                if (zEquals2 && str != null) {
                    d = (e + 75) % 128;
                    Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                    int i30 = i2 + 448479188 + (((~((-352383057) | i)) | (-375330389)) * (-948)) + ((~((-335548497) | i22)) * (-948)) + 1220705372;
                    int i31 = i30 ^ (i30 << 13);
                    int i32 = i31 ^ (i31 >>> 17);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i33 = ~iElapsedRealtime;
            int i34 = i2 + (-601251924) + (((~((-278314053) | i33)) | (~((-449399393) | iElapsedRealtime))) * (-370)) + (((~(iElapsedRealtime | (-278314053))) | (~(i33 | (-449399393))) | (-450887269)) * (-370)) + 675435014;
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
}
