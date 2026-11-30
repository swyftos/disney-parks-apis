package com.assaabloy.mobilekeys.api.ble.b.a.d.d;

import android.graphics.Color;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.common.tools.ArrayUtils;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import com.e.b.s;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] b;
    private static int e;
    private static int f;
    private final byte[] a;
    private final b c;
    private final int d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final b a;
        public static final b b;
        public static final b c;
        public static final b d;
        public static final b e;
        private static long g;
        private static int h;
        private static final /* synthetic */ b[] i;
        private static int j;
        private static int m;
        private static int n;
        private final byte f;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, short r7, byte r8) {
            /*
                int r7 = r7 + 107
                int r6 = r6 * 4
                int r0 = 1 - r6
                int r8 = r8 + 4
                byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.b.$$a
                byte[] r0 = new byte[r0]
                r2 = 0
                int r6 = 0 - r6
                if (r1 != 0) goto L15
                r3 = r6
                r7 = r8
                r4 = r2
                goto L2a
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r0[r3] = r4
                int r8 = r8 + 1
                int r4 = r3 + 1
                if (r3 != r6) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L25:
                r3 = r1[r8]
                r5 = r8
                r8 = r7
                r7 = r5
            L2a:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.b.$$c(short, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            m = 0;
            n = 1;
            h = 0;
            j = 1;
            b();
            Object[] objArr = new Object[1];
            k("煘瞚ὖ蛠焑鉤푿㞤\ue7d1\u0bab紺", ExpandableListView.getPackedPositionType(0L), objArr);
            a = new b(((String) objArr[0]).intern(), 0, (byte) -128);
            Object[] objArr2 = new Object[1];
            k("뇶鸙鶐玁놿篧嚤싔❤\ue224\ufff5㐕鰿赨攤굔", TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr2);
            d = new b(((String) objArr2[0]).intern(), 1, (byte) 0);
            Object[] objArr3 = new Object[1];
            k("켾殟践ٵ콸蹦䛛뜤妲", ViewConfiguration.getLongPressTimeout() >> 16, objArr3);
            e = new b(((String) objArr3[0]).intern(), 2, (byte) 64);
            Object[] objArr4 = new Object[1];
            k("祒\u0cdf\uef81몞礁\ue93b⒠ீ\uefd6烰跠ﴂ咝ᾡᜤ", Color.red(0), objArr4);
            c = new b(((String) objArr4[0]).intern(), 3, SeosApduFactory.INS_RESPONSE);
            Object[] objArr5 = new Object[1];
            k("跺僗꾝얬趿딿撩瓹᭴\u2cf4췴舳ꀴ", ViewConfiguration.getLongPressTimeout() >> 16, objArr5);
            b = new b(((String) objArr5[0]).intern(), 4, (byte) -32);
            i = d();
            n = (m + 59) % 128;
        }

        private b(String str, int i2, byte b2) {
            super(str, i2);
            this.f = b2;
        }

        static void b() {
            g = -1111923999476104881L;
        }

        private static /* synthetic */ b[] d() {
            int i2 = (j + 35) % 128;
            h = i2;
            b[] bVarArr = {a, d, e, c, b};
            j = (i2 + 13) % 128;
            return bVarArr;
        }

        static /* synthetic */ byte e(b bVar) {
            int i2 = (h + 21) % 128;
            j = i2;
            byte b2 = bVar.f;
            h = (i2 + 95) % 128;
            return b2;
        }

        static void init$0() {
            $$a = new byte[]{11, -103, 88, 68};
            $$b = 34;
        }

        private static void k(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                int i3 = $10 + 17;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(g ^ (-8505602535158831873L), charArray, i2);
            qVar.b = 4;
            while (true) {
                int i4 = qVar.b;
                if (i4 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                $11 = ($10 + 15) % 128;
                int i5 = i4 - 4;
                qVar.e = i5;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(g)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int deadChar = 1982 - KeyEvent.getDeadChar(0, 0);
                        int iAlpha = 19 - Color.alpha(0);
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        byte b2 = (byte) 0;
                        byte b3 = (byte) (b2 + 1);
                        String str$$c = $$c(b2, b3, (byte) (-b3));
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, iAlpha, modifierMetaStateMask, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2079, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 56879), 1600006126, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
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
        }

        public static b valueOf(String str) {
            h = (j + 121) % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            int i2 = h + 91;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                return bVar;
            }
            throw null;
        }

        public static b[] values() {
            j = (h + 27) % 128;
            b[] bVarArr = (b[]) i.clone();
            int i2 = h + 1;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                return bVarArr;
            }
            throw null;
        }

        public static b d(byte b2) {
            b[] bVarArrValues = values();
            int length = bVarArrValues.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = j;
                int i4 = i3 + 33;
                h = i4 % 128;
                if (i4 % 2 != 0) {
                    b bVar = bVarArrValues[i2];
                    if (bVar.f == (b2 & 46)) {
                        return bVar;
                    }
                } else {
                    b bVar2 = bVarArrValues[i2];
                    if (bVar2.f == (b2 & (-32))) {
                        return bVar2;
                    }
                }
                i2++;
                h = (i3 + 1) % 128;
            }
            throw new EnumConstantNotPresentException(b.class, HexUtils.toHex((byte) (b2 & (-32))));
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
    private static java.lang.String $$c(int r5, int r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.$$a
            int r7 = r7 * 2
            int r7 = 4 - r7
            int r6 = r6 * 4
            int r1 = 1 - r6
            int r5 = r5 + 117
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r3 = r0[r7]
        L26:
            int r3 = -r3
            int r5 = r5 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.d.e.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        f = 1;
        b = new char[]{31697, 31657, 31618, 31617, 31617, 31644, 31643, 31673, 31675, 31643, 31638, 31616, 31645, 31666, 31670, 31617, 31620, 31619, 31674, 31667, 31639, 31646, 31674, 31668, 31643, 31617, 31617, 31671, 31667, 31639, 31647, 31645, 31666, 31665, 31637, 31646, 31619, 31641, 31510, 31503, 31481, 31483, 31500, 31500, 31478, 31502, 31502, 31503, 31497, 31502, 31489, 31514, 31501, 31503, 31500, 31503, 31477, 31494, 31490, 31500, 31502, 31490, 31492, 31478, 31503, 31489, 31677, 31590, 31590, 31585, 31584, 31628, 31657, 31675, 31638, 31614};
    }

    public e(b bVar, int i, byte... bArr) throws Throwable {
        if (i > 31) {
            Object[] objArr = new Object[1];
            g(false, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001", new int[]{0, 37, 0, 0}, objArr);
            throw new IllegalArgumentException(((String) objArr[0]).intern());
        }
        this.c = bVar;
        this.d = i;
        this.a = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00fa A[Catch: all -> 0x01e1, TryCatch #0 {all -> 0x01e1, blocks: (B:15:0x0049, B:17:0x005a, B:19:0x0094, B:37:0x00e2, B:39:0x00fa, B:40:0x012b, B:49:0x019c, B:51:0x01ae, B:52:0x01d7, B:43:0x013e, B:45:0x0158, B:46:0x0188), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x013b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0158 A[Catch: all -> 0x01e1, TryCatch #0 {all -> 0x01e1, blocks: (B:15:0x0049, B:17:0x005a, B:19:0x0094, B:37:0x00e2, B:39:0x00fa, B:40:0x012b, B:49:0x019c, B:51:0x01ae, B:52:0x01d7, B:43:0x013e, B:45:0x0158, B:46:0x0188), top: B:82:0x0049 }] */
    private static void g(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        int i2;
        char c;
        Object objE;
        Object objE2;
        int length;
        char[] cArr;
        String str2 = str;
        int i3 = $11 + 61;
        $10 = i3 % 128;
        int i4 = 2;
        Object bytes = str2;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i5 = 0;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        char[] cArr2 = b;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int i14 = $11 + 87;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                length = cArr2.length;
                cArr = new char[length];
            } else {
                length = cArr2.length;
                cArr = new char[length];
            }
            int i15 = 0;
            while (i15 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i15])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE3 == null) {
                        int size = View.MeasureSpec.getSize(i5) + 1934;
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 20;
                        char c2 = (char) (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b2 = (byte) 3;
                        byte b3 = (byte) (b2 - 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(size, packedPositionType, c2, -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    cArr[i15] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i15++;
                    bArr = bArr;
                    i5 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i11];
        System.arraycopy(cArr2, i10, cArr3, 0, i11);
        if (bArr2 != null) {
            char[] cArr4 = new char[i11];
            sVar.e = 0;
            char c3 = 0;
            while (true) {
                int i16 = sVar.e;
                if (i16 >= i11) {
                    break;
                }
                int i17 = $10 + 23;
                $11 = i17 % 128;
                if (i17 % 2 != 0) {
                    c = 1;
                    if (bArr2[i16] == 1) {
                        char c4 = cArr3[i16];
                        Object[] objArr3 = new Object[i4];
                        objArr3[c] = Integer.valueOf(c3);
                        objArr3[0] = Integer.valueOf(c4);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 1;
                            byte b5 = (byte) (b4 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 1659, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 1956421081, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c3)};
                        objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 18 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE).invoke(null, objArr4)).charValue();
                    }
                } else if (bArr2[i16] == 0) {
                    c = 1;
                    char c5 = cArr3[i16];
                    Object[] objArr5 = new Object[i4];
                    objArr5[c] = Integer.valueOf(c3);
                    objArr5[0] = Integer.valueOf(c5);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b12 = (byte) 1;
                        byte b13 = (byte) (b12 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.resolveSize(0, 0) + 1659, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), 1956421081, false, $$c(b12, b13, b13), new Class[]{cls, cls});
                    }
                    cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr5)).charValue();
                } else {
                    Object[] objArr6 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c3)};
                    objE = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE == null) {
                        byte b14 = (byte) 0;
                        byte b15 = b14;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 18 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING)), -1206098790, false, $$c(b14, b15, b15), new Class[]{cls, cls});
                    }
                    cArr4[i16] = ((Character) ((Method) objE).invoke(null, objArr6)).charValue();
                }
                c3 = cArr4[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - (ViewConfiguration.getTouchSlop() >> 8), 55 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (ViewConfiguration.getLongPressTimeout() >> 16), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr7);
                i4 = 2;
            }
            cArr3 = cArr4;
        }
        if (i13 > 0) {
            char[] cArr5 = new char[i11];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i11);
            int i18 = i11 - i13;
            System.arraycopy(cArr5, 0, cArr3, i18, i13);
            System.arraycopy(cArr5, i13, cArr3, 0, i18);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i11];
            sVar.e = i;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i11) {
                    break;
                }
                int i20 = $11 + 109;
                $10 = i20 % 128;
                if (i20 % 2 != 0) {
                    cArr6[i19] = cArr3[(i11 >>> i19) / 0];
                    i2 = i19 << 1;
                } else {
                    cArr6[i19] = cArr3[(i11 - i19) - 1];
                    i2 = i19 + 1;
                }
                sVar.e = i2;
            }
            cArr3 = cArr6;
        }
        if (i12 > 0) {
            sVar.e = 0;
            while (true) {
                int i21 = sVar.e;
                if (i21 >= i11) {
                    break;
                }
                cArr3[i21] = (char) (cArr3[i21] - iArr[2]);
                sVar.e = i21 + 1;
            }
        }
        String str3 = new String(cArr3);
        $10 = ($11 + 57) % 128;
        objArr[0] = str3;
    }

    static void init$0() {
        $$a = new byte[]{17, -25, 102, 56};
        $$b = 148;
    }

    public final byte[] a() {
        e = (f + 55) % 128;
        byte[] bArrCopy = ArrayUtils.copy(this.a);
        f = (e + 113) % 128;
        return bArrCopy;
    }

    public final byte[] b() {
        byte[] bArr;
        int length;
        int i = f + 13;
        e = i % 128;
        int i2 = 0;
        if (i % 2 != 0) {
            bArr = new byte[this.a.length / 0];
            bArr[0] = (byte) (b.e(this.c) | this.d);
            length = 0 - this.a.length;
            i2 = 1;
        } else {
            bArr = new byte[this.a.length + 1];
            bArr[0] = (byte) (b.e(this.c) | this.d);
            length = this.a.length;
        }
        int i3 = 1;
        while (i2 < length) {
            f = (e + 81) % 128;
            bArr[i3] = this.a[i2];
            i2++;
            i3++;
        }
        return bArr;
    }

    public final int c() {
        int i = e + 51;
        int i2 = i % 128;
        f = i2;
        int i3 = i % 2;
        int i4 = this.d;
        if (i3 == 0) {
            int i5 = 29 / 0;
        }
        e = (i2 + 115) % 128;
        return i4;
    }

    public final b d() {
        int i = f;
        b bVar = this.c;
        int i2 = i + 97;
        e = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 88 / 0;
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public final boolean e() {
        int i = e + 37;
        f = i % 128;
        if (i % 2 == 0) {
            int i2 = 79 / 0;
            if (this.c == b.b) {
                if (this.d == 1) {
                    return true;
                }
            }
        } else if (this.c == b.b) {
            if (this.d == 1) {
                return true;
            }
        }
        int i3 = f + 93;
        e = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.d == eVar.d) {
            e = (f + 23) % 128;
            if (Arrays.equals(this.a, eVar.a) && this.c == eVar.c) {
                e = (f + 29) % 128;
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        b bVar = this.c;
        int iHashCode2 = 0;
        if (bVar != null) {
            e = (f + 69) % 128;
            iHashCode = bVar.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.d) * 31;
        byte[] bArr = this.a;
        if (bArr != null) {
            iHashCode2 = Arrays.hashCode(bArr);
        } else {
            f = (e + 27) % 128;
        }
        return i + iHashCode2;
    }

    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        g(true, "\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000", new int[]{37, 29, 149, 0}, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(this.c);
        Object[] objArr2 = new Object[1];
        g(false, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000", new int[]{66, 10, 37, 6}, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(this.d);
        sb.append(']');
        String string = sb.toString();
        int i = e + 55;
        f = i % 128;
        if (i % 2 == 0) {
            int i2 = 22 / 0;
        }
        return string;
    }
}
