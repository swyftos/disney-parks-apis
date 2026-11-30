package com.assaabloy.mobilekeys.api.internal.n;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.ble.b.a.g;
import com.assaabloy.mobilekeys.api.ble.b.a.j;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.b;
import com.assaabloy.mobilekeys.api.internal.statistics.h;
import com.assaabloy.mobilekeys.api.internal.statistics.z;
import com.assaabloy.mobilekeys.api.session.ReaderSession;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.c.j.m;
import com.e.b.i;
import com.e.b.s;
import java.io.Closeable;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ue.a;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements g, j, Closeable {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int f;
    private static char[] h;
    private static char[] i;
    private static int k;
    private static boolean l;
    private static boolean n;
    private static int o;

    @Nullable
    private ReaderSession a;

    @NotNull
    private final MobileKeys b;

    @Nullable
    private a c;

    @NotNull
    private final Log4KeysLogger d;

    @NotNull
    private final b e;
    private boolean g;

    @NotNull
    private final com.assaabloy.seos.c.e.e j;

    public static final class c {

        @NotNull
        public final StatusWord a;

        @NotNull
        public final byte[] d;

        public c(@NotNull byte[] bArr, @NotNull StatusWord statusWord) {
            Intrinsics.checkNotNullParameter(bArr, "");
            Intrinsics.checkNotNullParameter(statusWord, "");
            this.d = bArr;
            this.a = statusWord;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(byte r6, short r7, short r8) {
        /*
            int r8 = r8 * 3
            int r0 = r8 + 1
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r7 = 120 - r7
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.n.e.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L2a:
            int r6 = r6 + r3
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.n.e.$$e(byte, short, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        o = 0;
        k = 1;
        h = new char[]{31657, 31563, 31540, 31540, 31543, 31551, 31549, 31540, 31570, 31568, 31544, 31546, 31548, 31559, 31613, 31687, 31662, 31662, 31671, 31675, 31643, 31638, 31642, 31638, 31666, 31689, 31660, 31642, 31617, 31673, 31673, 31644, 31644, 31619, 31646, 31644, 31689, 31631, 31585, 31590, 31588, 31584, 31646, 31622, 31597, 31619, 31620, 31588, 31589, 31598, 31592, 31646, 31660, 31620, 31622, 31624, 31638, 31645, 31589, 31594, 31593, 31587, 31587, 31589, 31627, 31657, 31625, 31576, 31700, 31684, 31673, 31617, 31642, 31660, 31689, 31666, 31638, 31646, 31674, 31671, 31643, 31668, 31674, 31617, 31646, 31671, 31702, 31652, 31628, 31677, 31709, 31695, 31670, 31669, 31680, 31666, 31638, 31642, 31638, 31643, 31618, 31643, 31668, 31668, 31646, 31646, 31616, 31675, 31674, 31643, 31636, 31640, 31640, 31660, 31660, 31638, 31642, 31639, 31641, 31673, 31682, 31670, 31669, 31680, 31682, 31668, 31698, 31668, 31639, 31610, 31608, 31610, 31615, 31608, 31624, 31630, 31607, 31600, 31630, 31631, 31623, 31628, 31605, 31606, 31611, 31682, 31666, 31666, 31646, 31645, 31636, 31642, 31618, 31646, 31644, 31646, 31677, 31702, 31667, 31635, 31637, 31642, 31640, 31636, 31666, 31674, 31617, 31671, 31671, 31647, 31642, 31641, 31671, 31673, 31643, 31635, 31634, 31636, 31643, 31673, 31680, 31672, 31674, 31676, 31690, 31673, 31644, 31644, 31619, 31646, 31644, 31646, 31632, 31635, 31617, 31617, 31646, 31643};
        i = new char[]{10276, 10261, 10281, 10264, 10437, 10357, 10244, 10363, 10362, 10248, 10255, 10252, 10353, 10249, 10275, 10267, 10358, 10359, 10287, 10361, 10250, 10266, 10445, 10444, 10254, 10364, 10360, 10352, 10253, 10274, 10295};
        f = 359803109;
        n = true;
        l = true;
    }

    public e(@NotNull MobileKeys mobileKeys, @NotNull b bVar) throws Throwable {
        Intrinsics.checkNotNullParameter(mobileKeys, "");
        Intrinsics.checkNotNullParameter(bVar, "");
        this.b = mobileKeys;
        this.e = bVar;
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 43 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (4769 - TextUtils.lastIndexOf("", '0', 0, 0)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            this.j = new com.assaabloy.seos.c.e.e();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static /* synthetic */ Object c(int i2, int i3, int i4, Object[] objArr, int i5, int i10, int i11) {
        int i12 = ~((~i5) | i2 | i3);
        int i13 = i5 | i2 | i3;
        int i14 = (~((~i2) | (~i3))) | i12;
        int i15 = i2 + i3 + i4 + (1512347918 * i11) + (2033855975 * i10);
        int i16 = i15 * i15;
        int i17 = ((i2 * 1295388527) - 26148864) + (1295388527 * i3) + (2139102940 * i12) + (i13 * 1077932178) + (1077932178 * i14) + ((-1921646592) * i4) + (1114898432 * i11) + (1668939776 * i10) + (346619904 * i16);
        int i18 = ((i2 * 1848112433) - 751391395) + (i3 * 1848112433) + (i12 * (-92)) + (i13 * 46) + (i14 * 46) + (i4 * 1848112479) + (i11 * (-818859470)) + (i10 * (-357164103)) + (i16 * 1740046336);
        return i17 + ((i18 * i18) * 1721171968) != 1 ? c(objArr) : a(objArr);
    }

    private final void i() throws Throwable {
        k = (o + 25) % 128;
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        q(null, 126 - ImageFormat.getBitsPerPixel(0), null, "\u0098\u0097\u0092\u0091\u008c\u0089\u0089\u008a\u0096\u0089\u0091\u008a\u0096\u008a\u0089\u0091\u008d\u0095", objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        ReaderSession readerSession = this.a;
        if (readerSession != null) {
            k = (o + 27) % 128;
            readerSession.close();
        } else {
            o = (k + 17) % 128;
        }
        this.b.scheduleReadback();
    }

    static void init$0() {
        $$a = new byte[]{76, 106, -98, 40, -18, -4, 57, -57, -24, -6, 12, -6, -7, -16, -9, -16, 69, -69, -8, 7, -13, -9, 1, -12, 0, SeosApduFactory.INS_FS_OPS, 0, 63, -57, -21, 1, 53, -65, -11, -12, 9, SeosApduFactory.INS_REMOVE, -2, 7, -17, 56, -68, 56, -61, 49, -58};
        $$b = 34;
    }

    static void init$1() {
        $$c = new byte[]{26, 41, 81, SeosApduFactory.INS_RESPONSE};
        $$d = 94;
    }

    @NotNull
    private h j() {
        o = (k + 69) % 128;
        MobileKeys mobileKeys = this.b;
        Intrinsics.checkNotNull(mobileKeys, "");
        h hVarC = ((com.assaabloy.mobilekeys.api.internal.j) mobileKeys).c();
        Intrinsics.checkNotNullExpressionValue(hVarC, "");
        k = (o + 81) % 128;
        return hVarC;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 4
            int r7 = 99 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.n.e.$$a
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r8 = r8 * 4
            int r8 = 43 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L18
            r7 = r6
            r3 = r0
            r4 = r2
            r0 = r8
            goto L32
        L18:
            r3 = r2
        L19:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L2a:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L32:
            int r6 = -r6
            int r0 = r0 + r6
            int r6 = r0 + (-6)
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.n.e.m(int, int, short, java.lang.Object[]):void");
    }

    private static void p(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        long j;
        int i2;
        String str2 = str;
        int i3 = $11;
        $10 = (i3 + 39) % 128;
        Object bytes = str2;
        if (str2 != null) {
            int i4 = i3 + 121;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str2.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i5 = 0;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        char[] cArr = h;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            j = 0;
            char[] cArr2 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE == null) {
                        byte b = (byte) i5;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1)) + 1934, 20 - View.combineMeasuredStates(i5, i5), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -1365535612, false, $$e(b, b2, b2), new Class[]{cls});
                    }
                    cArr2[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i14++;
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
            cArr = cArr2;
        } else {
            j = 0;
        }
        byte[] bArr2 = bArr;
        char[] cArr3 = new char[i11];
        System.arraycopy(cArr, i10, cArr3, 0, i11);
        if (bArr2 != null) {
            $10 = ($11 + 43) % 128;
            char[] cArr4 = new char[i11];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i11) {
                    break;
                }
                if (bArr2[i15] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 2);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1659 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), AndroidCharacter.getMirror('0') - 29, (char) (1 - (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1))), 1956421081, false, $$e(b3, b4, (byte) (b4 - 2)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE3 == null) {
                        byte b5 = (byte) 0;
                        byte b10 = (byte) (b5 + 3);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf("", '0', 0) + 1622, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 18, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), -1206098790, false, $$e(b5, b10, (byte) (b10 - 3)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(MotionEvent.axisFromString("") + 422, (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) + 54, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i13 > 0) {
            char[] cArr5 = new char[i11];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i11);
            int i16 = i11 - i13;
            System.arraycopy(cArr5, 0, cArr3, i16, i13);
            System.arraycopy(cArr5, i13, cArr3, 0, i16);
        } else {
            i2 = 0;
        }
        if (z) {
            $10 = ($11 + 53) % 128;
            char[] cArr6 = new char[i11];
            sVar.e = i2;
            while (true) {
                int i17 = sVar.e;
                if (i17 >= i11) {
                    break;
                }
                cArr6[i17] = cArr3[(i11 - i17) - 1];
                sVar.e = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i12 > 0) {
            sVar.e = 0;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i11) {
                    break;
                }
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                sVar.e = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static void q(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        Object obj;
        char[] charArray;
        String str3 = str2;
        int i3 = $11 + 119;
        $10 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (str3 != null) {
            obj = str3;
            byte[] bytes = str3.getBytes("ISO-8859-1");
            $10 = ($11 + 1) % 128;
            obj = bytes;
        }
        obj = str3;
        byte[] bArr = (byte[]) obj;
        if (str != null) {
            int i4 = $11 + 29;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        i iVar = new i();
        char[] cArr2 = i;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            $10 = ($11 + 3) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 282, (ViewConfiguration.getTapTimeout() >> 16) + 46, (char) Color.green(0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr3[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(f)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(View.combineMeasuredStates(0, 0) + 1678, TextUtils.indexOf("", "") + 20, (char) (8384 - TextUtils.indexOf("", "", 0, 0)), 716742762, false, $$e(b, (byte) (b | 17), b), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (l) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i10] = (char) (cArr2[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.blue(0) + 236, 47 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (TextUtils.getTrimmedLength("") + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (n) {
            $11 = ($10 + 43) % 128;
            int length3 = cArr.length;
            iVar.d = length3;
            char[] cArr5 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i12 = iVar.a;
                int i13 = iVar.d;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i12] = (char) (cArr2[cArr[(i13 - 1) - i12] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((-16776980) - Color.rgb(0, 0, 0), ExpandableListView.getPackedPositionType(0L) + 46, (char) (41137 - (ViewConfiguration.getJumpTapTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr6 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i14 = iVar.a;
                int i15 = iVar.d;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i14] = (char) (cArr2[iArr[(i15 - 1) - i14] - i2] - iIntValue);
                    iVar.a = i14 + 1;
                    $11 = ($10 + 17) % 128;
                }
            }
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j
    public final boolean a() {
        ReaderSession readerSession = this.a;
        if (readerSession == null) {
            o = (k + 11) % 128;
            return false;
        }
        int i2 = o + 33;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            return readerSession.isSessionOpen();
        }
        readerSession.isSessionOpen();
        throw null;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j
    public final boolean b() {
        int i2 = o + 45;
        k = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.internal.l.e.b bVar = null;
        ReaderSession readerSession = this.a;
        if (i3 == 0) {
            byte b = $$a[24];
            byte b2 = b;
            Object[] objArr = new Object[1];
            m(b, b2, b2, objArr);
            Class.forName((String) objArr[0]).isInstance(readerSession);
            throw null;
        }
        byte b3 = $$a[24];
        byte b4 = b3;
        Object[] objArr2 = new Object[1];
        m(b3, b4, b4, objArr2);
        if (Class.forName((String) objArr2[0]).isInstance(readerSession)) {
            bVar = (com.assaabloy.mobilekeys.api.internal.l.e.b) readerSession;
        } else {
            k = (o + 45) % 128;
        }
        if (bVar == null || !bVar.isBidirectional()) {
            return false;
        }
        int i4 = o + 109;
        k = i4 % 128;
        return i4 % 2 != 0;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        k = (o + 65) % 128;
        i();
        int i2 = k + 109;
        o = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j
    public final void d(@NotNull a aVar) {
        k = (o + 79) % 128;
        Intrinsics.checkNotNullParameter(aVar, "");
        this.c = aVar;
        o = (k + 117) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j
    @Nullable
    public final byte[] e() {
        Object[] objArr = {this};
        int iMyUid = Process.myUid();
        return (byte[]) c(-786618378, 786618378, Thread.currentThread().getPriority(), objArr, iMyUid, Process.myUid(), new Random().nextInt());
    }

    public final void g() throws Throwable {
        int i2 = (o + 43) % 128;
        k = i2;
        if (this.g) {
            int i3 = i2 + 21;
            o = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        Log4KeysLogger log4KeysLogger = this.d;
        Object[] objArr = new Object[1];
        p(true, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{126, 19, 28, 0}, objArr);
        log4KeysLogger.debug(((String) objArr[0]).intern());
        try {
            this.a = this.b.openReaderSession();
            this.g = true;
            int i4 = k + 113;
            o = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (MobileKeysException e) {
            Object[] objArr2 = new Object[1];
            q(null, 127 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), null, "\u0092\u0091\u008c\u0089\u0089\u008a\u0089\u0085\u0084\u0083\u0082\u0081\u0085\u0088\u008a\u008e\u0087\u008a\u0088\u0085\u0092\u008a\u0086\u0091\u0085\u0091\u0094\u0085\u008e\u008a\u008d\u008c\u0087\u0093", objArr2);
            String strIntern = ((String) objArr2[0]).intern();
            StatusWord statusWord = StatusWord.UNKNOWN;
            Intrinsics.checkNotNullExpressionValue(statusWord, "");
            MobileKeysApiAdditionalErrorCode additionalErrorCode = e.getAdditionalErrorCode();
            Intrinsics.checkNotNullExpressionValue(additionalErrorCode, "");
            throw new d(strIntern, e, statusWord, additionalErrorCode);
        } catch (RuntimeException e2) {
            Object[] objArr3 = new Object[1];
            p(false, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000", new int[]{145, 53, 0, 47}, objArr3);
            String strIntern2 = ((String) objArr3[0]).intern();
            StatusWord statusWord2 = StatusWord.UNKNOWN;
            Intrinsics.checkNotNullExpressionValue(statusWord2, "");
            throw new d(strIntern2, e2, statusWord2, MobileKeysApiAdditionalErrorCode.OPEN_READER_SESSION_FAILED);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00f2, code lost:
    
        if (com.assaabloy.mobilekeys.api.internal.util.c.c(r11) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00fd, code lost:
    
        if (com.assaabloy.mobilekeys.api.internal.util.c.c(r11) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ff, code lost:
    
        r5 = com.assaabloy.seos.access.util.SeosConstants.getSeosAppletAid();
        com.assaabloy.mobilekeys.api.internal.n.e.o = (com.assaabloy.mobilekeys.api.internal.n.e.k + 73) % 128;
        r4 = r4.process(com.assaabloy.seos.access.apdu.SeosApduFactory.selectAidCommand(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x011d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4.status(), com.assaabloy.seos.access.apdu.StatusWord.NO_ERROR) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x011f, code lost:
    
        r4 = com.assaabloy.mobilekeys.api.internal.n.e.k + 95;
        com.assaabloy.mobilekeys.api.internal.n.e.o = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0129, code lost:
    
        if ((r4 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x012b, code lost:
    
        r4 = com.assaabloy.mobilekeys.api.internal.util.c.b(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0130, code lost:
    
        com.assaabloy.mobilekeys.api.internal.util.c.b(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0133, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0134, code lost:
    
        r1 = r1.d;
        r5 = new java.lang.Object[1];
        p(true, "\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000", new int[]{68, 58, 0, 46}, r5);
        r1.warn(((java.lang.String) r5[0]).intern(), com.assaabloy.mobilekeys.common.tools.HexUtils.toHex(r11));
        r0 = com.assaabloy.seos.access.apdu.StatusWord.FILE_NOT_FOUND;
        r1 = r0.toBytes();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0167, code lost:
    
        return new com.assaabloy.mobilekeys.api.internal.n.e.c(r1, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        ApduResult apduResult;
        byte[] bArrE;
        e eVar = (e) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        Intrinsics.checkNotNullParameter(bArr, "");
        Log4KeysLogger log4KeysLogger = eVar.d;
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        p(false, "\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000", new int[]{0, 15, 96, 0}, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(HexUtils.toHex(bArr));
        log4KeysLogger.debug(sb.toString());
        ReaderSession readerSession = eVar.a;
        if (readerSession == null) {
            Object[] objArr3 = new Object[1];
            p(false, "\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000", new int[]{15, 21, 0, 1}, objArr3);
            String strIntern = ((String) objArr3[0]).intern();
            StatusWord statusWord = StatusWord.FILE_NOT_FOUND;
            Intrinsics.checkNotNullExpressionValue(statusWord, "");
            throw new d(strIntern, statusWord, MobileKeysApiAdditionalErrorCode.INVALID_SEOS_SESSION);
        }
        m<String, com.assaabloy.seos.c.d.b> mVarD = eVar.j.d(bArr);
        if (!mVarD.c()) {
            Log4KeysLogger log4KeysLogger2 = eVar.d;
            Object[] objArr4 = new Object[1];
            p(false, "\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000", new int[]{36, 32, 44, 0}, objArr4);
            log4KeysLogger2.error(((String) objArr4[0]).intern(), HexUtils.toHex(bArr));
            MobileKeys mobileKeys = eVar.b;
            Intrinsics.checkNotNull(mobileKeys, "");
            h hVarC = ((com.assaabloy.mobilekeys.api.internal.j) mobileKeys).c();
            b bVar = eVar.e;
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr5 = new Object[1];
            q(null, 127 - (Process.myTid() >> 22), null, "\u0085\u008f\u008e\u008a\u008d\u008c\u0087\u008b\u0085\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr5);
            sb2.append(((String) objArr5[0]).intern());
            sb2.append(mVarD.b());
            hVarC.c(new com.assaabloy.mobilekeys.api.internal.statistics.a(bVar, new IllegalArgumentException(sb2.toString())));
            StatusWord statusWord2 = StatusWord.WRONG_LENGTH;
            byte[] bytes = statusWord2.toBytes();
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            Intrinsics.checkNotNullExpressionValue(statusWord2, "");
            return new c(bytes, statusWord2);
        }
        com.assaabloy.seos.c.d.b bVarE = mVarD.e();
        Intrinsics.checkNotNullExpressionValue(bVarE, "");
        if (bVarE.c() == -92) {
            int i2 = k + 103;
            o = i2 % 128;
            if (i2 % 2 != 0) {
                bArrE = bVarE.e();
                int i3 = 20 / 0;
            } else {
                bArrE = bVarE.e();
            }
        } else {
            apduResult = new ApduResult(readerSession.process(bVarE.j()));
        }
        if (eVar.a()) {
            int i4 = k + 91;
            o = i4 % 128;
            if (i4 % 2 != 0) {
                eVar.b();
                throw null;
            }
            if (eVar.b()) {
                eVar.j().c(new com.assaabloy.mobilekeys.api.internal.statistics.c());
                eVar.j().d(z.b.v);
                o = (k + 9) % 128;
            }
        }
        Log4KeysLogger log4KeysLogger3 = eVar.d;
        StringBuilder sb3 = new StringBuilder();
        Object[] objArr6 = new Object[1];
        q(null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, null, "\u0085\u008f\u008a\u0089\u0092\u0091\u0086\u0089\u008a\u0090", objArr6);
        sb3.append(((String) objArr6[0]).intern());
        sb3.append(apduResult.toHexString());
        log4KeysLogger3.debug(sb3.toString());
        byte[] bytes2 = apduResult.toBytes();
        Intrinsics.checkNotNullExpressionValue(bytes2, "");
        StatusWord statusWordStatus = apduResult.status();
        Intrinsics.checkNotNullExpressionValue(statusWordStatus, "");
        return new c(bytes2, statusWordStatus);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j
    @NotNull
    public final byte[] b(@NotNull byte[] bArr) {
        k = (o + 3) % 128;
        Intrinsics.checkNotNullParameter(bArr, "");
        try {
            int id = (int) Thread.currentThread().getId();
            int iNextInt = new Random().nextInt();
            byte[] bArr2 = ((c) c(-1805574436, 1805574437, iNextInt, new Object[]{this, bArr}, id, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartUptimeMillis())).d;
            o = (k + 89) % 128;
            return bArr2;
        } catch (d e) {
            throw new com.assaabloy.mobilekeys.api.ble.b.a.c(e.getMessage());
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.j
    public final boolean c() {
        if (a()) {
            return false;
        }
        int i2 = (o + 13) % 128;
        k = i2;
        if (!this.g) {
            return false;
        }
        o = (i2 + 67) % 128;
        return true;
    }

    @NotNull
    public final c e(@NotNull byte[] bArr) throws d {
        Object[] objArr = {this, bArr};
        int id = (int) Thread.currentThread().getId();
        return (c) c(-1805574436, 1805574437, new Random().nextInt(), objArr, id, (int) Runtime.getRuntime().maxMemory(), (int) Process.getStartUptimeMillis());
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        e eVar = (e) objArr[0];
        try {
            eVar.g();
            a aVar = eVar.c;
            if (aVar != null) {
                ReaderSession readerSession = eVar.a;
                byte b = $$a[24];
                byte b2 = b;
                Object[] objArr2 = new Object[1];
                m(b, b2, b2, objArr2);
                if (Class.forName((String) objArr2[0]).isInstance(readerSession)) {
                    int i2 = k + 113;
                    o = i2 % 128;
                    if (i2 % 2 != 0) {
                        ((com.assaabloy.mobilekeys.api.internal.l.e.b) readerSession).setCommunicationChannel(aVar);
                        int i3 = 80 / 0;
                    } else {
                        ((com.assaabloy.mobilekeys.api.internal.l.e.b) readerSession).setCommunicationChannel(aVar);
                    }
                } else {
                    Log4KeysLogger log4KeysLogger = eVar.d;
                    Object[] objArr3 = new Object[1];
                    q(null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), null, "\u009f\u0099\u0092\u008c\u008e\u0088\u0087\u0099\u008a\u0088\u0089\u008c\u008e\u0085\u009e\u008d\u008a\u0092\u0092\u0087\u009d\u0095\u0085\u0092\u0091\u008c\u0094\u0087\u0095\u008c\u0092\u009b\u009c\u009c\u0091\u0095\u0085\u0094\u0088\u0091\u0086\u0086\u009b\u0089\u0085\u0094\u0091\u0092\u0085\u0089\u008a\u0091\u008e\u0085\u0089\u0091\u008a\u0089\u0085\u009a\u0095\u0087\u0099\u008a\u008d", objArr3);
                    log4KeysLogger.warn(((String) objArr3[0]).intern());
                }
            }
            o = (k + 1) % 128;
            return null;
        } catch (d e) {
            throw new com.assaabloy.mobilekeys.api.ble.b.a.c(e.getMessage());
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.a.g
    @NotNull
    public final j d() {
        e eVar = new e(this.b, this.e);
        k = (o + 105) % 128;
        return eVar;
    }
}
