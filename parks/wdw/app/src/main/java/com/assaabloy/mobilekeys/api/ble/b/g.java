package com.assaabloy.mobilekeys.api.ble.b;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.Device;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char[] b;
    private static int c;
    private static char e;

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r6, short r7, byte r8) {
        /*
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r8 = r8 + 69
            byte[] r0 = com.assaabloy.mobilekeys.api.ble.b.g.$$a
            int r6 = r6 * 3
            int r6 = 1 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r0
            r4 = r2
            r0 = r8
            r8 = r7
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            int r7 = r7 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r7 = r7 + r0
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.ble.b.g.$$c(int, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        a = 0;
        c = 1;
        b = new char[]{62918, 62940, 62941, 62916, 62936, 62937, 62938, 62939, 62943};
        e = (char) 49162;
    }

    @NotNull
    public static final String a(@Nullable Device device) throws Throwable {
        String strAddress;
        if (device != null) {
            strAddress = device.address();
        } else {
            a = (c + 97) % 128;
            strAddress = null;
        }
        if (strAddress != null) {
            return strAddress;
        }
        Object[] objArr = new Object[1];
        d((byte) (View.resolveSize(0, 0) + 117), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 6, "\u0001\u0000\u0005\u0001\u0000\u0004㙉", objArr);
        String strIntern = ((String) objArr[0]).intern();
        a = (c + 103) % 128;
        return strIntern;
    }

    private static void d(byte b2, int i, String str, Object[] objArr) throws Throwable {
        int i2;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = b;
        Class cls = Integer.TYPE;
        int i3 = -725354824;
        long j = 0;
        int i4 = 0;
        if (cArr != null) {
            $10 = ($11 + 97) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2118;
                        int iArgb = Color.argb(0, 0, 0, 0) + 20;
                        char c2 = (char) (15339 - (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)));
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarFadeDuration, iArgb, c2, 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                    }
                    cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i5++;
                    i3 = i3;
                    j = j;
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
        int i10 = i3;
        long j2 = j;
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i10);
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getPressedStateDuration() >> 16) + 2118, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20, (char) ((ExpandableListView.getPackedPositionForGroup(0) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j2 ? 0 : -1)) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
        } else {
            i2 = i;
        }
        char c3 = 1;
        if (i2 > 1) {
            fVar.a = 0;
            while (true) {
                int i11 = fVar.a;
                if (i11 >= i2) {
                    break;
                }
                char c4 = charArray[i11];
                fVar.c = c4;
                char c5 = charArray[i11 + 1];
                fVar.d = c5;
                if (c4 == c5) {
                    cArr3[i11] = (char) (c4 - b2);
                    cArr3[i11 + 1] = (char) (c5 - b2);
                    c3 = c3;
                    i4 = i4;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[c3] = fVar;
                    objArr4[i4] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int edgeSlop = 2386 - (ViewConfiguration.getEdgeSlop() >> 16);
                        int i12 = (ExpandableListView.getPackedPositionForChild(i4, i4) > j2 ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == j2 ? 0 : -1)) + 18;
                        char fadingEdgeLength = (char) (4679 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(edgeSlop, i12, fadingEdgeLength, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i13 = fVar.j;
                    if (iIntValue == i13) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[c3] = fVar;
                        objArr5[i4] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iMakeMeasureSpec = 1199 - View.MeasureSpec.makeMeasureSpec(i4, i4);
                            int i14 = (ExpandableListView.getPackedPositionForGroup(i4) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == j2 ? 0 : -1)) + 18;
                            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(j2) + 1);
                            byte b11 = (byte) i4;
                            byte b12 = b11;
                            String str$$c = $$c(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iMakeMeasureSpec, i14, packedPositionChild, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i15 = (fVar.e * cCharValue) + fVar.j;
                        int i16 = fVar.a;
                        cArr3[i16] = cArr[iIntValue2];
                        cArr3[i16 + 1] = cArr[i15];
                    } else {
                        i4 = i4;
                        int i17 = fVar.b;
                        int i18 = fVar.e;
                        if (i17 == i18) {
                            $10 = ($11 + 51) % 128;
                            int i19 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i19;
                            int i20 = ((i13 + cCharValue) - 1) % cCharValue;
                            fVar.j = i20;
                            int i21 = (i18 * cCharValue) + i20;
                            int i22 = fVar.a;
                            cArr3[i22] = cArr[(i17 * cCharValue) + i19];
                            cArr3[i22 + 1] = cArr[i21];
                        } else {
                            int i23 = (i17 * cCharValue) + i13;
                            int i24 = (i18 * cCharValue) + fVar.h;
                            int i25 = fVar.a;
                            cArr3[i25] = cArr[i23];
                            cArr3[i25 + 1] = cArr[i24];
                        }
                    }
                }
                fVar.a += 2;
                c3 = c3;
                i4 = i4;
            }
        }
        int i26 = i4;
        $11 = ($10 + 51) % 128;
        for (int i27 = i26; i27 < i; i27++) {
            cArr3[i27] = (char) (cArr3[i27] ^ 13722);
        }
        objArr[i26] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{24, -63, -23, 94};
        $$b = 13;
    }
}
