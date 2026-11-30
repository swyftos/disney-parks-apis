package com.assaabloy.mobilekeys.api.internal.h;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ReaderConnectionEventType;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.assaabloy.mobilekeys.api.hce.HceConnectionEvent;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.l;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static short[] a;
    private static int b;
    private static int c;
    private static int d;
    private static byte[] e;
    private static int f;
    private static char g;
    private static int h;
    private static int i;
    private static long j;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r0 = 1 - r6
            int r7 = 121 - r7
            int r8 = r8 * 2
            int r8 = 4 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.h.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L18
            r7 = r6
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r8 = -r8
            int r7 = r7 + r8
            int r8 = r1 + 1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.h.b.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        h = 1;
        b = 323264808;
        d = 1280141326;
        c = 1554091320;
        e = new byte[]{40, 30, SeosApduFactory.INS_RESPONSE, 18, 19, -36, 108, -62, 55, 49, 17, -50, 36, 63, SeosApduFactory.INS_GET_DATA, 17, -50, -124, 95, -45, -35, -54, 125, 6, -100, 108, 30, -62, -60, 103, SeosApduFactory.INS_GET_DATA, -57, -84, -125, 98, -2, 124, -62, -47, SeosApduFactory.INS_SELECT_ADF, -125, -95, -98, 83, -94, -95, -96, -107, -67, -16, -17, -75, -54, -88, -71, -102, -96, -60, -49, 103, -94, -95, -96, -107, -67, -16, -17, -74, -110, -47, 95, 126, 84, 8, 13, -107, 86, 87, 84, 107, 67, 4, 109, 74, 102, 98, -95, 86, 87, 84, 107, 67, 4, 109, 75, 14, -80, 91, 113, 87, -39, -47, -12, -42, -17, -48, -127, -6, 19, -17, -2, -42, -17, -48, -31, -102, 35, 44, -45, -46, -25, -33, -30, SeosApduFactory.INS_RESPONSE, -109, 31, 52, -30, -23, 1, -111, 3, 5, 58, -49, 24, -23, -48, 52, -27, SeosApduFactory.INS_RESPONSE, -127, -21, 35, -109, 53, 63, 12, -33, -4, -24, 127, -89, 35, 52, -20, 35, -22, 57, -48, -9, SeosApduFactory.INS_FS_OPS, -25, -24, 59, -109, 56, 44, 74, 104, 75, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 24, 70, 78, 31, 22, 63, 23, 18, 64, -90, 55, SeosApduFactory.INS_AUTHENTICATE, 31, 22, 31, 14, -114, 30, 16, 76, 70, 111, 75, 79, -34, 86, 112, 110, 76};
        j = -5063132714524906105L;
        f = 739601799;
        g = (char) 33811;
    }

    @NotNull
    public static final HceConnectionEvent a(int i2) {
        HceConnectionEvent hceConnectionEvent = new HceConnectionEvent(new d(), ReaderConnectionEventType.CLOSED, i2, ReaderConnectionInfoType.INFO_NO_INFO);
        int i3 = i + 97;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 97 / 0;
        }
        return hceConnectionEvent;
    }

    @NotNull
    public static final HceConnectionEvent b(@NotNull ReaderConnectionInfoType readerConnectionInfoType) {
        Intrinsics.checkNotNullParameter(readerConnectionInfoType, ResidentOffersDataFactory.EMPTY_STRING);
        HceConnectionEvent hceConnectionEvent = new HceConnectionEvent(new d(), ReaderConnectionEventType.INFO, -1, readerConnectionInfoType);
        int i2 = h + 9;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
        return hceConnectionEvent;
    }

    @NotNull
    public static final HceConnectionEvent d() {
        HceConnectionEvent hceConnectionEvent = new HceConnectionEvent(new d(), ReaderConnectionEventType.OPENED, -1, ReaderConnectionInfoType.INFO_NO_INFO);
        int i2 = i + 119;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return hceConnectionEvent;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v15, types: [int] */
    /* JADX WARN: Type inference failed for: r22v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v25 */
    /* JADX WARN: Type inference failed for: r22v3, types: [int] */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v33 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6, types: [int] */
    /* JADX WARN: Type inference failed for: r22v7, types: [int] */
    /* JADX WARN: Type inference failed for: r22v9, types: [int] */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] e(android.content.Context r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 1727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.h.b.e(android.content.Context, int, int):java.lang.Object[]");
    }

    static void init$0() {
        $$a = new byte[]{5, 1, -36, 24};
        $$b = 155;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x026a  */
    private static void k(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        boolean z;
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        int i13;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i14 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(d)};
            int i15 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                int capsMode = 1142 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                int packedPositionChild = 18 - ExpandableListView.getPackedPositionChild(0L);
                char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                byte b3 = $$a[1];
                byte b4 = (byte) (b3 - 1);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(capsMode, packedPositionChild, cIndexOf, -1683136635, false, $$c(b4, (byte) (b4 | SeosApduFactory.INS_CORE_ADMINISTRATION), (byte) (b3 - 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $11 = ($10 + 111) % 128;
                z = true;
            } else {
                z = false;
            }
            char c2 = '0';
            if (z) {
                byte[] bArr = e;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j2 = -4629929882874451924L;
                    while (i16 < length) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                        if (objE2 == null) {
                            i13 = i14;
                            int iGreen = Color.green(i15) + 1348;
                            int mirror = 'C' - AndroidCharacter.getMirror(c2);
                            char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i15) + 40574);
                            byte b5 = $$a[i13];
                            byte b10 = (byte) (b5 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(iGreen, mirror, offsetAfter, 174696306, false, $$c(b10, (byte) (b10 | 20), (byte) (b5 - 1)), new Class[]{cls});
                        } else {
                            i13 = i14;
                        }
                        bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i16++;
                        i14 = i13;
                        i15 = i15;
                        c2 = '0';
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i5 = i14;
                int i17 = i15;
                if (bArr != null) {
                    byte[] bArr3 = e;
                    Object[] objArr4 = new Object[2];
                    objArr4[i5] = Integer.valueOf(b);
                    objArr4[i17] = Integer.valueOf(i3);
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE3 == null) {
                        int iLastIndexOf = 1141 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i17, i17);
                        int keyRepeatDelay = 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        byte b11 = $$a[i5];
                        byte b12 = (byte) (b11 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf, keyRepeatDelay, minimumFlingVelocity, -1683136635, false, $$c(b12, (byte) (b12 | SeosApduFactory.INS_CORE_ADMINISTRATION), (byte) (b11 - 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) d) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) a[i3 + ((int) (((long) b) ^ j2))]) ^ j2)) + ((int) (((long) d) ^ j2)));
                }
            } else {
                i5 = 1;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i18 = $11;
                $10 = (i18 + 21) % 128;
                int i19 = ((i3 + iIntValue) - 2) + ((int) (((long) b) ^ j2));
                if (z) {
                    $10 = (i18 + 69) % 128;
                    i10 = i5;
                } else {
                    i10 = 0;
                }
                lVar.c = i19 + i10;
                int i20 = c;
                Object[] objArr5 = new Object[4];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i20);
                objArr5[i5] = Integer.valueOf(i2);
                objArr5[0] = lVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE4 == null) {
                    int iLastIndexOf2 = 2157 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0);
                    int iIndexOf = 19 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0');
                    char packedPositionType = (char) (ExpandableListView.getPackedPositionType(0L) + 9700);
                    byte b13 = $$a[i5];
                    byte b14 = (byte) (b13 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iLastIndexOf2, iIndexOf, packedPositionType, 936435359, false, $$c(b14, (byte) (b14 | 23), (byte) (b13 - 1)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = e;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i21 = 0; i21 < length2; i21++) {
                        $10 = ($11 + 47) % 128;
                        bArr5[i21] = (byte) (((long) bArr4[i21]) ^ j2);
                    }
                    $11 = ($10 + 3) % 128;
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i22 = $10 + 105;
                    $11 = i22 % 128;
                    if (i22 % 2 == 0) {
                        i11 = i5;
                        i12 = 0;
                    } else {
                        i11 = i5;
                        i12 = i11;
                    }
                } else {
                    i11 = i5;
                    i12 = 0;
                }
                while (true) {
                    lVar.e = i11;
                    if (lVar.e >= iIntValue) {
                        break;
                    }
                    if (i12 != 0) {
                        byte[] bArr6 = e;
                        int i23 = lVar.c;
                        lVar.c = i23 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i23]) ^ j2)) + s)) ^ b2));
                        $10 = ($11 + 25) % 128;
                    } else {
                        short[] sArr = a;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i24]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    i11 = lVar.e + 1;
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

    private static void l(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char c3;
        int i3 = $11;
        int i4 = i3 + 27;
        $10 = i4 % 128;
        int i5 = 2;
        Object obj = null;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (str3 != null) {
            $10 = (i3 + 27) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i10 = 0;
        System.arraycopy(cArr, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 101) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - ExpandableListView.getPackedPositionGroup(0L), 16 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 59309), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    int i11 = 1198 - (ExpandableListView.getPackedPositionForChild(i10, i10) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(i10, i10) == 0 ? 0 : -1));
                    int longPressTimeout = 18 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    c3 = 1;
                    char cResolveOpacity = (char) Drawable.resolveOpacity(i10, i10);
                    byte b2 = $$a[1];
                    byte b3 = (byte) (b2 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(i11, longPressTimeout, cResolveOpacity, 1884845281, false, $$c(b3, (byte) (b3 | 8), (byte) (b2 - 1)), new Class[]{Object.class});
                } else {
                    c3 = 1;
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i12 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i5] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[c3] = Integer.valueOf(i12);
                objArr4[i10] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 2138;
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 20;
                    char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    byte b4 = $$a[c3];
                    byte b5 = (byte) (b4 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(tapTimeout, fadingEdgeLength, minimumFlingVelocity, -668933860, false, $$c(b5, (byte) (b5 | 9), (byte) (b4 - 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i13 = cArr2[iIntValue2] * 32718;
                char c4 = cArr3[iIntValue];
                int i14 = i5;
                Object[] objArr5 = new Object[i14];
                objArr5[c3] = Integer.valueOf(c4);
                objArr5[i10] = Integer.valueOf(i13);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    int i15 = i10;
                    int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i15, i15) + 2041;
                    int i16 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 20;
                    char c5 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b10 = (byte) ($$a[c3] - 1);
                    byte b11 = b10;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iIndexOf, i16, c5, 1325999519, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c10 = hVar.e;
                cArr2[iIntValue2] = c10;
                int i17 = hVar.d;
                cArr4[i17] = (char) (((((long) (c10 ^ charArray2[i17])) ^ (j ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) f) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) g) ^ (-5063132714524906105L)))));
                hVar.d = i17 + 1;
                length3 = length3;
                i5 = i14;
                obj = null;
                i10 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }
}
