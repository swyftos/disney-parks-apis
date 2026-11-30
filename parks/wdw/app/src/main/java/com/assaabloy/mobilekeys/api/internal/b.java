package com.assaabloy.mobilekeys.api.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public final class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    public static final b a;
    public static final b b;
    public static final b c;
    private static final /* synthetic */ b[] e;
    private static int f;
    private static int g;
    private static int h;
    private static int[] i;
    private static int j;

    @NotNull
    private final String d;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, short r8) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r6 = r6 + 66
            int r8 = r8 * 4
            int r0 = 1 - r8
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2d
        L17:
            r3 = r7
            r7 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r5
        L2d:
            int r7 = r7 + 1
            int r6 = r6 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.b.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        j = 0;
        f = 1;
        g = 0;
        h = 1;
        d();
        Object[] objArr = new Object[1];
        k(new int[]{1404891475, -1958964432}, 3 - ExpandableListView.getPackedPositionType(0L), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        k(new int[]{-782888698, 1762706081, -1423853172, 1208904563, 1541678924, 1833584297}, 9 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), objArr2);
        a = new b(strIntern, 0, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        k(new int[]{1549674157, -96796362}, 2 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        k(new int[]{1549674157, -96796362}, (ViewConfiguration.getTapTimeout() >> 16) + 3, objArr4);
        b = new b(strIntern2, 1, ((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        k(new int[]{-999954654, 148510329, 1622858453, 1104339050}, (ViewConfiguration.getScrollBarSize() >> 8) + 7, objArr5);
        String strIntern3 = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        k(new int[]{-1085469, 1200186433, 486265826, -1415428921}, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 7, objArr6);
        c = new b(strIntern3, 2, ((String) objArr6[0]).intern());
        e = e();
        int i2 = j + 79;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private b(String str, int i2, String str2) {
        super(str, i2);
        this.d = str2;
    }

    static void d() {
        i = new int[]{-274219204, 2010451733, 1634750376, 877676865, 1066658215, -277588946, -963927473, 252916513, -1067619312, 2032675240, -147017356, 2113272949, -1106934269, -1927767793, 940524255, -1350955636, -15817231, 79956845};
    }

    private static final /* synthetic */ b[] e() {
        int i2 = (h + 51) % 128;
        g = i2;
        b[] bVarArr = {a, b, c};
        int i3 = i2 + 85;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            return bVarArr;
        }
        throw null;
    }

    static void init$0() {
        $$a = new byte[]{15, 18, 78, -115};
        $$b = androidx.recyclerview.widget.l.e.DEFAULT_SWIPE_ANIMATION_DURATION;
    }

    private static void k(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int i3;
        int i4;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i5 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = i;
        Class cls = Integer.TYPE;
        char c2 = '0';
        int i10 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i11 = 0;
            i3 = 451735595;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i11])};
                    Object objE = e.e(451735595);
                    if (objE == null) {
                        int iLastIndexOf = TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, c2, i10) + 2218;
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING) + 20;
                        char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 1);
                        byte b2 = (byte) ($$b & 7);
                        byte b3 = (byte) (b2 - 2);
                        objE = e.a(iLastIndexOf, iIndexOf, cAxisFromString, -1131886286, false, $$c(b2, b3, b3), new Class[]{cls});
                    }
                    iArr3[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i5 = i5;
                    c2 = '0';
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        } else {
            i3 = 451735595;
        }
        int i12 = i5;
        int i13 = 1;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = i;
        float f2 = 0.0f;
        if (iArr5 != null) {
            $11 = ($10 + 113) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i14 = 0;
            while (i14 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i14])};
                Object objE2 = e.e(i3);
                if (objE2 == null) {
                    int iIndexOf2 = 2217 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0);
                    int i15 = (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) + 19;
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1);
                    byte b4 = (byte) ($$b & 7);
                    byte b5 = (byte) (b4 - 2);
                    objE2 = e.a(iIndexOf2, i15, cIndexOf, -1131886286, false, $$c(b4, b5, b5), new Class[]{cls});
                }
                iArr6[i14] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i14++;
                cArr = cArr;
                iArr5 = iArr5;
                f2 = 0.0f;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c3 = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            int i17 = iArr[i16];
            char c4 = (char) (i17 >> 16);
            cArr3[c3] = c4;
            char c5 = (char) i17;
            cArr3[i13] = c5;
            int i18 = 16;
            char c10 = (char) (iArr[i16 + 1] >> 16);
            cArr3[i12] = c10;
            char c11 = (char) iArr[i16 + 1];
            char c12 = 3;
            cArr3[3] = c11;
            nVar.e = (c4 << 16) + c5;
            nVar.b = (c10 << 16) + c11;
            com.e.b.n.a(iArr4);
            int i19 = 0;
            while (i19 < i18) {
                int i20 = $11 + 75;
                $10 = i20 % 128;
                if (i20 % 2 != 0) {
                    int i21 = nVar.e ^ iArr4[i19];
                    nVar.e = i21;
                    int iD = com.e.b.n.d(i21);
                    Object[] objArr4 = new Object[4];
                    objArr4[c12] = nVar;
                    objArr4[i12] = nVar;
                    objArr4[i13] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = e.a(1199 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 17 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), (char) (Process.myPid() >> 22), -1545368315, false, $$c(b10, b11, b11), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i19 += 59;
                    i18 = i18;
                    c12 = c12;
                } else {
                    int i22 = nVar.e ^ iArr4[i19];
                    nVar.e = i22;
                    int iD2 = com.e.b.n.d(i22);
                    Object[] objArr5 = new Object[4];
                    objArr5[c12] = nVar;
                    objArr5[i12] = nVar;
                    objArr5[i13] = Integer.valueOf(iD2);
                    objArr5[0] = nVar;
                    Object objE4 = e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = e.a((ViewConfiguration.getMinimumFlingVelocity() >> i18) + 1199, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 19, (char) ((Process.getThreadPriority(0) + 20) >> 6), -1545368315, false, $$c(b12, b13, b13), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i19++;
                }
                $11 = ($10 + 5) % 128;
                i18 = i18;
                c12 = c12;
            }
            char c13 = c12;
            int i23 = nVar.e;
            int i24 = nVar.b;
            nVar.e = i24;
            nVar.b = i23;
            int i25 = i23 ^ iArr4[i18];
            nVar.b = i25;
            int i26 = iArr4[17] ^ i24;
            nVar.e = i26;
            cArr3[0] = (char) (i26 >>> 16);
            cArr3[i13] = (char) i26;
            cArr3[i12] = (char) (i25 >>> 16);
            cArr3[c13] = (char) i25;
            com.e.b.n.a(iArr4);
            int i27 = nVar.d;
            cArr2[i27 * 2] = cArr3[0];
            cArr2[(i27 * 2) + 1] = cArr3[i13];
            cArr2[(i27 * 2) + 2] = cArr3[i12];
            cArr2[(i27 * 2) + 3] = cArr3[c13];
            Object[] objArr6 = new Object[i12];
            objArr6[i13] = nVar;
            objArr6[0] = nVar;
            Object objE5 = e.e(1813404730);
            if (objE5 == null) {
                i4 = i13;
                byte b14 = (byte) i4;
                byte b15 = (byte) (b14 - 1);
                objE5 = e.a(View.resolveSize(0, 0) + 1199, 18 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), -898472669, false, $$c(b14, b15, b15), new Class[]{Object.class, Object.class});
            } else {
                i4 = i13;
            }
            ((Method) objE5).invoke(null, objArr6);
            i13 = i4;
            c3 = 0;
            i12 = 2;
        }
    }

    public static b valueOf(String str) {
        int i2 = g + 37;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            Enum.valueOf(b.class, str);
            throw null;
        }
        b bVar = (b) Enum.valueOf(b.class, str);
        g = (h + 103) % 128;
        return bVar;
    }

    public static b[] values() {
        int i2 = g + 91;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return (b[]) e.clone();
        }
        int i3 = 23 / 0;
        return (b[]) e.clone();
    }

    @NotNull
    public final String a() {
        int i2 = g + 33;
        h = i2 % 128;
        int i3 = i2 % 2;
        String str = this.d;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return str;
    }
}
