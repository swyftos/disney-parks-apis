package com.assaabloy.seos.access.domain;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.l;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class OtpValue implements SeosObject {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int EIGHT_BITS_FILTER = 255;
    private static final int EXPECTED_MAC_LENGTH = 20;
    private static final int FOUR_LOWER_BITS_FILTER = 15;
    static final SeosTag OTP_VALUE_NESTED_TAG;
    private static short[] a;
    private static int b;
    private static int c;
    private static int d;
    private static byte[] e;
    private static int f;
    private static int g;
    private static int h;
    private static int j;
    private final OtpFormat format;
    private final byte[] raw;

    static class Parser implements Parsable<OtpValue> {
        Parser() {
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return seosTag.equals(Otp.OTP_TAG) && seosTag2.equals(OtpValue.OTP_VALUE_NESTED_TAG);
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public OtpValue parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            return new OtpValue(bArr);
        }
    }

    private static String $$c(int i, int i2, byte b2) {
        byte[] bArr = $$a;
        int i3 = 101 - i;
        int i4 = b2 * 3;
        int i5 = i2 + 4;
        byte[] bArr2 = new byte[i4 + 1];
        int i10 = -1;
        if (bArr == null) {
            i3 += i5;
            i5 = i5;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i3;
            int i12 = i5 + 1;
            if (i11 == i4) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i3 = bArr[i12] + i3;
            i5 = i12;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        h = 1;
        j = 0;
        f = 1;
        d();
        OTP_VALUE_NESTED_TAG = new SeosTag(143);
        g = (h + 79) % 128;
    }

    OtpValue(byte[] bArr) {
        this.raw = ArrayUtils.copy(bArr);
        if (bArr.length == 20) {
            this.format = OtpFormat.rawHash();
        } else {
            this.format = OtpFormat.formatted(bArr.length);
        }
    }

    private static String asString(int i, int i2) throws Throwable {
        StringBuilder sb = new StringBuilder(Integer.toString(i2));
        j = (f + 15) % 128;
        while (sb.length() < i) {
            f = (j + 121) % 128;
            Object[] objArr = new Object[1];
            i((byte) (ViewConfiguration.getEdgeSlop() >> 16), 27730 - AndroidCharacter.getMirror('0'), 1229103945 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), (short) View.MeasureSpec.getMode(0), TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) - 86, objArr);
            sb.insert(0, ((String) objArr[0]).intern());
        }
        return sb.toString();
    }

    static void d() {
        c = -84921189;
        b = 1280141435;
        d = -2065499102;
        e = new byte[]{44};
    }

    /* JADX WARN: Code duplicated, block: B:56:0x027d  */
    private static void i(byte b2, int i, int i2, short s, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4;
        char c2;
        int i5;
        long j2;
        int i10;
        int i11;
        int i12;
        l lVar = new l();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(b)};
            int i14 = 0;
            Object objE = e.e(1036609180);
            char c3 = '0';
            Class cls = Integer.TYPE;
            int i15 = 4;
            if (objE == null) {
                int iIndexOf = TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 1143;
                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 19;
                char c4 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                byte b3 = (byte) ($$b - 4);
                byte b4 = (byte) (-b3);
                objE = e.a(iIndexOf, iNormalizeMetaState, c4, -1683136635, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls, cls});
            }
            int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $11 = ($10 + 1) % 128;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                byte[] bArr = e;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i16 = 0;
                    j2 = -4629929882874451924L;
                    while (i16 < length) {
                        int i17 = i13;
                        Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                        Object objE2 = e.e(-1408393621);
                        if (objE2 == null) {
                            int iIndexOf2 = 1347 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c3, i14);
                            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 19;
                            char c5 = (char) (40575 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                            byte b5 = (byte) ($$b - 5);
                            byte b10 = (byte) (b5 - 1);
                            objE2 = e.a(iIndexOf2, doubleTapTimeout, c5, 174696306, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
                        }
                        bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                        i16++;
                        i13 = i17;
                        i15 = i15;
                        c3 = c3;
                        i14 = i14;
                    }
                    bArr = bArr2;
                } else {
                    j2 = -4629929882874451924L;
                }
                i4 = i13;
                int i18 = i14;
                c2 = c3;
                i5 = i15;
                if (bArr != null) {
                    byte[] bArr3 = e;
                    Object[] objArr4 = new Object[2];
                    objArr4[i4] = Integer.valueOf(c);
                    objArr4[i18] = Integer.valueOf(i2);
                    Object objE3 = e.e(1036609180);
                    if (objE3 == null) {
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(r9) + 1142;
                        int iResolveOpacity = 19 - Drawable.resolveOpacity(i18, i18);
                        char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                        byte b11 = (byte) ($$b - 4);
                        byte b12 = (byte) (-b11);
                        objE3 = e.a(packedPositionGroup, iResolveOpacity, packedPositionChild, -1683136635, false, $$c(b11, b12, (byte) (b12 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) b) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) a[i2 + ((int) (((long) c) ^ j2))]) ^ j2)) + ((int) (((long) b) ^ j2)));
                }
            } else {
                i4 = 1;
                c2 = '0';
                i5 = 4;
                j2 = -4629929882874451924L;
            }
            if (iIntValue > 0) {
                int i19 = ((i2 + iIntValue) - 2) + ((int) (((long) c) ^ j2));
                if (z) {
                    $11 = ($10 + 11) % 128;
                    i10 = i4;
                } else {
                    i10 = 0;
                }
                lVar.c = i19 + i10;
                int i20 = d;
                Object[] objArr5 = new Object[i5];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i20);
                objArr5[i4] = Integer.valueOf(i);
                objArr5[0] = lVar;
                Object objE4 = e.e(-1850415226);
                if (objE4 == null) {
                    int mirror = 2206 - AndroidCharacter.getMirror(c2);
                    int capsMode = 20 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                    char threadPriority = (char) (9700 - ((Process.getThreadPriority(0) + 20) >> 6));
                    byte b13 = (byte) ($$b - 2);
                    byte b14 = (byte) (b13 - 4);
                    objE4 = e.a(mirror, capsMode, threadPriority, 936435359, false, $$c(b13, b14, (byte) (b14 + 1)), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                lVar.a = lVar.b;
                byte[] bArr4 = e;
                if (bArr4 != null) {
                    $10 = ($11 + 19) % 128;
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i21 = 0; i21 < length2; i21++) {
                        bArr5[i21] = (byte) (((long) bArr4[i21]) ^ j2);
                    }
                    $10 = ($11 + 77) % 128;
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i22 = $10 + 7;
                    $11 = i22 % 128;
                    if (i22 % 2 == 0) {
                        i11 = i4;
                        i12 = 0;
                    } else {
                        i12 = i4;
                        i11 = i12;
                    }
                } else {
                    i11 = i4;
                    i12 = 0;
                }
                lVar.e = i11;
                $10 = ($11 + 89) % 128;
                while (lVar.e < iIntValue) {
                    if (i12 != 0) {
                        byte[] bArr6 = e;
                        int i23 = lVar.c;
                        lVar.c = i23 - 1;
                        lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i23]) ^ j2)) + s)) ^ b2));
                    } else {
                        short[] sArr = a;
                        int i24 = lVar.c;
                        lVar.c = i24 - 1;
                        lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i24]) ^ j2)) + s)) ^ b2));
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
        $$a = new byte[]{27, 75, -10, 26};
        $$b = 5;
    }

    public OtpFormat format() {
        int i = f;
        int i2 = i + 115;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        OtpFormat otpFormat = this.format;
        int i3 = i + 51;
        j = i3 % 128;
        if (i3 % 2 == 0) {
            return otpFormat;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r1 >= r2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        r0.append((int) r4[r1]);
        r1 = r1 + 1;
        com.assaabloy.seos.access.domain.OtpValue.f = (com.assaabloy.seos.access.domain.OtpValue.j + 55) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        return r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        r1 = new java.lang.StringBuilder("Value from Seos is not correctly formatted, OtpFormat: ");
        r1.append(r4.format);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
    
        throw new java.lang.IllegalStateException(r1.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r4.format.type() == com.assaabloy.seos.access.domain.OtpFormat.Type.DIGITS) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (r4.format.type() == com.assaabloy.seos.access.domain.OtpFormat.Type.DIGITS) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        r0 = new java.lang.StringBuilder();
        r4 = r4.raw;
        r2 = r4.length;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String formatted() {
        /*
            r4 = this;
            int r0 = com.assaabloy.seos.access.domain.OtpValue.j
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.assaabloy.seos.access.domain.OtpValue.f = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L1b
            com.assaabloy.seos.access.domain.OtpFormat r0 = r4.format
            com.assaabloy.seos.access.domain.OtpFormat$Type r0 = r0.type()
            com.assaabloy.seos.access.domain.OtpFormat$Type r2 = com.assaabloy.seos.access.domain.OtpFormat.Type.DIGITS
            r3 = 83
            int r3 = r3 / r1
            if (r0 != r2) goto L44
            goto L25
        L1b:
            com.assaabloy.seos.access.domain.OtpFormat r0 = r4.format
            com.assaabloy.seos.access.domain.OtpFormat$Type r0 = r0.type()
            com.assaabloy.seos.access.domain.OtpFormat$Type r2 = com.assaabloy.seos.access.domain.OtpFormat.Type.DIGITS
            if (r0 != r2) goto L44
        L25:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            byte[] r4 = r4.raw
            int r2 = r4.length
        L2d:
            if (r1 >= r2) goto L3f
            r3 = r4[r1]
            r0.append(r3)
            int r1 = r1 + 1
            int r3 = com.assaabloy.seos.access.domain.OtpValue.j
            int r3 = r3 + 55
            int r3 = r3 % 128
            com.assaabloy.seos.access.domain.OtpValue.f = r3
            goto L2d
        L3f:
            java.lang.String r4 = r0.toString()
            return r4
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Value from Seos is not correctly formatted, OtpFormat: "
            r1.<init>(r2)
            com.assaabloy.seos.access.domain.OtpFormat r4 = r4.format
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.OtpValue.formatted():java.lang.String");
    }

    public byte[] raw() {
        int i = j + 95;
        f = i % 128;
        if (i % 2 == 0) {
            this.format.type();
            OtpFormat.Type type = OtpFormat.Type.RAW;
            throw null;
        }
        if (this.format.type() != OtpFormat.Type.RAW) {
            StringBuilder sb = new StringBuilder("Value from Seos is not raw, OtpFormat: ");
            sb.append(this.format);
            throw new IllegalStateException(sb.toString());
        }
        byte[] bArrCopy = ArrayUtils.copy(this.raw);
        int i2 = f + 21;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return bArrCopy;
    }

    public String rawFormatted(int i) throws Throwable {
        f = (j + 41) % 128;
        if (this.format.type() != OtpFormat.Type.RAW) {
            StringBuilder sb = new StringBuilder("Value from Seos is not raw, OtpFormat: ");
            sb.append(this.format);
            throw new IllegalStateException(sb.toString());
        }
        DataValidator.between(i, 6, 9, "size");
        byte[] bArr = this.raw;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i2 = bArrCopyOf[bArrCopyOf.length - 1] & 15;
        String strAsString = asString(i, (int) (((double) ((bArrCopyOf[i2 + 3] & 255) | ((((bArrCopyOf[i2] & 127) << 24) | ((bArrCopyOf[i2 + 1] & 255) << 16)) | ((bArrCopyOf[i2 + 2] & 255) << 8)))) % Math.pow(10.0d, i)));
        int i3 = j + 123;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return strAsString;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public byte[] seosData() {
        f = (j + 41) % 128;
        byte[] bArrCopy = ArrayUtils.copy(this.raw);
        int i = f + 119;
        j = i % 128;
        if (i % 2 == 0) {
            return bArrCopy;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObject
    public SeosTag seosTag() {
        int i = f;
        SeosTag seosTag = OTP_VALUE_NESTED_TAG;
        int i2 = i + 87;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
        return seosTag;
    }
}
