package com.assaabloy.mobilekeys.api.ble.b.a.d.a;

import android.graphics.Color;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public final class f {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final Set<OpeningType> a;
    private static int f;
    private static int h;
    private static char i;
    private static long j;
    private static int k;
    private static int l;
    private static int o;
    private final int b;
    private final boolean c;
    private final b d;
    private final b e;
    private final Set<OpeningType> g;

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, byte r7, int r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.a.d.a.f.$$a
            int r6 = r6 + 112
            int r8 = r8 * 3
            int r1 = 1 - r8
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L17
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            int r6 = r6 + 1
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.a.d.a.f.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        k = 0;
        l = 1;
        f = 0;
        o = 1;
        h();
        a = EnumSet.of(OpeningType.PROXIMITY);
        int i2 = l + 59;
        k = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private f(boolean z, int i2, b bVar, b bVar2) {
        this.c = z;
        this.b = i2;
        this.d = bVar;
        this.e = bVar2;
        this.g = z ? a : Collections.EMPTY_SET;
    }

    static void h() {
        j = -5063132714524906105L;
        h = 739601799;
        i = (char) 4664;
    }

    static void init$0() {
        $$a = new byte[]{54, -75, 23, 102};
        $$b = 176;
    }

    private static void m(int i2, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        $10 = ($11 + 87) % 128;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            charArray = str2.toCharArray();
            $11 = ($10 + 115) % 128;
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        int i3 = 2;
        int i4 = 0;
        if (str != null) {
            int i5 = $11 + 93;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                charArray2 = str.toCharArray();
                int i10 = 20 / 0;
            } else {
                charArray2 = str.toCharArray();
            }
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        h hVar = new h();
        int length = charArray3.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(charArray3, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i2));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hVar.d = 0;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getWindowTouchSlop() >> 8) + 840, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 16, (char) (59308 - (CdmaCellLocation.convertQuartSecToDecDegrees(i4) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == 0.0d ? 0 : -1))), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b = (byte) 1;
                    byte b2 = (byte) (b - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4), 18 - Color.red(i4), (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), 1884845281, false, $$c(b, b2, b2), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                int i11 = cArr3[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[r15] = Integer.valueOf(i11);
                objArr4[i4] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int i12 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2137;
                    int scrollDefaultDelay = 20 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int i13 = i4;
                    char cResolveSize = (char) View.resolveSize(i13, i13);
                    byte b3 = (byte) i13;
                    byte b4 = b3;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(i12, scrollDefaultDelay, cResolveSize, -668933860, false, $$c(b3, b4, b4), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i14 = cArr3[iIntValue2] * 32718;
                char c2 = cArr4[iIntValue];
                int i15 = i3;
                Object[] objArr5 = new Object[i15];
                objArr5[1] = Integer.valueOf(c2);
                objArr5[0] = Integer.valueOf(i14);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b5 = (byte) 0;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getZoomControlsTimeout() > r14 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == r14 ? 0 : -1)) + 2039, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 21, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), 1325999519, false, $$c((byte) 9, b5, b5), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c3 = hVar.e;
                cArr3[iIntValue2] = c3;
                int i16 = hVar.d;
                cArr5[i16] = (char) (((((long) (c3 ^ cArr[i16])) ^ (j ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) h) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) i) ^ (-5063132714524906105L)))));
                hVar.d = i16 + 1;
                i3 = i15;
                length3 = length3;
                i4 = 0;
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

    final b a() {
        int i2 = f;
        int i3 = i2 + 71;
        o = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        b bVar = this.e;
        int i4 = i2 + 111;
        o = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return bVar;
    }

    final boolean b() {
        int i2 = (o + 71) % 128;
        f = i2;
        boolean z = this.c;
        int i3 = i2 + 35;
        o = i3 % 128;
        if (i3 % 2 != 0) {
            return z;
        }
        throw null;
    }

    final Set<OpeningType> c() {
        int i2 = o;
        int i3 = i2 + 79;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Set<OpeningType> set = this.g;
        int i4 = i2 + 37;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return set;
    }

    final b d() {
        int i2 = (f + 119) % 128;
        o = i2;
        b bVar = this.d;
        int i3 = i2 + 123;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
        return bVar;
    }

    final int e() {
        int i2 = f;
        int i3 = this.b;
        o = (i2 + 11) % 128;
        return i3;
    }

    public static f e(ByteBuffer byteBuffer) throws Throwable {
        b bVarE;
        byte b = byteBuffer.get();
        boolean z = false;
        if (b != 1) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = new Object[1];
            m(Color.green(0), "\u0000\u0000\u0000\u0000", "浞㻮㠹᧾男\ue0a7⊠笻ᾀ该◘澌㟕㞶ꆍ䒴磀喥\udbb9澬៘䚔್䮞\u0c4f颀螽⍁ꢧ䄇磙➪缺粤\uf80cꡔﾴ쏉⯧ᅉ", (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 21585), "䊴ࠑ円ꅔ", objArr);
            sb.append(((String) objArr[0]).intern());
            sb.append((int) b);
            throw new IllegalArgumentException(sb.toString());
        }
        if ((byteBuffer.get() & 1) != 0) {
            int i2 = f + 35;
            o = i2 % 128;
            if (i2 % 2 != 0) {
                z = true;
            }
        } else {
            f = (o + 73) % 128;
        }
        byte b2 = byteBuffer.get();
        b bVar = null;
        if (byteBuffer.remaining() >= 10) {
            b bVarE2 = b.e(byteBuffer);
            byteBuffer.position(byteBuffer.position() + 10);
            bVarE = byteBuffer.remaining() >= 10 ? b.e(byteBuffer) : null;
            bVar = bVarE2;
        } else {
            bVarE = null;
        }
        return new f(z, b2, bVar, bVarE);
    }
}
