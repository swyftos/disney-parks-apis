package com.assaabloy.mobilekeys.api.internal.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class i implements e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int b;
    private static long d;
    private static int[] e;
    private final boolean c = true;

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = com.assaabloy.mobilekeys.api.internal.d.i.$$a
            int r8 = r8 + 65
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r7
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r1
            r1 = r8
            r8 = r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.i.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        a = 1;
        e = new int[]{601101939, 1152678389, 1760658414, 768709050, 399104403, 1938937041, -1244630760, -968970501, -255770182, 1226704133, 1719072126, -1720560536, -495867457, -1823558291, 787861604, 1223071806, 24445223, 518613057};
        d = 3301404652870796515L;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] c(android.content.Context r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 1530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.d.i.c(android.content.Context, int, int):java.lang.Object[]");
    }

    private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        int i4;
        long j;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i5 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = e;
        Class cls = Integer.TYPE;
        float f = 0.0f;
        int i10 = 16;
        int i11 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            i4 = 451735595;
            int[] iArr3 = new int[length];
            int i12 = 0;
            j = 0;
            while (i12 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i12])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        byte b2 = (byte) i11;
                        byte b3 = b2;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((PointF.length(f, f) > f ? 1 : (PointF.length(f, f) == f ? 0 : -1)) + 2217, 21 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1131886286, false, $$c(b2, b3, (byte) (b3 + 3)), new Class[]{cls});
                    }
                    iArr3[i12] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i12++;
                    $10 = ($11 + 61) % 128;
                    i5 = i5;
                    i10 = i10;
                    f = 0.0f;
                    i11 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            i2 = i5;
            i3 = i10;
            $11 = ($10 + 105) % 128;
            iArr2 = iArr3;
        } else {
            i2 = 2;
            i3 = 16;
            i4 = 451735595;
            j = 0;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = e;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            $10 = ($11 + 97) % 128;
            int i13 = 0;
            while (i13 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i13])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2217, Drawable.resolveOpacity(0, 0) + 20, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), -1131886286, false, $$c(b4, b5, (byte) (b5 + 3)), new Class[]{cls});
                }
                iArr6[i13] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i13++;
                cArr = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        char c = 0;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i14 = nVar.d;
            if (i14 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            int i15 = iArr[i14];
            char c2 = (char) (i15 >> 16);
            cArr3[c] = c2;
            char c3 = (char) i15;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i14 + 1] >> 16);
            cArr3[i2] = c4;
            char c5 = (char) iArr[i14 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            com.e.b.n.a(iArr4);
            $11 = ($10 + 37) % 128;
            int i16 = 0;
            while (i16 < i3) {
                int i17 = $10 + 1;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    int i18 = nVar.e ^ iArr4[i16];
                    nVar.e = i18;
                    int iD = com.e.b.n.d(i18);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i2] = nVar;
                    objArr4[1] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)) + 1199, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 18, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1545368315, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i16 += 16;
                } else {
                    int i19 = nVar.e ^ iArr4[i16];
                    nVar.e = i19;
                    int iD2 = com.e.b.n.d(i19);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i2] = nVar;
                    objArr5[1] = Integer.valueOf(iD2);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = b12;
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((-16776017) - Color.rgb(0, 0, 0), KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 18, (char) ((-1) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING)), -1545368315, false, $$c(b12, b13, (byte) (b13 + 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i16++;
                }
                i3 = 16;
            }
            int i20 = nVar.e;
            int i21 = nVar.b;
            nVar.e = i21;
            nVar.b = i20;
            i3 = 16;
            int i22 = i20 ^ iArr4[16];
            nVar.b = i22;
            int i23 = i21 ^ iArr4[17];
            nVar.e = i23;
            cArr3[0] = (char) (i23 >>> 16);
            cArr3[1] = (char) i23;
            cArr3[i2] = (char) (i22 >>> 16);
            cArr3[3] = (char) i22;
            com.e.b.n.a(iArr4);
            int i24 = nVar.d;
            cArr2[i24 * 2] = cArr3[0];
            cArr2[(i24 * 2) + 1] = cArr3[1];
            cArr2[(i24 * 2) + 2] = cArr3[i2];
            cArr2[(i24 * 2) + 3] = cArr3[3];
            int i25 = i2;
            Object[] objArr6 = new Object[i25];
            objArr6[1] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                byte b14 = (byte) 0;
                byte b15 = b14;
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(ExpandableListView.getPackedPositionChild(j) + 1200, 18 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8), -898472669, false, $$c(b14, b15, (byte) (b15 + 2)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE5).invoke(null, objArr6);
            i2 = i25;
            c = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0160  */
    /* JADX WARN: Code duplicated, block: B:38:0x0161  */
    private static void g(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        float f;
        int i2;
        if (str != null) {
            int i3 = $11 + 17;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.j jVar = new com.e.b.j();
        jVar.c = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        jVar.d = 0;
        $11 = ($10 + 15) % 128;
        while (true) {
            int i4 = jVar.d;
            if (i4 >= cArr.length) {
                break;
            }
            $10 = ($11 + 55) % 128;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i4]), jVar, jVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                if (objE == null) {
                    f = 0.0f;
                    byte b2 = (byte) 0;
                    i2 = -1500649909;
                    byte b3 = b2;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1235, 19 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) View.MeasureSpec.makeMeasureSpec(0, 0), 699471353, false, $$c(b2, b3, (byte) (b3 | 57)), new Class[]{Integer.TYPE, Object.class, Object.class});
                } else {
                    f = 0.0f;
                    i2 = -1500649909;
                }
                jArr[i4] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (d ^ (-7096014240360990763L));
                Object[] objArr3 = {jVar, jVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 976, 19 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1)), (char) (8784 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 15327058, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
        char[] cArr2 = new char[length];
        jVar.d = 0;
        $11 = ($10 + 103) % 128;
        while (true) {
            int i5 = jVar.d;
            if (i5 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            $11 = ($10 + 11) % 128;
            cArr2[i5] = (char) jArr[i5];
            Object[] objArr4 = {jVar, jVar};
            Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
            if (objE3 == null) {
                byte b10 = (byte) 0;
                byte b11 = b10;
                objE3 = com.assaabloy.mobilekeys.api.internal.e.a(976 - (Process.myPid() >> 22), Color.blue(0) + 19, (char) (8785 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 15327058, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
            }
            ((Method) objE3).invoke(null, objArr4);
        }
    }

    static void init$0() {
        $$a = new byte[]{85, -66, 11, 93};
        $$b = 191;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.e
    public final void a() {
        int i = a + 101;
        b = i % 128;
        if (i % 2 != 0) {
            int i2 = 44 / 0;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.d.e
    public final boolean e() {
        int i = b + 97;
        int i2 = i % 128;
        a = i2;
        int i3 = i % 2;
        boolean z = this.c;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        int i5 = i2 + 107;
        b = i5 % 128;
        if (i5 % 2 != 0) {
            int i10 = 53 / 0;
        }
        return z;
    }
}
