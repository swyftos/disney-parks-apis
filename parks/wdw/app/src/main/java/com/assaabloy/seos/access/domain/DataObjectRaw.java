package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.i;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class DataObjectRaw extends WritableSeosObjectBase {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static int b;
    private static char[] c;
    private static boolean d;
    private static boolean e;
    private static int f;
    private static char g;
    private static int h;
    private static int i;
    private static int j;
    private static int l;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$g(int r6, int r7, short r8) {
        /*
            int r8 = r8 + 4
            int r6 = r6 + 103
            byte[] r0 = com.assaabloy.seos.access.domain.DataObjectRaw.$$c
            int r7 = r7 * 3
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r7
            r4 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            int r8 = r8 + 1
            r1[r3] = r5
            if (r4 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r8]
        L24:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObjectRaw.$$g(int, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        f = 0;
        l = 1;
        i = 0;
        j = 1;
        e();
        c = new char[]{10436, 10439, 10292};
        b = 359803040;
        d = true;
        e = true;
        l = (f + 101) % 128;
    }

    public DataObjectRaw(SeosTag seosTag, byte[] bArr) throws Throwable {
        super(seosTag, bArr, true, AmrObjectPriority.DATA_PRIORITY);
        DataValidator.notNull(seosTag, "seosTag");
        Object[] objArr = new Object[1];
        k(null, 126 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), null, "\u0082\u0083\u0082\u0081", objArr);
        DataValidator.notNull(bArr, ((String) objArr[0]).intern());
        if (seosTag.isConstructed()) {
            verifyConstructedData(bArr);
        }
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 1443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObjectRaw.d(int, int):java.lang.Object[]");
    }

    static void e() {
        a = 5936513392219978413L;
        h = 739601799;
        g = (char) 28039;
    }

    static void init$0() {
        $$a = new byte[]{10, -106, 126, 55};
        $$b = 119;
    }

    static void init$1() {
        $$c = new byte[]{78, 118, -102, 0};
        $$f = 6;
    }

    private static void k(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] cArr;
        String str3 = str2;
        $10 = ($11 + 21) % 128;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            int i3 = $10 + 79;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        i iVar = new i();
        char[] cArr3 = c;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            for (int i4 = 0; i4 < length; i4++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i4])};
                    Object objE = e.e(-1324525669);
                    if (objE == null) {
                        objE = e.a(283 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (ViewConfiguration.getPressedStateDuration() >> 16) + 46, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr4[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        }
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = e.e(-1931699853);
        if (objE2 == null) {
            int i5 = 1679 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int offsetBefore = 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
            char defaultSize = (char) (8384 - View.getDefaultSize(0, 0));
            byte b2 = $$c[3];
            byte b3 = b2;
            objE2 = e.a(i5, offsetBefore, defaultSize, 716742762, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (e) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr5 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i10] = (char) (cArr3[bArr[(i11 - 1) - i10] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = e.e(451187971);
                if (objE3 == null) {
                    objE3 = e.a(237 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 46 - Gravity.getAbsoluteGravity(0, 0), (char) (41137 - (ViewConfiguration.getLongPressTimeout() >> 16)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        } else if (d) {
            int i12 = $11 + 27;
            $10 = i12 % 128;
            if (i12 % 2 != 0) {
                int length3 = cArr2.length;
                iVar.d = length3;
                cArr = new char[length3];
                iVar.a = 1;
            } else {
                int length4 = cArr2.length;
                iVar.d = length4;
                cArr = new char[length4];
                iVar.a = 0;
            }
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr);
                    return;
                }
                $10 = ($11 + 13) % 128;
                cArr[i13] = (char) (cArr3[cArr2[(i14 - 1) - i13] - i2] - iIntValue);
                Object[] objArr5 = {iVar, iVar};
                Object objE4 = e.e(451187971);
                if (objE4 == null) {
                    objE4 = e.a(284 - AndroidCharacter.getMirror('0'), (ViewConfiguration.getScrollBarSize() >> 8) + 46, (char) (41136 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0')), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE4).invoke(null, objArr5);
            }
        } else {
            int length5 = iArr.length;
            iVar.d = length5;
            char[] cArr6 = new char[length5];
            iVar.a = 0;
            while (true) {
                int i15 = iVar.a;
                int i16 = iVar.d;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i15] = (char) (cArr3[iArr[(i16 - 1) - i15] - i2] - iIntValue);
                    iVar.a = i15 + 1;
                }
            }
        }
    }

    private static void m(String str, char c2, String str2, int i2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char c3;
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        int i3 = 2;
        Object obj = null;
        if (str != null) {
            int i4 = $10 + 65;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        h hVar = new h();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(View.MeasureSpec.getMode(i5) + 840, 16 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (59308 - (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    int defaultSize = View.getDefaultSize(i5, i5) + 1199;
                    int i10 = (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18;
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    byte b2 = (byte) ($$f + 4);
                    byte b3 = $$c[3];
                    objE2 = e.a(defaultSize, i10, maxKeyCode, 1884845281, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i11 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i11);
                objArr4[i5] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int keyRepeatTimeout = 2138 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int i12 = i5;
                    int iMakeMeasureSpec = 20 - View.MeasureSpec.makeMeasureSpec(i12, i12);
                    char cRgb = (char) (Color.rgb(i12, i12, i12) + 16777216);
                    byte b4 = (byte) ($$f + 3);
                    c3 = 3;
                    byte b5 = $$c[3];
                    objE3 = e.a(keyRepeatTimeout, iMakeMeasureSpec, cRgb, -668933860, false, $$g(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, cls, cls});
                } else {
                    c3 = 3;
                }
                ((Method) objE3).invoke(null, objArr4);
                int i13 = cArr2[iIntValue2] * 32718;
                int i14 = i3;
                Object[] objArr5 = new Object[i14];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[0] = Integer.valueOf(i13);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    int offsetBefore = 2040 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int edgeSlop = 20 - (ViewConfiguration.getEdgeSlop() >> 16);
                    char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    byte b10 = $$c[c3];
                    objE4 = e.a(offsetBefore, edgeSlop, keyRepeatDelay, 1325999519, false, $$g((byte) 18, b10, (byte) (b10 - 1)), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i15 = hVar.d;
                cArr4[i15] = (char) (((((long) (c4 ^ cArr[i15])) ^ (a ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) h) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) g) ^ (-5063132714524906105L)))));
                hVar.d = i15 + 1;
                $11 = ($10 + 111) % 128;
                obj = null;
                i3 = i14;
                i5 = 0;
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

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0029
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void n(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r0 = 1 - r6
            byte[] r1 = com.assaabloy.seos.access.domain.DataObjectRaw.$$a
            int r7 = r7 * 3
            int r7 = 99 - r7
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2f
        L17:
            r3 = r2
        L18:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L29:
            r3 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r3
            r3 = r5
        L2f:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.DataObjectRaw.n(byte, short, byte, java.lang.Object[]):void");
    }

    private void verifyConstructedData(byte[] bArr) {
        try {
            SeosInputStream seosInputStream = new SeosInputStream(bArr);
            i = (j + 17) % 128;
            do {
                try {
                } catch (Throwable th2) {
                    try {
                        seosInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } while (seosInputStream.readObject() != null);
            int i2 = i + 59;
            j = i2 % 128;
            if (i2 % 2 != 0) {
                seosInputStream.close();
            } else {
                seosInputStream.close();
                throw null;
            }
        } catch (IOException e2) {
            StringBuilder sb = new StringBuilder("SeosTag is constructed, but the data is not well formed TLV. ASN.1 parser error message: ");
            sb.append(e2.getMessage());
            throw new IllegalArgumentException(sb.toString(), e2);
        }
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        i = (j + 25) % 128;
        AmrObjectPriority amrObjectPriority = super.amrObjectPriority();
        j = (i + 123) % 128;
        return amrObjectPriority;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        i = (j + 13) % 128;
        boolean zEquals = super.equals(obj);
        i = (j + 109) % 128;
        return zEquals;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ int hashCode() {
        int i2 = i + 49;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            return super.hashCode();
        }
        super.hashCode();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ byte[] seosData() {
        j = (i + 105) % 128;
        byte[] bArrSeosData = super.seosData();
        int i2 = i + 53;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return bArrSeosData;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public /* bridge */ /* synthetic */ SeosTag seosTag() {
        j = (i + 63) % 128;
        SeosTag seosTag = super.seosTag();
        i = (j + 105) % 128;
        return seosTag;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* synthetic */ byte[] tlvEncode() {
        int i2 = i + 87;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            return super.tlvEncode();
        }
        super.tlvEncode();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public /* bridge */ /* synthetic */ String toString() {
        int i2 = j + 119;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            return super.toString();
        }
        super.toString();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public /* synthetic */ boolean writeEmpty() {
        int i2 = j + 67;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            super.writeEmpty();
            throw null;
        }
        boolean zWriteEmpty = super.writeEmpty();
        int i3 = j + 75;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
        }
        return zWriteEmpty;
    }
}
