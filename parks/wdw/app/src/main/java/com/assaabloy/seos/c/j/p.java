package com.assaabloy.seos.c.j;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class p {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static char b;
    private static char[] c;
    private static boolean d;
    private static int e;
    private static int g;
    private static boolean h;
    private static int i;

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$e(short r6, int r7, short r8) {
        /*
            int r8 = r8 + 69
            int r7 = r7 * 3
            int r0 = r7 + 1
            byte[] r1 = com.assaabloy.seos.c.j.p.$$c
            int r6 = r6 * 3
            int r6 = 4 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r1
            int r8 = r8 + 1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.p.$$e(short, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        i = 0;
        g = 1;
        c = new char[]{49165, 62947, 62909, 62966, 62960, 62928, 62967, 49160, 62962, 62953, 62941, 62971, 62945, 62974, 62950, 62965, 62954, 62973, 62899, 62961, 62915, 49163, 62968, 62951, 62944, 62970, 62964, 62955, 49164, 62972, 62975, 49162, 62882, 62936, 62938, 62930};
        b = (char) 49167;
        a = new char[]{10330, 10351, 10331, 10323, 10349, 10320, 10325, 10362, 10329, 10332, 10307, 10324, 10355, 10304, 10328, 10334, 10333, 10327, 10338, 10321, 10365, 10348, 10350, 10266, 10255, 10359, 10322, 10265, 10267};
        e = 359803080;
        d = true;
        h = true;
    }

    public static <T, R> List<R> b(Iterable<T> iterable, n<T, R> nVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        g = (i + 59) % 128;
        while (it.hasNext()) {
            int i2 = g + 73;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(nVar.apply(it.next()));
                int i3 = 48 / 0;
            } else {
                arrayList.add(nVar.apply(it.next()));
            }
            i = (g + 105) % 128;
        }
        return arrayList;
    }

    public static <T> int c(Iterable<T> iterable, s<T> sVar) {
        i = (g + 61) % 128;
        Iterator<T> it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (sVar.test(it.next())) {
                return i2;
            }
            i2++;
            g = (i + 107) % 128;
        }
        return -1;
    }

    public static <T> boolean d(Iterable<T> iterable, s<T> sVar) {
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            g = (i + 5) % 128;
            if (sVar.test(it.next())) {
                g = (i + 89) % 128;
                return true;
            }
        }
        return false;
    }

    public static <T> List<T> e(List<T> list) {
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.remove(0);
            return arrayList;
        }
        int i2 = (g + 119) % 128;
        i = i2;
        g = (i2 + 23) % 128;
        return list;
    }

    private static void f(byte b2, int i2, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        char c2;
        int length;
        char[] cArr;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 51) % 128;
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr3 = c;
        Class cls = Integer.TYPE;
        int i4 = -725354824;
        float f = 0.0f;
        char c3 = 2;
        int i5 = 0;
        if (cArr3 != null) {
            int i10 = $11 + 79;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                length = cArr3.length;
                cArr = new char[length];
            } else {
                length = cArr3.length;
                cArr = new char[length];
            }
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 20 - Color.argb(0, 0, 0, 0), (char) (15339 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1))), 1923600289, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                    }
                    cArr[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i11++;
                    i4 = i4;
                    c3 = c3;
                    f = 0.0f;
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
        int i12 = i4;
        char c4 = c3;
        Object[] objArr3 = {Integer.valueOf(b)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i12);
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2118 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20, (char) (ImageFormat.getBitsPerPixel(0) + 15339), 1923600289, false, $$e(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i2];
        if (i2 % 2 != 0) {
            int i13 = $10;
            int i14 = i13 + 31;
            $11 = i14 % 128;
            if (i14 % 2 == 0) {
                i3 = i2 + 93;
                cArr4[i3] = (char) (cArr2[i3] >>> b2);
            } else {
                i3 = i2 - 1;
                cArr4[i3] = (char) (cArr2[i3] - b2);
            }
            $11 = (i13 + 15) % 128;
        } else {
            i3 = i2;
        }
        char c5 = 1;
        if (i3 > 1) {
            fVar.a = 0;
            while (true) {
                int i15 = fVar.a;
                if (i15 >= i3) {
                    break;
                }
                char c10 = cArr2[i15];
                fVar.c = c10;
                char c11 = cArr2[i15 + 1];
                fVar.d = c11;
                if (c10 == c11) {
                    int i16 = $11 + 15;
                    $10 = i16 % 128;
                    if (i16 % 2 != 0) {
                        cArr4[i15] = (char) (c10 >> b2);
                        cArr4[i15] = (char) (c11 >>> b2);
                    } else {
                        cArr4[i15] = (char) (c10 - b2);
                        cArr4[i15 + 1] = (char) (c11 - b2);
                    }
                    c2 = c5;
                    i5 = i5;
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
                    objArr4[c4] = Integer.valueOf(cCharValue);
                    objArr4[c5] = fVar;
                    objArr4[i5] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    c2 = c5;
                    if (objE3 == null) {
                        int iAxisFromString = MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 2387;
                        int scrollBarSize = 17 - (ViewConfiguration.getScrollBarSize() >> 8);
                        char c12 = (char) (4679 - (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iAxisFromString, scrollBarSize, c12, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i17 = fVar.j;
                    if (iIntValue == i17) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[c4] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[i5] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int absoluteGravity = Gravity.getAbsoluteGravity(i5, i5) + 1199;
                            int i18 = 18 - (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                            char offsetBefore = (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, i5);
                            byte b11 = (byte) i5;
                            byte b12 = b11;
                            String str$$e = $$e(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(absoluteGravity, i18, offsetBefore, -1162113200, false, str$$e, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i19 = (fVar.e * cCharValue) + fVar.j;
                        int i20 = fVar.a;
                        cArr4[i20] = cArr3[iIntValue2];
                        cArr4[i20 + 1] = cArr3[i19];
                    } else {
                        i5 = i5;
                        int i21 = fVar.b;
                        int i22 = fVar.e;
                        if (i21 == i22) {
                            $11 = ($10 + 89) % 128;
                            int i23 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i23;
                            int i24 = ((i17 + cCharValue) - 1) % cCharValue;
                            fVar.j = i24;
                            int i25 = (i21 * cCharValue) + i23;
                            int i26 = fVar.a;
                            cArr4[i26] = cArr3[i25];
                            cArr4[i26 + 1] = cArr3[(i22 * cCharValue) + i24];
                        } else {
                            int i27 = (i22 * cCharValue) + fVar.h;
                            int i28 = fVar.a;
                            cArr4[i28] = cArr3[(i21 * cCharValue) + i17];
                            cArr4[i28 + 1] = cArr3[i27];
                        }
                    }
                }
                fVar.a += 2;
                c5 = c2;
                i5 = i5;
            }
        }
        int i29 = i5;
        $10 = ($11 + 21) % 128;
        for (int i30 = i29; i30 < i2; i30++) {
            cArr4[i30] = (char) (cArr4[i30] ^ 13722);
        }
        objArr[i29] = new String(cArr4);
    }

    static void init$0() {
        $$a = new byte[]{47, 108, 6, -120};
        $$b = 157;
    }

    static void init$1() {
        $$c = new byte[]{16, -75, -60, -113};
        $$d = 234;
    }

    private static void j(int[] iArr, int i2, String str, String str2, Object[] objArr) throws Throwable {
        long j;
        char[] cArr;
        int length;
        char[] cArr2;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            $10 = ($11 + 45) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.i iVar = new com.e.b.i();
        char[] cArr3 = a;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i3 = $11 + 77;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            j = -1;
            for (int i4 = 0; i4 < length; i4++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i4])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1324525669);
                    if (objE == null) {
                        objE = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 281, 47 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), 392785538, false, "i", new Class[]{cls});
                    }
                    cArr2[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        } else {
            j = -1;
        }
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1931699853);
        if (objE2 == null) {
            byte b2 = (byte) 0;
            byte b3 = b2;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1677 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), 19 - ExpandableListView.getPackedPositionChild(0L), (char) (8385 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 716742762, false, $$e(b2, b3, (byte) (b3 | 34)), new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
        if (h) {
            int length2 = bArr.length;
            iVar.d = length2;
            char[] cArr4 = new char[length2];
            iVar.a = 0;
            while (true) {
                int i5 = iVar.a;
                int i10 = iVar.d;
                if (i5 >= i10) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i11 = $10 + 17;
                $11 = i11 % 128;
                if (i11 % 2 == 0) {
                    cArr4[i5] = (char) (cArr3[bArr[(i10 >> 1) << i5] >>> i2] * iIntValue);
                    Object[] objArr4 = {iVar, iVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE3 == null) {
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 235, 45 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) (41137 - Color.argb(0, 0, 0, 0)), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                } else {
                    cArr4[i5] = (char) (cArr3[bArr[(i10 - 1) - i5] + i2] - iIntValue);
                    Object[] objArr5 = {iVar, iVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(236 - (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 47, (char) ((SystemClock.currentThreadTimeMillis() > j ? 1 : (SystemClock.currentThreadTimeMillis() == j ? 0 : -1)) + 41136), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
            }
        } else {
            if (d) {
                int i12 = $10 + 71;
                $11 = i12 % 128;
                if (i12 % 2 == 0) {
                    int length3 = charArray.length;
                    iVar.d = length3;
                    cArr = new char[length3];
                    iVar.a = 1;
                } else {
                    int length4 = charArray.length;
                    iVar.d = length4;
                    cArr = new char[length4];
                    iVar.a = 0;
                }
                while (true) {
                    int i13 = iVar.a;
                    int i14 = iVar.d;
                    if (i13 >= i14) {
                        break;
                    }
                    $11 = ($10 + 23) % 128;
                    cArr[i13] = (char) (cArr3[charArray[(i14 - 1) - i13] - i2] - iIntValue);
                    Object[] objArr6 = {iVar, iVar};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(451187971);
                    if (objE5 == null) {
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(237 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 46 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 41137), -1132418022, false, "j", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE5).invoke(null, objArr6);
                }
                String str4 = new String(cArr);
                int i15 = $10 + 9;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length5 = iArr.length;
            iVar.d = length5;
            char[] cArr5 = new char[length5];
            iVar.a = 0;
            while (true) {
                int i16 = iVar.a;
                int i17 = iVar.d;
                if (i16 >= i17) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i18 = $10 + 11;
                $11 = i18 % 128;
                if (i18 % 2 == 0) {
                    cArr5[i16] = (char) (cArr3[iArr[i17 * i16] * i2] % iIntValue);
                } else {
                    cArr5[i16] = (char) (cArr3[iArr[(i17 - 1) - i16] - i2] - iIntValue);
                    i16++;
                }
                iVar.a = i16;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void k(int r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 + 4
            byte[] r0 = com.assaabloy.seos.c.j.p.$$a
            int r9 = r9 * 2
            int r9 = r9 + 1
            int r7 = 100 - r7
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r7 = r9
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2c
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            int r8 = r8 + 1
            if (r4 != r9) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L26:
            r3 = r0[r8]
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r6
        L2c:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.p.k(int, short, short, java.lang.Object[]):void");
    }

    public static void d(long j, long j2) throws Throwable {
        long j3 = j ^ (j2 << 32);
        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1284592905);
        if (objE == null) {
            objE = com.assaabloy.mobilekeys.api.internal.e.a(135 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), 46 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (57293 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 353014766, false, "e", null);
        }
        ((Field) objE).get(null);
        Class cls = (Class) com.assaabloy.mobilekeys.api.internal.e.d(Color.blue(0) + 182, 54 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) Color.blue(0));
        Object[] objArr = new Object[1];
        f((byte) ((ViewConfiguration.getScrollBarSize() >> 8) + 41), 5 - (ViewConfiguration.getScrollBarSize() >> 8), "\u0000\"\t\n㘉", objArr);
        String strIntern = ((String) objArr[0]).intern();
        g = (i + 51) % 128;
        try {
            Object[] objArr2 = new Object[1];
            f((byte) (AndroidCharacter.getMirror('0') + '!'), 21 - Drawable.resolveOpacity(0, 0), "\u0005\n\u0004\u0005\u001c\u0010#\u001d\b\u0010㙇㙇\u001a\u000e\u000e\u0006\u000f\u0001\u0015\u0005㘹", objArr2);
            Method method = Intrinsics.class.getMethod(((String) objArr2[0]).intern(), Object.class, String.class);
            method.setAccessible(true);
            method.invoke(null, cls, strIntern);
            Object[] objArr3 = new Object[1];
            f((byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 63), View.resolveSizeAndState(0, 0, 0) + 7, "\u001b\u0002\u0016\u000b\u0007\u000e㘾", objArr3);
            Method method2 = Class.class.getMethod(((String) objArr3[0]).intern(), null);
            method2.setAccessible(true);
            Object objInvoke = method2.invoke(cls, null);
            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
            if (objE2 == null) {
                objE2 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 703, View.getDefaultSize(0, 0) + 42, (char) (4769 - ((byte) KeyEvent.getModifierMetaStateMask())), -89252875, false, "d", null);
            }
            Object obj = ((Field) objE2).get(null);
            Object[] objArr4 = {objInvoke};
            Object[] objArr5 = new Object[1];
            f((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 114), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 10, "\u0005\u001c\u0017\u001d\u0007\u001a\f\u001d\u0003\t㙕", objArr5);
            Method method3 = HashMap.class.getMethod(((String) objArr5[0]).intern(), Object.class);
            method3.setAccessible(true);
            if (!((Boolean) method3.invoke(obj, objArr4)).booleanValue()) {
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
                if (objE3 == null) {
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 42 - KeyEvent.getDeadChar(0, 0), (char) ((Process.myPid() >> 22) + 4770), -89252875, false, "d", null);
                }
                Map map = (Map) ((Field) objE3).get(null);
                Object[] objArr6 = new Object[1];
                j(null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), null, "\u0084\u0083\u0082\u0081", objArr6);
                Object[] objArr7 = {objInvoke, ((String) objArr6[0]).intern()};
                Object[] objArr8 = new Object[1];
                j(null, View.resolveSizeAndState(0, 0, 0) + SignalFilter.MAX_RSSI, null, "\u0084\u008b\u008c\u0082\u0093\u0081\u0089\u0092\u0091\u0091\u0084\u0090\u008f\u008e\u008d\u008c\u008c\u008b\u0088\u008a\u0089\u0088\u0087\u0085\u0084\u0086\u0085", objArr8);
                Method method4 = Intrinsics.class.getMethod(((String) objArr8[0]).intern(), Object.class, String.class);
                method4.setAccessible(true);
                method4.invoke(null, objArr7);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1557674605);
                if (objE4 == null) {
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(704 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 41 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 4770), -88341644, false, "e", null);
                }
                ((Field) objE4).get(null);
                Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(1553980521);
                if (objE5 == null) {
                    objE5 = com.assaabloy.mobilekeys.api.internal.e.a(View.MeasureSpec.getSize(0) + 704, TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 42, (char) (4769 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0)), -84155024, false, "a", null);
                }
                try {
                    Object[] objArr9 = {cls, ((Field) objE5).get(null)};
                    Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(1371415677);
                    if (objE6 == null) {
                        objE6 = com.assaabloy.mobilekeys.api.internal.e.a(746 - View.resolveSizeAndState(0, 0, 0), KeyEvent.normalizeMetaState(0) + 43, (char) (1364 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -136700572, false, null, new Class[]{Class.class, com.assaabloy.mobilekeys.common.c.a.e.class});
                    }
                    Object[] objArr10 = {objInvoke, ((Constructor) objE6).newInstance(objArr9)};
                    Object[] objArr11 = new Object[1];
                    j(null, 127 - Drawable.resolveOpacity(0, 0), null, "\u008a\u008b\u008f", objArr11);
                    Method method5 = Map.class.getMethod(((String) objArr11[0]).intern(), Object.class, Object.class);
                    method5.setAccessible(true);
                    method5.invoke(map, objArr10);
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            Object objE7 = com.assaabloy.mobilekeys.api.internal.e.e(1556751084);
            if (objE7 == null) {
                objE7 = com.assaabloy.mobilekeys.api.internal.e.a(703 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), Color.rgb(0, 0, 0) + 16777258, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4771), -89252875, false, "d", null);
            }
            Object obj2 = ((Field) objE7).get(null);
            Object[] objArr12 = new Object[1];
            j(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), null, "\u008a\u0084\u0094", objArr12);
            Method method6 = HashMap.class.getMethod(((String) objArr12[0]).intern(), Object.class);
            method6.setAccessible(true);
            Object objInvoke2 = method6.invoke(obj2, objInvoke);
            Object[] objArr13 = new Object[1];
            f((byte) (120 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 12 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\u0005\n\u0004\u0005\u001c\u0010#\u001d\b\u0010㙮㙮", objArr13);
            Method method7 = Intrinsics.class.getMethod(((String) objArr13[0]).intern(), Object.class);
            method7.setAccessible(true);
            method7.invoke(null, objInvoke2);
            Log4KeysLogger log4KeysLogger = (Log4KeysLogger) objInvoke2;
            Constructor declaredConstructor = StringBuilder.class.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(null);
            Object[] objArr14 = new Object[1];
            f((byte) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 114), (ViewConfiguration.getScrollBarSize() >> 8) + 13, "\u001e\n\u0005\u000f\u0013\u001d\r\u001b\u0000\t\u0018\u0012㘭", objArr14);
            Object[] objArr15 = {((String) objArr14[0]).intern()};
            Object[] objArr16 = new Object[1];
            f((byte) (103 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 6 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0007\u0002\u0002\u0004\f\u000b", objArr16);
            Method method8 = StringBuilder.class.getMethod(((String) objArr16[0]).intern(), String.class);
            method8.setAccessible(true);
            Object objInvoke3 = method8.invoke(objNewInstance, objArr15);
            Object[] objArr17 = {Long.valueOf(j3)};
            Object[] objArr18 = new Object[1];
            f((byte) (MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) + 104), 5 - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "\u0007\u0002\u0002\u0004\f\u000b", objArr18);
            Method method9 = StringBuilder.class.getMethod(((String) objArr18[0]).intern(), Long.TYPE);
            method9.setAccessible(true);
            Object objInvoke4 = method9.invoke(objInvoke3, objArr17);
            Object[] objArr19 = new Object[1];
            j(null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + SignalFilter.MAX_RSSI, null, "\u0094\u0081\u0092\u0090\u008a\u0095\u0089\u008a", objArr19);
            Method method10 = StringBuilder.class.getMethod(((String) objArr19[0]).intern(), null);
            method10.setAccessible(true);
            Object[] objArr20 = {method10.invoke(objInvoke4, null)};
            Object[] objArr21 = new Object[1];
            j(null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, null, "\u0094\u008b\u0097\u0084\u0096", objArr21);
            Method method11 = Log4KeysLogger.class.getMethod(((String) objArr21[0]).intern(), String.class);
            method11.setAccessible(true);
            method11.invoke(log4KeysLogger, objArr20);
            com.assaabloy.mobilekeys.api.internal.b.j.class.getField("b").setBoolean(null, true);
            int i2 = i + 11;
            g = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 == null) {
                throw th3;
            }
            throw cause2;
        }
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public static java.lang.Object[] d(android.content.Context r31, int r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 1728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.seos.c.j.p.d(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
