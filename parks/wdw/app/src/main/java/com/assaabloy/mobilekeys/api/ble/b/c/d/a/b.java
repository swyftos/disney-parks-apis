package com.assaabloy.mobilekeys.api.ble.b.c.d.a;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.n;
import com.e.b.q;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long e;
    private static int[] j;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, byte r6, int r7) {
        /*
            int r7 = r7 + 66
            int r6 = r6 * 3
            int r0 = r6 + 1
            int r5 = r5 * 3
            int r5 = 4 - r5
            byte[] r1 = com.assaabloy.mobilekeys.api.ble.b.c.d.a.b.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r1[r5]
        L24:
            int r5 = r5 + 1
            int r4 = -r4
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.a.b.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 3366833590180394460L;
        j = new int[]{2135806051, 904696393, 2042685555, -859125413, -1892409505, 936147904, -1988898017, -447763678, 669833372, 1481343237, 1737011627, -820416694, 118641489, 586276192, 1885143818, 25450987, -1518808358, 568789576};
    }

    public b(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(android.content.Context r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 1266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.c.d.a.b.c(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        int i2 = $10 + 85;
        $11 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(e ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        $10 = ($11 + 29) % 128;
        while (true) {
            int i3 = qVar.b;
            if (i3 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 43) % 128;
            int i4 = i3 - 4;
            qVar.e = i4;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i3] ^ cArrA[i3 % 4]), Long.valueOf(i4), Long.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int edgeSlop = 1982 - (ViewConfiguration.getEdgeSlop() >> 16);
                    int i5 = 20 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    byte b = (byte) 0;
                    String str$$c = $$c(b, b, (byte) (-$$a[3]));
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i5, keyRepeatTimeout, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2078 - ImageFormat.getBitsPerPixel(0), 20 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (56878 - (ViewConfiguration.getTapTimeout() >> 16)), 1600006126, false, $$c(b2, b3, (byte) (b3 | 41)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    private static void g(int[] iArr, int i, Object[] objArr) throws Throwable {
        long j2;
        n nVar = new n();
        char[] cArr = new char[4];
        int i2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = j;
        Class cls = Integer.TYPE;
        int i3 = 16;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            j2 = 0;
            int[] iArr3 = new int[length];
            int i5 = 0;
            while (i5 < length) {
                int i10 = $11 + 61;
                int i11 = i2;
                $10 = i10 % 128;
                if (i10 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                        if (objE == null) {
                            int scrollDefaultDelay = 2217 - (ViewConfiguration.getScrollDefaultDelay() >> i3);
                            int i12 = 20 - (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1));
                            char offsetAfter = (char) TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, i4);
                            byte b = (byte) i4;
                            byte b2 = b;
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollDefaultDelay, i12, offsetAfter, -1131886286, false, $$c(b, b2, (byte) (b2 + 2)), new Class[]{cls});
                        }
                        iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    i3 = i3;
                    Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(0, 0, 0, 0) + 2217, Color.argb(0, 0, 0, 0) + 20, (char) View.MeasureSpec.getMode(0), -1131886286, false, $$c(b3, b4, (byte) (b4 + 2)), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                    i5++;
                }
                i2 = i11;
                i3 = i3;
                i4 = 0;
            }
            iArr2 = iArr3;
        } else {
            j2 = 0;
        }
        int i13 = i2;
        int i14 = i3;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = j;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i15 = 0;
            while (i15 < length3) {
                $11 = ($10 + 31) % 128;
                Object[] objArr4 = {Integer.valueOf(iArr5[i15])};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = b5;
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(2216 - ExpandableListView.getPackedPositionChild(j2), 20 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (char) View.resolveSizeAndState(0, 0, 0), -1131886286, false, $$c(b5, b10, (byte) (b10 + 2)), new Class[]{cls});
                }
                iArr6[i15] = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                i15++;
                $11 = ($10 + 45) % 128;
                cArr = cArr;
                iArr5 = iArr5;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i16 = nVar.d;
            if (i16 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i17 = iArr[i16];
            char c2 = (char) (i17 >> 16);
            cArr3[c] = c2;
            char c3 = (char) i17;
            char c4 = 1;
            cArr3[1] = c3;
            char c5 = (char) (iArr[i16 + 1] >> 16);
            cArr3[i13] = c5;
            char c10 = (char) iArr[i16 + 1];
            cArr3[3] = c10;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c5 << 16) + c10;
            n.a(iArr4);
            int i18 = 0;
            while (i18 < i14) {
                int i19 = nVar.e ^ iArr4[i18];
                nVar.e = i19;
                int iD = n.d(i19);
                Object[] objArr5 = new Object[4];
                objArr5[3] = nVar;
                objArr5[i13] = nVar;
                objArr5[c4] = Integer.valueOf(iD);
                objArr5[0] = nVar;
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE4 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), 18 - View.MeasureSpec.getSize(0), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), -1545368315, false, $$c(b11, b12, b12), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i18++;
                c4 = c4;
                i14 = 16;
            }
            char c11 = c4;
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            i14 = 16;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[c11] = (char) i23;
            cArr3[i13] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[c11];
            cArr2[(i24 * 2) + 2] = cArr3[i13];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            int i25 = i13;
            Object[] objArr6 = new Object[i25];
            objArr6[c11] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                byte b13 = (byte) 0;
                byte b14 = b13;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(KeyEvent.normalizeMetaState(0) + 1199, View.MeasureSpec.getMode(0) + 18, (char) ExpandableListView.getPackedPositionGroup(j2), -898472669, false, $$c(b13, b14, (byte) (b14 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            i13 = i25;
            c = 0;
        }
    }

    static void init$0() {
        $$a = new byte[]{17, -32, 61, -42};
        $$b = 245;
    }
}
