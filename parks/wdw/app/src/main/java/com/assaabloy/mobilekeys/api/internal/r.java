package com.assaabloy.mobilekeys.api.internal;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public final class r {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static char[] b;
    private static char c;
    private static int d;
    private static int e;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(byte r5, short r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.r.$$a
            int r6 = 70 - r6
            int r5 = r5 * 3
            int r1 = r5 + 1
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r0[r7]
        L24:
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.r.$$c(byte, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        i = 1;
        e = 0;
        a = 1;
        e();
        ExpandableListView.getPackedPositionForGroup(0);
        ViewConfiguration.getScrollBarSize();
        int i2 = d + 9;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static String b() throws Throwable {
        Object obj;
        int i2 = e + 69;
        a = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = new Object[1];
            f((byte) (39 - Color.blue(0)), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 8, "\u0013\b\u000e\u0018\u0012\u0005㘦㘦\u0006\u0004\u0017\u0000\u0010\u000f\u0015\u0006\u0007\u0018\u000b\u000f\u000b\t\u000e\u0003\u0018\u0003\n\u0011\u0017\u0015㙚㙚㙬㙬\n\u000e\u0011\u000b\u0017\u0002\t\u000e\u0000\f\u0013\u000b\b\u000b\u0001\u000e\u0013\u0005\u0018\u0005\u0005\u0010\u0005\u0007\u0012\u0010㘦", objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            f((byte) (Color.blue(0) + 113), 61 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "\u0013\b\u000e\u0018\u0012\u0005㘦㘦\u0006\u0004\u0017\u0000\u0010\u000f\u0015\u0006\u0007\u0018\u000b\u000f\u000b\t\u000e\u0003\u0018\u0003\n\u0011\u0017\u0015㙚㙚㙬㙬\n\u000e\u0011\u000b\u0017\u0002\t\u000e\u0000\f\u0013\u000b\b\u000b\u0001\u000e\u0013\u0005\u0018\u0005\u0005\u0010\u0005\u0007\u0012\u0010㘦", objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        e = (a + 71) % 128;
        return strIntern;
    }

    static void e() {
        b = new char[]{49162, 62945, 62908, 62973, 62966, 49160, 62970, 49163, 62889, 62951, 62974, 62910, 62954, 62975, 62961, 62944, 62972, 62960, 62971, 62947, 62962, 49164, 62909, 62968, 49165};
        c = (char) 49164;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:47:0x0193 A[Catch: all -> 0x02ed, TryCatch #0 {all -> 0x02ed, blocks: (B:14:0x0040, B:16:0x004e, B:18:0x0084, B:22:0x00a9, B:24:0x00b8, B:25:0x00e3, B:45:0x0146, B:47:0x0193, B:49:0x01d8, B:52:0x01ea, B:54:0x0223, B:55:0x0266), top: B:72:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ea A[Catch: all -> 0x02ed, TRY_ENTER, TryCatch #0 {all -> 0x02ed, blocks: (B:14:0x0040, B:16:0x004e, B:18:0x0084, B:22:0x00a9, B:24:0x00b8, B:25:0x00e3, B:45:0x0146, B:47:0x0193, B:49:0x01d8, B:52:0x01ea, B:54:0x0223, B:55:0x0266), top: B:72:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0223 A[Catch: all -> 0x02ed, TryCatch #0 {all -> 0x02ed, blocks: (B:14:0x0040, B:16:0x004e, B:18:0x0084, B:22:0x00a9, B:24:0x00b8, B:25:0x00e3, B:45:0x0146, B:47:0x0193, B:49:0x01d8, B:52:0x01ea, B:54:0x0223, B:55:0x0266), top: B:72:0x0040 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0290  */
    /* JADX WARN: Code duplicated, block: B:59:0x0296  */
    /* JADX WARN: Code duplicated, block: B:60:0x02b8  */
    private static void f(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        float f;
        Object objE;
        int iIntValue;
        int i4;
        int i5;
        int i10;
        Object objE2;
        int length;
        char[] cArr;
        int i11;
        if (str != null) {
            $10 = ($11 + 33) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr3 = b;
        Class cls = Integer.TYPE;
        int i12 = -725354824;
        char c2 = 2;
        int i13 = 0;
        if (cArr3 != null) {
            int i14 = $11 + 105;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                length = cArr3.length;
                cArr = new char[length];
                i11 = 1;
            } else {
                length = cArr3.length;
                cArr = new char[length];
                i11 = 0;
            }
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i11])};
                    Object objE3 = e.e(i12);
                    if (objE3 == null) {
                        byte b3 = (byte) i13;
                        byte b4 = b3;
                        objE3 = e.a(Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING) + 2119, 20 - Color.alpha(i13), (char) (15338 - (Process.myPid() >> 22)), 1923600289, false, $$c(b3, b4, b4), new Class[]{cls});
                    }
                    cArr[i11] = ((Character) ((Method) objE3).invoke(null, objArr2)).charValue();
                    i11++;
                    $11 = ($10 + 39) % 128;
                    i12 = i12;
                    c2 = c2;
                    i13 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr;
        }
        int i15 = i12;
        char c3 = c2;
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objE4 = e.e(i15);
        float f2 = 0.0f;
        if (objE4 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE4 = e.a((ViewConfiguration.getFadingEdgeLength() >> 16) + 2118, Drawable.resolveOpacity(0, 0) + 20, (char) (15338 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 1923600289, false, $$c(b5, b10, b10), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE4).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            i3 = i2 - 1;
            cArr4[i3] = (char) (cArr2[i3] - b2);
        } else {
            i3 = i2;
        }
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i16 = fVar.a;
                if (i16 >= i3) {
                    break;
                }
                int i17 = $10 + 91;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    char c4 = cArr2[i16];
                    fVar.c = c4;
                    char c5 = cArr2[i16];
                    fVar.d = c5;
                    if (c4 == c5) {
                        cArr4[i16] = (char) (fVar.c - b2);
                        cArr4[i16 + 1] = (char) (fVar.d - b2);
                        f = f2;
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
                        objArr4[c3] = Integer.valueOf(cCharValue);
                        objArr4[1] = fVar;
                        f = f2;
                        objArr4[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            int offsetBefore = 2386 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 17;
                            char cAxisFromString = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 4680);
                            Class cls2 = Integer.TYPE;
                            objE = e.a(offsetBefore, absoluteGravity, cAxisFromString, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr4)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = fVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[8] = fVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = fVar;
                            objArr5[4] = fVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[c3] = Integer.valueOf(cCharValue);
                            objArr5[1] = fVar;
                            objArr5[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int packedPositionChild = 1198 - ExpandableListView.getPackedPositionChild(0L);
                                int i18 = 19 - (ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1));
                                char absoluteGravity2 = (char) Gravity.getAbsoluteGravity(0, 0);
                                byte b11 = (byte) 0;
                                byte b12 = (byte) (b11 + 1);
                                String str$$c = $$c(b11, b12, (byte) (b12 - 1));
                                Class cls3 = Integer.TYPE;
                                objE2 = e.a(packedPositionChild, i18, absoluteGravity2, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) objE2).invoke(null, objArr5)).intValue();
                            int i19 = (fVar.e * cCharValue) + fVar.j;
                            int i20 = fVar.a;
                            cArr4[i20] = cArr3[iIntValue2];
                            cArr4[i20 + 1] = cArr3[i19];
                            $10 = ($11 + 79) % 128;
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i21 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i21;
                                int i22 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i22;
                                int i23 = (i10 * cCharValue) + i22;
                                int i24 = fVar.a;
                                cArr4[i24] = cArr3[(i5 * cCharValue) + i21];
                                cArr4[i24 + 1] = cArr3[i23];
                            } else {
                                int i25 = (i5 * cCharValue) + i4;
                                int i26 = (i10 * cCharValue) + fVar.h;
                                int i27 = fVar.a;
                                cArr4[i27] = cArr3[i25];
                                cArr4[i27 + 1] = cArr3[i26];
                            }
                        }
                    }
                } else {
                    char c10 = cArr2[i16];
                    fVar.c = c10;
                    char c11 = cArr2[i16 + 1];
                    fVar.d = c11;
                    if (c10 == c11) {
                        cArr4[i16] = (char) (fVar.c - b2);
                        cArr4[i16 + 1] = (char) (fVar.d - b2);
                        f = f2;
                    } else {
                        Object[] objArr6 = new Object[13];
                        objArr6[12] = fVar;
                        objArr6[11] = Integer.valueOf(cCharValue);
                        objArr6[10] = fVar;
                        objArr6[9] = fVar;
                        objArr6[8] = Integer.valueOf(cCharValue);
                        objArr6[7] = fVar;
                        objArr6[6] = fVar;
                        objArr6[5] = Integer.valueOf(cCharValue);
                        objArr6[4] = fVar;
                        objArr6[3] = fVar;
                        objArr6[c3] = Integer.valueOf(cCharValue);
                        objArr6[1] = fVar;
                        f = f2;
                        objArr6[0] = fVar;
                        objE = e.e(1841057700);
                        if (objE == null) {
                            int offsetBefore2 = 2386 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0);
                            int absoluteGravity3 = Gravity.getAbsoluteGravity(0, 0) + 17;
                            char cAxisFromString2 = (char) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 4680);
                            Class cls4 = Integer.TYPE;
                            objE = e.a(offsetBefore2, absoluteGravity3, cAxisFromString2, -875006275, false, "H", new Class[]{Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class, Object.class, cls4, Object.class});
                        }
                        iIntValue = ((Integer) ((Method) objE).invoke(null, objArr6)).intValue();
                        i4 = fVar.j;
                        if (iIntValue == i4) {
                            Object[] objArr7 = new Object[11];
                            objArr7[10] = fVar;
                            objArr7[9] = Integer.valueOf(cCharValue);
                            objArr7[8] = fVar;
                            objArr7[7] = Integer.valueOf(cCharValue);
                            objArr7[6] = Integer.valueOf(cCharValue);
                            objArr7[5] = fVar;
                            objArr7[4] = fVar;
                            objArr7[3] = Integer.valueOf(cCharValue);
                            objArr7[c3] = Integer.valueOf(cCharValue);
                            objArr7[1] = fVar;
                            objArr7[0] = fVar;
                            objE2 = e.e(484423241);
                            if (objE2 == null) {
                                int packedPositionChild2 = 1198 - ExpandableListView.getPackedPositionChild(0L);
                                int i110 = 19 - (ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1));
                                char absoluteGravity4 = (char) Gravity.getAbsoluteGravity(0, 0);
                                byte b13 = (byte) 0;
                                byte b14 = (byte) (b13 + 1);
                                String str$$c2 = $$c(b13, b14, (byte) (b14 - 1));
                                Class cls5 = Integer.TYPE;
                                objE2 = e.a(packedPositionChild2, i110, absoluteGravity4, -1162113200, false, str$$c2, new Class[]{Object.class, Object.class, cls5, cls5, Object.class, Object.class, cls5, cls5, Object.class, cls5, Object.class});
                            }
                            int iIntValue3 = ((Integer) ((Method) objE2).invoke(null, objArr7)).intValue();
                            int i111 = (fVar.e * cCharValue) + fVar.j;
                            int i28 = fVar.a;
                            cArr4[i28] = cArr3[iIntValue3];
                            cArr4[i28 + 1] = cArr3[i111];
                            $10 = ($11 + 79) % 128;
                        } else {
                            i5 = fVar.b;
                            i10 = fVar.e;
                            if (i5 == i10) {
                                int i29 = ((fVar.h + cCharValue) - 1) % cCharValue;
                                fVar.h = i29;
                                int i210 = ((i4 + cCharValue) - 1) % cCharValue;
                                fVar.j = i210;
                                int i211 = (i10 * cCharValue) + i210;
                                int i212 = fVar.a;
                                cArr4[i212] = cArr3[(i5 * cCharValue) + i29];
                                cArr4[i212 + 1] = cArr3[i211];
                            } else {
                                int i213 = (i5 * cCharValue) + i4;
                                int i214 = (i10 * cCharValue) + fVar.h;
                                int i215 = fVar.a;
                                cArr4[i215] = cArr3[i213];
                                cArr4[i215 + 1] = cArr3[i214];
                            }
                        }
                    }
                }
                fVar.a += 2;
                f2 = f;
            }
        }
        for (int i30 = 0; i30 < i2; i30++) {
            cArr4[i30] = (char) (cArr4[i30] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{88, 57, -60, -3};
        $$b = 245;
    }
}
