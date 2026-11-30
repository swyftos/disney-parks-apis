package com.assaabloy.mobilekeys.api.internal.statistics;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class l extends ai {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int c;
    private static int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static java.lang.String $$c(int r5, byte r6, byte r7) {
        /*
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r7 = r7 + 102
            byte[] r0 = com.assaabloy.mobilekeys.api.internal.statistics.l.$$a
            int r5 = r5 * 3
            int r5 = 1 - r5
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r5
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            int r6 = r6 + 1
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r4 = r0[r6]
        L27:
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.internal.statistics.l.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        c = 0;
        a = 1;
        d();
        View.resolveSize(0, 0);
        KeyEvent.getMaxKeyCode();
        ViewConfiguration.getDoubleTapTimeout();
        new a((byte) 0);
        a = (c + 103) % 128;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(@NotNull List<String> list, @NotNull String str, @Nullable String str2) throws Throwable {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        z.b bVar = z.b.r;
        if (str2 == null) {
            Object[] objArr = new Object[1];
            f(13 - MotionEvent.axisFromString(ResidentOffersDataFactory.EMPTY_STRING), true, "\u000f\f\u0001\u0010\u000fﾼ\u0000\u0001\u0004\u000f\u0005\n\u0005￢", 14 - TextUtils.indexOf(ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, 0, 0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 221, objArr);
            Object[] objArr2 = new Object[1];
            f((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1, false, "\ufffe\t￬\r", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 3, 224 - View.getDefaultSize(0, 0), objArr2);
            pairArr = new Pair[]{TuplesKt.to(((String) objArr[0]).intern(), list), TuplesKt.to(((String) objArr2[0]).intern(), str)};
        } else {
            Object[] objArr3 = new Object[1];
            f((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 14, true, "\u000f\f\u0001\u0010\u000fﾼ\u0000\u0001\u0004\u000f\u0005\n\u0005￢", 14 - Color.green(0), 221 - Color.argb(0, 0, 0, 0), objArr3);
            Object[] objArr4 = new Object[1];
            f((ViewConfiguration.getTouchSlop() >> 8) + 2, false, "\ufffe\t￬\r", ExpandableListView.getPackedPositionGroup(0L) + 4, TextUtils.lastIndexOf(ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 225, objArr4);
            Object[] objArr5 = new Object[1];
            f(15 - (ViewConfiguration.getWindowTouchSlop() >> 8), true, "\u0001\u0000\u000b\uffffﾼ\n\u000b\u0005\u0010�\u0010\u0005\u0012\n￥", View.MeasureSpec.getSize(0) + 15, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 221, objArr5);
            pairArr = new Pair[]{TuplesKt.to(((String) objArr3[0]).intern(), list), TuplesKt.to(((String) objArr4[0]).intern(), str), TuplesKt.to(((String) objArr5[0]).intern(), str2)};
        }
        super(bVar, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    static void d() {
        e = -2108220207;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x016d  */
    /* JADX WARN: Code duplicated, block: B:42:0x016e  */
    private static void f(int i, boolean z, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray;
        Throwable cause;
        if (str != null) {
            int i4 = $10 + 49;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        com.e.b.m mVar = new com.e.b.m();
        char[] cArr2 = new char[i2];
        mVar.d = 0;
        while (true) {
            int i5 = mVar.d;
            if (i5 >= i2) {
                break;
            }
            char c2 = cArr[i5];
            mVar.e = c2;
            char c3 = (char) (i3 + c2);
            cArr2[i5] = c3;
            try {
                Object[] objArr2 = {Integer.valueOf(c3), Integer.valueOf(e)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-1799938123);
                if (objE == null) {
                    int trimmedLength = TextUtils.getTrimmedLength(ResidentOffersDataFactory.EMPTY_STRING) + 1274;
                    int deadChar = 19 - KeyEvent.getDeadChar(0, 0);
                    char c4 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    String str$$c = $$c(b, b2, (byte) (b2 + 1));
                    Class cls = Integer.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(trimmedLength, deadChar, c4, 852698796, false, str$$c, new Class[]{cls, cls});
                }
                cArr2[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {mVar, mVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 1161, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19, (char) (KeyEvent.getDeadChar(0, 0) + 4786), -1425669691, false, $$c(b3, b4, (byte) (-b4)), new Class[]{Object.class, Object.class});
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
            mVar.c = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            int i10 = mVar.c;
            System.arraycopy(cArr3, 0, cArr2, i2 - i10, i10);
            int i11 = mVar.c;
            System.arraycopy(cArr3, i11, cArr2, 0, i2 - i11);
        }
        if (z) {
            char[] cArr4 = new char[i2];
            mVar.d = 0;
            $10 = ($11 + 105) % 128;
            while (true) {
                int i12 = mVar.d;
                if (i12 >= i2) {
                    break;
                }
                $10 = ($11 + 125) % 128;
                cArr4[i12] = cArr2[(i2 - i12) - 1];
                Object[] objArr4 = {mVar, mVar};
                Object objE3 = com.assaabloy.mobilekeys.api.internal.e.e(224540892);
                if (objE3 == null) {
                    byte b5 = (byte) 0;
                    byte b10 = (byte) (b5 - 1);
                    objE3 = com.assaabloy.mobilekeys.api.internal.e.a(1161 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 19 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 4785), -1425669691, false, $$c(b5, b10, (byte) (-b10)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE3).invoke(null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    static void init$0() {
        $$a = new byte[]{70, 124, 70, 66};
        $$b = androidx.recyclerview.widget.l.e.DEFAULT_SWIPE_ANIMATION_DURATION;
    }
}
