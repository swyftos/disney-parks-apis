package com.assaabloy.seos.access.crypto;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.s;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class HashAlgorithm {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ HashAlgorithm[] $VALUES;
    public static final HashAlgorithm CMAC_AES;
    public static final HashAlgorithm SHA_1;
    public static final HashAlgorithm SHA_256;
    private static char[] a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private final byte id;
    private final String name;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, int r8) {
        /*
            int r6 = 120 - r6
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r0 = 1 - r8
            byte[] r1 = com.assaabloy.seos.access.crypto.HashAlgorithm.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L16
            r6 = r8
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r7 = r7 + 1
            r3 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.crypto.HashAlgorithm.$$c(byte, int, int):java.lang.String");
    }

    private static /* synthetic */ HashAlgorithm[] $values() {
        HashAlgorithm[] hashAlgorithmArr;
        int i = c;
        int i2 = i + 33;
        e = i2 % 128;
        if (i2 % 2 == 0) {
            hashAlgorithmArr = new HashAlgorithm[3];
            hashAlgorithmArr[0] = SHA_1;
            hashAlgorithmArr[0] = SHA_256;
            hashAlgorithmArr[4] = CMAC_AES;
        } else {
            hashAlgorithmArr = new HashAlgorithm[]{SHA_1, SHA_256, CMAC_AES};
        }
        e = (i + 95) % 128;
        return hashAlgorithmArr;
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        d = 1;
        c = 0;
        e = 1;
        e();
        Object[] objArr = new Object[1];
        f(false, "\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000", new int[]{0, 8, 73, 0}, objArr);
        SHA_1 = new HashAlgorithm("SHA_1", 0, (byte) 6, ((String) objArr[0]).intern());
        SHA_256 = new HashAlgorithm("SHA_256", 1, (byte) 7, "HmacSHA256");
        CMAC_AES = new HashAlgorithm("CMAC_AES", 2, (byte) 9, "N/A");
        $VALUES = $values();
        b = (d + 105) % 128;
    }

    private HashAlgorithm(String str, int i, byte b2, String str2) {
        super(str, i);
        this.id = b2;
        this.name = str2;
    }

    static void e() {
        a = new char[]{31672, 31571, 31552, 31579, 31572, 31590, 31613, 31602};
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        int i2 = $11;
        $10 = (i2 + 71) % 128;
        int i3 = 0;
        Object bytes = str2;
        if (str2 != null) {
            int i4 = i2 + 63;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 29 / 0;
                bytes = str2.getBytes("ISO-8859-1");
            } else {
                bytes = str2.getBytes("ISO-8859-1");
            }
        }
        byte[] bArr = (byte[]) bytes;
        s sVar = new s();
        int i10 = iArr[0];
        byte b2 = 1;
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        char[] cArr = a;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    byte b3 = b2;
                    Object[] objArr2 = {Integer.valueOf(cArr[i14])};
                    Object objE = e.e(150973853);
                    if (objE == null) {
                        int iIndexOf = 1934 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        int deadChar = 20 - KeyEvent.getDeadChar(i3, i3);
                        char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                        byte b4 = $$a[b3];
                        byte b5 = (byte) (b4 - 1);
                        byte b10 = (byte) (-b4);
                        objE = e.a(iIndexOf, deadChar, tapTimeout, -1365535612, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
                    }
                    cArr2[i14] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i14++;
                    b2 = b3;
                    bArr = bArr;
                    i3 = 0;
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
        byte b11 = b2;
        char[] cArr3 = new char[i11];
        System.arraycopy(cArr, i10, cArr3, 0, i11);
        if (bArr2 != null) {
            char[] cArr4 = new char[i11];
            sVar.e = 0;
            char c2 = 0;
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i11) {
                    break;
                }
                byte b12 = b11;
                if (bArr2[i15] == b12) {
                    char c3 = cArr3[i15];
                    Object[] objArr3 = new Object[2];
                    objArr3[b12] = Integer.valueOf(c2);
                    objArr3[0] = Integer.valueOf(c3);
                    Object objE2 = e.e(-755456832);
                    if (objE2 == null) {
                        int i16 = 1660 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 19;
                        char c4 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        byte b13 = $$a[1];
                        byte b14 = (byte) (b13 + 1);
                        byte b15 = (byte) (-b13);
                        objE2 = e.a(i16, absoluteGravity, c4, 1956421081, false, $$c(b14, b15, (byte) (b15 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c2)};
                    Object objE3 = e.e(511204739);
                    if (objE3 == null) {
                        int iIndexOf2 = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 1621;
                        int i17 = 19 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                        byte b16 = (byte) (-$$a[1]);
                        objE3 = e.a(iIndexOf2, i17, jumpTapTimeout, -1206098790, false, $$c((byte) 3, b16, (byte) (b16 + 1)), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    $11 = ($10 + 47) % 128;
                }
                c2 = cArr4[sVar.e];
                Object[] objArr5 = {sVar, sVar};
                Object objE4 = e.e(-258857249);
                if (objE4 == null) {
                    objE4 = e.a(KeyEvent.normalizeMetaState(0) + 421, 55 - Color.alpha(0), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
                b11 = 1;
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
                cArr6[i19] = cArr3[(i11 - i19) - 1];
                sVar.e = i19 + 1;
            }
            cArr3 = cArr6;
        }
        if (i12 > 0) {
            sVar.e = 0;
            while (true) {
                int i20 = sVar.e;
                if (i20 >= i11) {
                    break;
                }
                cArr3[i20] = (char) (cArr3[i20] - iArr[2]);
                sVar.e = i20 + 1;
            }
        }
        String str3 = new String(cArr3);
        $11 = ($10 + 97) % 128;
        objArr[0] = str3;
    }

    public static HashAlgorithm fromId(byte b2) {
        int i;
        HashAlgorithm hashAlgorithm = SHA_1;
        if (b2 == hashAlgorithm.id) {
            i = e + 125;
        } else {
            hashAlgorithm = SHA_256;
            if (b2 == hashAlgorithm.id) {
                i = e + 97;
            } else {
                hashAlgorithm = CMAC_AES;
                if (b2 != hashAlgorithm.id) {
                    throw new IllegalArgumentException("No hash algorithm with id ".concat(String.valueOf((int) b2)));
                }
                i = e + 59;
            }
        }
        c = i % 128;
        return hashAlgorithm;
    }

    static void init$0() {
        $$a = new byte[]{5, 1, -36, 24};
        $$b = 144;
    }

    public static HashAlgorithm valueOf(String str) {
        e = (c + 25) % 128;
        HashAlgorithm hashAlgorithm = (HashAlgorithm) Enum.valueOf(HashAlgorithm.class, str);
        int i = e + 51;
        c = i % 128;
        if (i % 2 != 0) {
            int i2 = 77 / 0;
        }
        return hashAlgorithm;
    }

    public static HashAlgorithm[] values() {
        e = (c + 55) % 128;
        HashAlgorithm[] hashAlgorithmArr = (HashAlgorithm[]) $VALUES.clone();
        e = (c + 67) % 128;
        return hashAlgorithmArr;
    }

    public final byte algorithmId() {
        int i = c + 61;
        e = i % 128;
        if (i % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public final String algorithmName() {
        int i = e + 123;
        c = i % 128;
        int i2 = i % 2;
        String str = this.name;
        if (i2 != 0) {
            int i3 = 28 / 0;
        }
        return str;
    }
}
