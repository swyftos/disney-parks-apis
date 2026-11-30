package com.assaabloy.seos.access.domain;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.i;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class SeosHotp extends WritableSeosObjectBase {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 0;
    private static final int BYTES_IN_LONG = 8;
    private static final int EIGHT_BITS_FILTER = 255;
    private static final int EXPECTED_MAC_LENGTH = 20;
    private static final int FOUR_LOWER_BITS_FILTER = 15;
    public static final SeosTag HOTP_TAG;
    private static final int SHARED_SECRET_MAX_LENGTH = 64;
    private static final int SHARED_SECRET_MIN_LENGTH = 1;
    private static int a;
    private static long b;
    private static char c;
    private static int d;
    private static int e;
    private static int f;
    private static int i;
    private Mode mode;

    enum Mode {
        GET,
        PUT
    }

    public static class Parser implements Parsable<SeosHotp> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static boolean c;
        private static char[] d;
        private static boolean e;
        private static int j;

        private static String $$e(byte b2, byte b3, int i) {
            int i2 = b3 * 3;
            int i3 = b2 + 4;
            byte[] bArr = $$c;
            int i4 = 103 - (i * 3);
            byte[] bArr2 = new byte[i2 + 1];
            int i5 = -1;
            if (bArr == null) {
                i4 = (-i3) + i2;
                i3 = i3;
                bArr = bArr;
                i5 = -1;
            }
            while (true) {
                int i10 = i3 + 1;
                int i11 = i5 + 1;
                bArr2[i11] = (byte) i4;
                if (i11 == i2) {
                    return new String(bArr2, 0);
                }
                byte[] bArr3 = bArr;
                i4 = (-bArr[i10]) + i4;
                i3 = i10;
                bArr = bArr3;
                i5 = i11;
            }
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a = 0;
            j = 1;
            d = new char[]{10722, 10728, 10655, 10750, 10745, 10734, 10748, 10729, 10648, 10724, 10725, 10744, 10735, 10751, 10732, 10746, 10653, 10661, 10660, 10706, 10720, 10727, 10740, 10731, 10749, 10666};
            b = 359802971;
            e = true;
            c = true;
        }

        Parser() {
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] c(int r34, int r35) {
            /*
                Method dump skipped, instruction units count: 2387
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SeosHotp.Parser.c(int, int):java.lang.Object[]");
        }

        private static void f(int[] iArr, int i, String str, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            String str3 = str2;
            $11 = ($10 + 73) % 128;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            if (str != null) {
                int i2 = $11 + 117;
                $10 = i2 % 128;
                if (i2 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            i iVar = new i();
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            long j2 = 0;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                $10 = ($11 + 103) % 128;
                int i3 = 0;
                while (i3 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                        Object objE = e.e(-1324525669);
                        if (objE == null) {
                            objE = e.a(282 - (ViewConfiguration.getLongPressTimeout() >> 16), 47 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)), (char) (Process.myTid() >> 22), 392785538, false, "i", new Class[]{cls});
                        }
                        cArr3[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i3++;
                        j2 = j2;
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
            long j3 = j2;
            Object[] objArr3 = {Integer.valueOf(b)};
            Object objE2 = e.e(-1931699853);
            if (objE2 == null) {
                int i4 = 1679 - (SystemClock.uptimeMillis() > j3 ? 1 : (SystemClock.uptimeMillis() == j3 ? 0 : -1));
                int longPressTimeout = 20 - (ViewConfiguration.getLongPressTimeout() >> 16);
                char defaultSize = (char) (8384 - View.getDefaultSize(0, 0));
                byte b2 = (byte) (-$$c[3]);
                byte b3 = (byte) (b2 + 1);
                objE2 = e.a(i4, longPressTimeout, defaultSize, 716742762, false, $$e(b2, b3, b3), new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
            if (c) {
                int i5 = $10 + 95;
                $11 = i5 % 128;
                int i10 = i5 % 2;
                int length2 = bArr.length;
                iVar.d = length2;
                char[] cArr4 = new char[length2];
                iVar.a = 0;
                while (true) {
                    int i11 = iVar.a;
                    int i12 = iVar.d;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i11] = (char) (cArr2[bArr[(i12 - 1) - i11] + i] - iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = e.e(451187971);
                    if (objE3 == null) {
                        objE3 = e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 236, 46 - KeyEvent.normalizeMetaState(0), (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
            } else if (e) {
                $10 = ($11 + 73) % 128;
                int length3 = cArr.length;
                iVar.d = length3;
                char[] cArr5 = new char[length3];
                iVar.a = 0;
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    cArr5[i13] = (char) (cArr2[cArr[(i14 - 1) - i13] - i] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = e.e(451187971);
                    if (objE4 == null) {
                        objE4 = e.a(236 - ExpandableListView.getPackedPositionType(j3), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 46, (char) (41137 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                iVar.d = length4;
                char[] cArr6 = new char[length4];
                iVar.a = 0;
                while (true) {
                    int i15 = iVar.a;
                    int i16 = iVar.d;
                    if (i15 >= i16) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i15] = (char) (cArr2[iArr[(i16 - 1) - i15] - i] - iIntValue);
                        iVar.a = i15 + 1;
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void g(short r5, short r6, int r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 * 4
                int r5 = 3 - r5
                byte[] r0 = com.assaabloy.seos.access.domain.SeosHotp.Parser.$$a
                int r7 = r7 * 2
                int r1 = r7 + 1
                int r6 = r6 * 4
                int r6 = r6 + 99
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L16
                r4 = r7
                r3 = r2
                goto L2a
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r7) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L24:
                int r3 = r3 + 1
                int r5 = r5 + 1
                r4 = r0[r5]
            L2a:
                int r6 = r6 + r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SeosHotp.Parser.g(short, short, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{101, -123, 127, -3};
            $$b = 167;
        }

        static void init$1() {
            $$c = new byte[]{52, 17, -59, 1};
            $$d = 180;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public boolean canParse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            int i = j + 97;
            a = i % 128;
            if (i % 2 == 0) {
                return seosTag.equals(SeosHotp.HOTP_TAG);
            }
            seosTag.equals(SeosHotp.HOTP_TAG);
            throw null;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public /* bridge */ /* synthetic */ SeosObject parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            a = (j + 23) % 128;
            SeosHotp seosHotp = parse(seosTag, seosTag2, bArr);
            j = (a + 55) % 128;
            return seosHotp;
        }

        @Override // com.assaabloy.seos.access.domain.Parsable
        public SeosHotp parse(SeosTag seosTag, SeosTag seosTag2, byte[] bArr) {
            SeosHotp seosHotp = new SeosHotp(bArr);
            a = (j + 123) % 128;
            return seosHotp;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, byte r7) {
        /*
            int r7 = r7 * 3
            int r0 = r7 + 1
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r5 = r5 + 112
            byte[] r1 = com.assaabloy.seos.access.domain.SeosHotp.$$a
            byte[] r0 = new byte[r0]
            r2 = -1
            if (r1 != 0) goto L15
            r3 = r2
            r2 = r1
            r1 = r6
            goto L2d
        L15:
            r4 = r6
            r6 = r5
            r5 = r4
        L18:
            int r2 = r2 + 1
            byte r3 = (byte) r6
            r0[r2] = r3
            if (r2 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r0, r6)
            return r5
        L26:
            r3 = r1[r5]
            r4 = r1
            r1 = r5
            r5 = r3
            r3 = r2
            r2 = r4
        L2d:
            int r6 = r6 + r5
            int r5 = r1 + 1
            r1 = r2
            r2 = r3
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.access.domain.SeosHotp.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        f = 1;
        e = 0;
        a = 1;
        b();
        HOTP_TAG = new SeosTag(57159);
        i = (f + 77) % 128;
    }

    public SeosHotp(long j, byte[] bArr) {
        super(HOTP_TAG, encodeData(j, bArr), false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
        this.mode = Mode.PUT;
    }

    static String asString(int i2, int i3) throws Throwable {
        Object obj;
        StringBuilder sb = new StringBuilder(Integer.toString(i3));
        while (sb.length() < i2) {
            int i4 = a + 67;
            e = i4 % 128;
            if (i4 % 2 != 0) {
                Object[] objArr = new Object[1];
                h((-2051401269) % (TypedValue.complexToFloat(1) > 2.0f ? 1 : (TypedValue.complexToFloat(1) == 2.0f ? 0 : -1)), "\u0000\u0000\u0000\u0000", "\ue7ac", (char) (46125 % (Process.getElapsedCpuTime() > 1L ? 1 : (Process.getElapsedCpuTime() == 1L ? 0 : -1))), "쭙먙⺅宴", objArr);
                obj = objArr[0];
            } else {
                Object[] objArr2 = new Object[1];
                h((-2051401269) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "\u0000\u0000\u0000\u0000", "\ue7ac", (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 46125), "쭙먙⺅宴", objArr2);
                obj = objArr2[0];
            }
            sb.insert(0, ((String) obj).intern());
        }
        String string = sb.toString();
        int i5 = e + 27;
        a = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        throw null;
    }

    static void b() {
        b = -5063132714524906105L;
        d = 739601799;
        c = (char) 32308;
    }

    private static byte[] encodeData(long j, byte[] bArr) {
        int length;
        int i2 = e + 27;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            DataValidator.length(bArr, 0, 118, "sharedSecret");
            DataValidator.notNegative(j, "counter");
            length = bArr.length - 77;
        } else {
            DataValidator.length(bArr, 1, SHARED_SECRET_MAX_LENGTH, "sharedSecret");
            DataValidator.notNegative(j, "counter");
            length = bArr.length + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putLong(j);
        byteBufferAllocate.put(bArr);
        byte[] bArrArray = byteBufferAllocate.array();
        a = (e + 43) % 128;
        return bArrArray;
    }

    private static void h(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray = str3 != null ? str3.toCharArray() : str3;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        h hVar = new h();
        int length = charArray.length;
        char[] cArr = new char[length];
        int length2 = charArray3.length;
        char[] cArr2 = new char[length2];
        int i3 = 0;
        System.arraycopy(charArray, 0, cArr, 0, length);
        System.arraycopy(charArray3, 0, cArr2, 0, length2);
        cArr[0] = (char) (cArr[0] ^ c2);
        int i4 = 2;
        cArr2[2] = (char) (cArr2[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr3 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            $11 = ($10 + 113) % 128;
            try {
                Object[] objArr2 = {hVar};
                Object objE = e.e(362015621);
                if (objE == null) {
                    objE = e.a(841 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (CdmaCellLocation.convertQuartSecToDecDegrees(i3) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i3) == 0.0d ? 0 : -1)) + 16, (char) (Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 59309), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) 1;
                    byte b3 = (byte) (b2 - 1);
                    objE2 = e.a(1198 - ((byte) KeyEvent.getModifierMetaStateMask()), View.combineMeasuredStates(i3, i3) + 18, (char) Color.blue(i3), 1884845281, false, $$c(b2, b3, b3), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i5 = cArr[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i4] = Integer.valueOf(cArr2[iIntValue]);
                objArr4[r14] = Integer.valueOf(i5);
                objArr4[i3] = hVar;
                Object objE3 = e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2139;
                    int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20;
                    int i10 = i3;
                    char c3 = (char) (TypedValue.complexToFraction(i10, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i10, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b4 = (byte) i10;
                    byte b5 = b4;
                    objE3 = e.a(iAxisFromString, iIndexOf, c3, -668933860, false, $$c(b4, b5, b5), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i11 = cArr[iIntValue2] * 32718;
                char c4 = cArr2[iIntValue];
                int i12 = i4;
                Object[] objArr5 = new Object[i12];
                objArr5[1] = Integer.valueOf(c4);
                objArr5[0] = Integer.valueOf(i11);
                Object objE4 = e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    objE4 = e.a(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 2041, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 19, (char) (Color.rgb(0, 0, 0) + 16777216), 1325999519, false, $$c((byte) 9, b10, b10), new Class[]{cls, cls});
                }
                cArr2[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c5 = hVar.e;
                cArr[iIntValue2] = c5;
                int i13 = hVar.d;
                cArr3[i13] = (char) (((((long) (c5 ^ charArray2[i13])) ^ (b ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) d) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) c) ^ (-5063132714524906105L)))));
                hVar.d = i13 + 1;
                $11 = ($10 + 121) % 128;
                i4 = i12;
                charArray2 = charArray2;
                i3 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{82, 53, 19, 66};
        $$b = 226;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* bridge */ /* synthetic */ AmrObjectPriority amrObjectPriority() {
        e = (a + 23) % 128;
        AmrObjectPriority amrObjectPriority = super.amrObjectPriority();
        int i2 = e + 61;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return amrObjectPriority;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        e = (a + 65) % 128;
        boolean zEquals = super.equals(obj);
        e = (a + 81) % 128;
        return zEquals;
    }

    public final String format(int i2) throws Throwable {
        e = (a + 123) % 128;
        if (this.mode == Mode.PUT) {
            throw new IllegalStateException("Hash not initialized, SeosHotp needs to be read from Seos to contain a valid OTP");
        }
        byte[] bArrCopyOf = Arrays.copyOf(seosData(), seosData().length);
        int i3 = bArrCopyOf[bArrCopyOf.length - 1] & 15;
        String strAsString = asString(i2, (int) (((double) ((bArrCopyOf[i3 + 3] & 255) | ((((bArrCopyOf[i3] & 127) << 24) | ((bArrCopyOf[i3 + 1] & 255) << 16)) | ((bArrCopyOf[i3 + 2] & 255) << 8)))) % Math.pow(10.0d, i2)));
        int i4 = e + 83;
        a = i4 % 128;
        if (i4 % 2 != 0) {
            return strAsString;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* bridge */ /* synthetic */ int hashCode() {
        e = (a + 67) % 128;
        int iHashCode = super.hashCode();
        int i2 = e + 83;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ byte[] seosData() {
        int i2 = a + 45;
        e = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrSeosData = super.seosData();
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        e = (a + 61) % 128;
        return bArrSeosData;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase, com.assaabloy.seos.access.domain.SeosObject
    public final /* bridge */ /* synthetic */ SeosTag seosTag() {
        int i2 = e + 73;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            return super.seosTag();
        }
        super.seosTag();
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final /* synthetic */ byte[] tlvEncode() {
        a = (e + 101) % 128;
        byte[] bArrTlvEncode = super.tlvEncode();
        int i2 = e + 21;
        a = i2 % 128;
        if (i2 % 2 != 0) {
            return bArrTlvEncode;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.SeosObjectBase
    public final /* synthetic */ String toString() {
        int i2 = e + 7;
        a = i2 % 128;
        int i3 = i2 % 2;
        String string = super.toString();
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        int i5 = a + 107;
        e = i5 % 128;
        if (i5 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.access.domain.WritableSeosObjectBase, com.assaabloy.seos.access.domain.WritableSeosObject
    public final boolean writeEmpty() {
        e = (a + 37) % 128;
        if (this.mode == Mode.GET) {
            throw new IllegalStateException("SeosHotp not correctly initialized. You can't write a SeosHotp read from Seos, counter and shared secret required");
        }
        boolean zWriteEmpty = super.writeEmpty();
        e = (a + 7) % 128;
        return zWriteEmpty;
    }

    SeosHotp(byte[] bArr) {
        super(HOTP_TAG, bArr, false, AmrObjectPriority.RESERVED_TAGS_PRIORITY);
        DataValidator.length(bArr, 20, "Seos HOTP HMAC");
        this.mode = Mode.GET;
    }
}
