package com.assaabloy.mobilekeys.api.ble.b;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.ble.OpeningResult;
import com.assaabloy.mobilekeys.api.ble.OpeningStatus;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class p {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long f;
    private static int h;
    private static int j;
    private final OpeningType a;
    private final Reader b;
    private final OpeningResult c;
    private final OpeningStatus d;
    private final e e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ e[] a;
        public static final e b;
        private static char[] c;
        public static final e d;
        public static final e e;
        private static int f;
        private static int g;
        private static int h;
        private static int i;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r7, byte r8, byte r9) {
            /*
                int r9 = r9 * 2
                int r9 = r9 + 1
                int r7 = r7 + 117
                byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.p.e.$$a
                int r8 = r8 + 4
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L13
                r7 = r8
                r3 = r9
                r4 = r2
                goto L28
            L13:
                r3 = r2
            L14:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                int r8 = r8 + 1
                r1[r3] = r5
                if (r4 != r9) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r8]
                r6 = r8
                r8 = r7
                r7 = r6
            L28:
                int r8 = r8 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.p.e.$$c(short, byte, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            f = 0;
            g = 1;
            i = 0;
            h = 1;
            c();
            Object[] objArr = new Object[1];
            j(false, "\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{0, 6, 0, 0}, objArr);
            b = new e(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            j(true, "\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{6, 6, 0, 0}, objArr2);
            e = new e(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            j(false, "\u0000\u0001\u0001\u0000\u0001\u0000", new int[]{12, 6, 0, 3}, objArr3);
            d = new e(((String) objArr3[0]).intern(), 2);
            a = a();
            int i2 = f + 15;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }

        private e(String str, int i2) {
            super(str, i2);
        }

        private static /* synthetic */ e[] a() {
            int i2 = (h + 87) % 128;
            i = i2;
            e[] eVarArr = {b, e, d};
            int i3 = i2 + 47;
            h = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 34 / 0;
            }
            return eVarArr;
        }

        static void c() {
            c = new char[]{31703, 31679, 31674, 31673, 31673, 31668, 31698, 31668, 31676, 31649, 31677, 31671, 31702, 31672, 31668, 31669, 31667, 31669};
        }

        static void init$0() {
            $$a = new byte[]{36, -108, -76, SeosApduFactory.INS_AUTHENTICATE};
            $$b = 67;
        }

        private static void j(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            int i2;
            int i3;
            String str2 = str;
            int i4 = 2;
            int i5 = 0;
            Object bytes = str2;
            if (str2 != null) {
                int i10 = $10 + 17;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 98 / 0;
                    bytes = str2.getBytes("ISO-8859-1");
                } else {
                    bytes = str2.getBytes("ISO-8859-1");
                }
            }
            byte[] bArr = (byte[]) bytes;
            com.e.b.s sVar = new com.e.b.s();
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = iArr[3];
            char[] cArr = c;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i16 = 0;
                while (i16 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i16])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            i3 = i5;
                            int size = View.MeasureSpec.getSize(i3) + 1934;
                            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20;
                            char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                            byte b2 = (byte) ($$b & 15);
                            byte b3 = (byte) (b2 - 4);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(size, maximumFlingVelocity, cAxisFromString, -1365535612, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls});
                        } else {
                            i3 = i5;
                        }
                        cArr2[i16] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i16++;
                        i5 = i3;
                        bArr = bArr;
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
            byte[] bArr2 = bArr;
            int i17 = i5;
            char[] cArr3 = new char[i13];
            System.arraycopy(cArr, i12, cArr3, i17, i13);
            if (bArr2 != null) {
                char[] cArr4 = new char[i13];
                sVar.e = i17;
                char c2 = 0;
                while (true) {
                    int i18 = sVar.e;
                    if (i18 >= i13) {
                        cArr3 = cArr4;
                        break;
                    }
                    int i19 = ($10 + 41) % 128;
                    $11 = i19;
                    double d2 = 0.0d;
                    if (bArr2[i18] == 1) {
                        int i20 = i19 + 9;
                        $10 = i20 % 128;
                        if (i20 % 2 != 0) {
                            char c3 = cArr3[i18];
                            Object[] objArr3 = new Object[i4];
                            objArr3[1] = Integer.valueOf(c2);
                            objArr3[0] = Integer.valueOf(c3);
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                            if (objE2 == null) {
                                int pressedStateDuration = 1659 - (ViewConfiguration.getPressedStateDuration() >> 16);
                                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 19;
                                char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                byte b4 = (byte) ($$b & 5);
                                byte b5 = (byte) (-b4);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, iKeyCodeFromString, scrollBarFadeDuration, 1956421081, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                            }
                            cArr4[i18] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                            throw null;
                        }
                        Object[] objArr4 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            int i21 = 1659 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                            int i22 = 19 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            char capsMode = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                            byte b10 = (byte) ($$b & 5);
                            byte b11 = (byte) (-b10);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i21, i22, capsMode, 1956421081, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    } else {
                        d2 = 0.0d;
                        Object[] objArr5 = {Integer.valueOf(cArr3[i18]), Integer.valueOf(c2)};
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE4 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = (byte) (b12 - 1);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.getDeadChar(0, 0) + 1621, Color.rgb(0, 0, 0) + 16777234, (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), -1206098790, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{cls, cls});
                        }
                        cArr4[i18] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr6 = {sVar, sVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(422 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 54, (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d2 ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d2 ? 0 : -1)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                    i4 = 2;
                }
            }
            if (i15 > 0) {
                int i23 = $11 + 47;
                $10 = i23 % 128;
                if (i23 % 2 != 0) {
                    char[] cArr5 = new char[i13];
                    i2 = 0;
                    System.arraycopy(cArr3, 0, cArr5, 0, i13);
                    System.arraycopy(cArr5, 1, cArr3, i13 >>> i15, i15);
                    System.arraycopy(cArr5, i15, cArr3, 0, i13 + i15);
                } else {
                    i2 = 0;
                    char[] cArr6 = new char[i13];
                    System.arraycopy(cArr3, 0, cArr6, 0, i13);
                    int i24 = i13 - i15;
                    System.arraycopy(cArr6, 0, cArr3, i24, i15);
                    System.arraycopy(cArr6, i15, cArr3, 0, i24);
                }
            } else {
                i2 = 0;
            }
            if (z) {
                char[] cArr7 = new char[i13];
                sVar.e = i2;
                while (true) {
                    int i25 = sVar.e;
                    if (i25 >= i13) {
                        break;
                    }
                    $10 = ($11 + 97) % 128;
                    cArr7[i25] = cArr3[(i13 - i25) - 1];
                    sVar.e = i25 + 1;
                }
                cArr3 = cArr7;
            }
            if (i14 > 0) {
                sVar.e = 0;
                while (true) {
                    int i26 = sVar.e;
                    if (i26 >= i13) {
                        break;
                    }
                    cArr3[i26] = (char) (cArr3[i26] - iArr[2]);
                    sVar.e = i26 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        public static e valueOf(String str) {
            int i2 = h + 115;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                return (e) Enum.valueOf(e.class, str);
            }
            Enum.valueOf(e.class, str);
            throw null;
        }

        public static e[] values() {
            i = (h + 27) % 128;
            e[] eVarArr = (e[]) a.clone();
            i = (h + 99) % 128;
            return eVarArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.p.$$c
            int r7 = r7 * 4
            int r1 = r7 + 1
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r6 = 108 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L2d
        L16:
            r3 = r2
        L17:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.p.$$e(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        j = 0;
        h = 1;
        f = -7207996428298834942L;
    }

    private p(e eVar, Reader reader, OpeningType openingType, OpeningStatus openingStatus, OpeningResult openingResult) {
        this.e = eVar;
        this.b = reader;
        this.c = openingResult;
        this.a = openingType;
        this.d = openingStatus;
    }

    public static p a(Reader reader, OpeningType openingType, OpeningStatus openingStatus) {
        p pVar = new p(e.d, reader, openingType, openingStatus, null);
        int i = j + 77;
        h = i % 128;
        if (i % 2 != 0) {
            return pVar;
        }
        throw null;
    }

    public static p d(Reader reader, OpeningType openingType) {
        p pVar = new p(e.b, reader, openingType, null, null);
        j = (h + 61) % 128;
        return pVar;
    }

    private static void g(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2 = $11 + 99;
        int i3 = i2 % 128;
        $10 = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (str != null) {
            $11 = (i3 + 45) % 128;
            charArray = str.toCharArray();
            $11 = ($10 + 65) % 128;
        } else {
            charArray = str;
        }
        com.e.b.q qVar = new com.e.b.q();
        char[] cArrA = com.e.b.q.a(f ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(f)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int i10 = 1983 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    int bitsPerPixel = 18 - ImageFormat.getBitsPerPixel(0);
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b = (byte) ($$c[1] - 1);
                    byte b2 = b;
                    String str$$e = $$e(b, b2, b2);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, bitsPerPixel, edgeSlop, 1999382606, false, str$$e, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    int iMyPid = 2079 - (Process.myPid() >> 22);
                    int i11 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20;
                    char cResolveSize = (char) (56878 - View.resolveSize(0, 0));
                    byte b3 = $$c[1];
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iMyPid, i11, cResolveSize, 1600006126, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                $10 = ($11 + 101) % 128;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void i(byte r7, int r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 4
            int r8 = 1 - r8
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r9 = r9 * 2
            int r9 = 99 - r9
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.p.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r9 = r7
            r3 = r8
            r4 = r2
            goto L2f
        L17:
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r2
        L1b:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L2a
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L2a:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r6
        L2f:
            int r7 = r7 + 1
            int r9 = r9 + r3
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.p.i(byte, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{102, 79, -15, 122};
        $$b = 19;
    }

    static void init$1() {
        $$c = new byte[]{2, 1, -97, -52};
        $$d = 26;
    }

    public final Reader b() {
        int i = (h + 67) % 128;
        j = i;
        Reader reader = this.b;
        int i2 = i + 59;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return reader;
        }
        throw null;
    }

    public final OpeningStatus c() {
        int i = (h + 83) % 128;
        j = i;
        OpeningStatus openingStatus = this.d;
        int i2 = i + 43;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return openingStatus;
        }
        throw null;
    }

    public final OpeningResult e() {
        int i = h + 33;
        j = i % 128;
        if (i % 2 == 0) {
            return this.c;
        }
        throw null;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.p.c(int, int):java.lang.Object[]");
    }

    public static p d(Reader reader, OpeningResult openingResult) {
        p pVar = new p(e.e, reader, null, null, openingResult);
        j = (h + 97) % 128;
        return pVar;
    }

    public final OpeningType a() {
        int i = j + 91;
        h = i % 128;
        if (i % 2 != 0) {
            return this.a;
        }
        throw null;
    }

    public final e d() {
        int i = (j + 63) % 128;
        h = i;
        e eVar = this.e;
        j = (i + 93) % 128;
        return eVar;
    }
}
