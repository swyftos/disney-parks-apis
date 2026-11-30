package com.assaabloy.seos.c.j;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.seos.access.crypto.EccKeyPair;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes13.dex */
public class l {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    public static final SecureRandom b;
    private static final byte[] c;
    private static final byte[] d;
    private static final byte[] e;
    private static int f;
    private static char g;
    private static char[] i;
    private static int k;
    private static int n;
    private static int o;
    private final boolean h;
    private final com.assaabloy.seos.c.c.a j;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, short r7) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            int r5 = r5 * 4
            int r5 = 3 - r5
            byte[] r1 = com.assaabloy.seos.c.j.l.$$a
            int r6 = 70 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            int r5 = r5 + 1
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            r3 = r1[r5]
        L28:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.l.$$c(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        n = 0;
        o = 1;
        f = 0;
        k = 1;
        e();
        b = new SecureRandom();
        Object[] objArr = new Object[1];
        l((byte) (View.resolveSizeAndState(0, 0, 0) + 21), 16 - (ViewConfiguration.getTapTimeout() >> 16), "\u0002\u0000\u0002\u0000\u0002\u0000\u0002\u0000\u0002\u0000\u0002\u0000\u0002\u0000\u0002\u0000", objArr);
        e = HexUtils.toBytes(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        l((byte) (10 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0)), (ViewConfiguration.getWindowTouchSlop() >> 8) + 32, "\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b\b\u000b", objArr2);
        d = HexUtils.toBytes(((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        l((byte) (AndroidCharacter.getMirror('0') - '\r'), 64 - (ViewConfiguration.getEdgeSlop() >> 16), "\t\u0000\u0005\u000b\u0004\u000e\u0005\u000e\u0001\u000b\u0004\u0003\u0002\u000b\u000b\r\f\u0000\t\u0004\u000f\u0001\u000e\u0002\u000e\u0007㗼㗼\u000b\b\u0002\u0001\u000e\r\u0001\u0004\r\u0000\u0001\u000f\u0001\u000e\u0004\f\u000f\u000b\n\u0006\u0003\u0006\u0006\u0003\u0006\u000b㗐㗐\u000f\u0002\u0002\f\u000f\u0003\b\u0000", objArr3);
        c = HexUtils.toBytes(((String) objArr3[0]).intern());
        Object[] objArr4 = new Object[1];
        l((byte) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 102), (Process.myPid() >> 22) + 130, "\f\n\u0003\u000b\u0000\b\u0005\u0002\b\u0000\u0001\b\r\u000f\u0004\b\u0006\u0005\u000b\n\u0007\u0006\f\u000f\u0005\u0006㘏㘏\u0006\u000f\u0006\r\b\t\b\u0000\u000f\t\u0007\u0001㘐㘐\u0000\u0004\u000b\u0006\u0002\u0005\u000e\u000b\r\t\r\u0002\u0004\u000e\u000b\n\t\n\u0007\n\u000f\u0000\u000b\u0005\f\r\u0005\b\u0005\f\u0007\u0000\f\u0002\u0000\t\r\u000e\b\u0004\b\u0003\u0004\u000e\f\r\u0006\u0005\u0002\u0004\n\u0006\f\u0002\u000b\b\f\u0007\f\u0007\u0002\f\u0005\u0007\u0001\f\u000f\t\u0004\u0002\u0007\u0002\u0000\u0005\u0002\u0004\u0006\u0004\u0005\u000e\r\n\u0006\u0004㘔㘔\f\n", objArr4);
        a = HexUtils.toBytes(((String) objArr4[0]).intern());
        o = (n + 41) % 128;
    }

    public l(boolean z, com.assaabloy.seos.c.c.a aVar) {
        this.h = z;
        this.j = aVar;
    }

    public static byte[] e(int i2) {
        int i3 = f + 7;
        k = i3 % 128;
        if (i3 % 2 == 0) {
            b.nextBytes(new byte[i2]);
            throw null;
        }
        byte[] bArr = new byte[i2];
        b.nextBytes(bArr);
        int i4 = k + 85;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            return bArr;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{44, -120, 57, -35};
        $$b = 149;
    }

    private static void l(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        char c2;
        if (str != null) {
            int i4 = $11 + 93;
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
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr2 = i;
        Class cls = Integer.TYPE;
        char c3 = '0';
        long j = 0;
        int i5 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
                    if (objE == null) {
                        int i11 = (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) + 2117;
                        int touchSlop = 20 - (ViewConfiguration.getTouchSlop() >> 8);
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c3, i5, i5) + 15339);
                        byte b3 = (byte) i5;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i11, touchSlop, cLastIndexOf, 1923600289, false, $$c(b3, b4, b4), new Class[]{cls});
                    }
                    cArr3[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i10++;
                    c3 = c3;
                    j = j;
                    i5 = 0;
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
        char c4 = c3;
        long j2 = j;
        Object[] objArr3 = {Integer.valueOf(g)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-725354824);
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2119 - (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)), 20 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 15339), 1923600289, false, $$c(b5, b10, b10), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            $10 = ($11 + 85) % 128;
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr[i3] - b2);
        } else {
            i3 = i2;
        }
        char c5 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i12 = fVar.a;
                if (i12 >= i3) {
                    break;
                }
                char c10 = cArr[i12];
                fVar.c = c10;
                char c11 = cArr[i12 + 1];
                fVar.d = c11;
                if (c10 == c11) {
                    cArr4[i12] = (char) (c10 - b2);
                    cArr4[i12 + 1] = (char) (c11 - b2);
                    c5 = c5;
                    c2 = c4;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[r2] = Integer.valueOf(cCharValue);
                    objArr4[c5] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int mirror = AndroidCharacter.getMirror(c4) + 2338;
                        int i13 = 18 - (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1));
                        c2 = c4;
                        char cIndexOf = (char) (4678 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, 0, 0));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, i13, cIndexOf, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        c2 = c4;
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i14 = fVar.j;
                    if (iIntValue == i14) {
                        $10 = ($11 + 99) % 128;
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[c5] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int minimumFlingVelocity = 1199 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                            int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18;
                            char c12 = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                            byte b11 = (byte) 0;
                            byte b12 = (byte) (b11 + 1);
                            String str$$c = $$c(b11, b12, (byte) (b12 - 1));
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iKeyCodeFromString, c12, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i15 = (fVar.e * cCharValue) + fVar.j;
                        int i16 = fVar.a;
                        cArr4[i16] = cArr2[iIntValue2];
                        cArr4[i16 + 1] = cArr2[i15];
                    } else {
                        int i17 = fVar.b;
                        int i18 = fVar.e;
                        if (i17 == i18) {
                            int i19 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i19;
                            int i20 = ((i14 + cCharValue) - 1) % cCharValue;
                            fVar.j = i20;
                            int i21 = (i18 * cCharValue) + i20;
                            int i22 = fVar.a;
                            cArr4[i22] = cArr2[(i17 * cCharValue) + i19];
                            cArr4[i22 + 1] = cArr2[i21];
                            $11 = ($10 + 61) % 128;
                        } else {
                            int i23 = (i17 * cCharValue) + i14;
                            int i24 = (i18 * cCharValue) + fVar.h;
                            int i25 = fVar.a;
                            cArr4[i25] = cArr2[i23];
                            cArr4[i25 + 1] = cArr2[i24];
                        }
                    }
                }
                fVar.a += 2;
                c5 = c5;
                c4 = c2;
            }
        }
        for (int i26 = 0; i26 < i2; i26++) {
            cArr4[i26] = (char) (cArr4[i26] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    public final EccKeyPair a() {
        int i2 = k + 67;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this.h) {
            return new com.assaabloy.seos.c.a.e(this.j.a(a), this.j.e(c));
        }
        EccKeyPair eccKeyPairE = this.j.e();
        int i3 = k + 79;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            return eccKeyPairE;
        }
        throw null;
    }

    public final byte[] b() {
        int i2 = k;
        f = (i2 + 77) % 128;
        if (!this.h) {
            return e(8);
        }
        int i3 = i2 + 39;
        f = i3 % 128;
        int i4 = i3 % 2;
        byte[] bArr = e;
        if (i4 != 0) {
            int i5 = 49 / 0;
        }
        return bArr;
    }

    public final byte[] d() {
        if (this.h) {
            k = (f + 25) % 128;
            return d;
        }
        byte[] bArrE = e(16);
        f = (k + 69) % 128;
        return bArrE;
    }

    static void e() {
        i = new char[]{62929, 62891, 62933, 62881, 62930, 62934, 62886, 62884, 62887, 62935, 62880, 62890, 62885, 62928, 62883, 62882};
        g = (char) 49165;
    }
}
