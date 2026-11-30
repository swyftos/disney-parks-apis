package com.assaabloy.mobilekeys.api.internal.statistics;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class t implements k {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int d;
    private static int f;
    private static byte[] g;
    private static int h;
    private static short[] i;
    private static char[] j;
    private static boolean k;
    private static int l;
    private static int m;
    private static boolean n;
    private final int a;

    @NotNull
    private final Log4KeysLogger b;

    @Nullable
    private Pair<Long, ah> e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r6, byte r7, byte r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.t.$$c
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r6 = 103 - r6
            int r8 = r8 * 4
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r6 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2d
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.t.$$e(int, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        l = 0;
        m = 1;
        c = -40022774;
        d = 1280141393;
        f = -45514528;
        g = new byte[]{66, 6, -7, 3, -74, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 7, -5, -5, 8, -9, 12, -3, 4, -9, 17, SeosApduFactory.INS_REMOVE, -1, 19, 70, -49, 15, 36, -82, 6, -11, 5, 13, -9, 11, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, -69, -5, 7, -11, 15, -13, 3, 8, 0, 0, -15, 80, -82, -3, 4, 5, -10, 9, -16, 85, -108, 123, -103, 110, -105, 68, 125, -46, 110, 97, -103, 110, -105, 100, 93, -94, -109, -110, -107, 102, -98, 101, 61, -120, 5, 53, -58, -51, 54, -52, 62, -33, 49, -51, -5, 5, 53, 51, -52, -15, 119, -57, 55, -55, -10, 0, 35, -61, -6, 44, 44, 44, 44, 44};
        j = new char[]{10299, 10367, 10338, 10344, 10360, 10362, 10345, 10366, 10351, 10339, 10341, 10340, 10254, 10343, 10336, 10270, 10349, 10364, 10266, 10347, 10242, 10365, 10277, 10342, 10361, 10350};
        h = 359803099;
        k = true;
        n = true;
    }

    private t(byte b) throws Throwable {
        this.a = ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT;
        try {
            Object[] objArr = {t.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.b = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 42 - View.getDefaultSize(0, 0), (char) (ExpandableListView.getPackedPositionType(0L) + 4770), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private final z b(z zVar) throws Throwable {
        ah ahVarC;
        if (!(zVar instanceof ah)) {
            if (!(zVar instanceof u)) {
                return zVar;
            }
            ah ahVarB = b((u) zVar);
            m = (l + 25) % 128;
            return ahVarB;
        }
        int i2 = m + 97;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            ahVarC = c((ah) zVar);
            int i3 = 88 / 0;
        } else {
            ahVarC = c((ah) zVar);
        }
        l = (m + 19) % 128;
        return ahVarC;
    }

    static void init$0() {
        $$a = new byte[]{108, -28, 44, 28};
        $$b = 249;
    }

    static void init$1() {
        $$c = new byte[]{46, 8, 38, 105};
        $$d = 232;
    }

    private static void o(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        int i11;
        long j2;
        int i12;
        int i13;
        int i14;
        long j3;
        int i15;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        int i16 = 2;
        try {
            int i17 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(d)};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                byte b2 = (byte) 3;
                byte b3 = (byte) (b2 - 3);
                objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1142, (Process.myPid() >> 22) + 19, (char) ((-16777216) - Color.rgb(0, 0, 0)), -1683136635, false, $$e(b2, b3, b3), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                i5 = 1;
            } else {
                $11 = ($10 + 115) % 128;
                i5 = 0;
            }
            if (i5 != 0) {
                byte[] bArr = g;
                if (bArr != null) {
                    int length = bArr.length;
                    i11 = 0;
                    byte[] bArr2 = new byte[length];
                    int i18 = 0;
                    j2 = -4629929882874451924L;
                    while (i18 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i18])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            byte b4 = (byte) i16;
                            byte b5 = (byte) (b4 - 2);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1349 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 19 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (40573 - ExpandableListView.getPackedPositionChild(0L)), 174696306, false, $$e(b4, b5, b5), new Class[]{cls});
                        }
                        bArr2[i18] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i18++;
                        i17 = i17;
                        i16 = i16;
                    }
                    i14 = i16;
                    i10 = i17;
                    j3 = 0;
                    $11 = ($10 + 1) % 128;
                    bArr = bArr2;
                } else {
                    i14 = 2;
                    i10 = 1;
                    i11 = 0;
                    j2 = -4629929882874451924L;
                    j3 = 0;
                }
                if (bArr != null) {
                    int i19 = $10 + 31;
                    $11 = i19 % 128;
                    if (i19 % 2 == 0) {
                        byte[] bArr3 = g;
                        Object[] objArr4 = new Object[i14];
                        objArr4[i10] = Integer.valueOf(c);
                        objArr4[i11] = Integer.valueOf(i3);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            byte b10 = (byte) 3;
                            byte b11 = (byte) (b10 - 3);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ImageFormat.getBitsPerPixel(i11) + 1143, (ViewConfiguration.getZoomControlsTimeout() > j3 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j3 ? 0 : -1)) + 18, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), -1683136635, false, $$e(b10, b11, b11), new Class[]{cls, cls});
                        }
                        i15 = ((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) % j2)) << ((int) (((long) d) & j2));
                    } else {
                        byte[] bArr4 = g;
                        Object[] objArr5 = new Object[2];
                        objArr5[i10] = Integer.valueOf(c);
                        objArr5[i11] = Integer.valueOf(i3);
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE4 == null) {
                            byte b12 = (byte) 3;
                            byte b13 = (byte) (b12 - 3);
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1142 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), AndroidCharacter.getMirror('0') - 29, (char) (KeyEvent.getMaxKeyCode() >> 16), -1683136635, false, $$e(b12, b13, b13), new Class[]{cls, cls});
                        }
                        i15 = ((byte) (((long) bArr4[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j2)) + ((int) (((long) d) ^ j2));
                    }
                    iIntValue = (byte) i15;
                } else {
                    iIntValue = (short) (((short) (((long) i[i3 + ((int) (((long) c) ^ j2))]) ^ j2)) + ((int) (((long) d) ^ j2)));
                }
            } else {
                i10 = 1;
                i11 = 0;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                $11 = ($10 + 57) % 128;
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) c) ^ j2)) + i5;
                int i20 = f;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i20);
                objArr6[i10] = Integer.valueOf(i2);
                objArr6[i11] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    byte b14 = (byte) 5;
                    byte b15 = (byte) (b14 - 5);
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getMode(i11) + 2158, 21 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (9700 - Color.alpha(i11)), 936435359, false, $$e(b14, b15, b15), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr5 = g;
                if (bArr5 != null) {
                    $11 = ($10 + 33) % 128;
                    int length2 = bArr5.length;
                    byte[] bArr6 = new byte[length2];
                    for (int i21 = i11; i21 < length2; i21++) {
                        bArr6[i21] = (byte) (((long) bArr5[i21]) ^ j2);
                    }
                    bArr5 = bArr6;
                }
                if (bArr5 != null) {
                    i12 = i10;
                    i13 = i12;
                } else {
                    i12 = i11;
                    i13 = i10;
                }
                lVar.e = i13;
                while (lVar.e < iIntValue) {
                    if (i12 != 0) {
                        $10 = ($11 + 11) % 128;
                        byte[] bArr7 = g;
                        int i22 = lVar.c;
                        lVar.c = i22 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr7[i22]) ^ j2)) + s)) ^ b));
                    } else {
                        short[] sArr = i;
                        int i23 = lVar.c;
                        lVar.c = i23 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i23]) ^ j2)) + s)) ^ b));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
                    $10 = ($11 + 13) % 128;
                }
            }
            objArr[i11] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static void p(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        int i3 = $10;
        int i4 = i3 + 63;
        $11 = i4 % 128;
        Object bytes = str3;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            $11 = (i3 + 17) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 37) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr2 = j;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            $11 = ($10 + 53) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i5 = 0; i5 < length; i5++) {
                $11 = ($10 + 93) % 128;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 283, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 47, (char) View.combineMeasuredStates(0, 0), 392785538, false, "i", new Class[]{cls});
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
        Object[] objArr3 = {Integer.valueOf(h)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 19 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 8383), 716742762, false, $$e(b, b2, b2), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (n) {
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
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.rgb(0, 0, 0) + 16777452, 45 - ImageFormat.getBitsPerPixel(0), (char) (41137 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (k) {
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
                $11 = ($10 + 115) % 128;
                cArr5[i12] = (char) (cArr2[cArr[(i13 - 1) - i12] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Drawable.resolveOpacity(0, 0) + 236, 16777262 + Color.rgb(0, 0, 0), (char) (41137 - KeyEvent.normalizeMetaState(0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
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
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void q(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r5 = 100 - r5
            int r6 = r6 * 3
            int r6 = 1 - r6
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.t.$$a
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r5 = r7
            r3 = r2
            goto L2c
        L15:
            r3 = r7
            r7 = r5
            r5 = r3
            r3 = r2
        L19:
            byte r4 = (byte) r7
            int r5 = r5 + 1
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L2a
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L2a:
            r4 = r0[r5]
        L2c:
            int r7 = r7 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.t.q(byte, int, int, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.k
    public final void c() {
        int i2 = l + 85;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.statistics.k
    @NotNull
    public final Iterable<z> e(@NotNull Iterable<? extends z> iterable) throws Throwable {
        Intrinsics.checkNotNullParameter(iterable, ResidentOffersDataFactory.EMPTY_STRING);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends z> it = iterable.iterator();
        while (it.hasNext()) {
            l = (m + 125) % 128;
            z zVarB = b(it.next());
            if (zVarB != null) {
                l = (m + 105) % 128;
                arrayList.add(zVarB);
                m = (l + 91) % 128;
            } else {
                l = (m + 49) % 128;
            }
        }
        Pair<Long, ah> pair = this.e;
        if (pair != null) {
            l = (m + 89) % 128;
            if (e(pair)) {
                this.e = null;
                return CollectionsKt.plus(arrayList, pair.getSecond());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a A[PHI: r0
  0x001a: PHI (r0v4 kotlin.Pair<java.lang.Long, com.assaabloy.mobilekeys.api.internal.statistics.ah>) = 
  (r0v3 kotlin.Pair<java.lang.Long, com.assaabloy.mobilekeys.api.internal.statistics.ah>)
  (r0v9 kotlin.Pair<java.lang.Long, com.assaabloy.mobilekeys.api.internal.statistics.ah>)
 binds: [B:8:0x0018, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    private final ah c(ah ahVar) throws Throwable {
        Pair<Long, ah> pair;
        ah ahVar2;
        int i2 = m + 105;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            pair = this.e;
            int i3 = 26 / 0;
            if (pair != null) {
                ahVar2 = (ah) pair.getSecond();
            } else {
                ahVar2 = null;
            }
        } else {
            pair = this.e;
            if (pair != null) {
                ahVar2 = (ah) pair.getSecond();
            } else {
                ahVar2 = null;
            }
        }
        this.e = TuplesKt.to(Long.valueOf(SystemClock.elapsedRealtime()), ahVar);
        if (ahVar2 == null) {
            return null;
        }
        Log4KeysLogger log4KeysLogger = this.b;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        o((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) - 46), 1325078439 - ExpandableListView.getPackedPositionType(0L), 1311759066 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (short) Color.argb(0, 0, 0, 0), (-113) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(com.assaabloy.mobilekeys.common.c.e.h.e(ahVar2));
        Object[] objArr2 = new Object[1];
        o((byte) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47), 1325078357 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), Color.argb(0, 0, 0, 0) + 1311759078, (short) (ViewConfiguration.getTapTimeout() >> 16), (-85) - (ViewConfiguration.getTapTimeout() >> 16), objArr2);
        sb.append(((String) objArr2[0]).intern());
        log4KeysLogger.debug(sb.toString());
        m = (l + 35) % 128;
        return ahVar2;
    }

    private /* synthetic */ t(char c2) {
        this((byte) 0);
    }

    public t() {
        this((char) 0);
    }

    private final ah b(u uVar) throws Throwable {
        ah ahVar;
        int i2 = (l + 75) % 128;
        m = i2;
        Pair<Long, ah> pair = this.e;
        if (pair != null) {
            l = (i2 + 109) % 128;
            ahVar = (ah) pair.getSecond();
        } else {
            ahVar = null;
        }
        if (ahVar != null) {
            int i3 = l + 21;
            m = i3 % 128;
            if (i3 % 2 != 0) {
                this.e = null;
                return ah.c(ahVar, Integer.valueOf(uVar.b()), Integer.valueOf(uVar.c()));
            }
            this.e = null;
            ah.c(ahVar, Integer.valueOf(uVar.b()), Integer.valueOf(uVar.c()));
            throw null;
        }
        Log4KeysLogger log4KeysLogger = this.b;
        StringBuilder sb = new StringBuilder();
        sb.append(com.assaabloy.mobilekeys.common.c.e.h.e(uVar));
        Object[] objArr = new Object[1];
        p(null, 127 - View.resolveSizeAndState(0, 0, 0), null, "\u0089\u008b\u0088\u0091\u0090\u008f\u0085\u008c\u008e\u008b\u008d\u0081\u0082\u0088\u0089\u0086\u0083\u0085\u008c\u0084\u0084\u0086\u0081\u008c\u008b\u0081\u0084\u0083\u0081\u0088\u0087\u0088\u008a\u0089\u0081\u0084\u0086\u0081\u0082\u0088\u0082\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
        sb.append(((String) objArr[0]).intern());
        log4KeysLogger.warn(sb.toString());
        return null;
    }

    private final boolean e(Pair<Long, ? extends z> pair) {
        int i2 = m + 59;
        l = i2 % 128;
        if (i2 % 2 != 0) {
            if (SystemClock.elapsedRealtime() <= ((Number) pair.getFirst()).longValue() * ((long) this.a)) {
                return false;
            }
        } else if (SystemClock.elapsedRealtime() <= ((Number) pair.getFirst()).longValue() + ((long) this.a)) {
            return false;
        }
        int i3 = l + 109;
        m = i3 % 128;
        if (i3 % 2 != 0) {
            return true;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0296  */
    /* JADX WARN: Code duplicated, block: B:33:0x029c  */
    public static Object[] b(Context context, int i2, int i3, int i4) throws Throwable {
        Object[] objArr;
        boolean zEquals;
        char c2;
        int i5;
        if (context == null) {
            Object[] objArr2 = {new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
            int i10 = i4 + 493759716 + (((~(94106877 | i2)) | 83887197) * (-502)) + ((~((~i2) | 905707519)) * (-502)) + (((~(i2 | (-821820323))) | 94106877) * 502);
            int i11 = i10 ^ (i10 << 13);
            int i12 = i11 ^ (i11 >>> 17);
            return objArr2;
        }
        m = (l + 113) % 128;
        try {
            Object[] objArr3 = new Object[1];
            o((byte) (68 - Gravity.getAbsoluteGravity(0, 0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1325078420, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1311759117, (short) KeyEvent.normalizeMetaState(0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 103, objArr3);
            Class<?> cls = Class.forName(((String) objArr3[0]).intern());
            Object[] objArr4 = new Object[1];
            p(null, (ViewConfiguration.getLongPressTimeout() >> 16) + SignalFilter.MAX_RSSI, null, "\u008c\u0096\u008b\u0095\u008b\u008c\u0083\u0089\u0086\u0085\u0083\u008e\u0094\u0094\u0093\u0089\u0088\u0092", objArr4);
            Object objInvoke = cls.getMethod(((String) objArr4[0]).intern(), null).invoke(context, null);
            Object[] objArr5 = new Object[1];
            p(null, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + SignalFilter.MAX_RSSI, null, "\u008c\u0096\u008b\u0095\u008b\u008c\u0083\u0089\u0086\u0085\u0083\u008e\u0094\u0094\u0093\u0097\u0098\u0094\u0097\u0089\u008b\u0088\u0089\u008b\u008c\u0085\u0097\u0082\u0083\u008c\u0087\u0082\u008b\u0086", objArr5);
            Class<?> cls2 = Class.forName(((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            p(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), null, "\u0084\u0092\u0086\u008e\u0096", objArr6);
            if ((cls2.getField(((String) objArr6[0]).intern()).getInt(objInvoke) & 2) != 0) {
                m = (l + 107) % 128;
                objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[1]};
                int i13 = ~(((int) Thread.currentThread().getId()) | (-10945942));
                int i14 = i4 + ((((-124494012) + (((-738659387) | i13) * (-220))) + ((i13 | 10486149) * 220)) - 751053200);
                int i15 = (i14 << 13) ^ i14;
                int i16 = i15 ^ (i15 >>> 17);
                ((int[]) objArr[3])[0] = i16 ^ (i16 << 5);
            } else {
                l = (m + 87) % 128;
                objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                int i17 = i4 + (-1225321568) + (((~((-707319544) | i2)) | 2098853) * 345) + (((~((-707319544) | (~i2))) | 18295048) * 345) + ((~((-2098854) | i2)) * 345);
                int i18 = (i17 << 13) ^ i17;
                int i19 = i18 ^ (i18 >>> 17);
            }
            if (((int[]) objArr[1])[0] != i2) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1423865670);
                if (objE == null) {
                    int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1796;
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 20;
                    char size = (char) View.MeasureSpec.getSize(0);
                    byte b = (byte) ($$b & 7);
                    byte b2 = (byte) (b - 1);
                    Object[] objArr7 = new Object[1];
                    q(b, b2, b2, objArr7);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatTimeout, threadPriority, size, -222671265, false, (String) objArr7[0], new Class[0]);
                }
                Set set = (Set) ((Method) objE).invoke(null, null);
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1759989526);
                if (objE2 == null) {
                    int maxKeyCode = 1796 - (KeyEvent.getMaxKeyCode() >> 16);
                    int capsMode = 20 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1);
                    byte b3 = (byte) 2;
                    byte b4 = (byte) (b3 - 2);
                    Object[] objArr8 = new Object[1];
                    q(b3, b4, b4, objArr8);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, capsMode, cLastIndexOf, 830245363, false, (String) objArr8[0], null);
                }
                if (!set.contains(((Field) objE2).get(null))) {
                    l = (m + 35) % 128;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1758142484);
                    if (objE3 == null) {
                        int i20 = 1797 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 21;
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        byte b5 = (byte) 0;
                        byte b10 = b5;
                        Object[] objArr9 = new Object[1];
                        q(b5, b10, b10, objArr9);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i20, packedPositionChild, deadChar, 827385589, false, (String) objArr9[0], null);
                    }
                    if (set.contains(((Field) objE3).get(null))) {
                        if (Build.VERSION.SDK_INT == 30) {
                            m = (l + 39) % 128;
                            Object[] objArr10 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                            int priority = Thread.currentThread().getPriority();
                            int i21 = ~priority;
                            int i22 = i4 + (-1431230068) + (((~(i21 | 246395006)) | 481318438) * (-1042)) + ((246395006 | priority) * 521) + (((~(priority | (-481318439))) | 211816486 | (~(i21 | 515896958))) * 521);
                            int i23 = i22 ^ (i22 << 13);
                            int i24 = i23 ^ (i23 >>> 17);
                            ((int[]) objArr10[r4])[0] = i24 ^ (i24 << 5);
                            return objArr10;
                        }
                    }
                } else if (Build.VERSION.SDK_INT == 30) {
                    m = (l + 39) % 128;
                    Object[] objArr11 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                    int priority2 = Thread.currentThread().getPriority();
                    int i25 = ~priority2;
                    int i26 = i4 + (-1431230068) + (((~(i25 | 246395006)) | 481318438) * (-1042)) + ((246395006 | priority2) * 521) + (((~(priority2 | (-481318439))) | 211816486 | (~(i25 | 515896958))) * 521);
                    int i27 = i26 ^ (i26 << 13);
                    int i28 = i27 ^ (i27 >>> 17);
                    ((int[]) objArr11[r4])[0] = i28 ^ (i28 << 5);
                    return objArr11;
                }
                if ((i3 & 32) == 0) {
                    try {
                        if (Build.VERSION.SDK_INT > 33) {
                            Object[] objArr12 = new Object[1];
                            o((byte) ((-32) - (ViewConfiguration.getScrollDefaultDelay() >> 16)), Color.red(0) + 1325078371, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1311759140, (short) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 98, objArr12);
                            try {
                                Object[] objArr13 = {((String) objArr12[0]).intern()};
                                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(773850162);
                                if (objE4 == null) {
                                    int i29 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2099;
                                    int iRgb = Color.rgb(0, 0, 0) + 16777235;
                                    char cMyPid = (char) ((Process.myPid() >> 22) + 60986);
                                    byte b11 = (byte) ($$b & 7);
                                    byte b12 = (byte) (b11 - 1);
                                    Object[] objArr14 = new Object[1];
                                    q(b11, b12, b12, objArr14);
                                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i29, iRgb, cMyPid, -2008793813, false, (String) objArr14[0], new Class[]{String.class});
                                }
                                long jLongValue = ((Long) ((Method) objE4).invoke(null, objArr13)).longValue();
                                long j2 = -1107329006;
                                long j3 = -494;
                                long j4 = -1;
                                long j5 = (j3 * j2) + (j3 * jLongValue) + (((long) (-495)) * ((j2 | jLongValue) ^ j4));
                                long j10 = 495;
                                long jNextInt = (((long) new Random().nextInt(842984334)) ^ j4) | j2;
                                long j11 = ((long) 2015863454) + j5 + (j10 * jNextInt) + (j10 * ((jNextInt ^ j4) | (((j2 ^ j4) | (jLongValue ^ j4)) ^ j4)));
                                int i30 = ~i2;
                                int i31 = ((int) (j11 >> 32)) & ((-1269786454) + ((137832910 | i2) * 140) + (((~(137832910 | i30)) | 1161822736) * (-280)) + (((~(1299393500 | i30)) | 262146 | (~((-1161822737) | i2))) * 140));
                                int i32 = (int) j11;
                                int startUptimeMillis = (int) Process.getStartUptimeMillis();
                                if ((i31 | (i32 & (((((~((-144729778) | startUptimeMillis)) | 134226961) * (-283)) - 2105702112) + ((~(startUptimeMillis | (-10502817))) * 283)))) == 1) {
                                    m = (l + 13) % 128;
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } else {
                            Object[] objArr15 = new Object[1];
                            p(null, 127 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), null, "\u0088\u008e\u0099\u0086\u0092\u0092\u009a\u0099\u0088\u0082\u0097\u008c\u0087", objArr15);
                            try {
                                Object[] objArr16 = {((String) objArr15[0]).intern()};
                                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1308941490);
                                if (objE5 == null) {
                                    int offsetAfter = TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 976;
                                    int iNormalizeMetaState = 19 - KeyEvent.normalizeMetaState(0);
                                    char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 8784);
                                    byte b13 = (byte) 2;
                                    byte b14 = (byte) (b13 - 2);
                                    Object[] objArr17 = new Object[1];
                                    q(b13, b14, b14, objArr17);
                                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(offsetAfter, iNormalizeMetaState, absoluteGravity, 396302935, false, (String) objArr17[0], new Class[]{String.class});
                                }
                                Object objInvoke2 = ((Method) objE5).invoke(null, objArr16);
                                Object[] objArr18 = new Object[1];
                                o((byte) (33 - View.getDefaultSize(0, 0)), Color.blue(0) + 1325078373, 1311759166 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (short) (ViewConfiguration.getTapTimeout() >> 16), (-124) - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr18);
                                zEquals = objInvoke2.equals(((String) objArr18[0]).intern());
                            } catch (Throwable th3) {
                                Throwable cause2 = th3.getCause();
                                if (cause2 != null) {
                                    throw cause2;
                                }
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                        zEquals = false;
                    }
                    if (zEquals) {
                        m = (l + 75) % 128;
                        Object[] objArr19 = {new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                        int i33 = 936062476 + (((~((-195356985) | i2)) | (-532356461)) * (-318));
                        int i34 = ~((-532356461) | i2);
                        int i35 = ~i2;
                        int i36 = i4 + i33 + ((i34 | (~(532675964 | i35))) * 318) + (((~((-337318981) | i35)) | (~(i2 | 532675964))) * 318) + 16;
                        int i37 = i36 ^ (i36 << 13);
                        int i38 = i37 ^ (i37 >>> 17);
                        return objArr19;
                    }
                    c2 = 0;
                    i5 = 4;
                } else {
                    c2 = 0;
                    i5 = 4;
                }
                Object[] objArr20 = new Object[i5];
                int[] iArr = new int[1];
                objArr20[c2] = iArr;
                int[] iArr2 = new int[1];
                objArr20[1] = iArr2;
                objArr20[r4] = new int[1];
                iArr[c2] = i2;
                iArr2[c2] = i2;
                objArr20[2] = null;
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i39 = i4 + (-1823402588) + (((~(18988147 | iMaxMemory)) | 746603272) * 576) + (((~((~iMaxMemory) | 765591419)) | 98320) * 576) + 546755072;
                int i40 = i39 ^ (i39 << 13);
                int i41 = i40 ^ (i40 >>> 17);
                ((int[]) objArr20[3])[0] = i41 ^ (i41 << 5);
                return objArr20;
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
}
