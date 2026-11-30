package com.assaabloy.mobilekeys.api.analytics.c.d;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.h;
import com.e.b.j;
import com.e.b.l;
import com.e.b.m;
import com.e.b.n;
import com.e.b.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class a {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char f;
    private static int g;
    private static int[] h;
    private static int i;
    private static long j;
    private static int k;

    @NotNull
    private final Lazy a;

    @NotNull
    private final Lazy b;

    @NotNull
    private final Lazy c;

    @NotNull
    private final Context d;

    @NotNull
    private final Lazy e;

    /* JADX INFO: renamed from: com.assaabloy.mobilekeys.api.analytics.c.d.a$a, reason: collision with other inner class name */
    static final class C0082a extends Lambda implements Function0<String> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        public static final C0082a c;
        private static char[] d;
        private static int e;
        private static int h;

        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        /* JADX WARN: Code duplicated, block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(byte r5, short r6, byte r7) {
            /*
                int r5 = r5 + 117
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.a.C0082a.$$a
                int r7 = r7 * 4
                int r1 = 1 - r7
                int r6 = r6 * 3
                int r6 = 4 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L17
                r5 = r6
                r4 = r7
                r3 = r2
                goto L27
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r7) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L23:
                r4 = r0[r6]
                int r3 = r3 + 1
            L27:
                int r4 = -r4
                int r6 = r6 + 1
                int r5 = r5 + r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.a.C0082a.$$c(byte, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            h = 1;
            e = 0;
            b = 1;
            b();
            c = new C0082a();
            h = (a + 125) % 128;
        }

        C0082a() {
            super(0);
        }

        private static String a() throws Throwable {
            e = (b + 11) % 128;
            String str = Build.BRAND;
            if (str != null) {
                b = (e + 101) % 128;
                return str;
            }
            Object[] objArr = new Object[1];
            f(true, null, new int[]{0, 7, 3, 2}, objArr);
            return ((String) objArr[0]).intern();
        }

        static void b() {
            d = new char[]{31649, 31656, 31649, 31658, 31650, 31649, 31678};
        }

        private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
            long j;
            int i;
            int length;
            char[] cArr;
            int i2;
            String str2 = str;
            int i3 = $10 + 33;
            int i4 = i3 % 128;
            $11 = i4;
            Object bytes = str2;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (str2 != null) {
                int i5 = i4 + 75;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    str2.getBytes("ISO-8859-1");
                    throw null;
                }
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            s sVar = new s();
            int i10 = 0;
            int i11 = iArr[0];
            int i12 = iArr[1];
            int i13 = iArr[2];
            int i14 = iArr[3];
            char[] cArr2 = d;
            Class cls = Integer.TYPE;
            if (cArr2 != null) {
                j = 0;
                int i15 = $10 + 79;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    length = cArr2.length;
                    cArr = new char[length];
                    i2 = 1;
                } else {
                    length = cArr2.length;
                    cArr = new char[length];
                    i2 = 0;
                }
                while (i2 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i2])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            int maximumDrawingCacheSize = 1934 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 21;
                            char cResolveOpacity = (char) Drawable.resolveOpacity(i10, i10);
                            byte b2 = (byte) 3;
                            byte b3 = (byte) (b2 - 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(maximumDrawingCacheSize, packedPositionChild, cResolveOpacity, -1365535612, false, $$c(b2, b3, b3), new Class[]{cls});
                        }
                        cArr[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                        i2++;
                        bArr = bArr;
                        i10 = 0;
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr;
            } else {
                j = 0;
            }
            byte[] bArr2 = bArr;
            char[] cArr3 = new char[i12];
            System.arraycopy(cArr2, i11, cArr3, 0, i12);
            if (bArr2 != null) {
                char[] cArr4 = new char[i12];
                sVar.e = 0;
                char c2 = 0;
                while (true) {
                    int i16 = sVar.e;
                    if (i16 >= i12) {
                        break;
                    }
                    float f = 0.0f;
                    if (bArr2[i16] == 1) {
                        Object[] objArr3 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE2 == null) {
                            byte b4 = (byte) 1;
                            byte b5 = (byte) (b4 - 1);
                            objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 1660, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 19, (char) View.MeasureSpec.makeMeasureSpec(0, 0), 1956421081, false, $$c(b4, b5, b5), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    } else {
                        f = 0.0f;
                        Object[] objArr4 = {Integer.valueOf(cArr3[i16]), Integer.valueOf(c2)};
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = b10;
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1621, (ViewConfiguration.getWindowTouchSlop() >> 8) + 18, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), -1206098790, false, $$c(b10, b11, b11), new Class[]{cls, cls});
                        }
                        cArr4[i16] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr4[sVar.e];
                    Object[] objArr5 = {sVar, sVar};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                    if (objE4 == null) {
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(421 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 54, (char) (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE4).invoke(null, objArr5);
                }
                cArr3 = cArr4;
            }
            if (i14 > 0) {
                $11 = ($10 + 13) % 128;
                char[] cArr5 = new char[i12];
                i = 0;
                System.arraycopy(cArr3, 0, cArr5, 0, i12);
                int i17 = i12 - i14;
                System.arraycopy(cArr5, 0, cArr3, i17, i14);
                System.arraycopy(cArr5, i14, cArr3, 0, i17);
            } else {
                i = 0;
            }
            if (z) {
                char[] cArr6 = new char[i12];
                sVar.e = i;
                while (true) {
                    int i18 = sVar.e;
                    if (i18 >= i12) {
                        break;
                    }
                    cArr6[i18] = cArr3[(i12 - i18) - 1];
                    sVar.e = i18 + 1;
                }
                cArr3 = cArr6;
            }
            if (i13 > 0) {
                sVar.e = 0;
                while (true) {
                    int i19 = sVar.e;
                    if (i19 >= i12) {
                        break;
                    }
                    $11 = ($10 + 69) % 128;
                    cArr3[i19] = (char) (cArr3[i19] - iArr[2]);
                    sVar.e = i19 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        static void init$0() {
            $$a = new byte[]{53, -94, -48, SeosApduFactory.INS_CORE_ADMINISTRATION};
            $$b = 128;
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            String strA;
            int i = e + 3;
            b = i % 128;
            if (i % 2 == 0) {
                strA = a();
                int i2 = 76 / 0;
            } else {
                strA = a();
            }
            e = (b + 47) % 128;
            return strA;
        }
    }

    static final class b extends Lambda implements Function0<String> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static long c;
        private static int d;
        public static final b e;
        private static int j;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r6, short r7, byte r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.a.b.$$a
                int r7 = r7 * 3
                int r1 = 1 - r7
                int r8 = r8 * 57
                int r8 = 122 - r8
                int r6 = r6 + 4
                byte[] r1 = new byte[r1]
                r2 = 0
                int r7 = 0 - r7
                if (r0 != 0) goto L17
                r3 = r8
                r4 = r2
                r8 = r6
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                int r6 = r6 + 1
                r3 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r5
            L2c:
                int r3 = -r3
                int r6 = r6 + r3
                r3 = r8
                r8 = r6
                r6 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.a.b.$$c(short, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            a = 0;
            j = 1;
            b = 0;
            d = 1;
            b();
            e = new b();
            int i = j + 123;
            a = i % 128;
            if (i % 2 != 0) {
                int i2 = 79 / 0;
            }
        }

        b() {
            super(0);
        }

        private static String a() throws Throwable {
            d = (b + 25) % 128;
            String str = Build.MANUFACTURER;
            if (str != null) {
                return str;
            }
            b = (d + 43) % 128;
            Object[] objArr = new Object[1];
            f("筋웋c䎁贽콎\u0af2", 48539 - (ViewConfiguration.getScrollBarSize() >> 8), objArr);
            return ((String) objArr[0]).intern();
        }

        static void b() {
            c = 2419063421090270411L;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0161  */
        /* JADX WARN: Code duplicated, block: B:38:0x0162  */
        private static void f(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            Throwable cause;
            int i2;
            if (str != null) {
                int i3 = $10 + 33;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
                $11 = ($10 + 71) % 128;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            j jVar = new j();
            jVar.c = i;
            int length = cArr.length;
            long[] jArr = new long[length];
            int i4 = 0;
            jVar.d = 0;
            while (true) {
                int i5 = jVar.d;
                if (i5 >= cArr.length) {
                    break;
                }
                char c2 = cArr[i5];
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = jVar;
                    objArr2[1] = jVar;
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1881854752);
                    if (objE == null) {
                        int i10 = 1236 - (CdmaCellLocation.convertQuartSecToDecDegrees(i4) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == 0.0d ? 0 : -1));
                        int iRed = 19 - Color.red(i4);
                        char cResolveOpacity = (char) Drawable.resolveOpacity(i4, i4);
                        i2 = -1500649909;
                        byte b2 = (byte) ($$a[2] + 1);
                        byte b3 = (byte) (b2 + 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i10, iRed, cResolveOpacity, 699471353, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Object.class, Object.class});
                    } else {
                        i2 = -1500649909;
                    }
                    jArr[i5] = ((Long) ((Method) objE).invoke(null, objArr2)).longValue() ^ (c ^ (-7096014240360990763L));
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = jVar;
                    objArr3[i4] = jVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i2);
                    if (objE2 == null) {
                        int mirror = 1024 - AndroidCharacter.getMirror('0');
                        int iIndexOf = TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i4) + 19;
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0') + 8785);
                        byte b4 = (byte) ($$a[2] + 1);
                        byte b5 = (byte) (b4 + 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(mirror, iIndexOf, cLastIndexOf, 15327058, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 25) % 128;
                    i4 = 0;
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
            while (true) {
                int i11 = jVar.d;
                if (i11 >= cArr.length) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                cArr2[i11] = (char) jArr[i11];
                Object[] objArr4 = {jVar, jVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-1500649909);
                if (objE3 == null) {
                    int mode = View.MeasureSpec.getMode(0) + 976;
                    int trimmedLength = 19 - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING);
                    char cCombineMeasuredStates = (char) (8784 - View.combineMeasuredStates(0, 0));
                    byte b10 = (byte) ($$a[2] + 1);
                    byte b11 = (byte) (b10 + 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(mode, trimmedLength, cCombineMeasuredStates, 15327058, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
        }

        static void init$0() {
            $$a = new byte[]{91, -36, -2, 23};
            $$b = 104;
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            int i = d + 71;
            b = i % 128;
            if (i % 2 != 0) {
                a();
                throw null;
            }
            String strA = a();
            int i2 = b + 51;
            d = i2 % 128;
            if (i2 % 2 != 0) {
                return strA;
            }
            throw null;
        }
    }

    static final class c extends Lambda implements Function0<String> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static int b;
        private static int c;
        public static final c d;
        private static int e;
        private static int f;

        /* JADX WARN: Code duplicated, block: B:10:0x0024  */
        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(int r5, int r6, byte r7) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.a.c.$$a
                int r5 = r5 * 3
                int r1 = r5 + 1
                int r6 = r6 + 4
                int r7 = r7 * 2
                int r7 = 104 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r5
                r4 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r6 = r6 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L24:
                r3 = r0[r6]
            L26:
                int r7 = r7 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.a.c.$$c(int, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            e = 0;
            f = 1;
            a = 0;
            b = 1;
            c();
            d = new c();
            f = (e + 53) % 128;
        }

        c() {
            super(0);
        }

        private static String a() throws Throwable {
            Object obj;
            String str = Build.MODEL;
            if (str != null) {
                a = (b + 23) % 128;
                return str;
            }
            int i = a + 49;
            b = i % 128;
            if (i % 2 == 0) {
                Object[] objArr = new Object[1];
                g(MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING) * 31, true, "\u0005\ufffe\ufffb\ufffe\uffff\u0007\ufffe", 71 % (ViewConfiguration.getEdgeSlop() >> 9), 78 >>> (PointF.length(1.0f, 2.0f) > 1.0f ? 1 : (PointF.length(1.0f, 2.0f) == 1.0f ? 0 : -1)), objArr);
                obj = objArr[0];
            } else {
                Object[] objArr2 = new Object[1];
                g(6 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), false, "\u0005\ufffe\ufffb\ufffe\uffff\u0007\ufffe", (ViewConfiguration.getEdgeSlop() >> 16) + 7, 82 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
                obj = objArr2[0];
            }
            String strIntern = ((String) obj).intern();
            b = (a + 3) % 128;
            return strIntern;
        }

        static void c() {
            c = -2108220246;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x015b  */
        /* JADX WARN: Code duplicated, block: B:38:0x015c  */
        private static void g(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
            Throwable cause;
            int i4;
            char[] charArray = str != null ? str.toCharArray() : str;
            m mVar = new m();
            char[] cArr = new char[i2];
            mVar.d = 0;
            while (true) {
                int i5 = mVar.d;
                if (i5 >= i2) {
                    break;
                }
                char c2 = charArray[i5];
                mVar.e = c2;
                char c3 = (char) (i3 + c2);
                cArr[i5] = c3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(c)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int iArgb = 1274 - Color.argb(0, 0, 0, 0);
                        int i10 = 19 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        byte b2 = (byte) 0;
                        i4 = 224540892;
                        byte b3 = (byte) (b2 - 1);
                        String str$$c = $$c(b2, b3, (byte) (-b3));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, i10, deadChar, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i4 = 224540892;
                    }
                    cArr[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {mVar, mVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - ExpandableListView.getPackedPositionGroup(0L), View.MeasureSpec.getMode(0) + 19, (char) ((Process.myTid() >> 22) + 4786), -1425669691, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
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
            if (i > 0) {
                $11 = ($10 + 115) % 128;
                mVar.c = i;
                char[] cArr2 = new char[i2];
                System.arraycopy(cArr, 0, cArr2, 0, i2);
                int i11 = mVar.c;
                System.arraycopy(cArr2, 0, cArr, i2 - i11, i11);
                int i12 = mVar.c;
                System.arraycopy(cArr2, i12, cArr, 0, i2 - i12);
            }
            if (z) {
                char[] cArr3 = new char[i2];
                mVar.d = 0;
                while (true) {
                    int i13 = mVar.d;
                    if (i13 >= i2) {
                        break;
                    }
                    $11 = ($10 + 51) % 128;
                    cArr3[i13] = cArr[(i2 - i13) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 - 1);
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - ExpandableListView.getPackedPositionChild(0L), TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19, (char) (4786 - View.MeasureSpec.makeMeasureSpec(0, 0)), -1425669691, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                $10 = ($11 + 55) % 128;
                cArr = cArr3;
            }
            objArr[0] = new String(cArr);
        }

        static void init$0() {
            $$a = new byte[]{51, -105, -29, -17};
            $$b = 208;
        }

        public final /* synthetic */ Object invoke() throws Throwable {
            a = (b + 9) % 128;
            String strA = a();
            b = (a + 35) % 128;
            return strA;
        }
    }

    public static final class d extends Lambda implements Function0<com.assaabloy.mobilekeys.api.analytics.c.d.d> {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int b;
        private static byte[] c;
        private static int d;
        private static int e;
        private static int f;
        private static short[] h;
        private static int i;

        /* JADX WARN: Code duplicated, block: B:10:0x0025  */
        /* JADX WARN: Code duplicated, block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$e(byte r6, byte r7, short r8) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.a.d.$$c
                int r6 = 101 - r6
                int r8 = r8 * 3
                int r1 = 1 - r8
                int r7 = r7 * 2
                int r7 = 3 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L17
                r6 = r7
                r4 = r8
                r3 = r2
                goto L2c
            L17:
                r3 = r2
            L18:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                if (r3 != r8) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                int r3 = r3 + 1
                r4 = r0[r7]
                r5 = r7
                r7 = r6
                r6 = r5
            L2c:
                int r7 = r7 + r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.a.d.$$e(byte, byte, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            f = 0;
            i = 1;
            e = 525218829;
            b = 1280141322;
            d = 1232613330;
            c = new byte[]{-45, -35, 61, -46, SeosApduFactory.INS_PUT_DATA, 44, -45, 0, -3, 33, -46, 44, -34, 63, -47, 13, -3, 38, 33, -46, 44, -34, 63, -47, 13, -2, 47, 5, -13, -43, 41, -39, 39, 36, -58, -34, 63, -47, 13, 58, -105, 40, 109, SeosApduFactory.INS_FS_OPS, -41, -42, -47, 34, -38, 33, 33, 46, 46, -61, -46, 57, -57, 42, 37, -33, 44, -47, 62, 24, -28, -43, 41, 42, 46, -61, -46, 105, -28, -34, 63, -47, 45, 25, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, 45, 45, -45, -43, 38, 45, -33, 37, 42, -42, 46, 46, -61, -46, 34, 27, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, -32, -40, -47, 46, 109, -45, 60, -44, -43, 41, 42, 46, -61, -46, 105, -28, -43, 41, 42, 46, -61, -46, 105, -28, -34, 63, -47, 45, 25, -17, 43, SeosApduFactory.INS_PUT_DATA, -48, 33, -42, 16, -112, -42, 42, 104, 44, 44, 44, 44, 44, 44, 44, 44};
        }

        d() {
            super(0);
        }

        public static Object[] d(int i2, int i3) throws Throwable {
            long j;
            Object[] objArr;
            Object[] objArr2;
            String str;
            boolean zEquals;
            boolean zEquals2;
            try {
                j = 0;
                try {
                    Object[] objArr3 = new Object[1];
                    g((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), (-87377813) - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-1392729120) + MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (short) Color.red(0), ((Process.getThreadPriority(0) + 20) >> 6) - 19, objArr3);
                    String strIntern = ((String) objArr3[0]).intern();
                    Object[] objArr4 = new Object[1];
                    g((byte) View.resolveSizeAndState(0, 0, 0), Color.blue(0) - 87377799, (ViewConfiguration.getPressedStateDuration() >> 16) - 1392729103, (short) ExpandableListView.getPackedPositionGroup(0L), View.MeasureSpec.getSize(0) - 20, objArr4);
                    String[] strArr = {strIntern, ((String) objArr4[0]).intern()};
                    int i4 = 0;
                    while (true) {
                        if (i4 >= 2) {
                            objArr = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[1]};
                            int iMyTid = Process.myTid();
                            int i5 = ~(963797385 | iMyTid);
                            int i10 = i3 + 578773747 + (((-1064467438) | i5) * (-814)) + ((i5 | (~((~iMyTid) | 236083940)) | 135413888) * 407) + (((~(iMyTid | (-236083941))) | (~((-963797386) | iMyTid)) | 135413888) * 407);
                            int i11 = (i10 << 13) ^ i10;
                            int i12 = i11 ^ (i11 >>> 17);
                            ((int[]) objArr[3])[0] = i12 ^ (i12 << 5);
                            break;
                        }
                        String str2 = strArr[i4];
                        Object[] objArr5 = new Object[1];
                        g((byte) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 87377821, (ViewConfiguration.getPressedStateDuration() >> 16) - 1392729086, (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 23, objArr5);
                        Class<?> cls = Class.forName(((String) objArr5[0]).intern());
                        if (((Boolean) cls.getMethod(str2, null).invoke(cls, null)).booleanValue()) {
                            objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 1}, null, new int[]{i ^ (i << 5)}};
                            int i13 = ~i2;
                            int i14 = i3 + (-886074652) + (((-42270721) | i2) * (-676)) + (((~(343602586 | i13)) | 42270720) * 676) + (((~(i13 | (-384110859))) | 341840138 | (~(385873306 | i2))) * 676) + 16;
                            int i15 = (i14 << 13) ^ i14;
                            int i16 = i15 ^ (i15 >>> 17);
                            break;
                        }
                        i4++;
                    }
                } catch (Exception unused) {
                    objArr = new Object[]{new int[]{i2}, new int[]{i2 ^ 2}, null, new int[1]};
                    int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                    int i17 = i3 + (-1727337816) + (((~(iMaxMemory | 388281157)) | (-339432288)) * (-668)) + ((388281157 | (~((-339432288) | iMaxMemory))) * 1336) + ((iMaxMemory | (-1785883)) * 668) + 16;
                    int i18 = (i17 << 13) ^ i17;
                    int i19 = i18 ^ (i18 >>> 17);
                    ((int[]) objArr[3])[0] = i19 ^ (i19 << 5);
                }
            } catch (Exception unused2) {
                j = 0;
            }
            if (i2 != ((int[]) objArr[1])[0]) {
                return objArr;
            }
            try {
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1828678542);
                if (objE == null) {
                    int iResolveSize = View.resolveSize(0, 0) + 1915;
                    int i20 = (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)) + 18;
                    char c2 = (char) ((Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 51162);
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    Object[] objArr6 = new Object[1];
                    j(b2, b3, b3, objArr6);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iResolveSize, i20, c2, -895790441, false, (String) objArr6[0], new Class[0]);
                }
                long jLongValue = ((Long) ((Method) objE).invoke(null, null)).longValue();
                long j2 = 164135507;
                long j3 = -949;
                long j4 = -1;
                long j5 = i2;
                long j10 = j5 ^ j4;
                long j11 = (j3 * j2) + (j3 * jLongValue) + (((long) 1900) * ((((jLongValue ^ j4) | j10) ^ j4) | (((j2 ^ j4) | j5) ^ j4))) + (((long) (-950)) * (((j10 | j2) ^ j4) | ((jLongValue | j5) ^ j4))) + (((long) 950) * (((j10 | jLongValue) ^ j4) | (j4 ^ (j2 | j5)))) + ((long) 185063316);
                int i21 = (int) (j11 >> 32);
                int i22 = ~i2;
                int i23 = ~(1804715659 | i22);
                int i24 = ~(1053025225 | i2);
                if (((i21 & ((-334238508) + ((i23 | i24) * 1150) + (((~((-1053025226) | i22)) | i24) * (-575)) + (((~(1804715659 | i2)) | (~((-1804715660) | i22))) * 575))) | (((int) j11) & (1453938690 + (((~((-1258881496) | i22)) | 1598859390) * 519) + (((~((-65922) | i22)) | (~(1598925311 | i2))) * (-519)) + (((~(1598859390 | i2)) | 1258881495) * 519)))) == 1) {
                    objArr2 = new Object[]{new int[]{i2}, new int[]{i2 ^ 10}, null, new int[]{i ^ (i << 5)}};
                    int i25 = i3 + ((((-601251924) + (((~((-348449432) | i22)) | (~((-379264014) | i2))) * (-370))) + ((((~((-348449432) | i2)) | (~((-379264014) | i22))) | (-383778464)) * (-370))) - 264110896);
                    int i26 = (i25 << 13) ^ i25;
                    int i27 = i26 ^ (i26 >>> 17);
                } else {
                    objArr2 = new Object[]{new int[]{i2}, new int[]{i2}, null, new int[]{i ^ (i << 5)}};
                    int i28 = i3 + (((~((-4727941) | i2)) * 521) - 669563536) + (((~((-4727941) | i22)) | 269996048) * 521);
                    int i29 = i28 ^ (i28 << 13);
                    int i30 = i29 ^ (i29 >>> 17);
                    f = (i + 89) % 128;
                }
                if (i2 != ((int[]) objArr2[1])[0]) {
                    int i31 = f + 45;
                    i = i31 % 128;
                    if (i31 % 2 == 0) {
                        int i32 = 30 / 0;
                    }
                    return objArr2;
                }
                try {
                    Object[] objArr7 = new Object[1];
                    g((byte) ((-16777216) - Color.rgb(0, 0, 0)), (-87377871) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1392729071, (short) ((ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) - 1), (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)) + 1, objArr7);
                    File file = new File(((String) objArr7[0]).intern());
                    if (file.canRead()) {
                        FileReader fileReader = new FileReader(file);
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        try {
                            String line = bufferedReader.readLine();
                            Object[] objArr8 = new Object[1];
                            g((byte) ((ExpandableListView.getPackedPositionForChild(0, 0) > j ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j ? 0 : -1)) + 1), (-87377808) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0) - 1392729032, (short) View.resolveSizeAndState(0, 0, 0), Color.green(0) - 35, objArr8);
                            if (line.equals(((String) objArr8[0]).intern())) {
                                fileReader.close();
                                bufferedReader.close();
                                str = null;
                            } else {
                                int i33 = f + 103;
                                i = i33 % 128;
                                if (i33 % 2 == 0) {
                                    fileReader.close();
                                    bufferedReader.close();
                                    throw null;
                                }
                                fileReader.close();
                                bufferedReader.close();
                                str = line;
                            }
                        } catch (Throwable th2) {
                            fileReader.close();
                            bufferedReader.close();
                            throw th2;
                        }
                    } else {
                        str = null;
                    }
                } catch (Exception unused3) {
                }
                try {
                    Object[] objArr9 = new Object[1];
                    g((byte) (ImageFormat.getBitsPerPixel(0) + 1), (-87377871) - (ViewConfiguration.getTouchSlop() >> 8), (-1392729030) - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), (-8) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr9);
                    File file2 = new File(((String) objArr9[0]).intern());
                    if (file2.canRead()) {
                        FileReader fileReader2 = new FileReader(file2);
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                        try {
                            String line2 = bufferedReader2.readLine();
                            Object[] objArr10 = new Object[1];
                            g((byte) (ViewConfiguration.getFadingEdgeLength() >> 16), (-87377869) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (-1392729001) - TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0), (short) (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 37, objArr10);
                            zEquals = line2.equals(((String) objArr10[0]).intern());
                            fileReader2.close();
                            bufferedReader2.close();
                        } catch (Throwable th3) {
                            fileReader2.close();
                            bufferedReader2.close();
                            throw th3;
                        }
                    } else {
                        zEquals = false;
                    }
                } catch (Exception unused4) {
                    zEquals = false;
                }
                if (zEquals) {
                    try {
                        Object[] objArr11 = new Object[1];
                        g((byte) ((-1) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0')), (-87377872) - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), (-1392729001) - TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0'), (short) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING), (-2) - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), objArr11);
                        File file3 = new File(((String) objArr11[0]).intern());
                        if (file3.canRead()) {
                            FileReader fileReader3 = new FileReader(file3);
                            BufferedReader bufferedReader3 = new BufferedReader(fileReader3);
                            try {
                                String line3 = bufferedReader3.readLine();
                                Object[] objArr12 = new Object[1];
                                g((byte) (ViewConfiguration.getWindowTouchSlop() >> 8), (-87377869) - TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING), (-1392729000) - View.resolveSizeAndState(0, 0, 0), (short) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (-36) - (SystemClock.uptimeMillis() > j ? 1 : (SystemClock.uptimeMillis() == j ? 0 : -1)), objArr12);
                                zEquals2 = line3.equals(((String) objArr12[0]).intern());
                                fileReader3.close();
                                bufferedReader3.close();
                            } catch (Throwable th4) {
                                fileReader3.close();
                                bufferedReader3.close();
                                throw th4;
                            }
                        } else {
                            i = (f + 19) % 128;
                            zEquals2 = false;
                        }
                    } catch (Exception unused5) {
                        zEquals2 = false;
                    }
                    if (zEquals2 && str != null) {
                        Object[] objArr13 = {new int[]{i2}, new int[]{i2 ^ 20}, str, new int[1]};
                        int i34 = ~((int) Thread.currentThread().getId());
                        int i35 = i3 + ((((~((-151125625) | i34)) | 2088) * (-241)) - 789991288) + (((~(i34 | (-151123537))) | 576585732) * 241) + 16;
                        int i36 = i35 ^ (i35 << 13);
                        int i37 = i36 ^ (i36 >>> 17);
                        ((int[]) objArr13[3])[0] = i37 ^ (i37 << 5);
                        return objArr13;
                    }
                }
                Object[] objArr14 = {new int[]{i2}, new int[]{i2}, null, new int[1]};
                int id = (int) Thread.currentThread().getId();
                int i38 = ~id;
                int i39 = i3 + 1027338252 + (((~(104211852 | i38)) | (-831925298) | (~((-104211853) | id))) * (-564)) + ((~(id | (-1451009))) * 1128) + (((~((-831925298) | i38)) | 102760844) * 564);
                int i40 = i39 ^ (i39 << 13);
                int i41 = i40 ^ (i40 >>> 17);
                ((int[]) objArr14[3])[0] = i41 ^ (i41 << 5);
                return objArr14;
            } catch (Throwable th5) {
                Throwable cause = th5.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th5;
            }
        }

        @NotNull
        private com.assaabloy.mobilekeys.api.analytics.c.d.d e() {
            com.assaabloy.mobilekeys.api.analytics.c.d.d dVar = new com.assaabloy.mobilekeys.api.analytics.c.d.d(a.c(a.this));
            i = (f + 93) % 128;
            return dVar;
        }

        private static void g(byte b2, int i2, int i3, short s, int i4, Object[] objArr) throws Throwable {
            int i5;
            int i10;
            long j;
            int i11;
            int i12;
            int i13;
            l lVar = new l();
            StringBuilder sb = new StringBuilder();
            try {
                int i14 = 1;
                Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(b)};
                int i15 = 0;
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                Class cls = Integer.TYPE;
                if (objE == null) {
                    int iMyTid = (Process.myTid() >> 22) + 1142;
                    int capsMode = TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 19;
                    char cMyTid = (char) (Process.myTid() >> 22);
                    byte b3 = (byte) ($$d & 7);
                    byte b4 = (byte) (b3 - 1);
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iMyTid, capsMode, cMyTid, -1683136635, false, $$e(b3, b4, b4), new Class[]{cls, cls});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                boolean z = iIntValue == -1;
                if (z) {
                    byte[] bArr = c;
                    if (bArr != null) {
                        $11 = ($10 + 21) % 128;
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        int i16 = 0;
                        j = -4629929882874451924L;
                        while (i16 < length) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i16])};
                            Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-1408393621);
                            if (objE2 == null) {
                                int scrollBarSize = 1348 - (ViewConfiguration.getScrollBarSize() >> 8);
                                int iArgb = Color.argb(i15, i15, i15, i15) + 19;
                                char absoluteGravity = (char) (Gravity.getAbsoluteGravity(i15, i15) + 40574);
                                byte b5 = (byte) i15;
                                byte b10 = b5;
                                objE2 = com.assaabloy.mobilekeys.api.internal.e.a(scrollBarSize, iArgb, absoluteGravity, 174696306, false, $$e(b5, b10, b10), new Class[]{cls});
                            }
                            bArr2[i16] = ((Byte) ((Method) objE2).invoke(null, objArr3)).byteValue();
                            i16++;
                            i14 = i14;
                            i15 = i15;
                        }
                        bArr = bArr2;
                    } else {
                        j = -4629929882874451924L;
                    }
                    i5 = i14;
                    i10 = i15;
                    if (bArr != null) {
                        byte[] bArr3 = c;
                        Object[] objArr4 = new Object[2];
                        objArr4[i5] = Integer.valueOf(e);
                        objArr4[i10] = Integer.valueOf(i3);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(1036609180);
                        if (objE3 == null) {
                            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1142;
                            int iMyTid2 = 19 - (Process.myTid() >> 22);
                            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 1);
                            byte b11 = (byte) ($$d & 7);
                            byte b12 = (byte) (b11 - 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(keyRepeatDelay, iMyTid2, cIndexOf, -1683136635, false, $$e(b11, b12, b12), new Class[]{cls, cls});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objE3).invoke(null, objArr4)).intValue()]) ^ j)) + ((int) (((long) b) ^ j)));
                    } else {
                        iIntValue = (short) (((short) (((long) h[i3 + ((int) (((long) e) ^ j))]) ^ j)) + ((int) (((long) b) ^ j)));
                        $10 = ($11 + 37) % 128;
                    }
                } else {
                    i5 = 1;
                    i10 = 0;
                    j = -4629929882874451924L;
                }
                if (iIntValue > 0) {
                    int i17 = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ j));
                    if (z) {
                        $11 = ($10 + 55) % 128;
                        i11 = i5;
                    } else {
                        i11 = i10;
                    }
                    lVar.c = i17 + i11;
                    int i18 = d;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i18);
                    objArr5[i5] = Integer.valueOf(i2);
                    objArr5[i10] = lVar;
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-1850415226);
                    if (objE4 == null) {
                        byte b13 = (byte) 3;
                        byte b14 = (byte) (b13 - 3);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 2157, 20 - Color.blue(i10), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', i10) + 9701), 936435359, false, $$e(b13, b14, b14), new Class[]{Object.class, cls, cls, Object.class});
                    }
                    ((StringBuilder) ((Method) objE4).invoke(null, objArr5)).append(lVar.b);
                    lVar.a = lVar.b;
                    byte[] bArr4 = c;
                    if (bArr4 != null) {
                        int length2 = bArr4.length;
                        byte[] bArr5 = new byte[length2];
                        for (int i19 = 0; i19 < length2; i19++) {
                            bArr5[i19] = (byte) (((long) bArr4[i19]) ^ j);
                        }
                        bArr4 = bArr5;
                    }
                    if (bArr4 != null) {
                        i12 = i5;
                        i13 = i12;
                    } else {
                        $11 = ($10 + 7) % 128;
                        i12 = i5;
                        i13 = 0;
                    }
                    while (true) {
                        lVar.e = i12;
                        if (lVar.e >= iIntValue) {
                            break;
                        }
                        if (i13 != 0) {
                            byte[] bArr6 = c;
                            int i20 = lVar.c;
                            lVar.c = i20 - 1;
                            lVar.b = (char) (lVar.a + (((byte) (((byte) (((long) bArr6[i20]) ^ j)) + s)) ^ b2));
                        } else {
                            short[] sArr = h;
                            int i21 = lVar.c;
                            lVar.c = i21 - 1;
                            lVar.b = (char) (lVar.a + (((short) (((short) (((long) sArr[i21]) ^ j)) + s)) ^ b2));
                        }
                        sb.append(lVar.b);
                        lVar.a = lVar.b;
                        i12 = lVar.e + 1;
                    }
                }
                objArr[0] = sb.toString();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }

        static void init$0() {
            $$a = new byte[]{85, 29, 8, -33};
            $$b = 24;
        }

        static void init$1() {
            $$c = new byte[]{97, 67, 11, -59};
            $$d = 185;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static void j(short r7, int r8, int r9, java.lang.Object[] r10) {
            /*
                int r7 = r7 * 4
                int r7 = 3 - r7
                int r8 = r8 * 3
                int r8 = r8 + 1
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.a.d.$$a
                int r9 = r9 * 4
                int r9 = r9 + 99
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L18
                r3 = r0
                r4 = r2
                r0 = r9
                r9 = r7
                goto L31
            L18:
                r3 = r2
            L19:
                int r7 = r7 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r8) goto L2a
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L2a:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r0
                r0 = r6
            L31:
                int r7 = r7 + r0
                r0 = r9
                r9 = r7
                r7 = r0
                r0 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.a.d.j(short, int, int, java.lang.Object[]):void");
        }

        public final /* synthetic */ Object invoke() {
            i = (f + 41) % 128;
            com.assaabloy.mobilekeys.api.analytics.c.d.d dVarE = e();
            i = (f + 13) % 128;
            return dVarE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0024
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r7, short r8, int r9) {
        /*
            int r9 = r9 + 66
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.d.a.$$a
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r9 = r8
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2b
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            int r8 = r8 + 1
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L2b:
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.d.a.$$c(short, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        i = 0;
        k = 1;
        j = -5063132714524906105L;
        g = 430123962;
        f = (char) 28039;
        h = new int[]{-804482158, 1516640671, -1682526789, 425305323, 566443615, -81401990, 1624376458, -181020725, 1786529524, 2096242451, 1011134304, 1393116466, -639705725, -1915195095, 1519365682, 1598279194, 1673951412, -275674066};
    }

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        this.d = context;
        this.a = LazyKt.lazy(b.e);
        this.c = LazyKt.lazy(C0082a.c);
        this.b = LazyKt.lazy(c.d);
        this.e = LazyKt.lazy(new d());
    }

    private final String a() {
        int i2 = k + 73;
        i = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.a.getValue();
        if (i3 != 0) {
            throw null;
        }
        int i4 = k + 15;
        i = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return str;
    }

    public static final /* synthetic */ Context c(a aVar) {
        int i2 = (i + 105) % 128;
        k = i2;
        Context context = aVar.d;
        i = (i2 + 99) % 128;
        return context;
    }

    private final String d() {
        int i2 = k + 17;
        i = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.c.getValue();
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return str;
    }

    private final com.assaabloy.mobilekeys.api.analytics.c.d.d e() {
        int i2 = i + 111;
        k = i2 % 128;
        int i3 = i2 % 2;
        com.assaabloy.mobilekeys.api.analytics.c.d.d dVar = (com.assaabloy.mobilekeys.api.analytics.c.d.d) this.e.getValue();
        if (i3 == 0) {
            throw null;
        }
        k = (i + 37) % 128;
        return dVar;
    }

    static void init$0() {
        $$a = new byte[]{11, -103, 88, 68};
        $$b = 141;
    }

    private static void l(int i2, String str, String str2, char c2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        int i3 = 2;
        Object obj = null;
        if (str != null) {
            int i4 = $11 + 119;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        h hVar = new h();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = cArr.length;
        char[] cArr3 = new char[length2];
        int i5 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray3.length;
        char[] cArr4 = new char[length3];
        hVar.d = 0;
        $10 = ($11 + 25) % 128;
        while (hVar.d < length3) {
            try {
                Object[] objArr2 = {hVar};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(362015621);
                if (objE == null) {
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(840 - Color.alpha(i5), 16 - View.MeasureSpec.getMode(i5), (char) ((TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 59308), -1275604324, false, "s", new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-700690952);
                if (objE2 == null) {
                    byte b2 = (byte) i5;
                    byte b3 = (byte) (b2 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((Process.myTid() >> 22) + 1199, 18 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1884845281, false, $$c(b2, b3, (byte) (b3 & 47)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objE2).invoke(obj, objArr3)).intValue();
                int i10 = cArr2[hVar.d % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i3] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i10);
                objArr4[i5] = hVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(2118440965);
                Class cls = Integer.TYPE;
                if (objE3 == null) {
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2138;
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 20;
                    int i11 = i5;
                    char cIndexOf = (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, i11);
                    byte b4 = (byte) i11;
                    byte b5 = (byte) (b4 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(minimumFlingVelocity, iKeyCodeFromString, cIndexOf, -668933860, false, $$c(b4, b5, (byte) (b5 & 46)), new Class[]{Object.class, cls, cls});
                }
                ((Method) objE3).invoke(null, objArr4);
                int i12 = cArr2[iIntValue2] * 32718;
                char c3 = cArr3[iIntValue];
                int i13 = i3;
                Object[] objArr5 = new Object[i13];
                objArr5[1] = Integer.valueOf(c3);
                objArr5[0] = Integer.valueOf(i12);
                Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-378725242);
                if (objE4 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = (byte) (b10 - 1);
                    objE4 = com.assaabloy.mobilekeys.api.internal.e.a(2040 - View.MeasureSpec.getSize(0), 20 - TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0), (char) (ViewConfiguration.getTouchSlop() >> 8), 1325999519, false, $$c(b10, b11, (byte) (b11 & 55)), new Class[]{cls, cls});
                }
                obj = null;
                cArr3[iIntValue2] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                char c4 = hVar.e;
                cArr2[iIntValue2] = c4;
                int i14 = hVar.d;
                cArr4[i14] = (char) (((((long) (c4 ^ charArray3[i14])) ^ (j ^ (-5063132714524906105L))) ^ ((long) ((int) (((long) g) ^ (-5063132714524906105L))))) ^ ((long) ((char) (((long) f) ^ (-5063132714524906105L)))));
                hVar.d = i14 + 1;
                length3 = length3;
                i3 = i13;
                i5 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }

    private static void m(int[] iArr, int i2, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        n nVar = new n();
        char[] cArr = new char[4];
        int i3 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = h;
        int i4 = 451735595;
        Class cls = Integer.TYPE;
        int i5 = 16;
        int i10 = 0;
        if (iArr3 != null) {
            int length2 = iArr3.length;
            int[] iArr4 = new int[length2];
            int i11 = 0;
            while (i11 < length2) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i11])};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(i4);
                    if (objE == null) {
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 - 1);
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(Color.argb(i10, i10, i10, i10) + 2217, 20 - Color.argb(i10, i10, i10, i10), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), -1131886286, false, $$c(b2, b3, (byte) (b3 + 3)), new Class[]{cls});
                    }
                    iArr4[i11] = ((Integer) ((Method) objE).invoke(null, objArr2)).intValue();
                    i11++;
                    i4 = i4;
                    i3 = i3;
                    i5 = i5;
                    i10 = 0;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int i12 = i3;
        int i13 = i4;
        int i14 = i5;
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3];
        int[] iArr6 = h;
        if (iArr6 != null) {
            int i15 = $10 + 37;
            $11 = i15 % 128;
            if (i15 % 2 == 0) {
                length = iArr6.length;
                iArr2 = new int[length];
            } else {
                length = iArr6.length;
                iArr2 = new int[length];
            }
            int i16 = 0;
            while (i16 < length) {
                Object[] objArr3 = {Integer.valueOf(iArr6[i16])};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i13);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2217 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 20 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) View.MeasureSpec.makeMeasureSpec(0, 0), -1131886286, false, $$c(b4, b5, (byte) (b5 + 3)), new Class[]{cls});
                }
                iArr2[i16] = ((Integer) ((Method) objE2).invoke(null, objArr3)).intValue();
                i16++;
                cArr = cArr;
            }
            iArr6 = iArr2;
        }
        char[] cArr3 = cArr;
        System.arraycopy(iArr6, 0, iArr5, 0, length3);
        nVar.d = 0;
        while (true) {
            int i17 = nVar.d;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i2);
                return;
            }
            $10 = ($11 + 119) % 128;
            int i18 = iArr[i17];
            char c2 = (char) (i18 >> 16);
            cArr3[0] = c2;
            char c3 = (char) i18;
            cArr3[1] = c3;
            char c4 = (char) (iArr[i17 + 1] >> 16);
            cArr3[i12] = c4;
            char c5 = (char) iArr[i17 + 1];
            cArr3[3] = c5;
            nVar.e = (c2 << 16) + c3;
            nVar.b = (c4 << 16) + c5;
            n.a(iArr5);
            int i19 = 0;
            while (i19 < i14) {
                int i20 = nVar.e ^ iArr5[i19];
                nVar.e = i20;
                int iD = n.d(i20);
                Object[] objArr4 = new Object[4];
                objArr4[3] = nVar;
                objArr4[i12] = nVar;
                objArr4[1] = Integer.valueOf(iD);
                objArr4[0] = nVar;
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(92779548);
                if (objE3 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = (byte) (b10 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getJumpTapTimeout() >> 16) + 1199, 18 - (ViewConfiguration.getEdgeSlop() >> 16), (char) Color.alpha(0), -1545368315, false, $$c(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objE3).invoke(null, objArr4)).intValue();
                nVar.e = nVar.b;
                nVar.b = iIntValue;
                i19++;
                $11 = ($10 + 51) % 128;
                i14 = 16;
            }
            int i21 = nVar.e;
            int i22 = nVar.b;
            nVar.e = i22;
            nVar.b = i21;
            i14 = 16;
            int i23 = i21 ^ iArr5[16];
            nVar.b = i23;
            int i24 = i22 ^ iArr5[17];
            nVar.e = i24;
            cArr3[0] = (char) (i24 >>> 16);
            cArr3[1] = (char) i24;
            cArr3[i12] = (char) (i23 >>> 16);
            cArr3[3] = (char) i23;
            n.a(iArr5);
            int i25 = nVar.d;
            cArr2[i25 * 2] = cArr3[0];
            cArr2[(i25 * 2) + 1] = cArr3[1];
            cArr2[(i25 * 2) + 2] = cArr3[i12];
            cArr2[(i25 * 2) + 3] = cArr3[3];
            int i26 = i12;
            Object[] objArr5 = new Object[i26];
            objArr5[1] = nVar;
            objArr5[0] = nVar;
            Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(1813404730);
            if (objE4 == null) {
                byte b12 = (byte) 0;
                byte b13 = (byte) (b12 - 1);
                objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1199 - (Process.myPid() >> 22), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), -898472669, false, $$c(b12, b13, (byte) (-b13)), new Class[]{Object.class, Object.class});
            }
            ((Method) objE4).invoke(null, objArr5);
            i12 = i26;
        }
    }

    public final void b(@NotNull JSONObject jSONObject) throws Throwable {
        Intrinsics.checkNotNullParameter(jSONObject, ResidentOffersDataFactory.EMPTY_STRING);
        Object[] objArr = new Object[1];
        l((-62926554) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0000\u0000\u0000\u0000", "裿킸賓塨ਝ䐈뒴崧婂桘睱쭇揙", (char) (View.MeasureSpec.getMode(0) + 4340), "⚭㿑\uf4fc\udc10", objArr);
        jSONObject.put(((String) objArr[0]).intern(), a());
        Object[] objArr2 = new Object[1];
        l(Color.green(0), "\u0000\u0000\u0000\u0000", "⡌ﺘ鰂⋎뮈읞", (char) (((Process.getThreadPriority(0) + 20) >> 6) + 32113), "\u09c9瑜無煽", objArr2);
        jSONObject.put(((String) objArr2[0]).intern(), d());
        Object[] objArr3 = new Object[1];
        m(new int[]{266693484, -2065770236, 1090888567, -1655972206}, '6' - AndroidCharacter.getMirror('0'), objArr3);
        jSONObject.put(((String) objArr3[0]).intern(), b());
        Object[] objArr4 = new Object[1];
        m(new int[]{-152174669, 678198402}, KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING) + 3, objArr4);
        String strIntern = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        l(851173988 - ExpandableListView.getPackedPositionChild(0L), "\u0000\u0000\u0000\u0000", "\uf39f룗퀮\uf40b狪蓺䂐", (char) TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), "斿믢휲ꗸ", objArr5);
        jSONObject.put(strIntern, ((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        m(new int[]{464803388, 83564918, 994228569, -515233475, -131320135, -297797034}, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 12, objArr6);
        String strIntern2 = ((String) objArr6[0]).intern();
        String strIntern3 = Build.VERSION.RELEASE;
        if (strIntern3 == null) {
            Object[] objArr7 = new Object[1];
            l((-207026335) - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "弽ꮿ鮨ꠝ圧恧ᨶ", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "懦꤇ᣳ㦨", objArr7);
            strIntern3 = ((String) objArr7[0]).intern();
            k = (i + 57) % 128;
        }
        jSONObject.put(strIntern2, strIntern3);
        Object[] objArr8 = new Object[1];
        l(1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", "飕醬脷硃২Ꝺ꺊㽢埒\ue3a5䘉䧎\ue127㉎", (char) (KeyEvent.normalizeMetaState(0) + 63777), "桛ꖹ↤웹", objArr8);
        String strIntern4 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        l(851173989 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "\u0000\u0000\u0000\u0000", "\uf39f룗퀮\uf40b狪蓺䂐", (char) ('0' - AndroidCharacter.getMirror('0')), "斿믢휲ꗸ", objArr9);
        jSONObject.put(strIntern4, ((String) objArr9[0]).intern());
        Object[] objArr10 = new Object[1];
        m(new int[]{-520249163, 985413550, -1241597983, -188988210, -1979067177, -1697799523}, 12 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr10);
        String strIntern5 = ((String) objArr10[0]).intern();
        Object[] objArr11 = new Object[1];
        m(new int[]{923290257, 1164558655, 515450410, -1211302333, 705542007, -1277657471}, View.MeasureSpec.makeMeasureSpec(0, 0) + 11, objArr11);
        jSONObject.put(strIntern5, ((String) objArr11[0]).intern());
        Object[] objArr12 = new Object[1];
        l((KeyEvent.getMaxKeyCode() >> 16) + 749989109, "\u0000\u0000\u0000\u0000", "\udd40緹箔覤ᖝ", (char) (TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0) + 62399), "\uf56c돬븬௳", objArr12);
        jSONObject.put(((String) objArr12[0]).intern(), e().g());
        Configuration configurationE = e().e();
        Object[] objArr13 = new Object[1];
        m(new int[]{365450571, -1158404078, -1868004008, -1642909508, 382307388, 499375140}, KeyEvent.getDeadChar(0, 0) + 11, objArr13);
        jSONObject.put(((String) objArr13[0]).intern(), configurationE.densityDpi);
        Object[] objArr14 = new Object[1];
        l(KeyEvent.normalizeMetaState(0), "\u0000\u0000\u0000\u0000", "ꁋ\ueb69唀퇝疸\uf213䇉䞳ꥒ\ue7c5왌\u0d98ڸ\uf4d1", (char) ((KeyEvent.getMaxKeyCode() >> 16) + 53342), "䥋䅎帾鯐", objArr14);
        jSONObject.put(((String) objArr14[0]).intern(), com.assaabloy.mobilekeys.api.analytics.c.n.d.e(configurationE.screenHeightDp, configurationE.densityDpi));
        Object[] objArr15 = new Object[1];
        l(View.MeasureSpec.makeMeasureSpec(0, 0) + 1716126278, "\u0000\u0000\u0000\u0000", "맇曩멘\ued1bᐌ舻ꤾ퓦驴ᬌ䬰ꜩ竅", (char) (34886 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "䚯䨂䕦\ue088", objArr15);
        jSONObject.put(((String) objArr15[0]).intern(), com.assaabloy.mobilekeys.api.analytics.c.n.d.e(configurationE.screenWidthDp, configurationE.densityDpi));
        String strC = e().c();
        if (strC != null) {
            Object[] objArr16 = new Object[1];
            m(new int[]{-576745063, 2071598170, -1241597983, -188988210, -1979067177, -1697799523}, TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0) + 12, objArr16);
            jSONObject.put(((String) objArr16[0]).intern(), strC);
            Object[] objArr17 = new Object[1];
            l(1116101249 - (KeyEvent.getMaxKeyCode() >> 16), "\u0000\u0000\u0000\u0000", "詄\t\udeb7碽ማ韙뇰ウ\udfc6Ŕ갩跩욭㏾\uf89a䪾\ue243鰏籿", (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 57052), "脪虚\udc42臞", objArr17);
            jSONObject.put(((String) objArr17[0]).intern(), strC);
        }
        Long lD = e().d();
        if (lD != null) {
            String strValueOf = String.valueOf(lD.longValue());
            Object[] objArr18 = new Object[1];
            m(new int[]{-576745063, 2071598170, 84412858, 371322438, 299937916, -1366259479}, (ViewConfiguration.getTouchSlop() >> 8) + 12, objArr18);
            jSONObject.put(((String) objArr18[0]).intern(), strValueOf);
            Object[] objArr19 = new Object[1];
            m(new int[]{-576745063, 2071598170, 315548274, 1937769794, 1072079111, -522764797, -1222069793, 866741583, -2143181157, 1230403572}, 17 - View.MeasureSpec.getSize(0), objArr19);
            jSONObject.put(((String) objArr19[0]).intern(), strValueOf);
        } else {
            i = (k + 11) % 128;
        }
        Object[] objArr20 = new Object[1];
        m(new int[]{-1095317539, 2101971465, 2043841659, -1685211823}, Color.rgb(0, 0, 0) + 16777224, objArr20);
        jSONObject.put(((String) objArr20[0]).intern(), e().b());
        Object[] objArr21 = new Object[1];
        m(new int[]{-1095317539, 2101971465, -1255651837, -872845970, -1481636354, 1791554561, -436015398, -1361544141}, 13 - Process.getGidForName(ResidentOffersDataFactory.EMPTY_STRING), objArr21);
        jSONObject.put(((String) objArr21[0]).intern(), ((Boolean) com.assaabloy.mobilekeys.api.analytics.c.d.d.b(Thread.activeCount(), new Random().nextInt(), Thread.activeCount(), 990195248, new Object[]{e()}, -990195248, Thread.activeCount())).booleanValue());
        Object[] objArr22 = new Object[1];
        l(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0), "\u0000\u0000\u0000\u0000", "鯮ᇙ鷢\udabe淒뜻镶뵪\ue6c5ؓ⽟鯾", (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), "嘅Ⴣ㊻⪙", objArr22);
        jSONObject.put(((String) objArr22[0]).intern(), e().f());
        Object[] objArr23 = new Object[1];
        l(Gravity.getAbsoluteGravity(0, 0), "\u0000\u0000\u0000\u0000", "\uf5d8洃ᓄꃌ錂ꞔ쒠깻ç廵䫋탵\uf6a1盅\u2fe5褵⏂ꂒ", (char) (45167 - ExpandableListView.getPackedPositionType(0L)), "癿儑澅낰", objArr23);
        jSONObject.put(((String) objArr23[0]).intern(), ((Boolean) com.assaabloy.mobilekeys.api.analytics.c.d.d.b((int) Runtime.getRuntime().totalMemory(), (int) Process.getElapsedCpuTime(), new Random().nextInt(1057379331), 1284881275, new Object[]{e()}, -1284881274, (int) SystemClock.uptimeMillis())).booleanValue());
        Object[] objArr24 = new Object[1];
        l((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, "\u0000\u0000\u0000\u0000", "뵸࠺\ue94a滓㯄柯議䯻퓬툯\uaaf9촮ᝆ佟鎳肗슬ƹ", (char) (44620 - TextUtils.getOffsetAfter(ResidentOffersDataFactory.EMPTY_STRING, 0)), "寳衏䲄厮", objArr24);
        jSONObject.put(((String) objArr24[0]).intern(), e().j());
        String strI = e().i();
        if (strI == null || StringsKt.isBlank(strI)) {
            return;
        }
        Object[] objArr25 = new Object[1];
        l(ViewConfiguration.getWindowTouchSlop() >> 8, "\u0000\u0000\u0000\u0000", "舎ꤍ枸轻砼鈜즞㯭", (char) (ViewConfiguration.getTouchSlop() >> 8), "䜇柃\u0a60ﾜ", objArr25);
        jSONObject.put(((String) objArr25[0]).intern(), strI);
    }

    private final String b() {
        int i2 = k + 43;
        i = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.b.getValue();
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        int i5 = i + 93;
        k = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
