package com.assaabloy.seos.access.domain;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import com.e.b.s;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

/* JADX INFO: loaded from: classes13.dex */
public final class Oid extends WritableSeosObjectBase {
    private static final int MAX_OID_DATA_SIZE = 30;
    private final State state;
    private final Type type;
    static final SeosTag ENABLED_OID_TAG = new SeosTag(6);
    static final SeosTag RELATIVEOID_TAG = new SeosTag(13);
    static final SeosTag DISABLED_OID_TAG = new SeosTag(214);
    static final SeosTag ENABLED_ONE_TIME_OID_TAG = new SeosTag(209);

    public static class Parser implements Parsable<Oid> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] b;
        private static long c;
        private static int d;
        private static int e;

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, byte r7, int r8) {
            /*
                int r6 = r6 * 4
                int r6 = r6 + 4
                byte[] r0 = com.assaabloy.seos.access.domain.Oid.Parser.$$a
                int r7 = 120 - r7
                int r8 = r8 * 4
                int r1 = 1 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r7
                r7 = r6
                goto L2d
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r3 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r3
                r3 = r0
                r0 = r5
            L2d:
                int r6 = r6 + r0
                int r7 = r7 + 1
                r0 = r7
                r7 = r6
                r6 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.Oid.Parser.$$c(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            d = 0;
            e = 1;
            b = new char[]{31667, 31601, 31603, 31607, 31601, 31603, 31606, 31608, 31628, 31659, 31675, 31677, 31633, 31662, 31674, 31675, 31677, 31617, 31646, 31638, 31609, 31615, 31606, 31634, 31646, 31585, 31609, 31608, 31614, 31607, 31631, 31607, 31643, 31646, 31607, 31606, 31606, 31600, 31682, 31652, 31682, 31666, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31669, 31672, 31675, 31652, 31673, 31664, 31687, 31672, 31638, 31644, 31616, 31643, 31641, 31655, 31695, 31670, 31693, 31673, 31646, 31643, 31689, 31616, 31644, 31638, 31666, 31682, 31652, 31635, 31643, 31646, 31653, 31664, 31673, 31652, 31695, 31693, 31670, 31695, 31655, 31641, 31643, 31616, 31644, 31638, 31672, 31687, 31672, 31669, 31695, 31655, 31641, 31613, 31465, 31471, 31461, 31483, 31461, 31466, 31465, 31463, 31465, 31482, 31486, 31469, 31469, 31659, 31554, 31554, 31571, 31599, 31582, 31580, 31582, 31583, 31578, 31568, 31607, 31589, 31558, 31591, 31593, 31561, 31553, 31556, 31561, 31558, 31553, 31584, 31585, 31582, 31556, 31560, 31555, 31553, 31583, 31661, 31558, 31556, 31555, 31541, 31684, 31641, 31641, 31639, 31643, 31642, 31645, 31622, 31619, 31662, 31633, 31680, 31639, 31641, 31643, 31616, 31644, 31638, 31673, 31672, 31641, 31646, 31617, 31644, 31641, 31617, 31649, 31679, 31646, 31677, 31664, 31662, 31640, 31642, 31639, 31642, 31620, 31619, 31643, 31689, 31618, 31641, 31645, 31622, 31617, 31656, 31661, 31622, 31644, 31651, 31674, 31596, 31594, 31586, 31590, 31591, 31591, 31598, 31571, 31595, 31604, 31604, 31596, 31594, 31593, 31595, 31593, 31593, 31590, 31684, 31638, 31634, 31642, 31644, 31639, 31637, 31643, 31643, 31671, 31648, 31644, 31636, 31644, 31619, 31645, 31646, 31622, 31651, 31672, 31636, 31643, 31619, 31649, 31667, 31670, 31682, 31684, 31694, 31652, 31643, 31619, 31646, 31639};
            c = -1917861141945710180L;
        }

        Parser() {
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d6 A[PHI: r15
  0x00d6: PHI (r15v1 char) = (r15v0 char), (r15v6 char) binds: [B:29:0x00d4, B:25:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00f4 A[Catch: all -> 0x01eb, TryCatch #0 {all -> 0x01eb, blocks: (B:10:0x0049, B:12:0x005a, B:14:0x008a, B:37:0x013e, B:39:0x0158, B:40:0x018d, B:43:0x01a1, B:45:0x01b4, B:46:0x01e1, B:31:0x00dc, B:33:0x00f4, B:34:0x0123), top: B:70:0x0049 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0158 A[Catch: all -> 0x01eb, TryCatch #0 {all -> 0x01eb, blocks: (B:10:0x0049, B:12:0x005a, B:14:0x008a, B:37:0x013e, B:39:0x0158, B:40:0x018d, B:43:0x01a1, B:45:0x01b4, B:46:0x01e1, B:31:0x00dc, B:33:0x00f4, B:34:0x0123), top: B:70:0x0049 }] */
        private static void a(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
            int i;
            char c2;
            long j;
            Object objE;
            Object objE2;
            String str2 = str;
            $10 = ($11 + 11) % 128;
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i2 = 0;
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = 2;
            int i10 = iArr[2];
            int i11 = iArr[3];
            char[] cArr = b;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                $11 = ($10 + 7) % 128;
                int i12 = 0;
                while (i12 < length) {
                    int i13 = i5;
                    $10 = ($11 + 3) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i12])};
                        Object objE3 = e.e(150973853);
                        if (objE3 == null) {
                            int defaultSize = View.getDefaultSize(i2, i2) + 1934;
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 20;
                            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(i2, i2);
                            byte b2 = (byte) i2;
                            byte b3 = b2;
                            objE3 = e.a(defaultSize, keyRepeatTimeout, cMakeMeasureSpec, -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr2[i12] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                        i12++;
                        i5 = i13;
                        bArr = bArr;
                        i2 = 0;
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
            int i14 = i5;
            char[] cArr3 = new char[i4];
            System.arraycopy(cArr, i3, cArr3, 0, i4);
            if (bArr2 != null) {
                char[] cArr4 = new char[i4];
                sVar.e = 0;
                char c3 = 0;
                while (true) {
                    int i15 = sVar.e;
                    if (i15 >= i4) {
                        break;
                    }
                    int i16 = $11 + 103;
                    $10 = i16 % 128;
                    if (i16 % 2 != 0) {
                        c2 = 1;
                        if (bArr2[i15] == 1) {
                            char c4 = cArr3[i15];
                            j = 0;
                            Object[] objArr3 = new Object[i14];
                            objArr3[c2] = Integer.valueOf(c3);
                            objArr3[0] = Integer.valueOf(c4);
                            objE = e.e(-755456832);
                            if (objE == null) {
                                byte b4 = (byte) 0;
                                byte b5 = (byte) (b4 + 2);
                                objE = e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1658, 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) View.combineMeasuredStates(0, 0), 1956421081, false, $$c(b4, b5, (byte) (b5 - 2)), new Class[]{cls, cls});
                            }
                            cArr4[i15] = ((Character) ((Method) objE).invoke(null, objArr3)).charValue();
                            $10 = ($11 + 27) % 128;
                        } else {
                            j = 0;
                            Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c3)};
                            objE2 = e.e(511204739);
                            if (objE2 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = (byte) (b10 + 3);
                                objE2 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1622, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), -1206098790, false, $$c(b10, b11, (byte) (b11 - 3)), new Class[]{cls, cls});
                            }
                            cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr4)).charValue();
                        }
                    } else {
                        c2 = 1;
                        if (bArr2[i15] == 1) {
                            char c5 = cArr3[i15];
                            j = 0;
                            Object[] objArr5 = new Object[i14];
                            objArr5[c2] = Integer.valueOf(c3);
                            objArr5[0] = Integer.valueOf(c5);
                            objE = e.e(-755456832);
                            if (objE == null) {
                                byte b12 = (byte) 0;
                                byte b13 = (byte) (b12 + 2);
                                objE = e.a((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1658, 19 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) View.combineMeasuredStates(0, 0), 1956421081, false, $$c(b12, b13, (byte) (b13 - 2)), new Class[]{cls, cls});
                            }
                            cArr4[i15] = ((Character) ((Method) objE).invoke(null, objArr5)).charValue();
                            $10 = ($11 + 27) % 128;
                        } else {
                            j = 0;
                            Object[] objArr6 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c3)};
                            objE2 = e.e(511204739);
                            if (objE2 == null) {
                                byte b14 = (byte) 0;
                                byte b15 = (byte) (b14 + 3);
                                objE2 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1622, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 18, (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1), -1206098790, false, $$c(b14, b15, (byte) (b15 - 3)), new Class[]{cls, cls});
                            }
                            cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr6)).charValue();
                        }
                    }
                    c3 = cArr4[sVar.e];
                    Object[] objArr7 = {sVar, sVar};
                    Object objE4 = e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = e.a(420 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'), (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)) + 55, (char) ((Process.getThreadPriority(0) + 20) >> 6), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr7);
                    i14 = 2;
                }
                cArr3 = cArr4;
            }
            if (i11 > 0) {
                char[] cArr5 = new char[i4];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i4);
                int i17 = i4 - i11;
                System.arraycopy(cArr5, 0, cArr3, i17, i11);
                System.arraycopy(cArr5, i11, cArr3, 0, i17);
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr6 = new char[i4];
                sVar.e = i;
                while (true) {
                    int i18 = sVar.e;
                    if (i18 >= i4) {
                        break;
                    }
                    cArr6[i18] = cArr3[(i4 - i18) - 1];
                    sVar.e = i18 + 1;
                }
                cArr3 = cArr6;
            }
            if (i10 > 0) {
                sVar.e = 0;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i4) {
                        break;
                    }
                    cArr3[i19] = (char) (cArr3[i19] - iArr[2]);
                    sVar.e = i19 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v3 */
        public static Object[] c(Context context, int i, int i2) {
            int i3 = 1;
            if (context == null) {
                int[] iArr = new int[1];
                Object[] objArr = {new int[]{i}, new int[]{i}, null, iArr};
                int i4 = ~i;
                int i5 = (-1328965368) + ((719307615 | i4) * (-369)) + (((~((-143410006) | i4)) | 584303439) * (-369)) + (((~(i4 | (-135004177))) | (~(143410005 | i)) | 575897610) * 369);
                int i10 = -(-(i5 * (-167)));
                int i11 = ~i5;
                int i12 = ~(i11 | ((-1) ^ i11));
                int i13 = ~i5;
                int i14 = ~(i13 | i);
                int i15 = -(-(((i12 & i14) | (i12 ^ i14)) * 336));
                int i16 = ((i10 | i15) << 1) - (i10 ^ i15);
                int i17 = ~i5;
                int i18 = ~i;
                int i19 = i16 + (((i17 & i18) | (i17 ^ i18)) * (-168));
                int i20 = ~(~i);
                int i21 = ((i20 & i13) | (i13 ^ i20)) * 168;
                int i22 = i2 + (i19 ^ i21) + ((i21 & i19) << 1);
                int i23 = i22 ^ (i22 << 13);
                int i24 = i23 >>> 17;
                int i25 = ((~i23) & i24) | ((~i24) & i23);
                int i26 = i25 << 5;
                iArr[0] = ((~i25) & i26) | ((~i26) & i25);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                a(new int[]{0, 38, 27, 0}, true, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                Object[] objArr4 = new Object[1];
                a(new int[]{38, 31, 0, 13}, true, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001", objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    Object[] objArr6 = new Object[1];
                    a(new int[]{0, 38, 27, 0}, true, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    a(new int[]{69, 31, 0, 10}, false, "\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000", objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        Object[] objArr9 = new Object[1];
                        a(new int[]{0, 38, 27, 0}, true, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001", objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            int i27 = -(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            int i28 = ((i27 | 1) << 1) - (i27 ^ 1);
                            Object[] objArr10 = new Object[1];
                            f("⨸բ⩙⡯\uf72f궍笃\uf358鿛\ue7e4붻䚘䅃鵶栽蠶ૹ䬋횓폠ﱋڞ鴕┮ꇡ밅䭻", i28, objArr10);
                            Class<?> cls = Class.forName((String) objArr10[0]);
                            Object[] objArr11 = new Object[1];
                            f("එ\ued4b\u0df6쁍虿\udccd釷ᦎ롼࿇쳴갣曮畕ᥞ拗ⵛꌭꟀ㥟\udbd3", 0 - (~(ViewConfiguration.getScrollDefaultDelay() >> 16)), objArr11);
                            Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                f("⨸բ⩙⡯\uf72f궍笃\uf358鿛\ue7e4붻䚘䅃鵶栽蠶ૹ䬋횓폠ﱋڞ鴕┮ꇡ밅䭻", 0 - (~(-(-Color.red(0)))), objArr12);
                                Class<?> cls2 = Class.forName((String) objArr12[0]);
                                int i29 = -Color.green(0);
                                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                                int i30 = (i29 * (-344)) - 344;
                                int i31 = ~i29;
                                int i32 = ~((i31 ^ (-2)) | (i31 & (-2)));
                                int i33 = ~i29;
                                int i34 = ~((i33 ^ iFreeMemory) | (i33 & iFreeMemory));
                                int i35 = -(-(((i32 ^ i34) | (i34 & i32)) * 345));
                                int i36 = ((i30 | i35) << 1) - (i35 ^ i30);
                                int i37 = ~iFreeMemory;
                                int i38 = ~((i37 & i31) | (i31 ^ i37));
                                int i39 = ~(i29 | (-2));
                                int i40 = -(-(((i38 ^ i39) | (i39 & i38)) * 345));
                                int i41 = (i36 ^ i40) + ((i40 & i36) << 1);
                                int i42 = (i31 ^ (-2)) | (i31 & (-2));
                                int i43 = (i41 - (~((~((i42 & iFreeMemory) | (i42 ^ iFreeMemory))) * 345))) - 1;
                                Object[] objArr13 = new Object[1];
                                f("\u2fe5䛟⾂毙俆ᕴ츻䙂騈ꑓՍ\uf3ef䒚\udec1탤㴛༬ࢽ", i43, objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    int i44 = -(ViewConfiguration.getPressedStateDuration() >> 16);
                                    int i45 = ~i44;
                                    int i46 = i45 | (-2);
                                    int i47 = ~i;
                                    int i48 = ~((i46 & i47) | (i46 ^ i47));
                                    int i49 = (i45 & 1) | (i45 ^ 1);
                                    int i50 = ~((i49 & i) | (i49 ^ i));
                                    int i51 = (i50 & i48) | (i48 ^ i50);
                                    int i52 = (-2) | i44;
                                    int i53 = ~((i52 & i) | (i52 ^ i));
                                    int i54 = ((i44 * (-1529)) - 764) + (((i51 & i53) | (i51 ^ i53)) * 765);
                                    int i55 = ~i44;
                                    int i56 = ~((i55 ^ (-2)) | (i55 & (-2)));
                                    int i57 = ~(i55 | i47);
                                    int i58 = ((i56 ^ i57) | (i56 & i57)) * 1530;
                                    int i59 = (i54 & i58) + (i54 | i58);
                                    int i60 = ~((i55 ^ i) | (i55 & i));
                                    int i61 = ((-2) ^ i47) | ((-2) & i47);
                                    int i62 = (i59 - (~(((~((i44 & i61) | (i61 ^ i44))) | i60) * 765))) - 1;
                                    Object[] objArr15 = new Object[1];
                                    f("\ue058灂\ue039嵏舆\ud8a4݀輛喻鋄좒㫛謣\ue856ᴔ\uf475삙㸫ꎺ꾣㘘玼\ue87c奉殅줾㹍ᓄꅷẌ䓧칐ᛢ吔襙秘䱊", i62, objArr15);
                                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                                    Object[] objArr16 = new Object[1];
                                    a(new int[]{100, 14, 179, 14}, false, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001", objArr16);
                                    Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    a(new int[]{114, Oid.MAX_OID_DATA_SIZE, 72, 0}, true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001", objArr17);
                                    Class<?> cls4 = Class.forName((String) objArr17[0]);
                                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                                    int i63 = -2;
                                    int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
                                    int i64 = iResolveSizeAndState * 677;
                                    int i65 = (i64 & (-675)) + (i64 | (-675));
                                    int i66 = ((iResolveSizeAndState ^ iElapsedRealtime) | (iResolveSizeAndState & iElapsedRealtime) | (-2)) * (-676);
                                    int i67 = (i65 & i66) + (i66 | i65);
                                    int i68 = ~((-2) | iResolveSizeAndState);
                                    int i69 = ~iElapsedRealtime;
                                    int i70 = ~((i69 ^ iResolveSizeAndState) | (i69 & iResolveSizeAndState));
                                    int i71 = i67 + (((i68 ^ i70) | (i68 & i70)) * 676);
                                    int i72 = ~iResolveSizeAndState;
                                    int i73 = ~((i72 & (-2)) | (i72 ^ (-2)));
                                    int i74 = ~iElapsedRealtime;
                                    int i75 = i73 | (~(((-2) ^ i74) | (i74 & (-2))));
                                    int i76 = (iResolveSizeAndState & 1) | (iResolveSizeAndState ^ 1);
                                    int i77 = ~((i76 & iElapsedRealtime) | (i76 ^ iElapsedRealtime));
                                    Object[] objArr18 = new Object[1];
                                    f("莍疠菾墪쭺釛Ჾ铹㙠霻臼ⅹ\ue8f0\ueda8", i71 + (((i77 & i75) | (i75 ^ i77)) * 676), objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i78 = 0;
                                    while (i78 < length) {
                                        Object obj = objArr19[i78];
                                        int i79 = i63;
                                        Object[] objArr20 = new Object[i3];
                                        a(new int[]{144, 5, 130, 0}, i3, "\u0001\u0001\u0001\u0001\u0000", objArr20);
                                        try {
                                            Object[] objArr21 = {(String) objArr20[0]};
                                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                                            int i80 = ~iKeyCodeFromString;
                                            int i81 = i3;
                                            int i82 = i | 1;
                                            Object[] objArr22 = objArr19;
                                            int i83 = (iKeyCodeFromString * (-519)) + 521 + (((~i82) | (~((i80 ^ (-2)) | (i80 & (-2)) | i47))) * 520);
                                            int i84 = ~i61;
                                            int i85 = ~(iKeyCodeFromString | i);
                                            int i86 = -(-(((i84 ^ i85) | (i84 & i85)) * (-1040)));
                                            int i87 = (i83 ^ i86) + ((i86 & i83) << 1);
                                            int i88 = (~((~iKeyCodeFromString) | i47)) | (~((i79 ^ iKeyCodeFromString) | (i79 & iKeyCodeFromString)));
                                            int i89 = ~((iKeyCodeFromString & i) | (iKeyCodeFromString ^ i));
                                            int i90 = i87 + (((i88 & i89) | (i88 ^ i89)) * 520);
                                            Object[] objArr23 = new Object[i81];
                                            f("๎专ฤ挑ﺕꐥ첏䓇믬겏됒\uf159攣혚憒㾺⺓:\udf2c搧\ud80c䷴铽銕薗\uf77e䋓\udf03你⃑㡈֟\uf8ee橁\uf5f9눓ꉍ鞤ꍬ\uf874濛", i90, objArr23);
                                            Class<?> cls5 = Class.forName((String) objArr23[0]);
                                            Object[] objArr24 = new Object[1];
                                            a(new int[]{149, 11, 3, 2}, true, "\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001", objArr24);
                                            Object objInvoke3 = cls5.getMethod((String) objArr24[0], String.class).invoke(null, objArr21);
                                            try {
                                                int i91 = length;
                                                Object[] objArr25 = new Object[1];
                                                a(new int[]{160, 28, 0, 0}, false, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001", objArr25);
                                                Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                int i92 = i78;
                                                Object[] objArr26 = new Object[1];
                                                a(new int[]{188, 11, 0, 4}, false, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", objArr26);
                                                try {
                                                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                    Object[] objArr28 = new Object[1];
                                                    f("๎专ฤ挑ﺕꐥ첏䓇믬겏됒\uf159攣혚憒㾺⺓:\udf2c搧\ud80c䷴铽銕薗\uf77e䋓\udf03你⃑㡈֟\uf8ee橁\uf5f9눓ꉍ鞤ꍬ\uf874濛", -TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), objArr28);
                                                    Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                    Object[] objArr29 = new Object[1];
                                                    a(new int[]{199, 19, 48, 0}, true, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", objArr29);
                                                    Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                    int i93 = 0;
                                                    while (i93 < 2) {
                                                        Object obj2 = objArr3[i93];
                                                        try {
                                                            Object[] objArr30 = new Object[1];
                                                            a(new int[]{218, 34, 0, 5}, false, "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001", objArr30);
                                                            Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                            Object[] objArr31 = new Object[1];
                                                            f("\u2439೭\u245e⇫\uf086ꨴ䈉쩳釀\uee60먌翙佂铢澲녽ҭ䋚턎\ueab6\uf260༐骡\u1c39꿵떓䳚", -ImageFormat.getBitsPerPixel(0), objArr31);
                                                            if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                Object[] objArr32 = {new int[]{i}, new int[]{(~(i & 1)) & i82}, null, new int[1]};
                                                                int iMyPid = Process.myPid();
                                                                int i94 = ~iMyPid;
                                                                int i95 = 516439868 + (((~(639483511 | i94)) | 88229933) * (-328)) + ((iMyPid | 88229933) * 164) + (((~(iMyPid | (-639483512))) | 67110949 | (~(i94 | 660602495))) * 164);
                                                                int i96 = (((i95 | 16) << 1) - (i95 ^ 16)) + i2;
                                                                int i97 = i96 ^ (i96 << 13);
                                                                int i98 = i97 >>> 17;
                                                                int i99 = ((~i97) & i98) | ((~i98) & i97);
                                                                ((int[]) objArr32[3])[0] = i99 ^ (i99 << 5);
                                                                return objArr32;
                                                            }
                                                            int i100 = (i93 ^ (-52)) + ((i93 & (-52)) << 1);
                                                            i93 = (i100 ^ 53) + ((i100 & 53) << 1);
                                                        } catch (Throwable th2) {
                                                            Throwable cause = th2.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                    i78 = (i92 & 1) + (i92 | 1);
                                                    i63 = i79;
                                                    objArr19 = objArr22;
                                                    length = i91;
                                                    i3 = 1;
                                                } catch (Throwable th3) {
                                                    Throwable cause2 = th3.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th3;
                                                }
                                            } catch (Throwable th4) {
                                                Throwable cause3 = th4.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th4;
                                            }
                                        } catch (Throwable th5) {
                                            Throwable cause4 = th5.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th5;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    Throwable cause5 = th6.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                Throwable cause6 = th7.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            Throwable cause7 = th8.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        Throwable cause8 = th9.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th9;
                    }
                } catch (Throwable th10) {
                    Throwable cause9 = th10.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th10;
                }
            } catch (Throwable unused) {
            }
            int[] iArr2 = new int[1];
            Object[] objArr33 = {new int[]{i}, new int[]{i}, null, iArr2};
            int i101 = ~i;
            int i102 = 1901880656 + (((~((-137744593) | i101)) | (~((-589968853) | i))) * 217) + (((~(i | (-137744593))) | 2101456) * 217) + (((~((-589968853) | i101)) | 137744592) * 217);
            int i103 = (i102 << 1) - i102;
            int i104 = ~i103;
            int i105 = ~i2;
            int i106 = ~((i104 & i105) | (i104 ^ i105));
            int i107 = (i101 ^ i103) | (i101 & i103);
            int i108 = (((i103 * 829) + (i2 * 829)) - (~((i106 | (~((i107 & i2) | (i107 ^ i2)))) * (-828)))) - 1;
            int i109 = (i103 & i2) | (i103 ^ i2);
            int i110 = (i108 - (~(-(-(((i109 ^ i101) | (i101 & i109)) * (-828)))))) - 1;
            int i111 = -(-((~i109) * 828));
            int i112 = (i110 & i111) + (i111 | i110);
            int i113 = (i112 << 13) ^ i112;
            int i114 = i113 >>> 17;
            int i115 = (i113 | i114) & (~(i113 & i114));
            int i116 = i115 << 5;
            iArr2[0] = ((~i115) & i116) | ((~i116) & i115);
            return objArr33;
        }

        private static void f(String str, int i, Object[] objArr) throws Throwable {
            $11 = ($10 + 101) % 128;
            char[] charArray = str != null ? str.toCharArray() : str;
            q qVar = new q();
            char[] cArrA = q.a(c ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            while (true) {
                int i2 = qVar.b;
                if (i2 >= cArrA.length) {
                    String str2 = new String(cArrA, 4, cArrA.length - 4);
                    $11 = ($10 + 39) % 128;
                    objArr[0] = str2;
                    return;
                }
                int i3 = i2 - 4;
                qVar.e = i3;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(c)};
                    Object objE = e.e(-783806121);
                    if (objE == null) {
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1982;
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                        char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING));
                        byte b2 = (byte) 0;
                        String str$$c = $$c(b2, (byte) (b2 | 12), b2);
                        Class cls = Long.TYPE;
                        objE = e.a(iIndexOf, iNormalizeMetaState, cAxisFromString, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = e.e(-113631497);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        objE2 = e.a((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2079, 20 - Color.blue(0), (char) (56878 - (ViewConfiguration.getScrollBarSize() >> 8)), 1600006126, false, $$c(b3, (byte) (b3 | 13), b3), new Class[]{Object.class, Object.class});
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

        static void init$0() {
            $$a = new byte[]{70, -21, -62, -77};
            $$b = 114;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            e = (d + 7) % 128;
            if (seosTag.equals(Oid.DISABLED_OID_TAG) || seosTag.equals(Oid.ENABLED_OID_TAG)) {
                return true;
            }
            int i = e + 39;
            d = i % 128;
            if (i % 2 == 0) {
                return seosTag.equals(Oid.ENABLED_ONE_TIME_OID_TAG);
            }
            seosTag.equals(Oid.ENABLED_ONE_TIME_OID_TAG);
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            e = (d + 89) % 128;
            Oid oid = parse(seosTag, seosTag2, bArr);
            int i = d + 35;
            e = i % 128;
            if (i % 2 != 0) {
                return oid;
            }
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public Oid parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            d = (e + 65) % 128;
            if (seosTag.equals(Oid.ENABLED_OID_TAG)) {
                return new Oid(bArr);
            }
            if (seosTag.equals(Oid.DISABLED_OID_TAG)) {
                Oid oid = new Oid(Type.FULL, bArr, State.DISABLED);
                e = (d + 61) % 128;
                return oid;
            }
            if (seosTag.equals(Oid.ENABLED_ONE_TIME_OID_TAG)) {
                return new Oid(Type.FULL, bArr, State.ENABLED_ONE_USE);
            }
            StringBuilder sb = new StringBuilder("Oid.Parser can't handle tag: ");
            sb.append(seosTag.toHexString());
            throw new IllegalStateException(sb.toString());
        }
    }

    public enum State {
        ENABLED(Oid.ENABLED_OID_TAG),
        ENABLED_ONE_USE(Oid.ENABLED_ONE_TIME_OID_TAG),
        DISABLED(Oid.DISABLED_OID_TAG);

        private final SeosTag seosTag;

        State(SeosTag seosTag) {
            this.seosTag = seosTag;
        }

        final SeosTag seosTag() {
            return this.seosTag;
        }
    }

    public enum Type {
        FULL(Oid.ENABLED_OID_TAG),
        RELATIVE(Oid.RELATIVEOID_TAG);

        private final SeosTag seosTag;

        Type(SeosTag seosTag) {
            this.seosTag = seosTag;
        }

        final SeosTag seosTag() {
            return this.seosTag;
        }
    }

    public Oid(byte[] bArr) {
        this(Type.FULL, bArr);
        DataValidator.length(bArr, 0, MAX_OID_DATA_SIZE, "derEncodedValue");
    }

    public static Oid copyOf(Oid oid) {
        return new Oid(oid.type, Arrays.copyOf(oid.seosData(), oid.seosData().length));
    }

    public static Oid fromDotNotation(String str) {
        try {
            return (Oid) new SeosInputStream(new ASN1ObjectIdentifier(str).getEncoded("DER")).readObject();
        } catch (IOException e) {
            throw new SeosException("Failed to parse OID dot notation", e);
        }
    }

    public static Oid stateAwareOid(Oid oid) {
        return oid.type == Type.RELATIVE ? copyOf(oid) : new Oid(oid.state, oid.seosData());
    }

    public final boolean active() {
        State state = this.state;
        return state == State.ENABLED || state == State.ENABLED_ONE_USE;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        return super.amrObjectPriority();
    }

    public final String dataAsHex() {
        return HexUtils.toHex(seosData());
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public final State oidState() {
        return this.state;
    }

    public final Type oidType() {
        return this.type;
    }

    public final boolean relative() {
        return seosTag().tag() == RELATIVEOID_TAG.tag();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        return super.seosData();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        return super.seosTag();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ byte[] tlvEncode() {
        return super.tlvEncode();
    }

    public final String toDotNotation() {
        return ASN1ObjectIdentifier.getInstance(tlvEncode()).getId();
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final String toString() {
        StringBuilder sb = new StringBuilder("Oid{type=");
        sb.append(this.type);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", value=");
        sb.append(HexUtils.toHex(seosData()));
        sb.append('}');
        return sb.toString();
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ boolean writeEmpty() {
        return super.writeEmpty();
    }

    public Oid(Type type, byte[] bArr) {
        this(type, bArr, State.ENABLED);
    }

    Oid(Type type, byte[] bArr, State state) {
        super(type.seosTag(), bArr, true, AmrObjectPriority.OID_PRIORITY);
        this.type = type;
        this.state = state;
    }

    private Oid(State state, byte[] bArr) {
        super(state.seosTag(), bArr, true, AmrObjectPriority.OID_PRIORITY);
        this.type = Type.FULL;
        this.state = state;
    }
}
