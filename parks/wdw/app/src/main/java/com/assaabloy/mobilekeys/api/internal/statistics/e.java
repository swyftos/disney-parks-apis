package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class e extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] a;

    @NotNull
    private static final String b;
    private static int c;
    private static int d;

    @NotNull
    private static final String e;

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class d {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final d a;
        public static final d b;
        public static final d c;
        public static final d d;
        public static final d e;
        private static final /* synthetic */ d[] f;
        private static int g;
        private static int h;
        private static int i;
        private static int j;
        private static int l;

        private static String $$c(short s, int i2, short s2) {
            int i3 = s2 * 3;
            int i4 = 104 - (i2 * 2);
            int i5 = (s * 4) + 4;
            byte[] bArr = $$a;
            byte[] bArr2 = new byte[i3 + 1];
            int i10 = -1;
            if (bArr == null) {
                i5++;
                i4 += -i5;
            }
            while (true) {
                i10++;
                bArr2[i10] = (byte) i4;
                if (i10 == i3) {
                    return new String(bArr2, 0);
                }
                byte b2 = bArr[i5];
                i5++;
                i4 += -b2;
            }
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            h = 0;
            l = 1;
            j = 0;
            i = 1;
            c();
            Object[] objArr = new Object[1];
            k((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 19, false, "\ufffb\ufffe\ufff7\u0011\u0005\u000b\u0005\u0006\ufff7\uffff\u0011\uffff\ufffb\ufff9\u0004\ufff3\u0006\u0001\u0004\ufff8", 20 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 126 - TextUtils.getCapsMode(ResidentOffersDataFactory.EMPTY_STRING, 0, 0), objArr);
            d = new d(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            k((ViewConfiguration.getDoubleTapTimeout() >> 16) + 26, false, "\t\u0004\ufff3\u0002\u0002\ufffb\u0000\ufff9\u0011�\ufff7\u000b\u0011\ufff8\ufffb\ufffe\ufff7\u0011\uffff\ufffb\ufff9\u0004\ufff3\u0006\u0001\u0004", TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0') + 27, (ViewConfiguration.getPressedStateDuration() >> 16) + 126, objArr2);
            a = new d(((String) objArr2[0]).intern(), 1);
            Object[] objArr3 = new Object[1];
            k(Color.green(0) + 11, true, "\u0005\u0001\ufffa�\u0014\ufffa\ufff8\ufffe\u000b\ufffa\ufff9\u0007\ufffa", ImageFormat.getBitsPerPixel(0) + 14, 123 - ExpandableListView.getPackedPositionGroup(0L), objArr3);
            b = new d(((String) objArr3[0]).intern(), 2);
            Object[] objArr4 = new Object[1];
            k(KeyEvent.normalizeMetaState(0) + 20, true, "�\u0001\u0013\ufff9\ufff7\u0002\ufff9\u0006\ufff9\ufffa\ufff9\u0006\u0004\u0013\ufff8\ufff9\u0006\ufff5￼\u0007\u0006\u0003\b\ufff5\u0006\ufffb", View.MeasureSpec.getSize(0) + 26, Color.blue(0) + 124, objArr4);
            e = new d(((String) objArr4[0]).intern(), 3);
            Object[] objArr5 = new Object[1];
            k(TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 18, true, "\ufff9\u0000\ufff9\u0013\ufff9\u0006\t\ufff7\ufff9\u0007\u0013\ufff9\b\ufff5\ufff9\u0006\ufff7\b\u0002\ufff9\u0001", ((Process.getThreadPriority(0) + 20) >> 6) + 21, 124 - KeyEvent.keyCodeFromString(ResidentOffersDataFactory.EMPTY_STRING), objArr5);
            c = new d(((String) objArr5[0]).intern(), 4);
            f = e();
            int i2 = h + 47;
            l = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 82 / 0;
            }
        }

        private d(String str, int i2) {
            super(str, i2);
        }

        static void c() {
            g = -2108220264;
        }

        private static final /* synthetic */ d[] e() {
            d[] dVarArr;
            int i2 = i + 49;
            int i3 = i2 % 128;
            j = i3;
            if (i2 % 2 != 0) {
                dVarArr = new d[4];
                dVarArr[0] = d;
                dVarArr[0] = a;
                dVarArr[4] = b;
                dVarArr[5] = e;
                dVarArr[2] = c;
            } else {
                dVarArr = new d[]{d, a, b, e, c};
            }
            int i4 = i3 + 13;
            i = i4 % 128;
            if (i4 % 2 != 0) {
                return dVarArr;
            }
            throw null;
        }

        static void init$0() {
            $$a = new byte[]{22, 24, 61, 57};
            $$b = 14;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0176  */
        /* JADX WARN: Code duplicated, block: B:41:0x0177  */
        private static void k(int i2, boolean z, String str, int i3, int i4, Object[] objArr) throws Throwable {
            char[] cArr;
            Throwable cause;
            int i5;
            char[] charArray = str != null ? str.toCharArray() : str;
            com.e.b.m mVar = new com.e.b.m();
            char[] cArr2 = new char[i3];
            int i10 = 0;
            mVar.d = 0;
            while (true) {
                int i11 = mVar.d;
                if (i11 >= i3) {
                    break;
                }
                $10 = ($11 + 45) % 128;
                char c2 = charArray[i11];
                mVar.e = c2;
                char c3 = (char) (i4 + c2);
                cArr2[i11] = c3;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(g);
                    objArr2[i10] = Integer.valueOf(c3);
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                    if (objE == null) {
                        int i12 = (ExpandableListView.getPackedPositionForChild(i10, i10) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i10, i10) == 0L ? 0 : -1)) + 1275;
                        int iRed = 19 - Color.red(i10);
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        i5 = 224540892;
                        byte b2 = (byte) i10;
                        byte b3 = (byte) (b2 + 1);
                        String str$$c = $$c(b2, b3, (byte) (b3 - 1));
                        Class cls = Integer.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(i12, iRed, modifierMetaStateMask, 852698796, false, str$$c, new Class[]{cls, cls});
                    } else {
                        i5 = 224540892;
                    }
                    cArr2[i11] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = mVar;
                    objArr3[i10] = mVar;
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(i5);
                    if (objE2 == null) {
                        int i13 = i10;
                        byte b4 = (byte) i13;
                        byte b5 = b4;
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(1160 - ((byte) KeyEvent.getModifierMetaStateMask()), View.resolveSize(i13, i13) + 19, (char) (4787 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), -1425669691, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    i10 = 0;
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
            if (i2 > 0) {
                mVar.c = i2;
                char[] cArr3 = new char[i3];
                System.arraycopy(cArr2, 0, cArr3, 0, i3);
                int i14 = mVar.c;
                System.arraycopy(cArr3, 0, cArr2, i3 - i14, i14);
                int i15 = mVar.c;
                System.arraycopy(cArr3, i15, cArr2, 0, i3 - i15);
            }
            if (z) {
                int i16 = $10 + 99;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    cArr = new char[i3];
                    mVar.d = 1;
                } else {
                    cArr = new char[i3];
                    mVar.d = 0;
                }
                while (true) {
                    int i17 = mVar.d;
                    if (i17 >= i3) {
                        break;
                    }
                    $11 = ($10 + 67) % 128;
                    cArr[i17] = cArr2[(i3 - i17) - 1];
                    Object[] objArr4 = {mVar, mVar};
                    Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                    if (objE3 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1162 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 18 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), (char) (View.MeasureSpec.getSize(0) + 4786), -1425669691, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE3).invoke(null, objArr4);
                }
                cArr2 = cArr;
            }
            objArr[0] = new String(cArr2);
        }

        public static d valueOf(String str) {
            int i2 = i + 45;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                return (d) Enum.valueOf(d.class, str);
            }
            Enum.valueOf(d.class, str);
            throw null;
        }

        public static d[] values() {
            d[] dVarArr;
            int i2 = j + 79;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                dVarArr = (d[]) f.clone();
                int i3 = 30 / 0;
            } else {
                dVarArr = (d[]) f.clone();
            }
            int i4 = j + 105;
            i = i4 % 128;
            if (i4 % 2 != 0) {
                return dVarArr;
            }
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(short r5, short r6, short r7) {
        /*
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.e.$$a
            int r5 = r5 * 3
            int r5 = r5 + 4
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r6 = r6 + 117
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r5
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r3 = r0[r5]
        L24:
            int r5 = r5 + 1
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.e.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        d = 1;
        a();
        new c((byte) 0);
        Object[] objArr = new Object[1];
        f(false, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001", new int[]{15, 7, 0, 0}, objArr);
        e = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        f(true, null, new int[]{22, 6, 23, 5}, objArr2);
        b = ((String) objArr2[0]).intern();
        d = (c + 81) % 128;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(@NotNull Exception exc, @NotNull d dVar, @Nullable String str) throws Throwable {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(exc, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        z.b bVar = z.b.p;
        if (str == null) {
            pairArr = new Pair[]{TuplesKt.to(e, com.assaabloy.mobilekeys.api.internal.util.h.d(exc)), TuplesKt.to(b, dVar)};
        } else {
            Object[] objArr = new Object[1];
            f(true, "\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", new int[]{0, 15, 0, 0}, objArr);
            pairArr = new Pair[]{TuplesKt.to(e, com.assaabloy.mobilekeys.api.internal.util.h.d(exc)), TuplesKt.to(b, dVar), TuplesKt.to(((String) objArr[0]).intern(), str)};
        }
        super(bVar, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    static void a() {
        a = new char[]{31682, 31636, 31641, 31641, 31665, 31671, 31646, 31644, 31646, 31642, 31642, 31646, 31647, 31618, 31659, 31698, 31652, 31644, 31642, 31637, 31642, 31647, 31603, 31612, 31627, 31606, 31636, 31628};
    }

    private static void f(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        char[] cArr;
        char c2;
        int length;
        char[] cArr2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        com.e.b.s sVar = new com.e.b.s();
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = iArr[1];
        int i5 = 2;
        int i10 = iArr[2];
        int i11 = iArr[3];
        char[] cArr3 = a;
        char c3 = '0';
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int i12 = $10 + 11;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
                i3 = 0;
            }
            while (i3 < length) {
                int i13 = $10 + 5;
                $11 = i13 % 128;
                if (i13 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object objE = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                        if (objE == null) {
                            byte b2 = (byte) 0;
                            byte b3 = (byte) (b2 + 3);
                            objE = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c3, 0, 0) + 1935, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 20, (char) (ViewConfiguration.getTapTimeout() >> 16), -1365535612, false, $$c(b2, b3, (byte) (b3 - 3)), new Class[]{cls});
                        }
                        cArr2[i3] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                } else {
                    bArr = bArr;
                    c3 = c3;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i3])};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(150973853);
                    if (objE2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = (byte) (b4 + 3);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 1934, AndroidCharacter.getMirror(c3) - 28, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1365535612, false, $$c(b4, b5, (byte) (b5 - 3)), new Class[]{cls});
                    }
                    cArr2[i3] = ((Character) ((Method) objE2).invoke(null, objArr3)).charValue();
                    i3++;
                }
                bArr = bArr;
                c3 = c3;
            }
            cArr3 = cArr2;
        }
        byte[] bArr2 = bArr;
        char c4 = c3;
        char[] cArr4 = new char[i4];
        System.arraycopy(cArr3, i2, cArr4, 0, i4);
        if (bArr2 != null) {
            int i14 = $11 + 115;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                cArr = new char[i4];
                sVar.e = 0;
                c2 = 1;
            } else {
                cArr = new char[i4];
                sVar.e = 0;
                c2 = 0;
            }
            while (true) {
                int i15 = sVar.e;
                if (i15 >= i4) {
                    cArr4 = cArr;
                    break;
                }
                if (bArr2[i15] == 1) {
                    int i16 = $10 + 67;
                    $11 = i16 % 128;
                    if (i16 % 2 == 0) {
                        char c5 = cArr4[i15];
                        Object[] objArr4 = new Object[i5];
                        objArr4[1] = Integer.valueOf(c2);
                        objArr4[0] = Integer.valueOf(c5);
                        Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                        if (objE3 == null) {
                            byte b10 = (byte) 0;
                            byte b11 = (byte) (b10 + 1);
                            objE3 = com.assaabloy.mobilekeys.api.internal.e.a(Color.alpha(0) + 1659, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 19, (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 1956421081, false, $$c(b10, b11, (byte) (b11 - 1)), new Class[]{cls, cls});
                        }
                        cArr[i15] = ((Character) ((Method) objE3).invoke(null, objArr4)).charValue();
                        throw null;
                    }
                    Object[] objArr5 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                    Object objE4 = com.assaabloy.mobilekeys.api.internal.e.e(-755456832);
                    if (objE4 == null) {
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 + 1);
                        objE4 = com.assaabloy.mobilekeys.api.internal.e.a(1660 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getScrollBarSize() >> 8) + 19, (char) (ViewConfiguration.getPressedStateDuration() >> 16), 1956421081, false, $$c(b12, b13, (byte) (b13 - 1)), new Class[]{cls, cls});
                    }
                    cArr[i15] = ((Character) ((Method) objE4).invoke(null, objArr5)).charValue();
                } else {
                    Object[] objArr6 = {Integer.valueOf(cArr4[i15]), Integer.valueOf(c2)};
                    Object objE5 = com.assaabloy.mobilekeys.api.internal.e.e(511204739);
                    if (objE5 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = b14;
                        objE5 = com.assaabloy.mobilekeys.api.internal.e.a(1621 - (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, c4) + 19, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), -1206098790, false, $$c(b14, b15, b15), new Class[]{cls, cls});
                    }
                    cArr[i15] = ((Character) ((Method) objE5).invoke(null, objArr6)).charValue();
                }
                c2 = cArr[sVar.e];
                Object[] objArr7 = {sVar, sVar};
                Object objE6 = com.assaabloy.mobilekeys.api.internal.e.e(-258857249);
                if (objE6 == null) {
                    objE6 = com.assaabloy.mobilekeys.api.internal.e.a((ViewConfiguration.getScrollDefaultDelay() >> 16) + 421, 56 - (Process.getElapsedCpuTime() > r10 ? 1 : (Process.getElapsedCpuTime() == r10 ? 0 : -1)), (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), 1458970566, false, "w", new Class[]{Object.class, Object.class});
                }
                ((Method) objE6).invoke(null, objArr7);
                i5 = 2;
                c4 = '0';
            }
        }
        if (i11 > 0) {
            char[] cArr5 = new char[i4];
            i = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i4);
            int i17 = i4 - i11;
            System.arraycopy(cArr5, 0, cArr4, i17, i11);
            System.arraycopy(cArr5, i11, cArr4, 0, i17);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i4];
            sVar.e = i;
            while (true) {
                int i18 = sVar.e;
                if (i18 >= i4) {
                    break;
                }
                cArr6[i18] = cArr4[(i4 - i18) - 1];
                sVar.e = i18 + 1;
            }
            cArr4 = cArr6;
        }
        if (i10 > 0) {
            $10 = ($11 + 37) % 128;
            sVar.e = 0;
            while (true) {
                int i19 = sVar.e;
                if (i19 >= i4) {
                    break;
                }
                cArr4[i19] = (char) (cArr4[i19] - iArr[2]);
                sVar.e = i19 + 1;
            }
        }
        String str3 = new String(cArr4);
        $11 = ($10 + 39) % 128;
        objArr[0] = str3;
    }

    static void init$0() {
        $$a = new byte[]{119, 80, -28, -78};
        $$b = 24;
    }
}
