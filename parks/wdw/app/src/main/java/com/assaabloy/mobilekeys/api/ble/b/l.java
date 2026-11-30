package com.assaabloy.mobilekeys.api.ble.b;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class l implements i {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int c;
    private static int d;
    private static int e;
    private static int[] f;
    private static int g;
    private static short[] h;
    private static byte[] i;
    private static int j;

    @NotNull
    private final Log4KeysLogger a;

    @NotNull
    private final String b;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, short r7, int r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.l.$$c
            int r7 = r7 * 4
            int r7 = 1 - r7
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r8 = 101 - r8
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r8 = r6
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r0
            int r8 = r8 + 1
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.l.$$e(short, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        j = 0;
        g = 1;
        e = 2129224317;
        d = 1280141389;
        c = -1916338153;
        i = new byte[]{58, -128, -97, -127, 55, 49, -103, -41, 43, 91, -127, 126, 86, 12, 51, -107, 59, 79, -83, 15, 14, 9, 50, 79, 70, -100, 51, -104, 121, 84, 55, -101, 8, 9, -123, 49, 57, -112, -97, 56, -107, -43, -28, 8, -128, -103, 14, 55, 56, 54, 11, 3, 124, 30, 105, 0, 115, 122, -59, 105, 22, 30, 105, 0, 19, 90, -43, 4, 5, 2, 17, 25, 18, 43, 45, 98, 45, 44, 44, 44, 44};
        f = new int[]{1952465208, 870228592, -1568060525, 989021129, 859540814, 1212206743, -1727138237, -818558291, -1379661022, -1502075113, -201974443, 1164110693, -1576647877, -882869523, -2120338599, -37745490, -893072622, 1992939513};
    }

    public l() throws Throwable {
        try {
            Object[] objArr = {l.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.a = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(705 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), View.resolveSizeAndState(0, 0, 0) + 42, (char) (4770 - View.MeasureSpec.getMode(0)), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
            Object[] objArr2 = new Object[1];
            k((byte) ((-67) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1047894026, (-849611345) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (short) ((-104) - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), (-45) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr2);
            this.b = ((String) objArr2[0]).intern();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    static void init$0() {
        $$a = new byte[]{46, 8, 38, 105};
        $$b = 222;
    }

    static void init$1() {
        $$c = new byte[]{52, 17, -59, 1};
        $$d = 11;
    }

    private static void k(byte b, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        char c2;
        long j2;
        int i10;
        int i11;
        com.e.b.l lVar = new com.e.b.l();
        StringBuilder sb = new StringBuilder();
        int i12 = 2;
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(d)};
            int i14 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            char c3 = 3;
            if (objE == null) {
                int packedPositionGroup = 1142 - ExpandableListView.getPackedPositionGroup(0L);
                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 19;
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0));
                byte b2 = $$c[3];
                byte b3 = (byte) (b2 - 1);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, iResolveOpacity, cLastIndexOf, -1683136635, false, $$e(b3, b3, b2), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            int i15 = iIntValue == -1 ? 1 : 0;
            if (i15 != 0) {
                byte[] bArr = i;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j2 = -4629929882874451924L;
                    while (i16 < length) {
                        int i17 = $10 + 123;
                        char c4 = c3;
                        $11 = i17 % 128;
                        if (i17 % i12 == 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1348;
                                int i18 = (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 18;
                                char cRgb = (char) (Color.rgb(i14, i14, i14) + 16817790);
                                byte b4 = (byte) ($$c[c4] - 1);
                                byte b5 = b4;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, i18, cRgb, 174696306, false, $$e(b4, b5, b5), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i16 <<= 1;
                        } else {
                            i13 = i13;
                            Object[] objArr4 = {Integer.valueOf(bArr[i16])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE3 == null) {
                                int deadChar = KeyEvent.getDeadChar(0, 0) + 1348;
                                int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(r12);
                                char packedPositionType = (char) (40574 - ExpandableListView.getPackedPositionType(r12));
                                byte b10 = (byte) ($$c[c4] - 1);
                                byte b11 = b10;
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(deadChar, packedPositionChild, packedPositionType, 174696306, false, $$e(b10, b11, b11), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i16++;
                        }
                        c3 = c4;
                        i13 = i13;
                        i12 = 2;
                        i14 = 0;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i13;
                c2 = c3;
                if (bArr != null) {
                    byte[] bArr3 = i;
                    Object[] objArr5 = new Object[2];
                    objArr5[i5] = Integer.valueOf(e);
                    objArr5[0] = Integer.valueOf(i3);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE4 == null) {
                        int i19 = (ViewConfiguration.getZoomControlsTimeout() > r12 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r12 ? 0 : -1)) + 1141;
                        int iAlpha = Color.alpha(0) + 19;
                        char cMyPid = (char) (Process.myPid() >> 22);
                        byte b12 = $$c[c2];
                        byte b13 = (byte) (b12 - 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(i19, iAlpha, cMyPid, -1683136635, false, $$e(b13, b13, b12), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j2)) + ((int) (((long) d) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) h[i3 + ((int) (((long) e) ^ j2))]) ^ j2)) + ((int) (((long) d) ^ j2)));
                }
            } else {
                i5 = 1;
                c2 = 3;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                lVar.c = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ j2)) + i15;
                int i20 = c;
                Object[] objArr6 = new Object[4];
                objArr6[c2] = sb;
                objArr6[2] = Integer.valueOf(i20);
                objArr6[i5] = Integer.valueOf(i2);
                objArr6[0] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 2158;
                    int iResolveSize = 20 - View.resolveSize(0, 0);
                    char c5 = (char) (9701 - (SystemClock.uptimeMillis() > r12 ? 1 : (SystemClock.uptimeMillis() == r12 ? 0 : -1)));
                    byte b14 = (byte) ($$c[c2] - 1);
                    byte b15 = b14;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(maxKeyCode, iResolveSize, c5, 936435359, false, $$e(b14, b15, (byte) (b15 + 3)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = i;
                if (bArr4 != null) {
                    $11 = ($10 + 39) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i21 = 0; i21 < length2; i21++) {
                        bArr5[i21] = (byte) (((long) bArr4[i21]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i10 = i5;
                    i11 = i10;
                } else {
                    i10 = i5;
                    i11 = 0;
                }
                while (true) {
                    lVar.e = i10;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    int i22 = $10;
                    int i23 = i22 + 43;
                    $11 = i23 % 128;
                    if (i23 % 2 == 0) {
                        throw null;
                    }
                    if (i11 != 0) {
                        byte[] bArr6 = i;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i24]) ^ j2)) + s)) ^ b));
                        $11 = (i22 + 73) % 128;
                    } else {
                        short[] sArr = h;
                        int i25 = lVar.c;
                        lVar.c = i25 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i25]) ^ j2)) + s)) ^ b));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i10 = lVar.e + 1;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    private static void l(int[] iArr, int i2, Object[] objArr) throws Throwable {
        char c2;
        char c3;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = f;
        Class cls = Integer.TYPE;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            c2 = 3;
            int[] iArr3 = new int[length];
            int i5 = 0;
            c3 = 1;
            while (i5 < length) {
                i3 = i3;
                int i10 = $10 + 101;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4) + 2217;
                            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + SeosApduFactory.INS_CORE_ADMINISTRATION;
                            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                            byte b = (byte) ($$c[3] - 1);
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, modifierMetaStateMask, pressedStateDuration, -1131886286, false, $$e(b, b2, (byte) (b2 | 33)), new Class[]{cls});
                        }
                        iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                        i4 = i4;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    int i11 = i4;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        int iRed = 2217 - Color.red(i11);
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 21;
                        char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11, i11);
                        byte b3 = (byte) ($$c[3] - 1);
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iRed, iLastIndexOf, cIndexOf, -1131886286, false, $$e(b3, b4, (byte) (b4 | 33)), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i5++;
                    i4 = 0;
                }
            }
            iArr2 = iArr3;
        } else {
            c2 = 3;
            c3 = 1;
        }
        int i12 = i3;
        int i13 = 16;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = f;
        long j2 = 0;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                int i15 = $11 + 69;
                $10 = i15 % 128;
                if (i15 % 2 != 0) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i14])};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE3 == null) {
                        int i16 = (Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) + 2216;
                        int gidForName = Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 21;
                        char trimmedLength = (char) TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                        byte b5 = (byte) ($$c[c2] - 1);
                        byte b10 = b5;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i16, gidForName, trimmedLength, -1131886286, false, $$e(b5, b10, (byte) (b10 | 33)), new Class[]{cls});
                    }
                    iArr6[i14] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                } else {
                    cArr = cArr;
                    iArr5 = iArr5;
                    j2 = j2;
                    Object[] objArr5 = {Integer.valueOf(iArr5[i14])};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE4 == null) {
                        int iKeyCodeFromString = 2217 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 20;
                        char cIndexOf2 = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        byte b11 = (byte) ($$c[c2] - 1);
                        byte b12 = b11;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iMakeMeasureSpec, cIndexOf2, -1131886286, false, $$e(b11, b12, (byte) (b12 | 33)), new Class[]{cls});
                    }
                    iArr6[i14] = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    i14++;
                }
                $11 = ($10 + 41) % 128;
                j2 = j2;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        long j3 = j2;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        $10 = ($11 + 97) % 128;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i18 = iArr[i17];
            char c4 = (char) (i18 >> 16);
            cArr3[0] = c4;
            char c5 = (char) i18;
            cArr3[c3] = c5;
            char c10 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i12] = c10;
            char c11 = (char) iArr[i17 + 1];
            cArr3[c2] = c11;
            nVar.e = (c4 << 16) + c5;
            nVar.b = (c10 << 16) + c11;
            com.e.b.n.a(iArr4);
            int i19 = 0;
            while (i19 < i13) {
                int i20 = nVar.e ^ iArr4[i19];
                nVar.e = i20;
                int iD = com.e.b.n.d(i20);
                Object[] objArr6 = new Object[4];
                objArr6[c2] = nVar;
                objArr6[i12] = nVar;
                objArr6[c3] = Integer.valueOf(iD);
                objArr6[0] = nVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE5 == null) {
                    int i21 = 1200 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int i22 = 19 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0'));
                    byte b13 = (byte) ($$c[c2] - 1);
                    byte b14 = b13;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i21, i22, cLastIndexOf, -1545368315, false, $$e(b13, b14, (byte) (b14 | 35)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE5).invoke(null, objArr6)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                i13 = 16;
            }
            int i23 = nVar.e;
            int i24 = nVar.b;
            nVar.e = i24;
            nVar.b = i23;
            i13 = 16;
            int i25 = i23 ^ iArr4[16];
            nVar.b = i25;
            int i26 = i24 ^ iArr4[17];
            nVar.e = i26;
            cArr3[0] = (char) (i26 >>> 16);
            cArr3[c3] = (char) i26;
            cArr3[i12] = (char) (i25 >>> 16);
            cArr3[c2] = (char) i25;
            com.e.b.n.a(iArr4);
            int i27 = nVar.d;
            cArr2[i27 * 2] = cArr3[0];
            cArr2[(i27 * 2) + 1] = cArr3[c3];
            cArr2[(i27 * 2) + 2] = cArr3[i12];
            cArr2[(i27 * 2) + 3] = cArr3[c2];
            int i28 = i12;
            Object[] objArr7 = new Object[i28];
            objArr7[c3] = nVar;
            objArr7[0] = nVar;
            Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE6 == null) {
                int packedPositionGroup = 1199 - ExpandableListView.getPackedPositionGroup(j3);
                int iAxisFromString = 17 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING);
                char c12 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > j3 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j3 ? 0 : -1)));
                byte b15 = (byte) ($$c[c2] - 1);
                byte b16 = b15;
                objE6 = com.assaabloy.mobilekeys.api.internal.e.a(packedPositionGroup, iAxisFromString, c12, -898472669, false, $$e(b15, b16, (byte) (b16 | 34)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE6).invoke(null, objArr7);
            i12 = i28;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void m(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.l.$$a
            int r8 = r8 + 98
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L23:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.l.m(byte, int, byte, java.lang.Object[]):void");
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.i
    public final void d(@NotNull String str, @NotNull Intent intent) {
        j = (g + 89) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(intent, ResidentOffersDataFactory.EMPTY_STRING);
        this.a.info(this.b);
        int i2 = g + 89;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.i
    public final void e(@NotNull String str) {
        j = (g + 23) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.a.info(this.b);
        g = (j + 115) % 128;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.i
    public final void e(@NotNull String str, @Nullable Intent intent) {
        g = (j + 45) % 128;
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        this.a.info(this.b);
        g = (j + 29) % 128;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 1670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.l.e(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
