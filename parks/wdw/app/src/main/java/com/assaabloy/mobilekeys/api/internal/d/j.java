package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.m;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes13.dex */
public class j implements b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static int d;
    private final List<b> e;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, byte r7, int r8) {
        /*
            int r6 = r6 * 2
            int r6 = 104 - r6
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.d.j.$$c
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L18
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L2e
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.j.$$e(byte, byte, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        a = 0;
        c = 1;
        d = -2108220216;
    }

    public j(List<b> list) throws Throwable {
        if (!list.isEmpty()) {
            this.e = list;
        } else {
            Object[] objArr = new Object[1];
            b(37 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), false, "ￃ\u0017\u0004\u0016\u000eￃ\u0005\u0018\u0016\u0017ￃ\u000b\u0004\u0019\bￃ\u0004\u0017ￃ\u000f\b\u0004\u0016\u0017ￃ\u0012\u0011\bￃ\u0016\u0018\u0005\uffd0\u0017\u0004\u0016\u000e￦\u0012\u0010\u0005\f\u0011\b\u0007", TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 46, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 188, objArr);
            throw new IllegalStateException(((String) objArr[0]).intern());
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0164  */
    /* JADX WARN: Code duplicated, block: B:42:0x0165  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    private static void b(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        Object charArray;
        Throwable cause;
        int i4;
        int i5 = $10 + 69;
        $11 = i5 % 128;
        if (i5 % 2 == 0) {
            int i10 = 77 / 0;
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
        m mVar = new m();
        char[] cArr2 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i11 = mVar.d;
            if (i11 >= i2) {
                break;
            }
            $11 = ($10 + 3) % 128;
            char c2 = cArr[i11];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i11] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(d)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i12 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1273;
                    int iRed = Color.red(0) + 19;
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    byte b = (byte) ($$d & 7);
                    i4 = 224540892;
                    byte b2 = (byte) (b - 1);
                    String str$$e = $$e(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i12, iRed, threadPriority, 852698796, false, str$$e, new Class[]{cls, cls});
                } else {
                    i4 = 224540892;
                }
                cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 1161, 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (Color.argb(0, 0, 0, 0) + 4786), -1425669691, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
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
            $11 = ($10 + 119) % 128;
            mVar.c = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i13 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i13, i13);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i14, cArr2, 0, i2 - i14);
        }
        if (z) {
            char[] cArr4 = new char[i2];
            mVar.d = 0;
            while (true) {
                int i15 = mVar.d;
                if (i15 >= i2) {
                    break;
                }
                cArr4[i15] = cArr2[(i2 - i15) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1161, 18 - ImageFormat.getBitsPerPixel(0), (char) (4786 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), -1425669691, false, $$e(b5, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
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
    private static void f(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.d.j.$$a
            int r8 = r8 * 4
            int r8 = 99 - r8
            int r6 = r6 * 2
            int r6 = r6 + 1
            int r7 = r7 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r6
            r5 = r2
            goto L28
        L14:
            r3 = r2
        L15:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r7]
        L28:
            int r3 = -r3
            int r8 = r8 + r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.j.f(int, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{118, SeosApduFactory.INS_CORE_ADMINISTRATION, -46, -115};
        $$b = 14;
    }

    static void init$1() {
        $$c = new byte[]{78, 74, -83, -43};
        $$d = 49;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.b
    public final e d() {
        Iterator<b> it = this.e.iterator();
        c = (a + 47) % 128;
        e eVarD = null;
        while (it.hasNext()) {
            eVarD = it.next().d();
            if (!eVarD.e()) {
                break;
            }
        }
        a = (c + 65) % 128;
        return eVarD;
    }

    public static Object[] d(int i, int i2) throws Throwable {
        long j;
        Object[] objArr;
        Object[] objArr2;
        String str;
        boolean zEquals;
        boolean zEquals2;
        long j2 = 0;
        try {
            Object[] objArr3 = new Object[1];
            b(8 - (ViewConfiguration.getJumpTapTimeout() >> 16), false, "\t\b\b\uffff�\u000e\uffff\ufffe\u0003\r\uffde\uffff￼\u000f\u0001\u0001\uffff\f\uffdd", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 20, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 197, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            b(4 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), false, "\u000e\u0000\u0000\ufffe\u000b\u0010\ufffa\u0002\r\u0002\u0007\u0000\uffdf\b\u000b\uffdd\ufffe\ufffb", 18 - Color.blue(0), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 199, objArr4);
            String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
            int i3 = 0;
            while (true) {
                if (i3 >= 2) {
                    j = j2;
                    objArr = new Object[]{new int[]{i}, new int[]{i}, null, new int[1]};
                    int priority = Thread.currentThread().getPriority();
                    int i4 = ~priority;
                    int i5 = i2 + (-563772656) + (((~(i4 | 620650828)) | 107062616) * (-1042)) + ((620650828 | priority) * 521) + (((~(priority | (-107062617))) | 73408840 | (~(i4 | 654304604))) * 521);
                    int i10 = (i5 << 13) ^ i5;
                    int i11 = i10 ^ (i10 >>> 17);
                    ((int[]) objArr[3])[0] = i11 ^ (i11 << 5);
                    break;
                }
                String str2 = strArr[i3];
                int mode = View.MeasureSpec.getMode(0) + 4;
                int i12 = 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > j2 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j2 ? 0 : -1));
                j = j2;
                try {
                    Object[] objArr5 = new Object[1];
                    b(mode, true, "\u0012\u0004\u000e\u0001\u0007\u0015\u0002\u0005￤ￎ\u0013\u000fￎ\u0004\t\u000f", i12, AndroidCharacter.getMirror('0') + 144, objArr5);
                    Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                    if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                        objArr = new Object[]{new int[]{i}, new int[]{i ^ 1}, null, new int[]{i ^ (i << 5)}};
                        int i13 = ~i;
                        int i14 = i2 + ((((~((-793073633) | i13)) | 738199232) * (-241)) - 1370606176) + (((~(i13 | (-54874401))) | (-803559420)) * 241) + 16;
                        int i15 = (i14 << 13) ^ i14;
                        int i16 = i15 ^ (i15 >>> 17);
                        break;
                    }
                    i3++;
                    j2 = j;
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i}, new int[]{i ^ 2}, null, new int[]{i ^ (i << 5)}};
                    int i17 = ~i;
                    int i18 = i2 + 977552873 + (((~((-270534822) | i)) | (~(i17 | 304900349)) | (-457178624)) * 717) + (((~(i17 | (-270534822))) | (-457178624) | (~(i | 304900349))) * 717) + 16;
                    int i19 = (i18 << 13) ^ i18;
                    int i20 = i19 ^ (i19 >>> 17);
                }
            }
        } catch (Exception unused2) {
            j = j2;
        }
        if (i != ((int[]) objArr[1])[0]) {
            return objArr;
        }
        try {
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
            if (objE == null) {
                int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1915;
                int i21 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19;
                char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 51163);
                byte b = (byte) 0;
                byte b2 = (byte) (b - 1);
                Object[] objArr6 = new Object[1];
                f(b, b2, (byte) (b2 + 1), objArr6);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, i21, maximumDrawingCacheSize, -895790441, false, (String) objArr6[0], new Class[0]);
            }
            long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
            long j3 = 87776358;
            long j4 = -1;
            long j5 = jLongValue ^ j4;
            long j10 = ((long) i) ^ j4;
            long j11 = 933;
            long j12 = (((long) 934) * j3) + (((long) (-932)) * jLongValue) + (((long) (-933)) * (j5 | (((j3 ^ j4) | j10) ^ j4))) + ((((j5 | j10) ^ j4) | ((j5 | j3) ^ j4)) * j11) + (j11 * (j4 ^ (j3 | jLongValue))) + ((long) 261422465);
            int i22 = (-2005432166) + (((~(1251792202 | i)) | (-1606210891)) * 104);
            int i23 = ~i;
            int i24 = ((int) (j12 >> 32)) & (i22 + ((~((-1251529995) | i23)) * (-104)) + (((-1605948683) | i) * 104));
            int iMyTid = Process.myTid();
            if ((i24 | (((int) j12) & (1607998311 + (((~((~iMyTid) | 200772107)) | (-1236454303)) * (-235)) + (((~(200772107 | iMyTid)) | (-1236454303)) * (-470)) + (((~(iMyTid | (-1073758613))) | 38076417) * 235)))) == 1) {
                objArr2 = new Object[]{new int[]{i}, new int[]{i ^ 10}, null, new int[]{i ^ (i << 5)}};
                int i25 = i2 + (-596299332) + ((i | 608314632) * (-50)) + (((~((-67117321) | i)) | (~((-52281493) | i23))) * 50) + (((~(608314632 | i23)) | (~((-119398813) | i23)) | 52281492) * 50) + 16;
                int i26 = (i25 << 13) ^ i25;
                int i27 = i26 ^ (i26 >>> 17);
            } else {
                objArr2 = new Object[]{new int[]{i}, new int[]{i}, null, new int[]{i ^ (i << 5)}};
                int i28 = i2 + (-524360564) + (((~((-313360228) | i)) | (-414353218)) * (-948)) + ((~((-278923074) | i23)) * (-948)) + 1713315428;
                int i29 = (i28 << 13) ^ i28;
                int i30 = i29 ^ (i29 >>> 17);
            }
            if (i != ((int[]) objArr2[1])[0]) {
                return objArr2;
            }
            try {
                Object[] objArr7 = new Object[1];
                b(21 - (ViewConfiguration.getLongPressTimeout() >> 16), false, "\u000f\ufffe\u0000\u0006\u000b\u0004ￌ\u0000\u0012\u000f\u000f\u0002\u000b\u0011￼\u0011\u000f\ufffe\u0000\u0002\u000fￌ\u0010\u0016\u0010ￌ\b\u0002\u000f\u000b\u0002\tￌ\u0001\u0002\uffff\u0012\u0004ￌ\u0011", (TypedValue.complexToFloat(0) > 0 ? 1 : (TypedValue.complexToFloat(0) == 0 ? 0 : -1)) + 40, 194 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr7);
                File file = new File(((String) objArr7[0]).intern());
                if (file.canRead()) {
                    FileReader fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    try {
                        String line = bufferedReader.readLine();
                        Object[] objArr8 = new Object[1];
                        b((ViewConfiguration.getLongPressTimeout() >> 16) + 2, true, "\u0000\uffff\u0001", 3 - Color.red(0), 207 - ExpandableListView.getPackedPositionGroup(j), objArr8);
                        if (line.equals(((String) objArr8[0]).intern())) {
                            fileReader.close();
                            bufferedReader.close();
                            str = null;
                        } else {
                            int i31 = a + 117;
                            c = i31 % 128;
                            if (i31 % 2 == 0) {
                                fileReader.close();
                                bufferedReader.close();
                                int i32 = 73 / 0;
                            } else {
                                fileReader.close();
                                bufferedReader.close();
                            }
                            a = (c + 105) % 128;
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
                b(8 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)), false, "\u0003\f\uffff\u0000\n\u0003\u0002ￍ\u000e\u0010\r\u0001ￍ\u0011\u0017\u0011ￍ\t\u0003\u0010\f\u0003\nￍ\u0004\u0012\u0010\uffff\u0001\u0003�", 32 - (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 194, objArr9);
                File file2 = new File(((String) objArr9[0]).intern());
                if (file2.canRead()) {
                    FileReader fileReader2 = new FileReader(file2);
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    try {
                        String line2 = bufferedReader2.readLine();
                        Object[] objArr10 = new Object[1];
                        b(ExpandableListView.getPackedPositionType(j) + 1, false, "\u0000", (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)), Color.argb(0, 0, 0, 0) + 145, objArr10);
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
            }
            if (zEquals) {
                try {
                    Object[] objArr11 = new Object[1];
                    b((ViewConfiguration.getScrollBarSize() >> 8) + 33, false, "\u0011ￍ\t\u0003\u0010\f\u0003\nￍ\u0002\u0003\u0000\u0013\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005ￍ\u0012\u0010\uffff\u0001\u0007\f\u0005�\r\fￍ\u0011\u0017", KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 36, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 195, objArr11);
                    File file3 = new File(((String) objArr11[0]).intern());
                    if (file3.canRead()) {
                        FileReader fileReader3 = new FileReader(file3);
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                        try {
                            String line3 = bufferedReader3.readLine();
                            Object[] objArr12 = new Object[1];
                            b(1 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), false, "\u0000", 1 - (ViewConfiguration.getLongPressTimeout() >> 16), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 145, objArr12);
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
                }
                if (zEquals2 && str != null) {
                    Object[] objArr13 = {new int[]{i}, new int[]{i ^ 20}, str, new int[]{i ^ (i << 5)}};
                    int i33 = i2 + 160801862 + (((~((-6293542) | i)) | (~(721419903 | i))) * 69) + (((~((-577609328) | i)) | 571315786 | (~(i | 150104117))) * (-69)) + 1332995168;
                    int i34 = i33 ^ (i33 << 13);
                    int i35 = i34 ^ (i34 >>> 17);
                    return objArr13;
                }
            }
            Object[] objArr14 = {new int[]{i}, new int[]{i}, null, new int[1]};
            int iNextInt = new Random().nextInt(2065759442);
            int i36 = 1020348532 + (((~((-358354535) | iNextInt)) | 22808128 | (~(369358910 | iNextInt))) * (-754));
            int i37 = ~((-22808129) | iNextInt);
            int i38 = ~iNextInt;
            int i39 = i2 + i36 + ((i37 | (~(392167038 | i38))) * (-754)) + ((i38 | (-358354535)) * 754);
            int i40 = i39 ^ (i39 << 13);
            int i41 = i40 ^ (i40 >>> 17);
            ((int[]) objArr14[3])[0] = i41 ^ (i41 << 5);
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
