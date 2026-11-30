package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.HashAlgorithm;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class AlgorithmInfo {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static long c;
    private static int d;
    private static char e;
    private EncryptionAlgorithm encryptionAlgorithm;
    private HashAlgorithm hashAlgorithm;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(int r6, short r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = 3 - r6
            byte[] r0 = com.assaabloy.seos.access.domain.AlgorithmInfo.$$c
            int r7 = r7 + 112
            int r8 = r8 * 3
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r6 = r6 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AlgorithmInfo.$$e(int, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        a = 1;
        c = -5063132714524906105L;
        b = 38578742;
        e = (char) 28039;
    }

    public AlgorithmInfo(EncryptionAlgorithm encryptionAlgorithm, HashAlgorithm hashAlgorithm) {
        this.encryptionAlgorithm = encryptionAlgorithm;
        this.hashAlgorithm = hashAlgorithm;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] b(int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 2907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.AlgorithmInfo.b(int, int):java.lang.Object[]");
    }

    private static void f(String str, char c2, String str2, int i, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char c3;
        String str4 = ResidentOffersDataFactory.EMPTY_STRING;
        $11 = ($10 + 103) % 128;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        int i2 = 2;
        int i3 = 0;
        if (str2 != null) {
            int i4 = $10 + 31;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                charArray = str2.toCharArray();
                int i5 = 39 / 0;
            } else {
                charArray = str2.toCharArray();
            }
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        Object obj = null;
        if (str != null) {
            int i10 = $10 + 63;
            $11 = i10 % 128;
            if (i10 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        h hVar = new h();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr2.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(Color.blue(i3) + 840, (KeyEvent.getMaxKeyCode() >> 16) + 16, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 59307), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    c3 = 1;
                    byte b2 = (byte) i3;
                    byte b3 = (byte) (b2 + 1);
                    objE2 = e.a(TextUtils.getOffsetAfter(str4, i3) + 1199, TextUtils.indexOf((CharSequence) str4, '0') + 19, (char) (TextUtils.lastIndexOf(str4, '0', i3) + 1), 1884845281, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Object.class});
                } else {
                    c3 = 1;
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i11 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[c3] = Integer.valueOf(i11);
                objArr4[i3] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    byte b4 = (byte) i3;
                    byte b5 = b4;
                    objE3 = e.a(2138 - (Process.myPid() >> 22), 20 - (Process.myPid() >> 22), (char) (Process.myPid() >> 22), -668933860, false, $$e(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr3[iIntValue2] * 32718;
                int i13 = i2;
                Object[] objArr5 = new Object[i13];
                objArr5[c3] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2039, 20 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ImageFormat.getBitsPerPixel(0) + 1), 1325999519, false, $$e(b10, (byte) (b10 | 9), b10), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr3[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr5[i14] = (char) (((((long) (c4 ^ cArr2[i14])) ^ (c ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) b) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) e) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                $10 = ($11 + 73) % 128;
                obj = null;
                i2 = i13;
                str4 = str4;
                length3 = length3;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    private static void g(int i, byte b2, byte b3, Object[] objArr) {
        int i2 = (b3 * 3) + 4;
        byte[] bArr = $$a;
        int i3 = i * 3;
        int i4 = (b2 * 3) + 99;
        byte[] bArr2 = new byte[1 - i3];
        int i5 = 0 - i3;
        int i10 = -1;
        if (bArr == null) {
            i4 = i5 + (-i2);
            i2++;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i4;
            if (i11 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i4 += -bArr[i2];
            i2++;
            bArr = bArr;
            i10 = i11;
        }
    }

    static void init$0() {
        $$a = new byte[]{101, -123, 127, -3};
        $$b = 142;
    }

    static void init$1() {
        $$c = new byte[]{54, -75, 23, 102};
        $$d = 26;
    }

    public EncryptionAlgorithm encryptionAlgorithm() {
        int i = a + 23;
        d = i % 128;
        if (i % 2 == 0) {
            return this.encryptionAlgorithm;
        }
        throw null;
    }

    public HashAlgorithm hashAlgorithm() {
        int i = (a + 67) % 128;
        d = i;
        HashAlgorithm hashAlgorithm = this.hashAlgorithm;
        int i2 = i + 105;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return hashAlgorithm;
    }
}
