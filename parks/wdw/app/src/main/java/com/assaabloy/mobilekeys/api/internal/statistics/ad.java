package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ad extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;

    @NotNull
    private static final String b;
    private static char[] c;

    @NotNull
    private static final String d;

    @NotNull
    private static final String e;
    private static int h;
    private static int j;

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    private static String $$c(short s, int i, byte b2) {
        int i2 = b2 + 69;
        int i3 = i * 3;
        byte[] bArr = $$a;
        int i4 = 3 - (s * 3);
        byte[] bArr2 = new byte[1 - i3];
        int i5 = 0 - i3;
        int i10 = -1;
        if (bArr == null) {
            i2 = (-i4) + i2;
            i4 = i4;
            bArr = bArr;
            i10 = -1;
        }
        while (true) {
            int i11 = i10 + 1;
            bArr2[i11] = (byte) i2;
            int i12 = i4 + 1;
            if (i11 == i5) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i2 = (-bArr[i12]) + i2;
            i4 = i12;
            bArr = bArr3;
            i10 = i11;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        h = 0;
        j = 1;
        b();
        new b((byte) 0);
        Object[] objArr = new Object[1];
        f((byte) (93 - (ViewConfiguration.getFadingEdgeLength() >> 16)), 10 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0), "\u0002\u0006\u0003\u0006\b\t\u0005\u0000\b\u0004㙆", objArr);
        b = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f((byte) (21 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 6, "\u0007\u0005\u0000\u0005\u0004\f", objArr2);
        e = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        f((byte) (42 - KeyEvent.normalizeMetaState(0)), 9 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), "\u0005\u000b㘠㘠\u000f\u0003\b\u0001\b\u0006", objArr3);
        d = ((String) objArr3[0]).intern();
        j = (h + 57) % 128;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(int i, @NotNull InternalErrorCode internalErrorCode, int i2) {
        super(z.b.l, TuplesKt.to(b, Integer.valueOf(i)), TuplesKt.to(e, internalErrorCode.name()), TuplesKt.to(d, Integer.valueOf(i2)));
        Intrinsics.checkNotNullParameter(internalErrorCode, ResidentOffersDataFactory.EMPTY_STRING);
    }

    static void b() {
        c = new char[]{62950, 62962, 62919, 62975, 62951, 62883, 62912, 62915, 62944, 62972, 62973, 62899, 62969, 62968, 62939, 62960};
        a = (char) 49165;
    }

    private static void f(byte b2, int i, String str, Object[] objArr) throws Throwable {
        int i2;
        long j2;
        char[] charArray = str != null ? str.toCharArray() : str;
        com.e.b.f fVar = new com.e.b.f();
        char[] cArr = c;
        Class cls = Integer.TYPE;
        int i3 = -725354824;
        int i4 = 8;
        int i5 = 0;
        if (cArr != null) {
            $10 = ($11 + 69) % 128;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i10])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i3);
                    if (objE == null) {
                        int iAlpha = 2118 - Color.alpha(i5);
                        int iIndexOf = 20 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING);
                        char windowTouchSlop = (char) (15338 - (ViewConfiguration.getWindowTouchSlop() >> i4));
                        byte b3 = (byte) i5;
                        byte b4 = b3;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iAlpha, iIndexOf, windowTouchSlop, 1923600289, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{cls});
                    }
                    cArr2[i10] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    i10++;
                    i3 = i3;
                    i4 = i4;
                    i5 = 0;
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
        int i11 = i3;
        int i12 = i4;
        Object[] objArr3 = {Integer.valueOf(a)};
        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i11);
        long j3 = 0;
        if (objE2 == null) {
            byte b5 = (byte) 0;
            byte b10 = b5;
            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2117 - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), 21 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 15338), 1923600289, false, $$c(b5, b10, (byte) (b10 + 1)), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
        } else {
            i2 = i;
        }
        char c2 = 1;
        if (i2 > 1) {
            $11 = ($10 + 67) % 128;
            fVar.a = 0;
            while (true) {
                int i13 = fVar.a;
                if (i13 >= i2) {
                    break;
                }
                char c3 = charArray[i13];
                fVar.c = c3;
                char c4 = charArray[i13 + 1];
                fVar.d = c4;
                if (c3 == c4) {
                    cArr3[i13] = (char) (c3 - b2);
                    cArr3[i13 + 1] = (char) (c4 - b2);
                    j2 = j3;
                    c2 = c2;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = fVar;
                    j2 = j3;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = fVar;
                    objArr4[9] = fVar;
                    objArr4[i12] = Integer.valueOf(cCharValue);
                    objArr4[7] = fVar;
                    objArr4[6] = fVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = fVar;
                    objArr4[3] = fVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[c2] = fVar;
                    objArr4[0] = fVar;
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1841057700);
                    if (objE3 == null) {
                        int iRgb = Color.rgb(0, 0, 0) + 16779602;
                        int iMyPid = (Process.myPid() >> 22) + 17;
                        char offsetAfter = (char) (TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) + 4679);
                        Class cls2 = Integer.TYPE;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(iRgb, iMyPid, offsetAfter, -875006275, false, "H", new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                    int i14 = fVar.j;
                    if (iIntValue == i14) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = fVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[i12] = fVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[6] = Integer.valueOf(cCharValue);
                        objArr5[5] = fVar;
                        objArr5[4] = fVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[c2] = fVar;
                        objArr5[0] = fVar;
                        Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(484423241);
                        if (objE4 == null) {
                            int iNormalizeMetaState = 1199 - KeyEvent.normalizeMetaState(0);
                            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 18;
                            char c5 = (char) ((Process.getElapsedCpuTime() > j2 ? 1 : (Process.getElapsedCpuTime() == j2 ? 0 : -1)) - 1);
                            byte b11 = (byte) 0;
                            byte b12 = b11;
                            String str$$c = $$c(b11, b12, b12);
                            Class cls3 = Integer.TYPE;
                            objE4 = com.assaabloy.mobilekeys.api.internal.e.a(iNormalizeMetaState, absoluteGravity, c5, -1162113200, false, str$$c, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        }
                        int iIntValue2 = ((Integer) ((Method) objE4).invoke(null, objArr5)).intValue();
                        int i15 = (fVar.e * cCharValue) + fVar.j;
                        int i16 = fVar.a;
                        cArr3[i16] = cArr[iIntValue2];
                        cArr3[i16 + 1] = cArr[i15];
                    } else {
                        int i17 = fVar.b;
                        int i18 = fVar.e;
                        if (i17 == i18) {
                            $11 = ($10 + 13) % 128;
                            int i19 = ((fVar.h + cCharValue) - 1) % cCharValue;
                            fVar.h = i19;
                            int i20 = ((i14 + cCharValue) - 1) % cCharValue;
                            fVar.j = i20;
                            int i21 = (i18 * cCharValue) + i20;
                            int i22 = fVar.a;
                            cArr3[i22] = cArr[(i17 * cCharValue) + i19];
                            cArr3[i22 + 1] = cArr[i21];
                        } else {
                            int i23 = (i17 * cCharValue) + i14;
                            int i24 = (i18 * cCharValue) + fVar.h;
                            int i25 = fVar.a;
                            cArr3[i25] = cArr[i23];
                            cArr3[i25 + 1] = cArr[i24];
                        }
                    }
                }
                fVar.a += 2;
                $11 = ($10 + 57) % 128;
                j3 = j2;
                c2 = c2;
            }
        }
        for (int i26 = 0; i26 < i; i26++) {
            $11 = ($10 + 51) % 128;
            cArr3[i26] = (char) (cArr3[i26] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }

    static void init$0() {
        $$a = new byte[]{57, -58, 124, 45};
        $$b = 230;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ad(int i, int i2) throws Throwable {
        z.b bVar = z.b.l;
        Pair pair = TuplesKt.to(b, Integer.valueOf(i));
        String str = e;
        Object[] objArr = new Object[1];
        f((byte) (TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 38), -ImageFormat.getBitsPerPixel(0), "㗐", objArr);
        super(bVar, pair, TuplesKt.to(str, ((String) objArr[0]).intern()), TuplesKt.to(d, Integer.valueOf(i2)));
    }
}
