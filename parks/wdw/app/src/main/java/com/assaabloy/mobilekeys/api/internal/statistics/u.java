package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: loaded from: classes13.dex */
public final class u extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int d;
    private static int[] e;
    private final int b;
    private final int c;

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0021
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r6, int r7, short r8) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.u.$$a
            int r6 = 68 - r6
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2b
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r8 = r8 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2b:
            int r6 = r6 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.u.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        a = 1;
        e = new int[]{1889559555, 2105023515, 1940784126, 1728216451, -1343921592, -1032858320, 540259535, -293793183, -664064432, -1767358885, 534643611, -497942446, -1709877842, -662217536, 220654467, 869895427, -2037406789, 387546183};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(int i, int i2) throws Throwable {
        z.b bVar = z.b.q;
        Object[] objArr = new Object[1];
        f(new int[]{-1713802926, 1453109154, -504595984, 2139691846, 1599780196, 1721703315, 1212785297, 1092844392, -2146925677, -1462206676, 469490302, -1414002525}, 24 - Color.argb(0, 0, 0, 0), objArr);
        Pair pair = TuplesKt.to(((String) objArr[0]).intern(), Integer.valueOf(i));
        Object[] objArr2 = new Object[1];
        f(new int[]{-120609441, -875263560, 2004870998, 288126051, -1574343533, 515748434, 1322140918, -426510051, 1447756894, -645942894, 1578416484, 759816099, -281820345, -2069870741}, ExpandableListView.getPackedPositionGroup(0L) + 25, objArr2);
        super(bVar, pair, TuplesKt.to(((String) objArr2[0]).intern(), Integer.valueOf(i2)));
        this.b = i;
        this.c = i2;
    }

    private static void f(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        com.e.b.n nVar = new com.e.b.n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = e;
        Class cls = Integer.TYPE;
        float f = 0.0f;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            $10 = ($11 + 25) % 128;
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                    if (objE == null) {
                        byte b = (byte) i4;
                        byte b2 = b;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2217 - Color.argb(i4, i4, i4, i4), 20 - (TypedValue.complexToFraction(i4, f, f) > f ? 1 : (TypedValue.complexToFraction(i4, f, f) == f ? 0 : -1)), (char) (1 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1))), -1131886286, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i5++;
                    f = f;
                    i3 = i3;
                    i4 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int i10 = i3;
        float f2 = f;
        int i11 = 1;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = e;
        long j = 0;
        if (iArr5 != null) {
            $11 = ($10 + 51) % 128;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i12 = 0;
            while (i12 < length3) {
                $11 = ($10 + 9) % 128;
                Object[] objArr3 = {Integer.valueOf(iArr5[i12])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(451735595);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1)) + 2216, 20 - (Process.myTid() >> 22), (char) (1 - (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1))), -1131886286, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls});
                }
                iArr6[i12] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i12++;
                j = j;
                cArr = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr3 = cArr;
        long j2 = j;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        nVar.d = 0;
        while (true) {
            int i13 = nVar.d;
            if (i13 >= iArr.length) {
                String str = new String(cArr2, 0, i);
                $11 = ($10 + 59) % 128;
                objArr[0] = str;
                return;
            }
            $11 = ($10 + 67) % 128;
            int i14 = iArr[i13];
            char c = (char) (i14 >> 16);
            cArr3[0] = c;
            char c2 = (char) i14;
            cArr3[i11] = c2;
            char c3 = (char) (iArr[i13 + 1] >> 16);
            cArr3[i10] = c3;
            char c4 = (char) iArr[i13 + 1];
            cArr3[3] = c4;
            nVar.e = (c << 16) + c2;
            nVar.b = (c3 << 16) + c4;
            com.e.b.n.a(iArr4);
            int i15 = 0;
            while (i15 < 16) {
                int i16 = $10 + 73;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    int i17 = nVar.e ^ iArr4[i15];
                    nVar.e = i17;
                    int iD = com.e.b.n.d(i17);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = nVar;
                    objArr4[i10] = nVar;
                    objArr4[i11] = Integer.valueOf(iD);
                    objArr4[0] = nVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE3 == null) {
                        int modifierMetaStateMask = 1198 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int size = 18 - View.MeasureSpec.getSize(0);
                        char capsMode = (char) TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0);
                        byte b5 = (byte) ($$b & 7);
                        byte b10 = (byte) (b5 - 2);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(modifierMetaStateMask, size, capsMode, -1545368315, false, $$c(b5, b10, (byte) (b10 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue;
                    i15 += SignalFilter.MAX_RSSI;
                } else {
                    int i18 = nVar.e ^ iArr4[i15];
                    nVar.e = i18;
                    int iD2 = com.e.b.n.d(i18);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = nVar;
                    objArr5[i10] = nVar;
                    objArr5[i11] = Integer.valueOf(iD2);
                    objArr5[0] = nVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                    if (objE4 == null) {
                        int size2 = View.MeasureSpec.getSize(0) + 1199;
                        int iArgb = 18 - Color.argb(0, 0, 0, 0);
                        char c5 = (char) (ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1));
                        byte b11 = (byte) ($$b & 7);
                        byte b12 = (byte) (b11 - 2);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(size2, iArgb, c5, -1545368315, false, $$c(b11, b12, (byte) (b12 - 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                    nVar.e = nVar.b;
                    nVar.b = iIntValue2;
                    i15++;
                }
            }
            int i19 = nVar.e;
            int i20 = nVar.b;
            nVar.e = i20;
            nVar.b = i19;
            int i21 = i19 ^ iArr4[16];
            nVar.b = i21;
            int i22 = i20 ^ iArr4[17];
            nVar.e = i22;
            cArr3[0] = (char) (i22 >>> 16);
            cArr3[i11] = (char) i22;
            cArr3[i10] = (char) (i21 >>> 16);
            cArr3[3] = (char) i21;
            com.e.b.n.a(iArr4);
            int i23 = nVar.d;
            cArr2[i23 * 2] = cArr3[0];
            cArr2[(i23 * 2) + 1] = cArr3[i11];
            cArr2[(i23 * 2) + 2] = cArr3[i10];
            cArr2[(i23 * 2) + 3] = cArr3[3];
            int i24 = i10;
            Object[] objArr6 = new Object[i24];
            objArr6[i11] = nVar;
            objArr6[0] = nVar;
            Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE5 == null) {
                i2 = i11;
                byte b13 = (byte) i2;
                byte b14 = (byte) (b13 - 1);
                objE5 = com.assaabloy.mobilekeys.api.internal.e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 1200, TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 19, (char) View.combineMeasuredStates(0, 0), -898472669, false, $$c(b13, b14, (byte) (b14 - 1)), new Class[]{Object.class, Object.class});
            } else {
                i2 = i11;
            }
            ((Method) objE5).invoke(null, objArr6);
            i10 = i24;
            i11 = i2;
        }
    }

    static void init$0() {
        $$a = new byte[]{47, 108, 6, -120};
        $$b = 218;
    }

    public final int b() {
        int i = d;
        int i2 = this.b;
        int i3 = i + 57;
        a = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    public final int c() {
        int i = (a + 41) % 128;
        d = i;
        int i2 = this.c;
        int i3 = i + 81;
        a = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 58 / 0;
        }
        return i2;
    }
}
