package com.assaabloy.mobilekeys.api.internal.f;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import com.e.b.m;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class f extends Exception {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static byte[] c;
    private static int d;
    private static int e;
    private static short[] i;

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, short r6, short r7) {
        /*
            int r5 = r5 + 98
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.f.f.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r1[r6]
        L24:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.f.f.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = -2108220367;
        d = 1689587416;
        b = 1280141322;
        a = -1755586126;
        c = new byte[]{30, -1, 17, -51, -56, 80, 23, 22, 17, -30, 26, -63, -24, 3, -25, -5, 36, 23, 22, 17, -30, 26, -63, -24, 2, -49, 53, 18, -12, 22, -79, 66, -70, 79, -79, -88, 84, 66, -70, 74, -76, -66, -83, -98, 125, SeosApduFactory.INS_AMR, -2, 6, -70, -75, 77, -70, 67, -80, -119, 118, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 70, SeosApduFactory.INS_AMR, -78, 74, -79, 7, -10, 43, -22, -16, 8, -8, 6, 12, 31, -46, 1, -16, -73, 74, 68, -72, -86, 74, -66, SeosApduFactory.INS_GEN_ASYMMETRIC_KEY_PAIR, 79, 62, -52, 48, -31, 53, 49, -55, 35, 48, 41, -45, -61, 33, -52, -56, 49, -49, -57, 48, 63, 16, 39, -120, 48, 63, 48, 7, SeosApduFactory.INS_AUTHENTICATE, 55, 57, -59, -49, 32, -52, SeosApduFactory.INS_RESPONSE, 119, -1, -39, 39, -59, -102, -108, 104, 122, -102, 110, -105, 127, 76, -88, -108, 43, -45, 111, 96, -104, 111, -106, 101, 92, -93, -110, -109, -108, 103, -97, 100, 44, 44, 44, 44, 44, 44, 44};
    }

    public f(String str) {
        super(str);
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(android.content.Context r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.f.f.b(android.content.Context, int, int):java.lang.Object[]");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0175  */
    /* JADX WARN: Code duplicated, block: B:45:0x0176  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    private static void f(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        Object charArray;
        int i5;
        Throwable cause;
        int i10;
        int i11 = $10;
        int i12 = i11 + 103;
        $11 = i12 % 128;
        int i13 = 0;
        if (i12 % 2 == 0) {
            int i14 = 0 / 0;
            if (str != null) {
                $11 = (i11 + 17) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            $11 = (i11 + 17) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = (char[]) charArray;
        m mVar = new m();
        char[] cArr2 = new char[i3];
        mVar.d = 0;
        while (true) {
            int i15 = mVar.d;
            if (i15 >= i3) {
                break;
            }
            char c2 = cArr[i15];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i15] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(e);
                objArr2[i13] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int i16 = 1274 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 19;
                    i10 = 224540892;
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', i13, i13));
                    byte length = (byte) $$a.length;
                    byte b2 = (byte) (length - 4);
                    String str$$c = $$c(length, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(i16, edgeSlop, cLastIndexOf, 852698796, false, str$$c, new Class[]{cls, cls});
                } else {
                    i10 = 224540892;
                }
                cArr2[i15] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i13] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
                if (objE2 == null) {
                    int i17 = i13;
                    byte b3 = (byte) i17;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i17), View.combineMeasuredStates(i17, i17) + 19, (char) (4786 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, i17, i17)), -1425669691, false, $$c((byte) 6, b3, b3), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i13 = 0;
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
        if (i2 > 0) {
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            i5 = 0;
            System.arraycopy(cArr2, 0, cArr3, 0, i3);
            int i18 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i3 - i18, i18);
            int i19 = mVar.c;
            System.arraycopy(cArr3, i19, cArr2, 0, i3 - i19);
        } else {
            i5 = 0;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            while (true) {
                int i20 = mVar.d;
                if (i20 >= i3) {
                    break;
                }
                $10 = ($11 + 25) % 128;
                cArr4[i20] = cArr2[(i3 - i20) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b4 = (byte) 0;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Gravity.getAbsoluteGravity(0, 0) + 1161, (KeyEvent.getMaxKeyCode() >> 16) + 19, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 4786), -1425669691, false, $$c((byte) 6, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    private static void g(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
        int i5;
        int i10;
        long j;
        long j2;
        int i11;
        int i12;
        int i13;
        int length;
        byte[] bArr;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        int i14 = 2;
        try {
            int i15 = 1;
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
            int i16 = 0;
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
            Class cls = Integer.TYPE;
            if (objE == null) {
                int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 1142;
                int offsetBefore = TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 19;
                char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                byte b3 = (byte) ($$b & 7);
                byte b4 = (byte) (b3 - 2);
                objE = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSizeAndState, offsetBefore, mirror, -1683136635, false, $$c(b3, b4, b4), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            int i17 = 3;
            if (z) {
                byte[] bArr2 = c;
                if (bArr2 != null) {
                    int i18 = $10;
                    j = 0;
                    int i19 = i18 + 71;
                    $11 = i19 % 128;
                    if (i19 % 2 == 0) {
                        length = bArr2.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr2.length;
                        bArr = new byte[length];
                    }
                    j2 = -4629929882874451924L;
                    $11 = (i18 + 5) % 128;
                    int i20 = 0;
                    while (i20 < length) {
                        int i21 = i15;
                        int i22 = $10 + 65;
                        $11 = i22 % 128;
                        if (i22 % i14 == 0) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i20])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                byte b5 = (byte) i17;
                                byte b10 = (byte) (b5 - 3);
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1348 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 19 - Color.green(i16), (char) (40574 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 174696306, false, $$c(b5, b10, b10), new Class[]{cls});
                            }
                            bArr[i20] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i20 <<= 1;
                        } else {
                            i16 = i16;
                            Object[] objArr4 = {Integer.valueOf(bArr2[i20])};
                            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE3 == null) {
                                byte b11 = (byte) 3;
                                byte b12 = (byte) (b11 - 3);
                                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(0L) + 1349, (ViewConfiguration.getJumpTapTimeout() >> 16) + 19, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 40573), 174696306, false, $$c(b11, b12, b12), new Class[]{cls});
                            }
                            bArr[i20] = ((Byte) ((Method) objE3).invoke(null, objArr4)).byteValue();
                            i20++;
                        }
                        i15 = i21;
                        i16 = i16;
                        i14 = 2;
                        i17 = 3;
                    }
                    i5 = i15;
                    i10 = i16;
                    $11 = ($10 + 61) % 128;
                    bArr2 = bArr;
                } else {
                    i5 = 1;
                    i10 = 0;
                    j = 0;
                    j2 = -4629929882874451924L;
                }
                if (bArr2 != null) {
                    byte[] bArr3 = c;
                    Object[] objArr5 = new Object[2];
                    objArr5[i5] = Integer.valueOf(d);
                    objArr5[i10] = Integer.valueOf(i3);
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                    if (objE4 == null) {
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1142;
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(i10) + 19;
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(i10);
                        byte b13 = (byte) ($$b & 7);
                        byte b14 = (byte) (b13 - 2);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iKeyCodeFromString, iNormalizeMetaState, cNormalizeMetaState, -1683136635, false, $$c(b13, b14, b14), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE4).invoke(null, objArr5)).intValue()]) ^ j2)) + ((int) (((long) b) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) i[i3 + ((int) (((long) d) ^ j2))]) ^ j2)) + ((int) (((long) b) ^ j2)));
                }
            } else {
                i5 = 1;
                i10 = 0;
                j = 0;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i23 = ((i3 + iIntValue) - 2) + ((int) (((long) d) ^ j2));
                if (z) {
                    i11 = i5;
                } else {
                    $10 = ($11 + 113) % 128;
                    i11 = i10;
                }
                lVar.c = i23 + i11;
                int i24 = a;
                Object[] objArr6 = new Object[4];
                objArr6[3] = sb;
                objArr6[2] = Integer.valueOf(i24);
                objArr6[i5] = Integer.valueOf(i2);
                objArr6[i10] = lVar;
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                if (objE5 == null) {
                    int i25 = i10;
                    int i26 = 2157 - (ExpandableListView.getPackedPositionForChild(i25, i25) > j ? 1 : (ExpandableListView.getPackedPositionForChild(i25, i25) == j ? 0 : -1));
                    int iResolveSizeAndState2 = View.resolveSizeAndState(i25, i25, i25) + 20;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i25) + 9701);
                    byte b15 = (byte) i25;
                    byte b16 = b15;
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(i26, iResolveSizeAndState2, cIndexOf, 936435359, false, $$c(b15, b16, b16), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE5).invoke(null, objArr6)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = c;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i27 = 0; i27 < length2; i27++) {
                        $11 = ($10 + 93) % 128;
                        bArr5[i27] = (byte) (((long) bArr4[i27]) ^ j2);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    i12 = i5;
                    i13 = i12;
                } else {
                    i12 = i5;
                    i13 = 0;
                }
                lVar.e = i12;
                $10 = ($11 + 113) % 128;
                while (lVar.e < iIntValue) {
                    if (i13 != 0) {
                        byte[] bArr6 = c;
                        int i28 = lVar.c;
                        lVar.c = i28 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i28]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = i;
                        int i29 = lVar.c;
                        lVar.c = i29 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i29]) ^ j2)) + s)) ^ b2));
                    }
                    sb.append(lVar.b);
                    lVar.a = lVar.b;
                    lVar.e++;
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

    static void init$0() {
        $$a = new byte[]{102, -23, -93, -18};
        $$b = 42;
    }

    public f(String str, Throwable th2) {
        super(str, th2);
    }
}
