package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public final class j {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static int c;
    private static int d;
    private static char e;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r7, byte r8, short r9) {
        /*
            byte[] r0 = com.assaabloy.seos.c.j.j.$$a
            int r8 = r8 + 112
            int r7 = r7 * 2
            int r7 = r7 + 1
            int r9 = r9 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r5 = r2
            r0 = r9
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            int r9 = r9 + 1
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2a:
            int r8 = -r8
            int r8 = r8 + r9
            r9 = r0
            r0 = r3
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.j.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        c = 1;
        b = -7805165070978961372L;
        a = 739601799;
        e = (char) 28039;
    }

    public static int a(byte[] bArr, int i, int i2) throws Throwable {
        int i3 = i2 - i;
        if (i3 == 4) {
            return ByteBuffer.wrap(bArr, i, i3).getInt();
        }
        if (i3 < 4) {
            c = (d + 1) % 128;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(4 - i3);
            byteBufferAllocate.put(bArr, i, i3);
            byteBufferAllocate.position(0);
            int i4 = byteBufferAllocate.getInt();
            int i5 = c + 41;
            d = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }
        while (true) {
            if (i >= i2) {
                i = -1;
                break;
            }
            int i10 = d;
            int i11 = i10 + 29;
            c = i11 % 128;
            if (i11 % 2 == 0) {
                byte b2 = bArr[i];
                throw null;
            }
            if (bArr[i] != 0) {
                c = (i10 + 25) % 128;
                break;
            }
            i++;
        }
        if (i == -1) {
            return 0;
        }
        if (i2 - i <= 4) {
            c = (d + 21) % 128;
            return ByteBuffer.wrap(bArr, i2 - 4, 4).getInt();
        }
        Object[] objArr = new Object[1];
        f((-559824450) - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), "嶣鼖堧⨒", "〄㲓尝퍄ꥑ腄싲桃䬋\uf241䤜꧸皐孱ﶚ\uf4e4翍䥂陌\uea1fq\uee92풨ᬰ\uf159오\uf8e2薄‵㠃ꑕ幹\ue3a1➞Ⅴ\ue564ݪ駫ꆔ", (char) (42122 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), "븴ꇁ诞傤", objArr);
        throw new IllegalArgumentException(((String) objArr[0]).intern());
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
        d = (c + 81) % 128;
        boolean zE = (bArr.length == bArr2.length) & e(bArr, bArr2);
        c = (d + 103) % 128;
        return zE;
    }

    public static byte[] c(byte[] bArr) throws Throwable {
        d = (c + 123) % 128;
        if (bArr.length != 8) {
            Object[] objArr = new Object[1];
            f((-1) - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), "嶣鼖堧⨒", "坰\uefdc톸⭼卞œ㧬뮥ऽﯦﾫ馇\u0e7d\ue263㇔ﰧ趴ᬯ剨⺡쑞Ɉ뷾釄湰ⶬ\uea0e꺜\uf49d퇴\ue8bc쎋", (char) (40186 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "戀ࣶ摒\udb9c", objArr);
            throw new IllegalArgumentException(((String) objArr[0]).intern());
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.position(0);
        long j = byteBufferAllocate.getLong();
        byteBufferAllocate.position(0);
        byteBufferAllocate.putLong(j + 1);
        byte[] bArrArray = byteBufferAllocate.array();
        int i = c + 103;
        d = i % 128;
        if (i % 2 == 0) {
            return bArrArray;
        }
        throw null;
    }

    public static byte[] d(short s) {
        int i = d + 3;
        c = i % 128;
        return (i % 2 == 0 ? ByteBuffer.allocate(4) : ByteBuffer.allocate(2)).putShort(s).array();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f A[PHI: r0 r2 r3
  0x001f: PHI (r0v4 int) = (r0v3 int), (r0v9 int) binds: [B:8:0x001d, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]
  0x001f: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:8:0x001d, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]
  0x001f: PHI (r3v3 byte) = (r3v2 byte), (r3v10 byte) binds: [B:8:0x001d, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean e(byte[] bArr, byte[] bArr2) {
        int length;
        int length2;
        byte b2;
        int i = c + 109;
        int i2 = i % 128;
        d = i2;
        if (i % 2 != 0) {
            length = bArr.length;
            length2 = bArr2.length;
            b2 = (byte) ((length << length2) >> 116);
            if (length == 0) {
                bArr = bArr2;
            }
        } else {
            length = bArr.length;
            length2 = bArr2.length;
            b2 = (byte) ((length - length2) >>> 31);
            if (length == 0) {
                bArr = bArr2;
            }
        }
        if (length == 0) {
            int i3 = i2 + 59;
            c = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            length = length2;
        }
        for (int i4 = 0; i4 < length2; i4++) {
            b2 = (byte) (b2 | (bArr2[i4] ^ bArr[i4 % length]));
        }
        if (b2 != 0) {
            return false;
        }
        d = (c + 41) % 128;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    private static void f(int i, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        Object charArray;
        char[] charArray2;
        char[] charArray3;
        long j;
        int i2 = $10;
        int i3 = i2 + 99;
        $11 = i3 % 128;
        int i4 = 2;
        int i5 = 0;
        if (i3 % 2 == 0) {
            int i10 = 33 / 0;
            if (str3 != null) {
                $11 = (i2 + 59) % 128;
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
        } else if (str3 != null) {
            $11 = (i2 + 59) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = (char[]) charArray;
        if (str2 != null) {
            int i11 = $11 + 57;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                charArray2 = str2.toCharArray();
                int i12 = 63 / 0;
            } else {
                charArray2 = str2.toCharArray();
            }
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        if (str != null) {
            int i13 = $11 + 25;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                charArray3 = str.toCharArray();
                int i14 = 58 / 0;
            } else {
                charArray3 = str.toCharArray();
            }
        } else {
            charArray3 = str;
        }
        char[] cArr3 = charArray3;
        com.e.b.h hVar = new com.e.b.h();
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int length2 = cArr3.length;
        char[] cArr5 = new char[length2];
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr3, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c2);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr6 = new char[length3];
        hVar.d = 0;
        $11 = ($10 + 37) % 128;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 840, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 15, (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i5) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    j = 0;
                    byte b2 = (byte) i5;
                    byte b3 = (byte) (b2 + 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForChild(i5, i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i5, i5) == 0L ? 0 : -1)) + 1200, Color.blue(i5) + 18, (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i5), 1884845281, false, $$c(b2, b3, (byte) (-b3)), new Class[]{Object.class});
                } else {
                    j = 0;
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i15 = cArr4[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i15);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i5;
                    byte b5 = b4;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2138 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), 20 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (1 - (ViewConfiguration.getScrollFriction() > 0 ? 1 : (ViewConfiguration.getScrollFriction() == 0 ? 0 : -1))), -668933860, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i16 = cArr4[iIntValue2] * 32718;
                int i17 = i4;
                Object[] objArr5 = new Object[i17];
                objArr5[1] = Integer.valueOf(cArr5[iIntValue]);
                objArr5[0] = Integer.valueOf(i16);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 2040, 20 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) - 1), 1325999519, false, $$c(b10, (byte) (b10 | 9), (byte) (-1)), new Class[]{cls, cls});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr4[iIntValue2] = c3;
                int i18 = hVar.d;
                cArr6[i18] = (char) (((((long) (c3 ^ cArr2[i18])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) a) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) e) ^ (-5063132714524906105L)))));
                hVar.d = i18 + 1;
                i4 = i17;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    static void init$0() {
        $$a = new byte[]{93, 52, 28, 114};
        $$b = 6;
    }

    public static byte[] b(byte[]... bArr) {
        d = (c + 63) % 128;
        int length = 0;
        for (byte[] bArr2 : bArr) {
            c = (d + 47) % 128;
            length += bArr2.length;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        for (byte[] bArr3 : bArr) {
            byteBufferAllocate.put(bArr3);
        }
        byte[] bArrArray = byteBufferAllocate.array();
        c = (d + 115) % 128;
        return bArrArray;
    }

    public static int e(byte[] bArr) throws Throwable {
        d = (c + 23) % 128;
        int iA = a(bArr, 0, bArr.length);
        d = (c + 51) % 128;
        return iA;
    }

    public static byte[] e() {
        d = (c + 109) % 128;
        byte[] bArr = new byte[EncryptionAlgorithm.AES_128.blockSize()];
        c = (d + 125) % 128;
        return bArr;
    }
}
