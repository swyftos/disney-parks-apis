package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
public final class m<L, R> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static boolean c;
    private static int d;
    private static int f;
    private static boolean h;
    private static int i;
    private static int j;
    private final L b;
    private final R e;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, short r6, short r7) {
        /*
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r6 = r6 + 102
            int r5 = r5 + 4
            byte[] r1 = com.assaabloy.seos.c.j.m.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r5 = r5 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            r3 = r1[r5]
        L26:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.m.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        f = 0;
        i = 1;
        a = new char[]{10269, 10367, 10336, 10352, 10363, 10354, 10441, 10365, 10362, 10252, 10248, 10255, 10366, 10249, 10353, 10339, 10357, 10364, 10286, 10276, 10268, 10270, 10293, 10266, 10280, 10253, 10267, 10285, 10299, 10254, 10361, 10356, 10265, 10358, 10260, 10256, 10355, 10241, 10300, 10297, 10272, 10359};
        d = 359803113;
        c = true;
        h = true;
        j = -2108220192;
    }

    private m(L l, R r) {
        this.b = l;
        this.e = r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 1394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.m.d(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void g(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr = a;
        Class cls = Integer.TYPE;
        float f2 = 0.0f;
        if (cArr != null) {
            $10 = ($11 + 11) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(282 - View.MeasureSpec.getMode(0), (TypedValue.complexToFraction(0, f2, f2) > f2 ? 1 : (TypedValue.complexToFraction(0, f2, f2) == f2 ? 0 : -1)) + 46, (char) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0)), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i3++;
                    f2 = 0.0f;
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
        Object[] objArr3 = {Integer.valueOf(d)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b = (byte) (-1);
            byte b2 = (byte) (-b);
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1678, View.resolveSizeAndState(0, 0, 0) + 20, (char) (8384 - ((Process.getThreadPriority(0) + 20) >> 6)), 716742762, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (h) {
            $11 = ($10 + 63) % 128;
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr3 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i4 = iVar.a;
                int i5 = iVar.d;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i4] = (char) (cArr[bArr[(i5 - 1) - i4] + i2] - iIntValue);
                Object[] objArr4 = {iVar, iVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(236 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (Process.myTid() >> 22) + 46, (char) (41136 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
                $10 = ($11 + 39) % 128;
            }
        } else if (c) {
            int length3 = charArray.length;
            iVar.d = length3;
            char[] cArr4 = new char[length3];
            iVar.a = 0;
            while (true) {
                int i10 = iVar.a;
                int i11 = iVar.d;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i12 = $11 + 97;
                $10 = i12 % 128;
                if (i12 % 2 != 0) {
                    cArr4[i10] = (char) (cArr[charArray[(i11 + 1) << i10] % i2] >> iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(Color.green(0) + 236, 45 - ImageFormat.getBitsPerPixel(0), (char) (41137 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                } else {
                    cArr4[i10] = (char) (cArr[charArray[(i11 - 1) - i10] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(236 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), 46 - Gravity.getAbsoluteGravity(0, 0), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
            }
        } else {
            int length4 = iArr.length;
            iVar.d = length4;
            char[] cArr5 = new char[length4];
            iVar.a = 0;
            while (true) {
                int i13 = iVar.a;
                int i14 = iVar.d;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i13] = (char) (cArr[iArr[(i14 - 1) - i13] - i2] - iIntValue);
                    iVar.a = i13 + 1;
                }
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{46, 8, 38, 105};
        $$b = 251;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x017c  */
    /* JADX WARN: Code duplicated, block: B:44:0x017d  */
    private static void k(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        int i5;
        Throwable cause;
        if (str != null) {
            int i10 = $11 + 53;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i3];
        int i11 = 0;
        mVar.d = 0;
        while (true) {
            int i12 = mVar.d;
            if (i12 >= i3) {
                break;
            }
            $11 = ($10 + 91) % 128;
            char c2 = cArr[i12];
            mVar.e = c2;
            char c3 = (char) (i4 + c2);
            cArr2[i12] = c3;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(j);
                objArr2[i11] = Integer.valueOf(c3);
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 1274;
                    int iGreen = 19 - Color.green(i11);
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    byte b = (byte) (-1);
                    byte b2 = (byte) (b + 1);
                    String str$$c = $$c(b, b2, b2);
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(pressedStateDuration, iGreen, scrollBarSize, 852698796, false, str$$c, new Class[]{cls, cls});
                }
                cArr2[i12] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = mVar;
                objArr3[i11] = mVar;
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) (-1);
                    byte b4 = (byte) (b3 + 3);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (ExpandableListView.getPackedPositionForGroup(i11) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i11) == 0L ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 4787), -1425669691, false, $$c(b3, b4, (byte) (b4 - 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
                i11 = i11;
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
        int i13 = i11;
        if (i2 > 0) {
            $11 = ($10 + 125) % 128;
            mVar.c = i2;
            char[] cArr3 = new char[i3];
            i5 = i13;
            System.arraycopy(cArr2, i5, cArr3, i5, i3);
            int i14 = mVar.c;
            System.arraycopy(cArr3, i5, cArr2, i3 - i14, i14);
            int i15 = mVar.c;
            System.arraycopy(cArr3, i15, cArr2, i5, i3 - i15);
        } else {
            i5 = i13;
        }
        if (z) {
            char[] cArr4 = new char[i3];
            mVar.d = i5;
            $10 = ($11 + 87) % 128;
            while (true) {
                int i16 = mVar.d;
                if (i16 >= i3) {
                    break;
                }
                cArr4[i16] = cArr2[(i3 - i16) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) (-1);
                    byte b10 = (byte) (b5 + 3);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0) + 1161, 19 - Color.green(0), (char) (4786 - Gravity.getAbsoluteGravity(0, 0)), -1425669691, false, $$c(b5, b10, (byte) (b10 - 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public final <X extends Throwable> R a(n<L, ? extends X> nVar) throws Throwable {
        int i2 = (i + 55) % 128;
        f = i2;
        L l = this.b;
        if (l == null) {
            return this.e;
        }
        int i3 = i2 + 69;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            throw nVar.apply(l);
        }
        X xApply = nVar.apply(l);
        int i4 = 61 / 0;
        throw xApply;
    }

    public final L b() throws Throwable {
        int i2 = (f + 43) % 128;
        i = i2;
        L l = this.b;
        if (l == null) {
            Object[] objArr = new Object[1];
            k(12 - View.MeasureSpec.getMode(0), true, "\u0006\b\uffc1\u0010\u0015\uffc1\b\u000f\n\u001a\u0013\ufff5\u0006\u0016\r\u0002\u0017\uffc1\u0001\u0015\u0007\u0006\r\u0001\uffc1\u0015\u000f\u0006\u0014\u0003\u0002\uffc1\u0015", Drawable.resolveOpacity(0, 0) + 33, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 167, objArr);
            throw new NoSuchElementException(((String) objArr[0]).intern());
        }
        int i3 = i2 + 63;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            return l;
        }
        throw null;
    }

    public final boolean c() {
        int i2 = i;
        int i3 = i2 + 23;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this.e == null) {
            return false;
        }
        int i4 = (i2 + 79) % 128;
        f = i4;
        i = (i4 + 93) % 128;
        return true;
    }

    public final R e() throws Throwable {
        int i2 = i;
        f = (i2 + 111) % 128;
        R r = this.e;
        if (r != null) {
            f = (i2 + 99) % 128;
            return r;
        }
        Object[] objArr = new Object[1];
        g(null, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u008a\u0092\u0091\u008b\u0090\u0087\u008e\u0088\u008f\u0086\u0084\u0082\u008e\u0087\u0088\u0085\u008a\u008d\u008c\u008b\u0087\u0088\u008a\u0086\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
        throw new NoSuchElementException(((String) objArr[0]).intern());
    }

    public static <L, R> m<L, R> c(L l) {
        m<L, R> mVar = new m<>(l, null);
        int i2 = f + 71;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return mVar;
    }

    public static <L, R> m<L, R> b(R r) {
        m<L, R> mVar = new m<>(null, r);
        i = (f + 15) % 128;
        return mVar;
    }
}
